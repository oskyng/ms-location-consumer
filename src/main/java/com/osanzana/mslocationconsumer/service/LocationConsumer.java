package com.osanzana.mslocationconsumer.service;

import com.osanzana.mslocationconsumer.dto.VehicleLocationDTO;
import com.osanzana.mslocationconsumer.entity.UbicacionEntity;
import com.osanzana.mslocationconsumer.entity.VehiculoEntity;
import com.osanzana.mslocationconsumer.repository.IVehicleLocationRepository;
import com.osanzana.mslocationconsumer.repository.IVehiculoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Slf4j
public class LocationConsumer {
    private final IVehicleLocationRepository repository;
    private final IVehiculoRepository vehiculoRepository;

    public LocationConsumer(IVehicleLocationRepository repository, IVehiculoRepository vehiculoRepository) {
        this.repository = repository;
        this.vehiculoRepository = vehiculoRepository;
    }

    @RabbitListener(queues = "location.queue")
    @Transactional
    public void receive(VehicleLocationDTO dto) {
        log.info("Recibiendo ubicación para el vehículo: {}", dto.toString());
        
        try {
            VehiculoEntity vehiculo = vehiculoRepository.findById(Long.valueOf(dto.getVehicleId()))
                    .orElseThrow(() -> new RuntimeException("Vehiculo con ID " + dto.getVehicleId() + " no existe"));

            UbicacionEntity entity = UbicacionEntity.builder()
                    .vehiculo(vehiculo)
                    .latitud(dto.getLatitud())
                    .longitud(dto.getLongitud())
                    .fecha(dto.getFecha())
                    .build();

            repository.save(entity);
            log.info("Ubicación guardada exitosamente para el vehículo: {}", dto.getVehicleId());
        } catch (Exception e) {
            log.error("Error al procesar el mensaje de ubicación: {}", e.getMessage());
            throw e;
        }
    }
}
