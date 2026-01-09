package com.kasmoprav.workleaf.service;

import com.kasmoprav.workleaf.entity.SwipeData;
import java.util.List;

public interface SwipeService {
    int getTotalHours(Long employeeId);          // Sum of worked hours
    List<SwipeData> getMissingSwipes(Long employeeId);  // Days employee missed swipe

    SwipeData addSwipe(SwipeData swipe);
}
