package com.mohali.woodworks.service;

import com.mohali.woodworks.dto.EstimateResponse;
import lombok.RequiredArgsConstructor;
import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class PdfService{
    private final EstimateService estimateService;
    public byte[] generateEstimatePdf(Long estimateId){
        EstimateResponse estimateResponse =  estimateService.getEstimateSummary(estimateId);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter pdfWriter = PdfWriter.getInstance(document, outputStream);
        document.open();
        document.add(new Paragraph("Mohali Woodworks - Estimate"));
        document.add(new Paragraph("Customer: " + estimateResponse.getCustomerName()));
        for(var item: estimateResponse.getItems()){
            document.add(new Paragraph(item.getFurniture() + " x " + item.getQuantity()
                    + " - " + item.getLength() + " x " + item.getWidth()
                    + " ft - Rs " + item.getLinePrice()));
        }
        for(var charge: estimateResponse.getCharges()){
            document.add(new Paragraph(charge.getDescription() + ": Rs " + charge.getAmount()));
        }
        document.add(new Paragraph("Total: Rs " + estimateResponse.getTotal()));
        document.add(new Paragraph("Discount: Rs " + estimateResponse.getDiscount()));
        document.add(new Paragraph("Final price: Rs " + estimateResponse.getFinalPrice()));
        document.close();
        return outputStream.toByteArray();
    }
}