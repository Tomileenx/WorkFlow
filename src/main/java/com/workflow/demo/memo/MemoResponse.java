package com.workflow.demo.memo;

import com.workflow.demo.designation.DepartmentSummaryResponse;
import com.workflow.demo.document.Document;
import com.workflow.demo.document.DocumentResponse;
import com.workflow.demo.enumFolder.MemoStatus;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record MemoResponse(
        UUID id,
        String memoTitle,
        String memoSubject,
        String memoCode,
        String memoNotes,
        Long amount,
        String amountWords,
        String beneficiary,
        DepartmentSummaryResponse department,
        MemoStatus status,
        List<DocumentResponse> documents
) {
}
