package com.parqueaderoAutoSlot.AutoSlot.controller;

import com.parqueaderoAutoSlot.AutoSlot.model.Convenio;
import com.parqueaderoAutoSlot.AutoSlot.service.ConvenioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/convenio")
public class ConvenioController {

    @Autowired
    private ConvenioService service;

    @PostMapping("/nuevo")
    public Convenio guardar(@RequestBody Convenio convenio) {
        return service.guardar(convenio);
    }

    @GetMapping("/listar")
    public List<Convenio> listar() {
        return service.listar();
    }
}