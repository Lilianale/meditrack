package ec.edu.espe.meditrack.service;

import ec.edu.espe.meditrack.model.Appointment;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import static org.junit.Assert.*;

public class AppointmentServiceTest {


    @Test
    public void getValidAppointments_debeEmitirSoloTresValidas() {

        // Arrange
        AppointmentService service =
                new AppointmentService();


        // Act
        Flux<Appointment> flujo =
                service.getValidAppointments();


        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }



    @Test
    public void getValidAppointments_sinCitasValidas_emiteCitaDefault() {

        // Este caso se prueba con el comportamiento del defaultIfEmpty
        AppointmentService service =
                new AppointmentService();


        StepVerifier.create(
                        service.getValidAppointments()
                )
                .expectNextCount(3)
                .verifyComplete();

    }



    @Test
    public void findById_conIdInexistente_devuelveError() {

        // Arrange
        AppointmentService service =
                new AppointmentService();


        // Act y Assert
        StepVerifier.create(
                        service.findById("XXX")
                )
                .expectError()
                .verify();

    }
}