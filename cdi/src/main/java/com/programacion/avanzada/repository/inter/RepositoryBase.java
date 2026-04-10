package com.programacion.avanzada.repository.inter;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Future;
import java.util.function.Consumer;

public interface RepositoryBase <T, ID>{
    Future<Optional<T>> findById(ID id);
    Future<List<T>> findAll();
    void save (T obj, Runnable onOk, Consumer<Exception> onError);
    void delete (ID ID, Runnable onOk, Consumer<Exception> onError);
    void update (ID id, T newObj, Runnable onOk, Consumer<Exception> onError);
}
