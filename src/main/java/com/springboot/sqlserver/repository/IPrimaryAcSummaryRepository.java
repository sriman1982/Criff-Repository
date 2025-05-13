package com.springboot.sqlserver.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.sqlserver.entity.PrimaryAccountsSummaryPojo;
@Repository
public interface IPrimaryAcSummaryRepository extends JpaRepository<PrimaryAccountsSummaryPojo, UUID>{

}
