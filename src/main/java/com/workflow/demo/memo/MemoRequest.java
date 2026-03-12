package com.workflow.demo.memo;

import com.workflow.demo.document.Document;
import com.workflow.demo.document.SingleDocumentRequest;
import com.workflow.demo.enumFolder.MemoStatus;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record MemoRequest(
        String memoTitle,
        String memoSubject,
        String memoCode,
        String memoNotes,
        Long amount,
        String amountWords,
        String beneficiary,
        MemoStatus status,
        UUID departmentId,
        List<SingleDocumentRequest> documents
) {
}
