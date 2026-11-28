package employee_management.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import employee_management.entity.Attendance;
import employee_management.entity.Employee;
import employee_management.repository.AttendanceRepository;
import employee_management.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository) {

        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    public Attendance markAttendance(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));
        
        if (attendanceRepository.existsByEmployee_IdAndAttendanceDate(
                employeeId, LocalDate.now())) {

        	throw new ResponseStatusException(
        	        HttpStatus.CONFLICT,
        	        "Attendance already marked for today"
        	);
        }
        Attendance attendance = new Attendance();

        attendance.setEmployee(employee);
        attendance.setAttendanceDate(LocalDate.now());
        attendance.setCheckInTime(LocalTime.now());
        attendance.setStatus("PRESENT");

        return attendanceRepository.save(attendance);
    }
 
    public Attendance checkOut(Long attendanceId) {

        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance Not Found"));

        attendance.setCheckOutTime(LocalTime.now());

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAllAttendance() {

        return attendanceRepository.findAll();
    }
}