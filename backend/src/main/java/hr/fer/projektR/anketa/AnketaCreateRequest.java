package hr.fer.projektR.anketa;

import hr.fer.projektR.pitanje.PitanjeCreateRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

public record AnketaCreateRequest(
        @NotBlank(message = "Naziv ankete ne smije biti prazan")
        @Size(max = 100, message = "Naziv ankete ne smije biti dulji od 100 znakova")
        String naziv,

        @Size(max = 500, message = "Opis ankete ne smije biti dulji od 500 znakova")
        String opis,

        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime vrijemeZatvaranja,

        @NotNull(message = "Anketa mora imati barem jedno pitanje")
        List<PitanjeCreateRequest> pitanja
) {
}
