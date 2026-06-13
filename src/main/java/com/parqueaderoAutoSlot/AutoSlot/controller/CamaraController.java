package com.parqueaderoAutoSlot.AutoSlot.controller;

import com.parqueaderoAutoSlot.AutoSlot.model.Camara;
import com.parqueaderoAutoSlot.AutoSlot.service.CamaraService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/camara")
public class CamaraController {

    @Autowired
    private CamaraService service;

    @PostMapping("/nuevo")
    public Camara guardar(@RequestBody Camara camara) {
        return service.guardar(camara);
    }

    @GetMapping("/listar")
    public List<Camara> listar() {
        return service.listar();
    }
}
