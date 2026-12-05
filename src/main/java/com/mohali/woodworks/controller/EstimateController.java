package com.mohali.woodworks.controller;

import com.mohali.woodworks.dto.*;
import com.mohali.woodworks.model.Estimate;
import com.mohali.woodworks.model.EstimateItem;
import com.mohali.woodworks.model.ExtraCharge;
import com.mohali.woodworks.service.EstimateService;
import com.mohali.woodworks.service.PdfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class EstimateController {
    private final EstimateService estimateService;
    private final PdfService pdfService;

    @PostMapping("/customers/{customerId}/estimates")
    public Estimate createEstimate(@PathVariable Long customerId) {
        return estimateService.createEstimate(customerId);
    }

    @PostMapping("/estimates/{estimateId}/items")
    public EstimateItem addItem(@PathVariable Long estimateId, @Valid @RequestBody AddItemRequest request) {
        return estimateService.addItem(
                estimateId,
                request.getFurnitureId(),
                request.getWoodId(),
                request.getLength(),
                request.getWidth(),
                request.getHeight(),
                request.getColor(),
                request.getQuantity(),
                request.getStyle());
    }

    @GetMapping("/estimates/{estimateId}")
    public Estimate getEstimate(@PathVariable Long estimateId) {
        return estimateService.getEstimate(estimateId);
    }

    @GetMapping("/estimates/{estimateId}/items")
    public List<EstimateItem> getItems(@PathVariable Long estimateId) {
        return estimateService.getItems(estimateId);
    }

    @PostMapping("/estimates/{estimateId}/charges")
    public ExtraCharge addExtraCharge(@PathVariable Long estimateId, @Valid @RequestBody ExtraCharge charge) {
        return estimateService.addExtraCharge(estimateId, charge);
    }

    @PutMapping("/estimates/{estimateId}/discount")
    public Estimate setDiscount(@PathVariable Long estimateId, @RequestParam Double discount) {
        return estimateService.setDiscount(estimateId, discount);
    }

    @GetMapping("/estimates/{estimateId}/summary")
    public EstimateResponse getEstimateSummary(@PathVariable Long estimateId) {
        return estimateService.getEstimateSummary(estimateId);
    }

    @GetMapping("/customers/{customerId}/estimates")
    public List<EstimateListRow> getCustomerEstimate(@PathVariable Long customerId) {
        return estimateService.getCustomerEstimate(customerId);
    }

    @PostMapping("/price-preview")
    public PriceResponse previewPrice(@Valid @RequestBody CartItemRequest request) {
        return new PriceResponse(estimateService.previewPrice(request));
    }

    @PostMapping("/estimates/save")
    public EstimateResponse saveEstimate(@Valid @RequestBody SaveEstimateRequest request) {
        Estimate saved = estimateService.saveEstimate(request);
        return estimateService.getEstimateSummary(saved.getId());
    }

    @GetMapping("/estimates/{id}/pdf")
    public ResponseEntity<byte[]> getPdf(@PathVariable Long id) {
        byte[] pdf = pdfService.generateEstimatePdf(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=estimate-" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
