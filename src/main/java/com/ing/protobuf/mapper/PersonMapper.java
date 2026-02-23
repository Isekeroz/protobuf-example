package com.ing.protobuf.mapper;

import com.ing.protobuf.dto.PersonOuterClass;
import com.ing.protobuf.entity.PersonEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    default PersonEntity toEntity(PersonOuterClass.Person person) {
        if (person == null) {
            return null;
        }

        return PersonEntity.builder()
                .name(person.getName())
                .age(person.getAge())
                .build();
    }

    default PersonOuterClass.Person toProto(PersonEntity entity) {
        if (entity == null) {
            return null;
        }

        return PersonOuterClass.Person.newBuilder()
                .setName(entity.getName() == null ? "" : entity.getName())
                .setAge(entity.getAge() == null ? 0 : entity.getAge())
                .build();
    }

    List<PersonOuterClass.Person> toProtoList(List<PersonEntity> entities);

}