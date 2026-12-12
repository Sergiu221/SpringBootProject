package com.distribution.controllers;

import java.util.List;

import com.distribution.services.SupervisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.distribution.dtos.SupervisorDTO;

@CrossOrigin
@RestController
public class SupervisorsController {

    @Autowired
    private SupervisorService supervisorService;

    @GetMapping("/supervisors")
<<<<<<< Updated upstream
<<<<<<< Updated upstream
    public List<SupervisorDTO> getAllSupervisors() {
        return supervisorServiceImpl.getAllSupervisors();
    }

    @PostMapping("/supervisors")
    public void createSupervisor(@Validated @RequestBody SupervisorDTO supervisorDTO) {
        supervisorServiceImpl.createSupervisor(supervisorDTO);
    }

    @GetMapping("/supervisors/{id}")
    public SupervisorDTO getSupervisorById(@PathVariable(value = "id") Integer id) {
        return supervisorServiceImpl.getSupervisorById(id);
    }

    @PutMapping("/supervisors/{id}")
    public SupervisorDTO updateSupervisor(@PathVariable(value = "id") Integer id, @Validated @RequestBody SupervisorDTO supervisorDTO) {
        return supervisorServiceImpl.updateSupervisor(id, supervisorDTO);
=======
    public List<SupervisorDto> getAllSupervisors() {
        return supervisorService.getAllSupervisors();
    }

    @PostMapping("/supervisors")
    public void createSupervisor(@Validated @RequestBody SupervisorDto supervisorDTO) {
        supervisorService.createSupervisor(supervisorDTO);
    }

    @GetMapping("/supervisors/{id}")
    public SupervisorDto getSupervisorById(@PathVariable(value = "id") Integer id) {
        return supervisorService.getSupervisorById(id);
    }

    @PutMapping("/supervisors/{id}")
    public SupervisorDto updateSupervisor(@PathVariable(value = "id") Integer id, @Validated @RequestBody SupervisorDto supervisorDTO) {
        return supervisorService.updateSupervisor(id, supervisorDTO);
>>>>>>> Stashed changes
=======
    public List<SupervisorDto> getAllSupervisors() {
        return supervisorService.getAllSupervisors();
    }

    @PostMapping("/supervisors")
    public void createSupervisor(@Validated @RequestBody SupervisorDto supervisorDTO) {
        supervisorService.createSupervisor(supervisorDTO);
    }

    @GetMapping("/supervisors/{id}")
    public SupervisorDto getSupervisorById(@PathVariable(value = "id") Integer id) {
        return supervisorService.getSupervisorById(id);
    }

    @PutMapping("/supervisors/{id}")
    public SupervisorDto updateSupervisor(@PathVariable(value = "id") Integer id, @Validated @RequestBody SupervisorDto supervisorDTO) {
        return supervisorService.updateSupervisor(id, supervisorDTO);
>>>>>>> Stashed changes
    }

    @DeleteMapping("/supervisors/{id}")
    public ResponseEntity<?> deleteSupervisor(@PathVariable(value = "id") Integer id) {
        supervisorService.deleteSupervisor(id);
        return ResponseEntity.ok().build();
    }
}
