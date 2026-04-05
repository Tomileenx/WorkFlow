package com.workflow.demo.hmo;

import java.util.UUID;

public record HmoResponse(
        UUID id,
        String hmoServiceProvider,
        String newEntrantFormPath,
        String existingEmployeeFormPath
) {
}
