package com.parqueaderoAutoSlot.AutoSlot.repository;

import com.parqueaderoAutoSlot.AutoSlot.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}