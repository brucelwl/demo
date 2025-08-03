package com.example.demo;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.dataformat.avro.AvroMapper;
import com.fasterxml.jackson.dataformat.avro.AvroSchema;
import com.fasterxml.jackson.dataformat.avro.jsr310.AvroJavaTimeModule;
import com.fasterxml.jackson.dataformat.avro.schema.AvroSchemaGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoApplication {
    private static final Logger logger = LoggerFactory.getLogger(DemoApplication.class);

    public static void main(String[] args) throws Exception {

        Student student = new Student();
        student.setName("bruce");
        student.setAge(18);

        AvroMapper avroMapper = new AvroMapper();
        avroMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        avroMapper.registerModule(new AvroJavaTimeModule());

        AvroSchemaGenerator gen = new AvroSchemaGenerator();
        // gen.enableLogicalTypes();
        avroMapper.acceptJsonFormatVisitor(Student.class, gen);
        AvroSchema avroSchema = gen.getGeneratedSchema();

        byte[] bytes4 = avroMapper.writer(avroSchema).writeValueAsBytes(student);
        System.out.println("Avro bytes length " + bytes4.length);

        AvroSchemaGenerator gen2 = new AvroSchemaGenerator();
        // gen2.enableLogicalTypes();
        avroMapper.acceptJsonFormatVisitor(Student2.class, gen2);
        AvroSchema avroSchema2 = gen2.getGeneratedSchema();

        Student2 student22 = avroMapper.readerFor(Student2.class)
                .with(avroSchema2)
                .readValue(bytes4);
        System.out.println(student22);

    }

}
