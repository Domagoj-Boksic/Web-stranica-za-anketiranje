package hr.fer.projektR.Anketa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnketaService {
    private final AnketaRepository anketaRepository;
}
