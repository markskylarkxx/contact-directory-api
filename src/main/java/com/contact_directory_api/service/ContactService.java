package com.contact_directory_api.service;



import com.contact_directory_api.dto.ContactRequestDTO;
import com.contact_directory_api.dto.ContactResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ContactService {
    ContactResponseDTO createContact(ContactRequestDTO request);
    ContactResponseDTO getContactById(Long id);
    Page<ContactResponseDTO> getAllContacts(Pageable pageable);
    Page<ContactResponseDTO> getContactsByGroup(String group, Pageable pageable);
    Page<ContactResponseDTO> searchContacts(String search, Pageable pageable);
    Page<ContactResponseDTO> searchContactsByGroupAndKeyword(String group, String search, Pageable pageable);
    ContactResponseDTO updateContact(Long id, ContactRequestDTO request);
    void deleteContact(Long id);
}
