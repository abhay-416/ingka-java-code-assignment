package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.domain.models.Location;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.LocationResolver;
import com.fulfilment.application.monolith.warehouses.domain.ports.ReplaceWarehouseOperation;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;

@ApplicationScoped
public class ReplaceWarehouseUseCase implements ReplaceWarehouseOperation {

  private final WarehouseStore warehouseStore;
  private final LocationResolver locationResolver;

  public ReplaceWarehouseUseCase(WarehouseStore warehouseStore, LocationResolver locationResolver) {
    this.warehouseStore = warehouseStore;
    this.locationResolver = locationResolver;
  }

  @Override
  public void replace(Warehouse newWarehouse) {

    Warehouse existing =
            warehouseStore.findByBusinessUnitCode(newWarehouse.businessUnitCode);

    if (existing == null) {
      throw new WebApplicationException("Warehouse not found", 404);
    }

    Location location =
            locationResolver.resolveByIdentifier(newWarehouse.location);

    if (location == null) {
      throw new WebApplicationException("Invalid warehouse location", 422);
    }

    if (newWarehouse.capacity < existing.stock) {
      throw new WebApplicationException(
              "New warehouse capacity cannot accommodate existing stock", 422);
    }

    if (!newWarehouse.stock.equals(existing.stock)) {
      throw new WebApplicationException(
              "Stock must match the existing warehouse stock", 422);
    }

    warehouseStore.update(newWarehouse);
  }
}
