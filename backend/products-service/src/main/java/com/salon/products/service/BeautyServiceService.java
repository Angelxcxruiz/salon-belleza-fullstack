package com.salon.products.service;

import com.salon.products.dto.BeautyServiceRequest;
import com.salon.products.dto.BeautyServiceResponse;
import com.salon.products.model.BeautyService;
import com.salon.products.repository.BeautyServiceRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BeautyServiceService {
    private final BeautyServiceRepository beautyServiceRepository;

    public BeautyServiceService(BeautyServiceRepository beautyServiceRepository) {
        this.beautyServiceRepository = beautyServiceRepository;
    }

    public List<BeautyServiceResponse> findAll() {
        return beautyServiceRepository.findAll().stream().map(BeautyServiceResponse::from).toList();
    }

    public BeautyServiceResponse findById(Long id) {
        return BeautyServiceResponse.from(get(id));
    }

    public BeautyServiceResponse create(BeautyServiceRequest request) {
        BeautyService service = new BeautyService();
        apply(service, request);
        return BeautyServiceResponse.from(beautyServiceRepository.save(service));
    }

    public BeautyServiceResponse update(Long id, BeautyServiceRequest request) {
        BeautyService service = get(id);
        apply(service, request);
        return BeautyServiceResponse.from(beautyServiceRepository.save(service));
    }

    public void delete(Long id) {
        beautyServiceRepository.delete(get(id));
    }

    private BeautyService get(Long id) {
        return beautyServiceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Servicio no encontrado"));
    }

    private void apply(BeautyService service, BeautyServiceRequest request) {
        service.setName(request.name());
        service.setDescription(request.description());
        service.setPrice(request.price());
        service.setDurationMinutes(request.durationMinutes());
        service.setActive(request.active() == null || request.active());
    }
}
