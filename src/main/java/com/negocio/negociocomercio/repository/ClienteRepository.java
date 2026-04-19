package com.negocio.negociocomercio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.negocio.negociocomercio.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
	 Cliente findByCorreo(String correo);
}