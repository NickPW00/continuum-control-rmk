package com.example.continuum_control.config;

import com.example.continuum_control.model.entity.Usuario;
import com.example.continuum_control.model.enums.Perfil;
import com.example.continuum_control.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class CargaUsuarios implements CommandLineRunner {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder bCryptPasswordEncoder;
    private final String senhaPadraoUsuario;

    public CargaUsuarios(UsuarioRepository usuarioRepository,
                         PasswordEncoder bCryptPasswordEncoder,
                         @Value("${carga.senha-padrao-usuario}") String senhaPadraoUsuario) {
        this.usuarioRepository = usuarioRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.senhaPadraoUsuario = senhaPadraoUsuario;
    }

    @Override
    public void run(String... args){
        if (usuarioRepository.count() == 0) {
            Usuario usuario1 = new Usuario(
                    "nicholas.wright",
                    bCryptPasswordEncoder.encode(senhaPadraoUsuario),
                    Perfil.ADMINISTRADOR);
            usuarioRepository.save(usuario1);

            Usuario usuario2 = new Usuario(
                    "pedro.paiva",
                    bCryptPasswordEncoder.encode(senhaPadraoUsuario),
                    Perfil.SUPERVISOR);
            usuarioRepository.save(usuario2);

            Usuario usuario3 = new Usuario(
                    "gabriel.santos",
                    bCryptPasswordEncoder.encode(senhaPadraoUsuario),
                    Perfil.AGENTE);
            usuarioRepository.save(usuario3);

            Usuario usuario4 = new Usuario(
                    "lucas.silva",
                    bCryptPasswordEncoder.encode(senhaPadraoUsuario),
                    Perfil.OPERADOR);
            usuarioRepository.save(usuario4);
        }
    }
}
