package org.sid.MVC.web;


import org.sid.MVC.entities.PhoneNumber;
import org.sid.MVC.services.PhoneNumberService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/phone")
@CrossOrigin(origins = "*")
public class PhoneNumberController {

    private final PhoneNumberService service;

    public PhoneNumberController(PhoneNumberService service) {
        this.service = service;
    }

    @PostMapping
    public PhoneNumber save(@RequestBody PhoneNumber phone) {
        return service.saveOrUpdate(phone.getNumber());
    }

    @GetMapping
    public PhoneNumber get() {
        return service.get();
    }

    @DeleteMapping
    public void delete() {
        service.delete();
    }
}
