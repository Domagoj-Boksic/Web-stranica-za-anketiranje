package hr.fer.projektR.Pitanje;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PitanjeService {
    private final PitanjeRepository pitanjeRepository;
}
