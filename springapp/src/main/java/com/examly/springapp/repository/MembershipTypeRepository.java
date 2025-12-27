package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType,Long>{

    @Query("select m from MembershipType m where m.typeName=?1")
    List<MembershipType>findByTypeName(String typeName);

    @Query("select m from MembershipType m where m.price between ?1 and ?2")
    List<MembershipType>findByPriceRange(double min,double max);

    @Query("select m from MembershipType m where m.durationInMonths>?1")
    List<MembershipType>findByDurationGreaterThan(int months);

    @Query("select m from MembershipType m where m.price<?1")
    List<MembershipType>findByPriceLessThan(double price);



}
