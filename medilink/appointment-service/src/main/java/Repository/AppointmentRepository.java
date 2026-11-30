package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}