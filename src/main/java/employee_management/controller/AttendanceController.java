package employee_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import employee_management.entity.Attendance;
import employee_management.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/{employeeId}")
    public Attendance markAttendance(@PathVariable Long employeeId) {

        return attendanceService.markAttendance(employeeId);
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {

        return attendanceService.getAllAttendance();
    }
 
    @PutMapping("/{attendanceId}/checkout")
    public Attendance checkOut(@PathVariable Long attendanceId) {

        return attendanceService.checkOut(attendanceId);
    }
}