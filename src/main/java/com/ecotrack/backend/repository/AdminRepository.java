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

    /**
     * Find admin by id
     * @param adminId
     * @return
     */
    @Query("SELECT a " +
            "FROM Admin a " +
            "WHERE id = :adminId")
    Admin findAdmin(@Param("adminId") Long adminId);

    /**
     * Find admin by email
     * @param adminEmail
     * @return
     */
    @Query("SELECT a " +
            "FROM Admin a " +
            "WHERE email = :adminEmail")
    Admin findAdminByEmail(@Param("adminEmail") String adminEmail);

    /**
     * Find admin id by email
     * @param adminEmail
     * @return
     */
    @Query("SELECT id " +
            "FROM Admin a " +
            "WHERE email = :adminEmail")
    Long findIdAdminByEmail(@Param("adminEmail") String adminEmail);

    /**
     * Find admin list
     * @return
     */
    @Query("SELECT new com.ecotrack.backend.rto.AdminRTO(a.name, a.surname, a.email) " +
            "FROM Admin a")
    List<AdminRTO> findAdminRTOList();

    /**
     * Find admin list by trashcan id
     * @param trashcanId
     * @return
     */
    @Query("SELECT a " +
            "FROM Trashcan t JOIN t.zone z JOIN z.admins a " +
            "WHERE t.id = :trashcanId")
    List<Admin> findAdminListByTrashcanId(Long trashcanId);
}
