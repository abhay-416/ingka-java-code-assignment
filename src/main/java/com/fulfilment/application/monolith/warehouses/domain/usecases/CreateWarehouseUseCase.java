package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.domain.models.Location;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.CreateWarehouseOperation;
import com.fulfilment.application.monolith.warehouses.domain.ports.LocationResolver;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;

import java.time.ZonedDateTime;

@ApplicationScoped
public class CreateWarehouseUseCase implements CreateWarehouseOperation {

  private final WarehouseStore warehouseStore;
  private final LocationResolver locationResolver;

  public CreateWarehouseUseCase(WarehouseStore warehouseStore, LocationResolver locationResolver) {
    this.warehouseStore = warehouseStore;
    this.locationResolver = locationResolver;
  }

  @Override
  public void create(Warehouse warehouse) {

    if (warehouseStore.findByBusinessUnitCode(warehouse.businessUnitCode) != null) {
      throw new WebApplicationException(
              "Warehouse with this business unit code already exists", 409);
    }

    Location location =
            locationResolver.resolveByIdentifier(warehouse.location);

    if (location == null) {
      throw new WebApplicationException("Invalid warehouse location", 422);
    }

    if (warehouse.capacity > location.maxCapacity) {
      throw new WebApplicationException(
              "Warehouse capacity exceeds location maximum capacity", 422);
    }

    if (warehouse.stock > warehouse.capacity) {
      throw new WebApplicationException(
              "Warehouse stock exceeds its capacity", 422);
    }

    warehouse.creationAt = ZonedDateTime.now();
    warehouse.archivedAt = null;
    
    warehouseStore.create(warehouse);
  }
}
