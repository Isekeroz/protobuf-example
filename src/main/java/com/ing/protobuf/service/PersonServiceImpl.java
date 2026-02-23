package com.ing.protobuf.service;

import build.buf.protovalidate.ValidationResult;
import build.buf.protovalidate.Validator;
import build.buf.protovalidate.Violation;
import build.buf.protovalidate.exceptions.ValidationException;
import com.ing.protobuf.dto.PersonOuterClass;
import com.ing.protobuf.entity.PersonEntity;
import com.ing.protobuf.mapper.PersonMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private static final List<PersonEntity> DATA = new ArrayList<>();

    private final PersonMapper personMapper;

    private final Validator validator;

    @Override
    public PersonOuterClass.Person save(PersonOuterClass.Person person) {
        try {
            ValidationResult validate = validator.validate(person);
            List<Violation> violations = validate.getViolations();
            if (!CollectionUtils.isEmpty(violations)) {
                throw new IllegalArgumentException(violations.getFirst().toString());
            }
        } catch (ValidationException e) {
            throw new IllegalArgumentException(e);
        }
        PersonEntity entity = personMapper.toEntity(person);
        DATA.add(entity);
        return personMapper.toProto(entity);
    }

    @Override
    public PersonOuterClass.PersonList findAll() {
        return PersonOuterClass.PersonList.newBuilder()
                .addAllPersons(personMapper.toProtoList(DATA))
                .build();
    }

}