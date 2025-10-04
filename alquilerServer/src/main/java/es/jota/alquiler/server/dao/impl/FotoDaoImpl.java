package es.jota.alquiler.server.dao.impl;

import org.springframework.stereotype.Repository;

import es.jota.alquiler.server.dao.FotoDao;
import es.jota.alquiler.server.entity.Foto;

@Repository
public class FotoDaoImpl extends GenericDaoImpl<Foto, Long> implements FotoDao {
}