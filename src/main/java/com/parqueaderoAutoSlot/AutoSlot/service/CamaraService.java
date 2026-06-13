package com.parqueaderoAutoSlot.AutoSlot.service;

import com.parqueaderoAutoSlot.AutoSlot.model.Camara;
import com.parqueaderoAutoSlot.AutoSlot.repository.CamaraRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CamaraService {

    @Autowired
    private CamaraRepository repository;

    public Camara guardar(Camara camara) {
        return repository.save(camara);
    }

    public List<Camara> listar() {
        return repository.findAll();
    }
}
