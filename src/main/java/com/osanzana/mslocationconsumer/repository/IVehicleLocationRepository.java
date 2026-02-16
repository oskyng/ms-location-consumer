package com.osanzana.mslocationconsumer.repository;

import com.osanzana.mslocationconsumer.entity.UbicacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVehicleLocationRepository extends JpaRepository<UbicacionEntity, Long> {
}
