package com.ezequiel.pagos;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")

public class UsuarioControl {
    @Autowired
    private UsuarioRepositorio repositorio;

    @GetMapping
    public List<Usuario> obtenerTodos() {
        return repositorio.findAll();
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario nuevoUsuario) {
        nuevoUsuario.setSaldo(0.0);
        return repositorio.save(nuevoUsuario);
    }

    @PutMapping("/{id}/cargar")
    public Usuario cargarSaldo(@PathVariable Long id, @RequestParam Double monto) {
        Usuario usuario = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Double nuevoSaldo = usuario.getSaldo() + monto;
        usuario.setSaldo(nuevoSaldo);

        return repositorio.save(usuario);
    }

    @PutMapping("/transferir")
    public String transferir(@RequestParam Long desde,
                             @RequestParam Long hacia,
                             @RequestParam Double monto) {

        Usuario emisor = repositorio.findById(desde)
                .orElseThrow(() -> new RuntimeException("Emisor no encontrado"));
        Usuario receptor = repositorio.findById(hacia)
                .orElseThrow(() -> new RuntimeException("Receptor no encontrado"));

        if (emisor.getSaldo() < monto) {
            return "Error: Saldo insuficiente. Tenes $" + emisor.getSaldo();
        }

        emisor.setSaldo(emisor.getSaldo() - monto);
        receptor.setSaldo(receptor.getSaldo() + monto);

        repositorio.save(emisor);
        repositorio.save(receptor);

        return "Transferencia exitosa: " + emisor.getNombre() + " le envió $" + monto + " a " + receptor.getNombre();
    }
}
