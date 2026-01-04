package com.common.jpa;

import com.common.error.ConflictException;
import com.common.error.NotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {

    default NamedRepository getRepo() {
        return (this instanceof NamedRepository enr)
                ? enr
                : new NamedRepository() {
            @Override
            public String name() {
                return "Chưa được xác định";
            }

            @Override
            public String entity() {
                return "Unregistered";
            }
        };
    }

    default T getThisEntityIfIdExist(ID id) {
        return findById(id)
                .orElseThrow(() -> new NotFoundException(getRepo(), id));
    }

    default void hopeThisIdDoesNotExists(ID id ) {
        if (existsById(id)) {
            throw new ConflictException(getRepo(), id);
        }
    }
}

