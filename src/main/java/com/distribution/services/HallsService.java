package com.distribution.services;

import com.distribution.dtos.HallDto;
import com.distribution.entities.Hall;

import java.util.List;

public interface HallsService {
    List<HallDto> getAllHalls();

    void createHall(HallDto hallDTO);

    HallDto getHallById(Integer id);

    HallDto updateHall(Integer id, HallDto hallDTO);

    void deleteHall(Integer id);

    Integer totalSeatsAvailable();

    List<Hall> selectHalls(Integer numberCandidates);
}
