package com.intranet.demo.service;

import com.intranet.demo.entity.Birthday;
import com.intranet.demo.repository.BirthdayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BirthdayService {

    @Autowired
    private BirthdayRepository birthdayRepository;

    public List<Birthday> findAll() {
        return birthdayRepository.findAll();
    }

    public Birthday save(Birthday birthday) {
        return birthdayRepository.save(birthday);
    }

    public Birthday update(Long id, Birthday details) {
        Birthday birthday = birthdayRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cumpleaños no encontrado con id " + id));

        birthday.setPersonName(details.getPersonName());
        birthday.setBirthDate(details.getBirthDate());
        birthday.setDescription(details.getDescription());

        return birthdayRepository.save(birthday);
    }

    public void delete(Long id) {
        birthdayRepository.deleteById(id);
    }
}