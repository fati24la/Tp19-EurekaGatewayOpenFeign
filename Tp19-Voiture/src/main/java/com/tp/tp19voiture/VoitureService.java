package com.tp.tp19voiture;

import com.tp.tp19voiture.entities.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoitureService {

    @Autowired
    private VoitureRepository voitureRepository;

    public Voiture enregistrerVoiture(Voiture v) {
        return voitureRepository.save(v);
    }
}