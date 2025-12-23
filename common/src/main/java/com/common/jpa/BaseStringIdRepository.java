package com.common.jpa;

import com.common.error.ConflictException;
import com.common.error.NotFoundException;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;

@NoRepositoryBean
public interface BaseStringIdRepository<T> extends BaseRepository<T, String> {

    Optional<T> findByIdIgnoreCase(String id);
    boolean existsByIdIgnoreCase(String id);

    @Override
    default T getThisEntityIfIdExist(String id) {
        return findByIdIgnoreCase(id)
                .orElseThrow(() -> new NotFoundException(getEntityName(), id));
    }

    @Override
    default void hopeThisIdDoesNotExists(String id) {
        if (existsByIdIgnoreCase(id)) {
            throw new ConflictException(getEntityName(), id);
        }
    }
}

