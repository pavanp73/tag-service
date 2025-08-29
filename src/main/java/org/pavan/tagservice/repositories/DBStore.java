package org.pavan.tagservice.repositories;

import org.pavan.tagservice.entities.Tag;

import java.util.List;

public interface DBStore<T> {

    T save(T t);
    List<T> getAll();
    T getById(int id);
    T getByName(String name);
    void deleteById(int id);
    void deleteByName(String name);
    void deleteAll();
    T update(T t);

}
