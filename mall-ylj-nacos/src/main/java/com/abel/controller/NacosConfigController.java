package com.abel.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author : ylj
 * create at:  2026/1/2
 */
@RestController
@RequestMapping("/nacos")
@RefreshScope
public class NacosConfigController {

    @Value("${java.1234.name:溜溜溜}")
    private String name;
    @Value("${java.1234.age:666}")
    private String age;

    @GetMapping("/getConfigInfo")
    public String getConfigInfo() {
        return name + "-->" + age;
    }
}