package com.ing.protobuf.entity;

import lombok.*;

import java.util.Random;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonEntity {

    private static final Random random = new Random();

    @Builder.Default
    private Long id = random.nextLong();

    private String name;

    private Integer age;

}