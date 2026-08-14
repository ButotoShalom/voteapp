// package com.vote.app.service;

// public class ProvinceService {

// }
package com.vote.app.service;

import com.vote.app.dto.request.ProvinceRequest;
import com.vote.app.entity.Province;

import java.util.List;

public interface ProvinceService {
    Province createProvince(ProvinceRequest request);

    Province updateProvince(Long id, ProvinceRequest request);

    void deleteProvince(Long id);

    List<Province> getAllProvinces();

    Province getProvinceById(Long id);
}