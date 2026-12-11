package com.distribution.services;

import com.distribution.dtos.SupervisorDTO;

import java.util.List;

public interface SupervisorService {
    List<SupervisorDTO> getAllSupervisors();

    void createSupervisor(SupervisorDTO supervisorDTO);

    SupervisorDTO getSupervisorById(Integer id);

    SupervisorDTO updateSupervisor(Integer id, SupervisorDTO supervisorDTO);

    void deleteSupervisor(Integer id);
}
