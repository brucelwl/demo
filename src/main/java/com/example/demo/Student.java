package com.example.demo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author bruce 2025/8/3 22:39
 * <p>
 * Field is same as UserInfo
 */
@Setter
@Getter
@ToString(callSuper = true)
public class Student {

    private String name;
    private Integer age;

}
