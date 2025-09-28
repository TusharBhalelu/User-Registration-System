package com.apidemo.service;

import com.apidemo.entity.Registration;
import com.apidemo.payload.RegistrationDto;
import com.apidemo.repository.RegistrationRepository;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {
    private RegistrationRepository registrationRepository;

    public RegistrationService(RegistrationRepository registrationRepository){
        this.registrationRepository =  registrationRepository;
    }

    public RegistrationDto createRegistration(RegistrationDto registrationDto){

        Registration registration = convertToEntity(registrationDto);
        Registration savedRegistration = registrationRepository.save(registration);
        return convertToDto(savedRegistration);
    }

    Registration convertToEntity(RegistrationDto registrationDto){
        Registration registration = new Registration();
        registration.setId(registrationDto.getId());
        registration.setName(registrationDto.getName());
        registration.setEmailId(registrationDto.getEmailId());
        registration.setMobile(registrationDto.getMobile());
        //return registration
        return registration;
    }

    RegistrationDto convertToDto(Registration registration){
       //copy registration to dto
        RegistrationDto registrationDto = new RegistrationDto();
        registrationDto.setId(registration.getId());
        registrationDto.setName(registration.getName());
        registrationDto.setEmailId(registration.getEmailId());
        registrationDto.setMobile(registration.getMobile());
        //return registrationDto
        return registrationDto;
    }


    public void deleteRegistration(long id) {

        registrationRepository.deleteById(id);
    }

    public void updateRegistration(long id, RegistrationDto registrationDto) {
        Optional<Registration> opReg = registrationRepository.findById(id);
        if(opReg.isPresent()) {
            Registration reg = opReg.get();
            reg.setName(registrationDto.getName());
            reg.setEmailId(registrationDto.getEmailId());
            reg.setMobile(registrationDto.getMobile());
            registrationRepository.save(reg);
        }
    }

    public List<Registration> getAllRegistrations() {
        List<Registration> registrations = registrationRepository.findAll();
        return registrations;
    }
}
