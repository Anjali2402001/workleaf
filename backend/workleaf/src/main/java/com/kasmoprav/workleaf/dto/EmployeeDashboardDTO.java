package com.kasmoprav.workleaf.dto;

import java.util.List;

public class EmployeeDashboardDTO {

    private int availableLeaves;
    private int totalLeaves;
    private long pendingLeaves;
    private int missingSwipes;
    private List<LeaveDTO> leaveHistory;  // ← change from Leave to LeaveDTO

    public EmployeeDashboardDTO(int availableLeaves,
                                int totalLeaves,
                                long pendingLeaves,
                                int missingSwipes,
                                List<LeaveDTO> leaveHistory) {  // ← also update constructor
        this.availableLeaves = availableLeaves;
        this.totalLeaves = totalLeaves;
        this.pendingLeaves = pendingLeaves;
        this.missingSwipes = missingSwipes;
        this.leaveHistory = leaveHistory;
    }

    // getters
    public int getAvailableLeaves() { return availableLeaves; }
    public int getTotalLeaves() { return totalLeaves; }
    public long getPendingLeaves() { return pendingLeaves; }
    public int getMissingSwipes() { return missingSwipes; }
    public List<LeaveDTO> getLeaveHistory() { return leaveHistory; }
}
