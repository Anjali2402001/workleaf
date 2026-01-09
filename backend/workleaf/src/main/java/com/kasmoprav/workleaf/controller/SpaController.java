package com.kasmoprav.workleaf.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaController {

    @GetMapping(value = {
            "/admin/**",
            "/employee/**",
            "/manager/**",
            "/employees",
            "/leave-requests",
            "/leave-policy"
    })
    public String forward() {
        return "forward:/index.html";
    }
}

