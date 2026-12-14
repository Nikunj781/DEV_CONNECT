package com.devconnect.DevConnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devconnect.DevConnect.dto.model.Developer;


@Repository
public interface DeveloperRepository extends JpaRepository<Developer,Long> {
        // ─── Methods Inherited from JpaRepository ────────────────────
    // These are automatically available — no implementation needed:
    //
    // Developer save(Developer developer)        → INSERT or UPDATE
    // Optional<Developer> findById(Long id)      → SELECT WHERE id = ?
    // List<Developer> findAll()                  → SELECT * FROM developers
    // Page<Developer> findAll(Pageable pageable) → paginated SELECT
    // void deleteById(Long id)                   → DELETE WHERE id = ?
    // boolean existsById(Long id)                → SELECT COUNT WHERE id = ?
    // long count()                               → SELECT COUNT(*)
    // void deleteAll()                           → DELETE all rows

    // Derived Query Methods
    // Spring Data JPA can automatically generate queries based on method names.
    


}
