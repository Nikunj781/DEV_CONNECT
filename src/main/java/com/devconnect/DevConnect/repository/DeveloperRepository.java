package com.devconnect.DevConnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devconnect.DevConnect.model.Developer;

@Repository
public interface DeveloperRepository extends JpaRepository<Developer, Long> {
    // ─── Methods Inherited from JpaRepository ────────────────────
    // These are automatically available — no implementation needed:
    //
    // Developer save(Developer developer) → INSERT or UPDATE
    // Optional<Developer> findById(Long id) → SELECT WHERE id = ?
    // List<Developer> findAll() → SELECT * FROM developers
    // Page<Developer> findAll(Pageable pageable) → paginated SELECT
    // void deleteById(Long id) → DELETE WHERE id = ?
    // boolean existsById(Long id) → SELECT COUNT WHERE id = ?
    // long count() → SELECT COUNT(*)
    // void deleteAll() → DELETE all rows

    // Derived Query Methods
    // Spring Data JPA can automatically generate queries based on method names.

    /**
     * Derived query : SELECT * FROM developers WHERE email = ?
     * Spring parses: findBy → WHERE, Email → email column
     * 
     * @param email -> Email used to search for a developer
     * @return
     */
    Optional<Developer> findByEmail(String email);

    /**
     * Derived query : SELECT * FROM developers WHERE phone_number = ?
     * Spring parses: findBy → WHERE, PhoneNumber → phone_number column
     * 
     * @param phoneNumber -> Phone number used to search for a developer
     * @return
     */
    Optional<Developer> findByPhoneNumber(String phoneNumber);

    @Query("SELECT DISTINCT d FROM Developer d Join d.skills s WHERE LOWER(s) = LOWER(:skill)")
    List<Developer> getDeveloperBySkill(@Param("skill") String skill);

    @Query("SELECT DISTINCT d FROM Developer d JOIN FETCH d.skills WHERE d.id IN :ids")
    List<Developer> getDeveloperWithSkill(@Param("ids") List<Long> ids);

    @Query("SELECT DISTINCT d FROM Developer d Join d.skills s WHERE LOWER(s) = LOWER(:skill)")
    Page<Developer> getDeveloperBySkill(@Param("skill") String skill, Pageable pageable);

    @Query("SELECT DISTINCT d FROM Developer d JOIN d.skills s1 JOIN d.skills s2 " +
            "WHERE LOWER(s1) = LOWER(:skill1) AND LOWER(s2) = LOWER(:skill2)")
    List<Developer> getDevelopersBySkills(@Param("skill1") String skill1, @Param("skill2") String skill2);
}
