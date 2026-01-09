package com.fulfilment.application.monolith.warehouses.adapters.restapi;


import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import com.fulfilment.application.monolith.warehouses.domain.usecases.ArchiveWarehouseUseCase;
import com.fulfilment.application.monolith.warehouses.domain.usecases.CreateWarehouseUseCase;
import com.fulfilment.application.monolith.warehouses.domain.usecases.ReplaceWarehouseUseCase;
import com.warehouse.api.WarehouseResource;
import com.warehouse.api.beans.Warehouse;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.WebApplicationException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class WarehouseResourceImpl implements WarehouseResource {

  @Inject
  CreateWarehouseUseCase createWarehouseUseCase;

  @Inject
  ReplaceWarehouseUseCase replaceWarehouseUseCase;

  @Inject
  ArchiveWarehouseUseCase archiveWarehouseUseCase;

  @Inject
  WarehouseStore warehouseStore;

  @Override
  public List<Warehouse> listAllWarehousesUnits() {
    return List.of();
  }

  @Override
  public Warehouse createANewWarehouseUnit(@NotNull Warehouse data) {
    com.fulfilment.application.monolith.warehouses.domain.models.Warehouse domain = toDomain(data);
    createWarehouseUseCase.create(domain);
    return toApi(domain);
  }

  @Override
  public Warehouse getAWarehouseUnitByID(String id) {
    com.fulfilment.application.monolith.warehouses.domain.models.Warehouse domain =
            warehouseStore.findByBusinessUnitCode(id);

    if (domain == null) {
      throw new WebApplicationException("Warehouse not found", 404);
    }

    return toApi(domain);
  }

  @Override
  public void archiveAWarehouseUnitByID(String id) {
    com.fulfilment.application.monolith.warehouses.domain.models.Warehouse domain =
            warehouseStore.findByBusinessUnitCode(id);

    if (domain == null) {
      throw new WebApplicationException("Warehouse not found", 404);
    }

    archiveWarehouseUseCase.archive(domain);
  }

  private com.fulfilment.application.monolith.warehouses.domain.models.Warehouse toDomain(@NotNull Warehouse api) {
    com.fulfilment.application.monolith.warehouses.domain.models.Warehouse w =
            new com.fulfilment.application.monolith.warehouses.domain.models.Warehouse();
    w.businessUnitCode = api.getBusinessUnitCode();
    w.location = api.getLocation();
    w.capacity = api.getCapacity();
    w.stock = api.getStock();
    return w;
  }

  private Warehouse toApi(com.fulfilment.application.monolith.warehouses.domain.models.Warehouse domain) {
    Warehouse api = new Warehouse();
    api.setBusinessUnitCode(domain.businessUnitCode);
    api.setLocation(domain.location);
    api.setCapacity(domain.capacity);
    api.setStock(domain.stock);
    return api;
  }

}
