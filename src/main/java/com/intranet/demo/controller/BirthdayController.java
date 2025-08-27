package com.intranet.demo.controller;

import com.intranet.demo.entity.Birthday;
import com.intranet.demo.service.BirthdayService;
import com.intranet.demo.entity.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/birthdays")
@CrossOrigin(origins = "*", maxAge = 3600)
public class BirthdayController {

    @Autowired
    private BirthdayService birthdayService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Birthday> birthdays = birthdayService.findAll();
        return ResponseEntity.ok(new ApiResponse(true, "Cumpleaños obtenidos", birthdays));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> create(@RequestBody Birthday birthday) {
        Birthday saved = birthdayService.save(birthday);
        return ResponseEntity.ok(new ApiResponse(true, "Cumpleaños agregado", saved));
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Birthday details) {
        Birthday updated = birthdayService.update(id, details);
        return ResponseEntity.ok(new ApiResponse(true, "Cumpleaños actualizado", updated));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        birthdayService.delete(id);
        return ResponseEntity.ok(new ApiResponse(true, "Cumpleaños eliminado"));
    }
}
