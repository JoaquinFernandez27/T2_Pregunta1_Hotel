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


}