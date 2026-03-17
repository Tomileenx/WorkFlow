package com.workflow.demo.memo;

import com.workflow.demo.document.Document;
import com.workflow.demo.document.SingleDocumentRequest;
import com.workflow.demo.enumFolder.MemoStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record MemoRequest(
        @NotBlank(message = "Memo Title cannot be blank")
        String memoTitle,

        @NotBlank(message = "Memo Subject cannot be blank")
        String memoSubject,

        String memoCode,
        String memoNotes,
        Long amount,
        String amountWords,

        @NotBlank(message = "Beneficiary cannot be blank")
        String beneficiary,

        @NotNull(message = "Memo Status cannot be null")
        MemoStatus status,

        @NotNull(message = "Department Id cannot be null")
        UUID departmentId,

        List<SingleDocumentRequest> documents
) {
}
