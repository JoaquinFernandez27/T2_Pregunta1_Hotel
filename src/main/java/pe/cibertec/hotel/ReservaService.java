package pe.cibertec.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarReserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {

        if (!numeroHabitacion.matches("^[123][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }

        if (nombreCliente == null || !nombreCliente.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        return null;
    }

}