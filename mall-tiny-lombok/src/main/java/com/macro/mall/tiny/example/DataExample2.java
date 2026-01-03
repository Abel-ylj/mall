package com.macro.mall.tiny.example;

import lombok.EqualsAndHashCode;
import lombok.NonNull;

/**
 * @author : ylj
 * create at:  2025/11/13
 */
public class DataExample2 {
    @NonNull
    private Long id;
    @EqualsAndHashCode.Exclude
    private String name;
    @EqualsAndHashCode.Exclude
    private Integer age;

    public static void main(String[] args) {

    }
}