package ec.edu.espe.meditrack.service;

import ec.edu.espe.meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AppointmentService {


    public Flux<Appointment> getValidAppointments() {

        return Flux.just(

                        new Appointment(
                                "A1",
                                "Juan Perez",
                                "Cardiologia",
                                50.0,
                                List.of("juan@gmail.com")
                        ),

                        new Appointment(
                                "A2",
                                "Maria Lopez",
                                "Pediatria",
                                40.0,
                                List.of("maria@gmail.com")
                        ),

                        new Appointment(
                                "A3",
                                "Carlos Ruiz",
                                "Dermatologia",
                                0.0,
                                List.of("carlos@gmail.com")
                        ),

                        new Appointment(
                                "A4",
                                "Ana Torres",
                                "Neurologia",
                                70.0,
                                List.of("ana@gmail.com")
                        ),

                        new Appointment(
                                "A5",
                                "Pedro Gomez",
                                "Traumatologia",
                                60.0,
                                List.of()
                        )

                )

                // filter: elimina las citas que no cumplen la regla de negocio
                .filter(appointment ->
                        appointment.getCostUsd() > 0 &&
                                !appointment.getNotifyEmails().isEmpty()
                )

                // map: transforma la especialidad a mayúsculas
                .map(appointment ->
                        new Appointment(
                                appointment.getId(),
                                appointment.getPatientName(),
                                appointment.getSpecialty().toUpperCase(),
                                appointment.getCostUsd(),
                                appointment.getNotifyEmails()
                        )
                )

                // defaultIfEmpty: devuelve una cita cuando no existen resultados
                .defaultIfEmpty(
                        new Appointment(
                                "DEFAULT",
                                "Paciente General",
                                "GENERAL",
                                10.0,
                                List.of("general@gmail.com")
                        )
                );
    }


    public Mono<Appointment> findById(String id) {

        return getValidAppointments()

                // busca la cita por identificador
                .filter(appointment ->
                        appointment.getId().equals(id)
                )

                // convierte Flux en Mono
                .next()

                // error si no existe
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("Cita no encontrada")
                        )
                );
    }
}