package com.ezequiel.pagos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface UsuarioRepositorio extends JpaRepository<Usuario,Long>{

}
