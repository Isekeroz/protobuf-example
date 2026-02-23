package com.ing.protobuf.controller;

import com.ing.protobuf.dto.PersonOuterClass;
import com.ing.protobuf.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @PostMapping(
            value = "/save",
            consumes = "application/x-protobuf",
            produces = "application/x-protobuf"
    )
    public PersonOuterClass.Person save(
            @RequestBody PersonOuterClass.Person person) {
        return personService.save(person);
    }

    @GetMapping(
            value = "/findAll",
            produces = "application/x-protobuf"
    )
    public PersonOuterClass.PersonList findAll() {
        return personService.findAll();
    }

}