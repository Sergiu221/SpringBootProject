package com.distribution.services;

<<<<<<< Updated upstream
<<<<<<< Updated upstream
import com.distribution.dtos.SupervisorDTO;

import java.util.List;

public interface SupervisorService {
    List<SupervisorDTO> getAllSupervisors();

    void createSupervisor(SupervisorDTO supervisorDTO);

    SupervisorDTO getSupervisorById(Integer id);

    SupervisorDTO updateSupervisor(Integer id, SupervisorDTO supervisorDTO);
=======
import java.util.List;

import com.distribution.entities.Supervisor;
import com.distribution.exceptions.ResourceNotConsistentData;
import com.distribution.exceptions.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.distribution.dtos.SupervisorDto;
import com.distribution.repositories.SupervisorRepository;

@Service
public class SupervisorService {

  @Autowired
  private SupervisorRepository supervisorRepository;
>>>>>>> Stashed changes

=======
import java.util.List;

import com.distribution.entities.Supervisor;
import com.distribution.exceptions.ResourceNotConsistentData;
import com.distribution.exceptions.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.distribution.dtos.SupervisorDto;
import com.distribution.repositories.SupervisorRepository;

@Service
public class SupervisorService {

  @Autowired
  private SupervisorRepository supervisorRepository;

>>>>>>> Stashed changes
  @Autowired
  private ModelMapper modelMapper;

  public List<SupervisorDto> getAllSupervisors() {
    return supervisorRepository.findAll().stream()
        .map(s -> modelMapper.map(s, SupervisorDto.class))
        .toList();
  }

  public void createSupervisor(SupervisorDto supervisorDTO) {
    supervisorRepository.save(modelMapper.map(supervisorDTO, Supervisor.class));
  }

  public SupervisorDto getSupervisorById(Integer id) {
    return modelMapper.map(
        supervisorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Supervisor", "id", id)),
        SupervisorDto.class);
  }

  public SupervisorDto updateSupervisor(Integer id, SupervisorDto supervisorDTO) {
    if (id != supervisorDTO.id()) {
      throw new ResourceNotConsistentData("Supervisor", "id", id, supervisorDTO.id());
    }
    supervisorRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Supervisor", "id", id));

    return modelMapper.map(
        supervisorRepository.save(modelMapper.map(supervisorDTO, Supervisor.class)),
        SupervisorDto.class);
  }

  public void deleteSupervisor(Integer id) {
    Supervisor entity = supervisorRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Supervisor", "id", id));

    supervisorRepository.delete(entity);
  }
}
