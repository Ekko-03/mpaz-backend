package com.example.mpaz_backend.config;

import com.example.mpaz_backend.model.*;
import com.example.mpaz_backend.model.enums.*;
import com.example.mpaz_backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;
    private final UnitRepository unitRepository;
    private final OaRepository oaRepository;
    private final SubjectTestRepository testRepository;
    private final TeacherConfigRepository configRepository;

    public DataSeeder(
            UserRepository userRepository,
            SubjectRepository subjectRepository,
            UnitRepository unitRepository,
            OaRepository oaRepository,
            SubjectTestRepository testRepository,
            TeacherConfigRepository configRepository
    ) {
        this.userRepository = userRepository;
        this.subjectRepository = subjectRepository;
        this.unitRepository = unitRepository;
        this.oaRepository = oaRepository;
        this.testRepository = testRepository;
        this.configRepository = configRepository;
    }

    @Override
    public void run(String... args) {
        if (subjectRepository.count() > 0) return;

        userRepository.saveAll(List.of(
                new UserEntity("utp_01", "Directora UTP", "utp@mpaz.cl", "1234", UserRole.UTP, "6.º Básico A"),
                new UserEntity("doc_01", "Prof. Roberto Gómez", "docente@mpaz.cl", "1234", UserRole.DOCENTE, "6.º Básico A"),
                new UserEntity("est_01", "Martín Silva", "estudiante@mpaz.cl", "1234", UserRole.ESTUDIANTE, "6.º Básico A")
        ));

        List<SubjectEntity> subjects = List.of(
                new SubjectEntity("sub_leng", "Lenguaje y Comunicación", SubjectType.LENGUAJE),
                new SubjectEntity("sub_mat", "Matemática", SubjectType.MATEMATICA),
                new SubjectEntity("sub_cnat", "Ciencias Naturales", SubjectType.CIENCIAS_NATURALES),
                new SubjectEntity("sub_hist", "Historia, Geografía y Cs. Sociales", SubjectType.HISTORIA)
        );
        subjectRepository.saveAll(subjects);

        for (SubjectEntity subject : subjects) {
            String unitId = subject.getId() + "_u1";
            unitRepository.save(new UnitEntity(unitId, subject.getId(), "Unidad 1 • " + subject.getTitle(), 1));

            String oaId = subject.getId() + "_oa03";
            oaRepository.save(new OaEntity(oaId, unitId, "OA 03", "Objetivo de aprendizaje fundamental de " + subject.getTitle()));
            configRepository.save(new TeacherConfigEntity(oaId, 3, true));

            testRepository.saveAll(List.of(
                    new SubjectTestEntity(subject.getId() + "_test_1", subject.getId(),
                            "Prueba 1 • Evaluación Inicial", "Revisa los contenidos base de " + subject.getTitle() + ".", false),
                    new SubjectTestEntity(subject.getId() + "_test_2", subject.getId(),
                            "Prueba 2 • Evaluación Intermedia", "Aplicación práctica de objetivos de " + subject.getTitle() + ".", false),
                    new SubjectTestEntity(subject.getId() + "_test_3", subject.getId(),
                            "Prueba 3 • Evaluación Final", "Evaluación integradora de unidad para " + subject.getTitle() + ".", false)
            ));
        }
    }
}