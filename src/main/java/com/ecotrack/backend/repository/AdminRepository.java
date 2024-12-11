package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.Admin;
import com.ecotrack.backend.rto.AdminRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    // Query per prendere un Utente con l'id dell'utente admin
    @Query("SELECT a " +
            "FROM Admin a " +
            "WHERE id = :adminId")
    Admin findAdmin(@Param("adminId") Long adminId);


    // Query per prendere un Utente con l'email
    @Query("SELECT a " +
            "FROM Admin a " +
            "WHERE email = :adminEmail")
    Admin findAdminByEmail(@Param("adminEmail") String adminEmail);


    // Query per prendere l'id del admin tramite l'email
    @Query("SELECT id " +
            "FROM Admin a " +
            "WHERE email = :adminEmail")
    Long findIdAdminByEmail(@Param("adminEmail") String adminEmail);

    @Query("SELECT new com.ecotrack.backend.rto.AdminRTO(a.name, a.surname, a.email) " +
            "FROM Admin a")
    List<AdminRTO> findAdminRTOList();

    @Query("SELECT a " +
            "FROM Trashcan t JOIN t.zone z JOIN z.admins a " +
            "WHERE t.id = :trashcanId")
    List<Admin> findAdminListByTrashcanId(Long trashcanId);
}
