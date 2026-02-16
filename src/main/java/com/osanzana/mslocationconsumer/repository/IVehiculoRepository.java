package com.osanzana.mslocationconsumer.repository;

import com.osanzana.mslocationconsumer.entity.VehiculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IVehiculoRepository extends JpaRepository<VehiculoEntity, Long> {
}
