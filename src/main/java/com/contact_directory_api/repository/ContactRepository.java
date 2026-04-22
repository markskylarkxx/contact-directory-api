package com.contact_directory_api.repository;



import com.contact_directory_api.model.Contact;
import com.contact_directory_api.model.GroupType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    Optional<Contact> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<Contact> findByGroup(GroupType group, Pageable pageable);

    @Query("SELECT c FROM Contact c WHERE " +
            "LOWER(c.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Contact> searchContacts(@Param("search") String search, Pageable pageable);

    @Query("SELECT c FROM Contact c WHERE " +
            "c.group = :group AND (" +
            "LOWER(c.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Contact> searchByGroupAndKeyword(@Param("group") GroupType group,
                                          @Param("search") String search,
                                          Pageable pageable);
}