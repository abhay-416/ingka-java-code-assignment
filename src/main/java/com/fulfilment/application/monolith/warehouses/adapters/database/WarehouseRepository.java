package com.fulfilment.application.monolith.warehouses.adapters.database;

import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;
import java.time.ZoneId;

@ApplicationScoped
public class WarehouseRepository implements WarehouseStore, PanacheRepository<DbWarehouse> {

  @Override
  public void create(Warehouse warehouse) {
    // TODO Auto-generated method stub
    DbWarehouse db = toDb(warehouse);
    persist(db);
  }

  @Override
  public void update(Warehouse warehouse) {
    DbWarehouse db =
            find("businessUnitCode", warehouse.businessUnitCode).firstResult();

    if (db != null) {
      db.location = warehouse.location;
      db.capacity = warehouse.capacity;
      db.stock = warehouse.stock;
      db.archivedAt =
              warehouse.archivedAt == null
                      ? null
                      : LocalDateTime.ofInstant(
                      warehouse.archivedAt.toInstant(), ZoneId.systemDefault());
    }
  }

  @Override
  public void remove(Warehouse warehouse) {
    DbWarehouse db =
            find("businessUnitCode", warehouse.businessUnitCode).firstResult();

    if (db != null) {
      db.archivedAt = LocalDateTime.now();
    }
  }

  @Override
  public Warehouse findByBusinessUnitCode(String buCode) {
    DbWarehouse db =
            find("businessUnitCode", buCode).firstResult();

    return db == null ? null : toDomain(db);
  }

  private DbWarehouse toDb(Warehouse w) {
    DbWarehouse db = new DbWarehouse();
    db.businessUnitCode = w.businessUnitCode;
    db.location = w.location;
    db.capacity = w.capacity;
    db.stock = w.stock;
    db.createdAt = LocalDateTime.now();
    db.archivedAt = null;
    return db;
  }

  private Warehouse toDomain(DbWarehouse db) {
    Warehouse w = new Warehouse();
    w.businessUnitCode = db.businessUnitCode;
    w.location = db.location;
    w.capacity = db.capacity;
    w.stock = db.stock;
    w.creationAt =
            db.createdAt == null
                    ? null
                    : db.createdAt.atZone(ZoneId.systemDefault());
    w.archivedAt =
            db.archivedAt == null
                    ? null
                    : db.archivedAt.atZone(ZoneId.systemDefault());
    return w;
  }
}
