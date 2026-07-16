package com.fastmanager.utilidad;

import com.fastmanager.entidad.Usuario;
import com.fastmanager.enumerador.RolUsuario;
import com.fastmanager.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InicializadorDatos implements CommandLineRunner {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (!usuarioRepositorio.existsByCorreo("admin@fastmanager.com")) {

            Usuario administrador = new Usuario();

            administrador.setNombre("Administrador");

            administrador.setCorreo("admin@fastmanager.com");

            administrador.setContrasena(
                    passwordEncoder.encode("12345678"));

            administrador.setRol(RolUsuario.DUENO);

            administrador.setActivo(true);

            usuarioRepositorio.save(administrador);

            System.out.println("=========================================");
            System.out.println("Administrador creado correctamente.");
            System.out.println("Correo: admin@fastmanager.com");
            System.out.println("Contraseña: 12345678");
            System.out.println("=========================================");

        }

    }

}