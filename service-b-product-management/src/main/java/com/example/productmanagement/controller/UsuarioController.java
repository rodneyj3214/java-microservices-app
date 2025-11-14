package main.java.com.example.productmanagement.controller;

public class UsuarioController {

  @PostMapping
  public ResponseEntity<String> createUsuario(@RequestBody String usuario) {
    if (usuario == null || usuario.trim().isEmpty()) {
      return ResponseEntity
        .badRequest()
        .body("El nombre de usuario no puede estar vacío");
    }

    usuarios.add(usuario.trim());

    return ResponseEntity.ok("Usuario creado exitosamente: " + usuario);
  }
}
