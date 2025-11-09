package com.soa.tp_spring.services;

import java.util.List;

public interface IService<T, ID>{
    public T getOne(ID id);
    public List<T> getAll();
    public void save(T t);
    public void delete(ID id);
    public void update(T t, ID id);
}
