package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.exceptions.PetNotFoundException;
import com.tecsup.petclinic.mapper.VisitMapper;
import com.tecsup.petclinic.repositories.VisitRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class VisitServiceImpl implements VisitService {

    VisitRepository visitRepository;
    VisitMapper visitMapper;

    public VisitServiceImpl(VisitRepository visitRepository, VisitMapper visitMapper) {
        this.visitRepository = visitRepository;
        this.visitMapper = visitMapper;
    }

    @Override
    public VisitDTO create(VisitDTO visitDTO) {
        Visit newVisit = visitRepository.save(visitMapper.mapToEntity(visitDTO));
        return visitMapper.mapToDto(newVisit);
    }

    @Override
    public VisitDTO update(VisitDTO visitDTO) {
        Visit newVisit = visitRepository.save(visitMapper.mapToEntity(visitDTO));
        return visitMapper.mapToDto(newVisit);
    }

    @Override
    public void delete(Long id) throws PetNotFoundException {
        VisitDTO visit = findById(id);
        visitRepository.delete(visitMapper.mapToEntity(visit));
    }

    @Override
    public VisitDTO findById(Long id) throws PetNotFoundException {
        Optional<Visit> visit = visitRepository.findById(id);
        if (!visit.isPresent())
            throw new PetNotFoundException("Visit not found...!");
        return visitMapper.mapToDto(visit.get());
    }

    @Override
    public List<Visit> findAll() {
        return visitRepository.findAll();
    }
}