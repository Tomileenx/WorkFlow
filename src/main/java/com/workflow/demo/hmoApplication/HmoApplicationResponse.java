package com.workflow.demo.hmoApplication;

import com.workflow.demo.hmo.HmoSummaryResponse;
import lombok.Setter;

import java.util.UUID;


public record HmoApplicationResponse(
        UUID id,
        HmoSummaryResponse hmo,
        String hmoFormPath,
        String downloadUrl

) {
}
