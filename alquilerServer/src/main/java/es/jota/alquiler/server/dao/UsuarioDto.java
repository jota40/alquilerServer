package es.jota.alquiler.server.dao;

import es.jota.alquiler.shared.dto.BaseDto;

public class UsuarioDto extends BaseDto {
	String nombre;

	public UsuarioDto() {}

	public UsuarioDto(Long id, String nombre) {
		this.id = id;
		this.nombre = null2Blank( nombre );
	}

}
