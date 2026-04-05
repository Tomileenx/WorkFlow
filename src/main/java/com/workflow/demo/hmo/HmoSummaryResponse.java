package com.workflow.demo.hmo;

import java.util.UUID;

public record HmoSummaryResponse(
        UUID id,
        String hmoServiceProvider
) {
}
