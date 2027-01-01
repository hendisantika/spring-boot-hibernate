package com.hendisantika.springboothibernate.controller;

import com.hendisantika.springboothibernate.entity.Student;
import com.hendisantika.springboothibernate.entity.University;
import com.hendisantika.springboothibernate.repository.StudentRepository;
import com.hendisantika.springboothibernate.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

/**
 * Created by IntelliJ IDEA.
 * Project : spring-boot-hibernate
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Date: 2019-01-11
 * Time: 05:44
 * To change this template use File | Settings | File Templates.
 */

@RestController
public class IndexController {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UniversityRepository universityRepository;

    @GetMapping(value = "/students")
    public Flux<Student> getStudents() {
        return Flux.defer(() -> Flux.fromIterable(studentRepository.findAll()))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @GetMapping(value = "/universities")
    public Flux<University> getUniversities() {
        return Flux.defer(() -> Flux.fromIterable(universityRepository.findAll()))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @PostMapping(value = "/universities")
    public Mono<University> saveUniversity(@RequestBody Mono<University> universityMono) {
        return universityMono
                .flatMap(university -> Mono.fromCallable(() -> universityRepository.save(university))
                        .subscribeOn(Schedulers.boundedElastic()));
    }

    @PostMapping(value = "/universities/{id}/student")
    public Mono<Student> saveStudent(@PathVariable Long id, @RequestBody Mono<Student> studentMono) {
        return studentMono
                .flatMap(student -> Mono.fromCallable(() -> {
                    University university = universityRepository.findById(id)
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                                    "University " + id + " not found"));
                    student.setUniversity(university);
                    return studentRepository.save(student);
                }).subscribeOn(Schedulers.boundedElastic()));
    }
}
