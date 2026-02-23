package com.ing.protobuf;

import com.ing.protobuf.configuration.ProtobufApplicationConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackageClasses = {ProtobufApplicationConfiguration.class})
public class ProtobufApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProtobufApplication.class, args);

//		PersonOuterClass.Person person = PersonOuterClass.Person.newBuilder()
//				.setName("Ilgin Sekeroz")
//				.setAge(18)
//				.build();
//
//		Files.write(Path.of("request.bin"), person.toByteArray());
//
//		byte[] bytes = Files.readAllBytes(Path.of("response.bin"));
//
//		PersonOuterClass.PersonList list =
//				PersonOuterClass.PersonList.parseFrom(bytes);
//
//		list.getPersonsList().forEach(p ->
//				System.out.println(p.getName() + " " + p.getAge())
//		);
    }

}
