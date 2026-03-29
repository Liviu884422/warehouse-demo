package com.liviu.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WarehouseController {

    @GetMapping("/status")
    public String getStatus() {
        return "Warehouse System is up and running";
    }
}
