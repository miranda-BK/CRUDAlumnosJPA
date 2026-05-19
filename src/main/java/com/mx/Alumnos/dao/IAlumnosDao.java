package com.mx.Alumnos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Alumnos.dominio.Alumnos;

@Repository
public interface IAlumnosDao extends JpaRepository<Alumnos, Integer>{
	
	/*Estos metodos pertenecen a Spring data JPA. Se conocen como query methods
	 * que generan una consulta automatica que se aplica directamente en la bd
	 * y siguen una convencion de JPA*/
	
	//SELECT * FROM ALUMNOS WHERE NOMBRE = nombre;
	Alumnos findByNombreIgnoreCase(String nombre);
	
	List<Alumnos> findByNivelIgnoreCase(String nivel); 

}
