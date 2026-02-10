package org.sid.MVC.services;


import org.sid.MVC.entities.PhoneNumber;
import org.sid.MVC.repository.PhoneNumberRepository;
import org.springframework.stereotype.Service;

@Service
public class PhoneNumberService {

    private final PhoneNumberRepository repository;

    public PhoneNumberService(PhoneNumberRepository repository) {
        this.repository = repository;
    }

    public PhoneNumber saveOrUpdate(String number) {
        PhoneNumber phone = new PhoneNumber();
        phone.setNumber(number);
        return repository.save(phone);
    }

    public PhoneNumber get() {
        return repository.findById(1L).orElse(null);
    }

    public void delete() {
        repository.deleteById(1L);
    }
}
