package com.kasmoprav.workleaf.service.impl;

import com.kasmoprav.workleaf.entity.SwipeData;
import com.kasmoprav.workleaf.repository.SwipeRepository;
import com.kasmoprav.workleaf.service.SwipeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SwipeServiceImpl implements SwipeService {

    private final SwipeRepository swipeRepository;

    public SwipeServiceImpl(SwipeRepository swipeRepository) {
        this.swipeRepository = swipeRepository;
    }

    // Optional: if you want to save swipe records
    public SwipeData addSwipe(SwipeData swipe) {
        return swipeRepository.save(swipe);
    }

    @Override
    public int getTotalHours(Long employeeId) {
        List<SwipeData> swipes = swipeRepository.findByEmployeeId(employeeId);
        // Assume 8 hours per present day
        return (int) swipes.stream().filter(SwipeData::isPresent).count() * 8;
    }

    @Override
    public List<SwipeData> getMissingSwipes(Long employeeId) {
        return swipeRepository.findByEmployeeIdAndPresentFalse(employeeId);
    }
}
