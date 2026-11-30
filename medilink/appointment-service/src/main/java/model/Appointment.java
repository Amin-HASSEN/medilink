package model;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "appointments",
       uniqueConstraints = @UniqueConstraint(columnNames = {"doctorId", "slot"}))
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;
    private Long doctorId;
    private Instant slot;

    @Enumerated(EnumType.STRING)
    private Status status = Status.BOOKED;

    public enum Status { BOOKED, CANCELLED, COMPLETED }

    // getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public Instant getSlot() { return slot; }
    public void setSlot(Instant slot) { this.slot = slot; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}