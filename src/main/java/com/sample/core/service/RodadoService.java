package com.sample.core.service;

import java.util.List;

public class RodadoService<Rodado> {


	    com.sample.core.dao.RodadoDAO dao = new com.sample.core.dao.RodadoDAO();

	    public void guardar(com.sample.core.domain.Rodado r) {
	        dao.insertar(r);
	    }

	    public List<com.sample.core.domain.Rodado> listar() {
	        return dao.listar();
	    }
	}
