package com.example.demo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.avro.reflect.AvroDefault;

/**
 * @author bruce 2025/8/3 22:39
 */
@Setter
@Getter
@ToString(callSuper = true)
public class Student2 {

    private String name;
    private Integer age;

    // one new field,
    // The expectation is that after adding this field, deserialization can also be successful
    @AvroDefault("null")
    private String address;

}
