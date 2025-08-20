package com.alura.forohub.controller;

import com.alura.forohub.model.Topico;
import com.alura.forohub.repository.TopicoRepository;
import com.alura.forohub.repository.UsuarioRepository;
import com.alura.forohub.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired private TopicoRepository topicoRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Topico> listar() {
        return topicoRepository.findAll();
    }

    @PostMapping
    public Topico crear(@RequestBody Topico topico, Principal principal) {
        Usuario usuario = usuarioRepository.findByEmail(principal.getName()).orElse(null);
        topico.setFechaCreacion(LocalDateTime.now());
        topico.setUsuario(usuario);
        return topicoRepository.save(topico);
    }

    @PutMapping("/{id}")
    public Topico actualizar(@PathVariable Long id, @RequestBody Topico datos) {
        Topico topico = topicoRepository.findById(id).orElseThrow();
        topico.setTitulo(datos.getTitulo());
        topico.setMensaje(datos.getMensaje());
        return topicoRepository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        topicoRepository.deleteById(id);
    }
}
