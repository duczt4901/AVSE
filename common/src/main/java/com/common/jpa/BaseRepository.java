package com.common.jpa;

import com.common.error.ConflictException;
import com.common.error.NotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {

    default String getEntityName() {
        return (this instanceof NamedRepository enr)
                ? enr.entityName()
                : "Thành phần";
    }

    default T getThisEntityIfIdExist(ID id) {
        return findById(id)
                .orElseThrow(() -> new NotFoundException(getEntityName(), id));
    }

    default void hopeThisIdDoesNotExists(ID id ) {
        if (existsById(id)) {
            throw new ConflictException(getEntityName(), id);
        }
    }
}

