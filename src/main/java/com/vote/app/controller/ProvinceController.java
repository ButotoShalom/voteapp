// package com.vote.app.controller;

// public class ProvinceController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.ProvinceRequest;
import com.vote.app.entity.Province;
import com.vote.app.service.ProvinceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/provinces")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class ProvinceController {

    private final ProvinceService provinceService;

    @PostMapping
    public ResponseEntity<Province> create(@Valid @RequestBody ProvinceRequest request) {
        return ResponseEntity.ok(provinceService.createProvince(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Province> update(@PathVariable Long id, @Valid @RequestBody ProvinceRequest request) {
        return ResponseEntity.ok(provinceService.updateProvince(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        provinceService.deleteProvince(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Province>> getAll() {
        return ResponseEntity.ok(provinceService.getAllProvinces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Province> getById(@PathVariable Long id) {
        return ResponseEntity.ok(provinceService.getProvinceById(id));
    }
}