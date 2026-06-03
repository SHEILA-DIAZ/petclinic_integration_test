package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.exceptions.PetNotFoundException;
import com.tecsup.petclinic.mapper.VisitMapper;
import com.tecsup.petclinic.services.VisitService;
import com.tecsup.petclinic.entities.Visit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class VisitController {

    private VisitService visitService;
    private VisitMapper mapper;

    public VisitController(VisitService visitService, VisitMapper mapper) {
        this.visitService = visitService;
        this.mapper = mapper;
    }

    @GetMapping(value = "/visits")
    public ResponseEntity<List<VisitDTO>> findAllVisits() {
        List<Visit> visits = visitService.findAll();
        List<VisitDTO> visitsDTO = this.mapper.mapToDtoList(visits);
        return ResponseEntity.ok(visitsDTO);
    }

    @PostMapping(value = "/visits")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<VisitDTO> create(@RequestBody VisitDTO visitDTO) {
        VisitDTO newVisitDTO = visitService.create(visitDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newVisitDTO);
    }

    @GetMapping(value = "/visits/{id}")
    ResponseEntity<VisitDTO> findById(@PathVariable Long id) {
        try {
            VisitDTO visitDTO = visitService.findById(id);
            return ResponseEntity.ok(visitDTO);
        } catch (PetNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping(value = "/visits/{id}")
    ResponseEntity<VisitDTO> update(@RequestBody VisitDTO visitDTO, @PathVariable Long id) {
        try {
            VisitDTO updateVisitDTO = visitService.findById(id);
            updateVisitDTO.setVisitDate(visitDTO.getVisitDate());
            updateVisitDTO.setDescription(visitDTO.getDescription());
            updateVisitDTO.setPetId(visitDTO.getPetId());
            visitService.update(updateVisitDTO);
            return ResponseEntity.ok(updateVisitDTO);
        } catch (PetNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping(value = "/visits/{id}")
    ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            visitService.delete(id);
            return ResponseEntity.ok("Delete ID: " + id);
        } catch (PetNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}