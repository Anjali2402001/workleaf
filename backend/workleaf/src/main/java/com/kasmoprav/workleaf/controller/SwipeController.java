package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.entity.SwipeData;
import com.kasmoprav.workleaf.service.SwipeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/swipe")
public class SwipeController {

    private final SwipeService swipeService;

    public SwipeController(SwipeService swipeService) {
        this.swipeService = swipeService;
    }

    @PostMapping
    public SwipeData add(@RequestBody SwipeData swipe) {
        return swipeService.addSwipe(swipe);
    }

    @GetMapping("/missing/{employeeId}")
    public List<SwipeData> getMissing(@PathVariable Long employeeId) {
        return swipeService.getMissingSwipes(employeeId);
    }
}
