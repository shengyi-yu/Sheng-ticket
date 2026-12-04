package cn.com.laning.ticket.common;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeleteRequest {

    @NotNull(message = "id 不能为空")
    private Long id;
}
