package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Season;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

public interface SeasonRepo extends BaseRepository<Season, Integer>, NamedRepository {
    @Override
    default String name(){return "Mùa học";}

    @Override
    default String entity(){return "Season";}
}
