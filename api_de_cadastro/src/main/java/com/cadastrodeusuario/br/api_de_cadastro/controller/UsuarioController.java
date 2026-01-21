package com.cadastrodeusuario.br.api_de_cadastro.controller;

import com.cadastrodeusuario.br.api_de_cadastro.entity.Usuario;
import com.cadastrodeusuario.br.api_de_cadastro.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    @GetMapping
    public List<Usuario> listarUsuarios(){

        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Usuario buscarUsuario(@PathVariable Long id){
        return usuarioRepository.findById(id).orElse(null);

    }

    @DeleteMapping("/{id}")
    public void excluirUsuario(@PathVariable Long id){
        usuarioRepository.deleteById(id);
    }
}
