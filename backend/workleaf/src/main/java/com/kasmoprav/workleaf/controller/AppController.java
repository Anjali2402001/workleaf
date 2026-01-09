package com.kasmoprav.workleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/")
    public String root() {
        return "forward:/index.html";
    }

    @GetMapping("/{path:^(?!api|h2-console|static|js|css|images|favicon\\.ico|manifest\\.json|index\\.html).*$}")
    public String redirect() {
        return "forward:/index.html";
    }
}
