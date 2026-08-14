// package com.vote.app.service;

// public class ProvinceServiceImpl {

// }
package com.vote.app.service;

import com.vote.app.dto.request.ProvinceRequest;
import com.vote.app.entity.Province;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.repository.CommuneRepository;
import com.vote.app.repository.ProvinceRepository;
import com.vote.app.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProvinceServiceImpl implements ProvinceService {

    private final ProvinceRepository provinceRepository;
    private final CommuneRepository communeRepository;

    @Override
    public Province createProvince(ProvinceRequest request) {
        Province province = new Province();
        province.setCode(request.getCode());
        province.setLibelle(request.getLibelle());
        province.setPopulation(request.getPopulation());
        return provinceRepository.save(province);
    }

    @Override
    public Province updateProvince(Long id, ProvinceRequest request) {
        Province province = getProvinceById(id);
        province.setCode(request.getCode());
        province.setLibelle(request.getLibelle());
        province.setPopulation(request.getPopulation());
        return provinceRepository.save(province);
    }

    @Override
    public void deleteProvince(Long id) {
        if (!communeRepository.findByProvinceId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete province because it has communes");
        }
        provinceRepository.deleteById(id);
    }

    @Override
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    @Override
    public Province getProvinceById(Long id) {
        return provinceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
    }
}