package com.springboot.sqlserver.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.springboot.sqlserver.entity.ResponsePojo;

@Repository
public interface IResponseStatusRepository extends JpaRepository<ResponsePojo, UUID>{

//
//	@Query(value="DELETE FROM loan_details_response WHERE ref_id = :ref_id", nativeQuery = true)
//	int deleteByRefId(@Param("ref_id") String ref_id);
}
