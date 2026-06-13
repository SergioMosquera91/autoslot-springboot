package com.parqueaderoAutoSlot.AutoSlot.service;

import com.parqueaderoAutoSlot.AutoSlot.model.Descuento;
import com.parqueaderoAutoSlot.AutoSlot.repository.DescuentoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DescuentoService {

    @Autowired
    private DescuentoRepository repository;

    public Descuento guardar(Descuento descuento) {
        return repository.save(descuento);
    }

    public List<Descuento> listar() {
        return repository.findAll();
    }
}