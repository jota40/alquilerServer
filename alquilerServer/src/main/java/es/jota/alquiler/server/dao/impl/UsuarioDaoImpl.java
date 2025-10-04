package es.jota.alquiler.server.dao.impl;

import org.springframework.stereotype.Repository;

import es.jota.alquiler.server.dao.UsuarioDao;
import es.jota.alquiler.server.entity.Usuario;

@Repository
public class UsuarioDaoImpl extends GenericDaoImpl<Usuario, Long> implements UsuarioDao {
}