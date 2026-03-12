package com.workflow.demo.eMemoApproval;

import com.workflow.demo.enumFolder.EmemoType;
import io.netty.channel.unix.UnixChannelUtil;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record EMemoApprovalRequest(
        @NotNull(message = "Level cannot be null")
        UUID levelId,

        @NotNull(message = "Memo type cannot be null")
        EmemoType ememoType,

        @NotNull(message = "User id cannot be null")
        UUID officerId
) {
}
