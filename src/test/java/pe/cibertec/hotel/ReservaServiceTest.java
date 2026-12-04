package pe.cibertec.hotel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    ReservaRepository reservaRepository;

    @InjectMocks
    ReservaService reservaService;

    @Test
    void shouldReturnErrorWhenRoomNumberIsInvalid() {

        String resultado = reservaService.registrarReserva(
                "400",
                "Juan Perez",
                LocalDate.now().plusDays(1)
        );

        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void shouldReturnErrorWhenClientNameIsInvalid() {

        String resultado = reservaService.registrarReserva(
                "101",
                "123",
                LocalDate.now().plusDays(1)
        );

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

    @Test
    void shouldReturnErrorWhenReservationDateIsInvalid() {

        String resultado = reservaService.registrarReserva(
                "101",
                "Juan",
                LocalDate.now()
        );

        assertEquals(
                "Debe ingresar una fecha valida",
                resultado
        );
    }

    @Test
    void shouldReturnErrorWhenRequiredFieldsAreEmpty() {

        String resultado = reservaService.registrarReserva(
                "",
                "Juan",
                LocalDate.now().plusDays(1)
        );

        assertEquals(
                "Debe ingresar los datos requeridos",
                resultado
        );
    }

    @Test
    void shouldRegisterReservationSuccessfully() {

        String resultado = reservaService.registrarReserva(
                "101",
                "Juan",
                LocalDate.now().plusDays(1)
        );

        assertEquals(
                "El registro ha sido exitoso",
                resultado
        );
    }

}