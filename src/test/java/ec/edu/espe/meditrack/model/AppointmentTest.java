package ec.edu.espe.meditrack.model;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class AppointmentTest {


    @Test
    public void constructor_conDatosValidos_devuelveValoresCorrectos() {

        // Arrange
        List<String> emails = new ArrayList<>();
        emails.add("test@gmail.com");

        Appointment appointment =
                new Appointment(
                        "A1",
                        "Juan",
                        "Cardiologia",
                        50.0,
                        emails
                );


        // Act y Assert
        assertEquals("A1", appointment.getId());
        assertEquals("Juan", appointment.getPatientName());
        assertEquals("Cardiologia", appointment.getSpecialty());
        assertEquals(Double.valueOf(50.0), appointment.getCostUsd());
    }


    @Test
    public void notifyEmails_alModificarListaOriginal_noCambiaListaInterna() {

        // Arrange
        List<String> emails = new ArrayList<>();
        emails.add("correo@gmail.com");

        Appointment appointment =
                new Appointment(
                        "A1",
                        "Juan",
                        "Cardiologia",
                        50.0,
                        emails
                );


        // Act
        emails.add("otro@gmail.com");


        // Assert
        assertEquals(1, appointment.getNotifyEmails().size());
        assertNotSame(emails, appointment.getNotifyEmails());
    }
}