package com.academic_service.domain.service;

import com.academic_service.api.dto.Room.RoomReq;
import com.academic_service.api.dto.Room.RoomRes;
import com.academic_service.api.dto.Room.RoomUpdateReq;
import com.academic_service.api.mapper.RoomMapper;
import com.academic_service.domain.entity.Room;
import com.academic_service.domain.repository.RoomRepo;
import com.academic_service.domain.service.interfaces.RoomServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class RoomService implements RoomServiceInterface {

    private final RoomRepo roomRepo;
    private final RoomMapper roomMapper;

    @Override
    @Transactional(readOnly = true)
    public List<RoomRes> getAll() {
        return roomRepo.findAll()
                .stream()
                .map(roomMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomRes getById(String id) {
        Room entity = roomRepo.getThisEntityIfIdExist(id);
        return roomMapper.toRes(entity);
    }

    @Override
    @Transactional
    public RoomRes create(RoomReq req) {
        roomRepo.hopeThisIdDoesNotExists(req.getId());

        Room entity = roomMapper.toModel(req);
        Room saved = roomRepo.save(entity);

        return roomMapper.toRes(saved);
    }

    @Override
    @Transactional
    public RoomRes update(String id, RoomUpdateReq update) {
        Room entity = roomRepo.getThisEntityIfIdExist(id);
        roomMapper.update(entity, update);
        Room saved = roomRepo.save(entity);
        return roomMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        Room entity = roomRepo.getThisEntityIfIdExist(id);
        roomRepo.delete(entity);
        return "Đã xóa " + roomRepo.getRepo().name() + " [" + id + "]";
    }
}