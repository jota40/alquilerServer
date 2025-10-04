package es.jota.alquiler.server.service;

import es.jota.alquiler.server.entity.Usuario;
import es.jota.alquiler.shared.exception.ServerException;

public interface UsuarioService {
//	Long save( Usuario usuario ) throws ServerException;
	Usuario getByLogin( String username ) throws ServerException;
}

