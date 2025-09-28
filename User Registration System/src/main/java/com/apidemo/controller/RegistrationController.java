package com.apidemo.controller;

import com.apidemo.entity.Registration;
import com.apidemo.payload.RegistrationDto;
import com.apidemo.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/register")
public class RegistrationController {


    private RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }


    //http://localhost:8080/api/v1/register
    @PostMapping
   public String createRegistration(
          @RequestBody RegistrationDto registrationDto
    ) {
        RegistrationDto registration = registrationService.createRegistration(registrationDto);
        return "Registration  successful with ID" + registration.getId();
    }

    @DeleteMapping
    public String deleteRegistration
            (
              @RequestParam  long id
            ){
        registrationService.deleteRegistration(id);
        return "registration successfully deleted" + id;
    }

    //http://localhost:8080/api/v1/register/2
    @PutMapping("{id}")
    public String updateRegistration(
            @PathVariable long id,
            @RequestBody RegistrationDto registrationDto
    ){
        registrationService.updateRegistration(id, registrationDto);
        return "registration successfully updated" + id;
    }

    @GetMapping
    public List<Registration> getAllRegistrations(){
        List<Registration> registrations = registrationService.getAllRegistrations();
        return registrations;
    }


}
