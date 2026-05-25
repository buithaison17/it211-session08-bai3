package com.example.bai3.controller;

import com.example.bai3.model.dto.request.RefundDTO;
import com.example.bai3.model.dto.request.TransferDTO;
import com.example.bai3.model.dto.response.ApiDataResponse;
import com.example.bai3.model.entity.Transaction;
import com.example.bai3.repository.TransactionService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payment")
public class PaymentController {
    private TransactionService transactionService;

    @PostMapping("/domestic")
    public ResponseEntity<ApiDataResponse<Transaction>> domestic(@RequestBody TransferDTO transferDTO) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Chuyển tiền nội địa thành công",
                transactionService.transferDomestic(transferDTO),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping("/international")
    public ResponseEntity<ApiDataResponse<Transaction>> international(
            @RequestBody TransferDTO transferDTO,
            @RequestParam String otp
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Chuyển tiền quốc tế thành công",
                transactionService.transferInternational(transferDTO, otp),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping("/refund")
    public ResponseEntity<ApiDataResponse<Transaction>> refund(
            @RequestBody RefundDTO refundDTO,
            @RequestParam String role
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Hoàn tiền thành công",
                transactionService.refund(refundDTO, role),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
