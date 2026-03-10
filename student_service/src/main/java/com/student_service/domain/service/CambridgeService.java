package com.student_service.domain.service;

import com.student_service.api.dto.Cambridge.*;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.mapper.CambridgeMapper;
import com.student_service.domain.entity.Cambridge;
import com.student_service.domain.repository.CambridgeRepo;
import com.student_service.domain.repository.StudentProfileRepo;
import com.student_service.domain.service.interfaces.CambridgeServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CambridgeService implements CambridgeServiceInterface {

    private final CambridgeRepo cambridgeRepo;
    private final StudentProfileRepo studentProfileRepo;
    private final CambridgeMapper cambridgeMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CambridgeRes> getAll() {
        return cambridgeRepo.findAll()
                .stream()
                .map(cambridgeMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CambridgeRes getById(Integer id) {
        return cambridgeMapper.toRes(cambridgeRepo.getThisEntityIfIdExist(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CambridgeDetailedRes> getAllDetailed() {
        return cambridgeRepo.findAllDetailed()
                .stream()
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CambridgeDetailedRes getByIdDetailed(Integer id) {
        Cambridge entity = cambridgeRepo.getThisEntityIfIdExist(id);
        StudentIdentity identity = studentProfileRepo.getIdentity(entity.getStudentProfile().getId());
        return cambridgeMapper.toDetailed(entity, identity);
    }

    @Override
    @Transactional
    public CambridgeRes create(CambridgeReq req) {
        Cambridge entity = cambridgeMapper.toModel(req);

        entity.setStudentProfile(studentProfileRepo.getThisEntityIfIdExist(req.getStudentProfileId()));

        Cambridge saved = cambridgeRepo.save(entity);
        return cambridgeMapper.toRes(saved);
    }

    @Override
    @Transactional
    public CambridgeRes update(Integer id, CambridgeUpdateReq req) {
        Cambridge entity = cambridgeRepo.getThisEntityIfIdExist(id);

        if(req.getStudentProfileId() != null) entity.setStudentProfile(studentProfileRepo.getThisEntityIfIdExist(req.getStudentProfileId()));

        cambridgeMapper.update(entity, req);
        Cambridge updated = cambridgeRepo.save(entity);
        return cambridgeMapper.toRes(updated);
    }

    @Override
    @Transactional
    public String delete(Integer id) {
        Cambridge entity = cambridgeRepo.getThisEntityIfIdExist(id);
        cambridgeRepo.delete(entity);
        return "Đã xóa " + cambridgeRepo.getRepo().name() + " [" + id + "]";
    }
}
