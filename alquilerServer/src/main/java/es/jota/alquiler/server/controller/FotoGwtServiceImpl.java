
package es.jota.alquiler.server.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;

import es.jota.alquiler.server.service.FileUploadController;
import es.jota.alquiler.server.service.FotoService;
import es.jota.alquiler.shared.dto.Filtro;
import es.jota.alquiler.shared.dto.FotoDtoDown;
import es.jota.alquiler.shared.dto.FotoDtoUp;
import es.jota.alquiler.shared.dto.UploadedFile;
import es.jota.alquiler.shared.exception.ServerException;
import es.jota.alquiler.shared.rcp.FotoGwtService;
import jakarta.servlet.annotation.WebServlet;

@Controller
@WebServlet("/alquiler/fotoGwtService")
public class FotoGwtServiceImpl extends RemoteServiceServlet implements FotoGwtService {

	private static final long serialVersionUID = -649450201261649641L;
	static final Logger LOG = LoggerFactory.getLogger(FotoGwtServiceImpl.class);

	@Autowired
	FileUploadController fileUploadController;
	
	@Autowired
	FotoService fotoService;

	@Override
	public List<FotoDtoDown> findFotosDeMiVivienda( long idVivienda, int start, int size ) throws ServerException {
		try {
			return fotoService.findFotosDeMiVivienda( idVivienda, new Filtro(start, size) );
    	} catch ( ServerException serverException ) {
			LOG.error( serverException.getUsrMessage() );
			throw serverException;
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}

	@Override
	public List<FotoDtoDown> findMisFotos( int start, int size ) throws ServerException {
		try {
			return fotoService.findMisFotos( new Filtro(start, size) );
    	} catch ( ServerException serverException ) {
			LOG.error( serverException.getUsrMessage() );
			throw serverException;
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}

	@Override
	public FotoDtoDown read( Long id ) throws ServerException {
		try {
			return fotoService.read( id );
    	} catch ( ServerException serverException ) {
			LOG.error( serverException.getUsrMessage() );
			throw serverException;
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}

	@Override
	public void update( Long id, FotoDtoUp foto, Integer idTag, Long idVivienda ) throws ServerException {
		try {
			fotoService.update( id, foto, idTag, idVivienda );
    	} catch ( ServerException serverException ) {
			LOG.error( serverException.getUsrMessage() );
			throw serverException;
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}

	@Override
	public Long create( FotoDtoUp foto, Integer idTag, Long idVivienda ) throws ServerException {
		try {
			Long dev = null;
			UploadedFile uploadedFile = fileUploadController.getUploadedFoto( foto.getMd5() );
			updateFoto( foto, uploadedFile );
			dev = fotoService.create( foto, idTag, idVivienda );
			fileUploadController.deleteUploadedFoto( foto.getMd5() );
			return dev;
    	} catch ( ServerException serverException ) {
			LOG.error( serverException.getUsrMessage() );
			throw serverException;
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}

	private void updateFoto( FotoDtoUp foto, UploadedFile uploadedFile ) {
		if ( uploadedFile != null ) {
			foto.setMd5( uploadedFile.getMd5() );
			foto.setNombreOriginal( uploadedFile.getName() );
			foto.setSize( uploadedFile.getSize() );
			foto.setType( uploadedFile.getType() );
			foto.setBytes( uploadedFile.getBytes() );
		}
	}

	@Override
	public void delete( Long id ) throws ServerException {
		try {
			fotoService.delete( id );
    	} catch ( ServerException serverException ) {
			LOG.error( serverException.getUsrMessage() );
			throw serverException;
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}

	@Override
	public void deleteFromController( String md5 ) throws ServerException {
		try {
			fileUploadController.deleteUploadedFoto( md5 );
    	} catch ( Exception exception ) {
			LOG.error( exception.getLocalizedMessage() );
			throw new ServerException( exception );
		}
	}
}