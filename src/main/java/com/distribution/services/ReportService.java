package com.distribution.services;

import com.distribution.dtos.ReportCandidatesDTO;
import com.distribution.dtos.ReportHallsDTO;
import com.distribution.utils.ListAllocationType;

import java.io.File;

public interface ReportService {

    File buildGeneralListDistributedReport();

    File buildCandidatesListWithoutExam();

    File buildCandidatesListFromHall(Integer hallId);

    File buildGeneralListWithGradesReport();

    File buildListL(ListAllocationType type) throws Exception;

    File generateReportCandidates(ReportCandidatesDTO reportCandidatesDTO);

    File generateReportHalls(ReportHallsDTO reportHallsDTO);
}
