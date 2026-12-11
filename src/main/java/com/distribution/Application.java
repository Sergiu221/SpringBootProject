package com.distribution;

import com.distribution.dtos.*;
import com.distribution.entities.*;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Collections;
import java.util.stream.Collectors;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.getConfiguration()
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(AccessLevel.PRIVATE);

        // Supervisor → SupervisorDto
        modelMapper.createTypeMap(Supervisor.class, SupervisorDto.class)
                .setConverter(ctx -> {
                    Supervisor s = ctx.getSource();
                    return new SupervisorDto(s.getId(), s.getFirstName(), s.getLastName());
                });

        // Hall → HallDto (utilizableSize uses computed getter, listCandidates mapped via CandidateDto TypeMap)
        modelMapper.createTypeMap(Hall.class, HallDto.class)
                .setConverter(ctx -> {
                    Hall h = ctx.getSource();
                    var candidates = h.getListCandidates() != null
                            ? h.getListCandidates().stream()
                                .map(c -> modelMapper.map(c, CandidateDto.class))
                                .collect(Collectors.toList())
                            : Collections.<CandidateDto>emptyList();
                    return new HallDto(h.getId(), h.getName(), h.getSize(), h.getUtilizableSize(), candidates);
                });

        // Candidate → CandidateDto (flattens category.name, hall.name, hall.id)
        modelMapper.createTypeMap(Candidate.class, CandidateDto.class)
                .setConverter(ctx -> {
                    Candidate c = ctx.getSource();
                    return new CandidateDto(
                            c.getCnp(),
                            c.getFirstName(),
                            c.getLastName(),
                            c.getCategory() != null ? c.getCategory().getName() : null,
                            c.getHighSchool(),
                            c.getBacGrade(),
                            c.getBacBestGrade(),
                            c.getHall() != null ? c.getHall().getName() : null,
                            c.getHall() != null ? c.getHall().getId() : null,
                            c.getStatusExam()
                    );
                });

        // Grades → GradesDto (maps candidate entity to CandidateDto)
        modelMapper.createTypeMap(Grades.class, GradesDto.class)
                .setConverter(ctx -> {
                    Grades g = ctx.getSource();
                    CandidateDto candidateDto = g.getCandidate() != null
                            ? modelMapper.map(g.getCandidate(), CandidateDto.class)
                            : null;
                    return new GradesDto(g.getCnp(), candidateDto, g.getFirstGrade(),
                            g.getNameProfessorOne(), g.getSecondGrade(), g.getNameProfessorTwo());
                });

        // Category → CategoryDto (maps candidateEntities to candidateDtos)
        modelMapper.createTypeMap(Category.class, CategoryDto.class)
                .setConverter(ctx -> {
                    Category cat = ctx.getSource();
                    var candidateDtos = cat.getCandidateEntities() != null
                            ? cat.getCandidateEntities().stream()
                                .map(c -> modelMapper.map(c, CandidateDto.class))
                                .collect(Collectors.toList())
                            : Collections.<CandidateDto>emptyList();
                    return new CategoryDto(cat.getId(), cat.getName(), cat.getDiscipline(),
                            cat.getLanguage(), cat.getAdmissionType(), candidateDtos);
                });

        // CandidateOption → CandidateOptionDto (computed id from embedded PK)
        modelMapper.createTypeMap(CandidateOption.class, CandidateOptionDto.class)
                .setConverter(ctx -> {
                    CandidateOption co = ctx.getSource();
                    var embeddedId = co.getCandidateOptionId();
                    return new CandidateOptionDto(
                            embeddedId.getCnp() + embeddedId.getAdmissionOption().toString(),
                            embeddedId.getCnp(),
                            embeddedId.getAdmissionOption(),
                            co.getPriority()
                    );
                });

        // AdmissionResult → AdmissionResultDto
        modelMapper.createTypeMap(AdmissionResult.class, AdmissionResultDto.class)
                .setConverter(ctx -> {
                    AdmissionResult ar = ctx.getSource();
                    return new AdmissionResultDto(ar.getCnp(), ar.getCandidate(),
                            ar.getTestGrade(), ar.getFinalGrade(), ar.getListName());
                });

        return modelMapper;
    }
}
