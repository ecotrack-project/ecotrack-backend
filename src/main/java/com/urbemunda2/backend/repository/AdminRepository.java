package com.urbemunda2.backend.repository;
import com.urbemunda2.backend.entity.Admin;

import com.urbemunda2.backend.rto.AdminRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    // Query per prendere un Utente con l'id dell'utente admin
    @Query( "SELECT a " +
            "FROM Admin a " +
            "WHERE id = :adminId")
    Admin findAdmin(@Param("adminId") Long adminId);


    // Query per prendere un Utente con l'email
    @Query( "SELECT a " +
            "FROM Admin a " +
            "WHERE email = :adminEmail")
    Admin findAdminByEmail(@Param("adminEmail")String adminEmail);


    // Query per prendere l'id del admin tramite l'email
    @Query("SELECT id " +
            "FROM Admin a " +
            "WHERE email = :adminEmail")
    Long findIdAdminByEmail(@Param("adminEmail")String adminEmail);

    @Query("SELECT new com.urbemunda2.backend.rto.AdminRTO(a.name, a.surname, a.email) " +
            "FROM Admin a")
    List<AdminRTO> findAdminRTOList();

}
