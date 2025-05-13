package com.springboot.sqlserver.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.springboot.sqlserver.entity.Criff;

public interface ICriffRepository extends JpaRepository<Criff, UUID>{

	@Query(value = "SELECT top 1 * FROM criff WHERE dbstatus = 'INIT' ORDER BY createdtime DESC", nativeQuery = true)
	Criff getRecord(); 
    
	@Query(value = "SELECT * FROM criff WHERE dbstatus = 'INIT' and status='NEW'", nativeQuery = true)
	List<Criff> findAllByDbstatus();
	
	Optional<Criff> findByCibilid(String cibilid);

}
