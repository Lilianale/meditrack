package ec.edu.espe.meditrack.controller;

import ec.edu.espe.meditrack.model.Appointment;
import ec.edu.espe.meditrack.service.AppointmentService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }


    @GetMapping
    public Flux<Appointment> getAppointments() {
        return service.getValidAppointments();
    }


    @GetMapping("/{id}")
    public Mono<Appointment> getAppointmentById(
            @PathVariable String id) {

        return service.findById(id);
    }
}