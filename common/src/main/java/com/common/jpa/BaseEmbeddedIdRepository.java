package com.common.jpa;

import com.common.error.ConflictException;
import com.common.error.NotFoundException;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

@NoRepositoryBean
public interface BaseEmbeddedIdRepository<T, ID extends Serializable>
        extends BaseRepository<T, ID> {

    @Override
    default T getThisEntityIfIdExist(ID id) {
        return findById(id)
                .orElseThrow(() -> new NotFoundException(buildNotFoundMessage(id)));
    }

    @Override
    default void hopeThisIdDoesNotExists(ID id) {
        if (existsById(id)) {
            throw new ConflictException(buildExistsMessage(id));
        }
    }

    // Default
    default String buildExistsMessage(ID id) {
        return "%s [%s] đã tồn tại".formatted(getEntityName(), id);
    }

    default String buildNotFoundMessage(ID id) {
        return "%s [%s] đã tồn tại".formatted(getEntityName(), id);
    }
}
