package com.example.bai3.repository;

import com.example.bai3.annotation.RequireManagerApproval;
import com.example.bai3.annotation.RequireOtp;
import com.example.bai3.model.dto.request.RefundDTO;
import com.example.bai3.model.dto.request.TransferDTO;
import com.example.bai3.model.entity.Transaction;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TransactionService {
    private TransactionRepository transactionRepository;

    public Transaction transferDomestic(TransferDTO transferDTO) {
        Transaction transaction = Transaction.builder()
                .amount(transferDTO.getAmount())
                .currency(transferDTO.getCurrency())
                .type("Domestic")
                .build();
        return transactionRepository.save(transaction);
    }

    @RequireOtp
    public Transaction transferInternational(TransferDTO transferDTO, String otp) {
        Transaction transaction = Transaction.builder()
                .amount(transferDTO.getAmount())
                .currency(transferDTO.getCurrency())
                .type("International")
                .build();
        return transactionRepository.save(transaction);
    }

    @RequireManagerApproval
    public Transaction refund(RefundDTO refundDTO, String role) {
        Transaction transaction = Transaction.builder()
                .transactionCode(refundDTO.getTransactionCode())
                .amount(refundDTO.getAmount())
                .type("Refund")
                .build();
        return transactionRepository.save(transaction);
    }
}
