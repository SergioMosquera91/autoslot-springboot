package com.parqueaderoAutoSlot.AutoSlot.repository;

import com.parqueaderoAutoSlot.AutoSlot.model.SesionUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SesionUsuarioRepository extends JpaRepository<SesionUsuario, Long> {
}