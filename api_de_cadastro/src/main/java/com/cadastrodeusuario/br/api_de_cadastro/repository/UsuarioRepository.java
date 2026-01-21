package com.cadastrodeusuario.br.api_de_cadastro.repository;

import com.cadastrodeusuario.br.api_de_cadastro.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
