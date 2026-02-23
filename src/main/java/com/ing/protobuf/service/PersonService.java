package com.ing.protobuf.service;

import com.ing.protobuf.dto.PersonOuterClass;

public interface PersonService {

    PersonOuterClass.Person save(PersonOuterClass.Person person);

    PersonOuterClass.PersonList findAll();

}