package com.parqueaderoAutoSlot.AutoSlot.controller;

import com.parqueaderoAutoSlot.AutoSlot.model.Descuento;
import com.parqueaderoAutoSlot.AutoSlot.service.DescuentoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/descuento")
public class DescuentoController {

    @Autowired
    private DescuentoService service;

    @PostMapping("/nuevo")
    public Descuento guardar(@RequestBody Descuento descuento) {
        return service.guardar(descuento);
    }

    @GetMapping("/listar")
    public List<Descuento> listar() {
        return service.listar();
    }
}