package employee_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import employee_management.entity.LeaveRequest;
import employee_management.service.LeaveService;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping("/{employeeId}")
    public LeaveRequest applyLeave(
            @PathVariable Long employeeId,
            @RequestBody LeaveRequest leaveRequest) {

        return leaveService.applyLeave(employeeId, leaveRequest);
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaves() {

        return leaveService.getAllLeaveRequests();
    }

    @PutMapping("/{id}/approve")
    public LeaveRequest approveLeave(@PathVariable Long id) {

        return leaveService.approveLeave(id);
    }

    @PutMapping("/{id}/reject")
    public LeaveRequest rejectLeave(@PathVariable Long id) {

        return leaveService.rejectLeave(id);
    }
}