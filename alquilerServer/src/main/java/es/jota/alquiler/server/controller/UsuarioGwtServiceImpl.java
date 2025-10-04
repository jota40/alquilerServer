package es.jota.alquiler.server.controller;

import org.springframework.stereotype.Controller;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;

import es.jota.alquiler.server.security.SecurityUtils;
import es.jota.alquiler.shared.dto.SecurityGwtUtils;
import es.jota.alquiler.shared.exception.ServerException;
import es.jota.alquiler.shared.rcp.UsuarioGwtService;
import jakarta.servlet.annotation.WebServlet;

@Controller
@WebServlet("/alquiler/usuarioGwtService")
public class UsuarioGwtServiceImpl extends RemoteServiceServlet implements UsuarioGwtService {

	private static final long serialVersionUID = -649450201261649641L;
	@Override
	public SecurityGwtUtils getSecurityGwtUtils() throws ServerException {
		SecurityGwtUtils securityGwtUtils = new SecurityGwtUtils();
		securityGwtUtils.setIdUsuario( SecurityUtils.getIdUsuario() );
		securityGwtUtils.setNombreUsuario( SecurityUtils.getNombreUsuario() );
		securityGwtUtils.setRol( SecurityUtils.getRol() );
		return securityGwtUtils;
	}
}
