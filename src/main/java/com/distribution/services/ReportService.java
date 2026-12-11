package com.distribution.services;

import com.distribution.dtos.ReportCandidatesDto;
import com.distribution.dtos.ReportHallsDto;
import com.distribution.utils.ListAllocationType;

import java.io.File;

public interface ReportService {

    File buildGeneralListDistributedReport();

    File buildCandidatesListWithoutExam();

    File buildCandidatesListFromHall(Integer hallId);

    File buildGeneralListWithGradesReport();

    File buildListL(ListAllocationType type) throws Exception;

    File generateReportCandidates(ReportCandidatesDto reportCandidatesDTO);

    File generateReportHalls(ReportHallsDto reportHallsDTO);
}
