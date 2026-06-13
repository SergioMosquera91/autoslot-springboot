package com.parqueaderoAutoSlot.AutoSlot.service;

import com.parqueaderoAutoSlot.AutoSlot.model.Convenio;
import com.parqueaderoAutoSlot.AutoSlot.repository.ConvenioRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConvenioService {

    @Autowired
    private ConvenioRepository repository;

    public Convenio guardar(Convenio convenio) {
        return repository.save(convenio);
    }

    public List<Convenio> listar() {
        return repository.findAll();
    }
}