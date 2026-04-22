package com.contact_directory_api.service;


import com.contact_directory_api.dto.ContactRequestDTO;
import com.contact_directory_api.dto.ContactResponseDTO;
import com.contact_directory_api.exception.ContactNotFoundException;
import com.contact_directory_api.exception.DuplicateEmailException;
import com.contact_directory_api.model.Contact;
import com.contact_directory_api.model.GroupType;
import com.contact_directory_api.repository.ContactRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactServiceImpl contactService;

    private ContactRequestDTO requestDTO;
    private Contact contact;

    @BeforeEach
    void setUp() {
        requestDTO = new ContactRequestDTO();
        requestDTO.setFirstName("John");
        requestDTO.setLastName("Doe");
        requestDTO.setEmail("john.doe@example.com");
        requestDTO.setPhoneNumber("1234567890");
        requestDTO.setGroup(GroupType.FRIEND);

        contact = new Contact("John", "Doe", "john.doe@example.com", "1234567890", GroupType.FRIEND);
        contact.setId(1L);
        contact.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void createContact_Success() {
        when(contactRepository.existsByEmail(anyString())).thenReturn(false);
        when(contactRepository.save(any(Contact.class))).thenReturn(contact);

        ContactResponseDTO response = contactService.createContact(requestDTO);

        assertNotNull(response);
        assertEquals("john.doe@example.com", response.getEmail());
        verify(contactRepository, times(1)).save(any(Contact.class));
    }

    @Test
    void createContact_DuplicateEmail_ThrowsException() {
        when(contactRepository.existsByEmail(anyString())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> {
            contactService.createContact(requestDTO);
        });

        verify(contactRepository, never()).save(any(Contact.class));
    }

    @Test
    void getContactById_Success() {
        when(contactRepository.findById(1L)).thenReturn(Optional.of(contact));

        ContactResponseDTO response = contactService.getContactById(1L);

        assertNotNull(response);
        assertEquals("John", response.getFirstName());
        assertEquals("Doe", response.getLastName());
    }

    @Test
    void getContactById_NotFound_ThrowsException() {
        when(contactRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ContactNotFoundException.class, () -> {
            contactService.getContactById(99L);
        });
    }

    @Test
    void getAllContacts_Success() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Contact> contactPage = new PageImpl<>(List.of(contact));

        when(contactRepository.findAll(pageable)).thenReturn(contactPage);

        Page<ContactResponseDTO> result = contactService.getAllContacts(pageable);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void updateContact_Success() {
        ContactRequestDTO updateRequest = new ContactRequestDTO();
        updateRequest.setFirstName("Jane");
        updateRequest.setLastName("Smith");
        updateRequest.setEmail("jane.smith@example.com");
        updateRequest.setPhoneNumber("9876543210");
        updateRequest.setGroup(GroupType.WORK);

        when(contactRepository.findById(1L)).thenReturn(Optional.of(contact));
        when(contactRepository.existsByEmail("jane.smith@example.com")).thenReturn(false);
        when(contactRepository.save(any(Contact.class))).thenReturn(contact);

        ContactResponseDTO response = contactService.updateContact(1L, updateRequest);

        assertNotNull(response);
        verify(contactRepository, times(1)).save(any(Contact.class));
    }

    @Test
    void deleteContact_Success() {
        when(contactRepository.existsById(1L)).thenReturn(true);
        doNothing().when(contactRepository).deleteById(1L);

        assertDoesNotThrow(() -> contactService.deleteContact(1L));

        verify(contactRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteContact_NotFound_ThrowsException() {
        when(contactRepository.existsById(99L)).thenReturn(false);

        assertThrows(ContactNotFoundException.class, () -> {
            contactService.deleteContact(99L);
        });

        verify(contactRepository, never()).deleteById(anyLong());
    }
}
