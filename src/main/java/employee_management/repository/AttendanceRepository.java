package employee_management.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import employee_management.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    boolean existsByEmployee_IdAndAttendanceDate(Long employeeId, LocalDate date);

}