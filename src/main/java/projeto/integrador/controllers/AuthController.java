package projeto.integrador.controllers;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projeto.integrador.dto.LoginDTO;
import projeto.integrador.models.Usuario;
import projeto.integrador.repositories.UsuarioRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {

        Optional<Usuario> usuarioOptional =
                usuarioRepository.findByCpf(dto.getCpf());

        if(usuarioOptional.isEmpty()) {
            return ResponseEntity
                    .status(401)
                    .body("CPF não encontrado");
        }

        Usuario usuario = usuarioOptional.get();

        if(!usuario.getSenha().equals(dto.getSenha())) {
            return ResponseEntity
                    .status(401)
                    .body("Senha inválida");
        }

        return ResponseEntity.ok(
                Map.of(
                        "mensagem", "Login realizado",
                        "id", usuario.getId(),
                        "cpf", usuario.getCpf(),
                        "nome", usuario.getNome()
                )
        );
    }
}
