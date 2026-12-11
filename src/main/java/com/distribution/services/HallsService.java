package com.distribution.services;

import com.distribution.dtos.HallDTO;
import com.distribution.entities.Hall;

import java.util.List;

public interface HallsService {
    List<HallDTO> getAllHalls();

    void createHall(HallDTO hallDTO);

    HallDTO getHallById(Integer id);

    HallDTO updateHall(Integer id, HallDTO hallDTO);

    void deleteHall(Integer id);

    Integer totalSeatsAvailable();

    List<Hall> selectHalls(Integer numberCandidates);
}
