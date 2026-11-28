package employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import employee_management.entity.Employee;
import employee_management.entity.LeaveRequest;
import employee_management.repository.EmployeeRepository;
import employee_management.repository.LeaveRepository;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveService(
            LeaveRepository leaveRepository,
            EmployeeRepository employeeRepository) {

        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
    }

    public LeaveRequest applyLeave(Long employeeId, LeaveRequest leaveRequest) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        if (leaveRequest.getStartDate() == null ||
                leaveRequest.getEndDate() == null) {
            throw new IllegalArgumentException("Leave dates are required");
        }

        if (leaveRequest.getEndDate().isBefore(leaveRequest.getStartDate())) {
            throw new IllegalArgumentException("Invalid leave dates");
        }

        leaveRequest.setEmployee(employee);
        leaveRequest.setStatus("PENDING");

        return leaveRepository.save(leaveRequest);
    }

    public List<LeaveRequest> getAllLeaveRequests() {

        return leaveRepository.findAll();
    }

    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave Request Not Found"));

        if (!"PENDING".equals(leave.getStatus())) {
            throw new IllegalStateException("Leave request already processed");
        }

        leave.setStatus("APPROVED");

        return leaveRepository.save(leave);
    }

    public LeaveRequest rejectLeave(Long id) {

        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave Request Not Found"));

        if (!"PENDING".equals(leave.getStatus())) {
            throw new IllegalStateException("Leave request already processed");
        }

        leave.setStatus("REJECTED");

        return leaveRepository.save(leave);
    }
}