package com.contact_directory_api.service;

import com.contact_directory_api.dto.ContactRequestDTO;
import com.contact_directory_api.dto.ContactResponseDTO;
import com.contact_directory_api.exception.ContactNotFoundException;
import com.contact_directory_api.exception.DuplicateEmailException;
import com.contact_directory_api.model.Contact;
import com.contact_directory_api.model.GroupType;
import com.contact_directory_api.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository contactRepository;

    @Override
    @Transactional
    public ContactResponseDTO createContact(ContactRequestDTO request) {
        // Check for duplicate email
        if (contactRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(request.getEmail());
        }

        Contact contact = new Contact(
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getGroup()
        );

        Contact savedContact = contactRepository.save(contact);
        return convertToDTO(savedContact);
    }

    @Override
    public ContactResponseDTO getContactById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException(id));
        return convertToDTO(contact);
    }

    @Override
    public Page<ContactResponseDTO> getAllContacts(Pageable pageable) {
        return contactRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    @Override
    public Page<ContactResponseDTO> getContactsByGroup(String group, Pageable pageable) {
        GroupType groupType = GroupType.valueOf(group.toUpperCase());
        return contactRepository.findByGroup(groupType, pageable)
                .map(this::convertToDTO);
    }

    @Override
    public Page<ContactResponseDTO> searchContacts(String search, Pageable pageable) {
        return contactRepository.searchContacts(search, pageable)
                .map(this::convertToDTO);
    }

    @Override
    public Page<ContactResponseDTO> searchContactsByGroupAndKeyword(String group, String search, Pageable pageable) {
        GroupType groupType = GroupType.valueOf(group.toUpperCase());
        return contactRepository.searchByGroupAndKeyword(groupType, search, pageable)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional
    public ContactResponseDTO updateContact(Long id, ContactRequestDTO request) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException(id));

        // Check if email is being changed and if it's already taken
        if (!contact.getEmail().equals(request.getEmail()) &&
                contactRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(request.getEmail());
        }

        contact.setFirstName(request.getFirstName());
        contact.setLastName(request.getLastName());
        contact.setEmail(request.getEmail());
        contact.setPhoneNumber(request.getPhoneNumber());
        contact.setGroup(request.getGroup());

        Contact updatedContact = contactRepository.save(contact);
        return convertToDTO(updatedContact);
    }

    @Override
    @Transactional
    public void deleteContact(Long id) {
        if (!contactRepository.existsById(id)) {
            throw new ContactNotFoundException(id);
        }
        contactRepository.deleteById(id);
    }

    private ContactResponseDTO convertToDTO(Contact contact) {
        return new ContactResponseDTO(
                contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhoneNumber(),
                contact.getGroup(),
                contact.getCreatedAt()
        );
    }
}
