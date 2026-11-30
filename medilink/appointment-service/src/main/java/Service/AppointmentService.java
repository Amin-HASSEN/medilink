package Service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Dto.BookingRequest;
import Repository.AppointmentRepository;
import event.EventEnvelope;
import model.Appointment;
@Service
public class AppointmentService {

	 private final AppointmentRepository repository;
	    private final ApplicationEventPublisher events;
	    
	    
	    public AppointmentService(AppointmentRepository repository, ApplicationEventPublisher events) {
	        this.repository = repository;
	        this.events = events;
	    }
	    
	    @Transactional
	    public Appointment book(BookingRequest req) {
	        Appointment a = new Appointment();
	        a.setPatientId(req.patientId());
	        a.setDoctorId(req.doctorId());
	        a.setSlot(req.slot());
	        a = repository.saveAndFlush(a); // lève l'erreur de contrainte ici si créneau pris

	        events.publishEvent(new Outgoing("appointment.booked",
	                EventEnvelope.of("AppointmentBooked", payload(a))));
	        return a;
	    }
	    
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
