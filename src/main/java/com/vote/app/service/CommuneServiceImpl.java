// package com.vote.app.service;

// public class CommuneServiceImpl {

// }
package com.vote.app.service;

import com.vote.app.dto.request.CommuneRequest;
import com.vote.app.entity.Commune;
import com.vote.app.entity.Province;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.repository.CommuneRepository;
import com.vote.app.repository.ProvinceRepository;
import com.vote.app.service.CommuneService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommuneServiceImpl implements CommuneService {

    private final CommuneRepository communeRepository;
    private final ProvinceRepository provinceRepository;

    @Override
    public Commune createCommune(CommuneRequest request) {
        Province province = provinceRepository.findById(request.getProvinceId())
                .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
        Commune commune = new Commune();
        commune.setCode(request.getCode());
        commune.setLibelle(request.getLibelle());
        commune.setPopulation(request.getPopulation());
        commune.setProvince(province);
        return communeRepository.save(commune);
    }

    @Override
    public Commune updateCommune(Long id, CommuneRequest request) {
        Commune commune = getCommuneById(id);
        Province province = provinceRepository.findById(request.getProvinceId())
                .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
        commune.setCode(request.getCode());
        commune.setLibelle(request.getLibelle());
        commune.setPopulation(request.getPopulation());
        commune.setProvince(province);
        return communeRepository.save(commune);
    }

    @Override
    public void deleteCommune(Long id) {
        communeRepository.deleteById(id);
    }

    @Override
    public List<Commune> getAllCommunes() {
        return communeRepository.findAll();
    }

    @Override
    public Commune getCommuneById(Long id) {
        return communeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commune not found"));
    }

    @Override
    public List<Commune> getCommunesByProvince(Long provinceId) {
        return communeRepository.findByProvinceId(provinceId);
    }
}