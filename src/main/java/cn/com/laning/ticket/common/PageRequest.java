package cn.com.laning.ticket.common;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class PageRequest {

    @Min(value = 1, message = "当前页号不能小于 1")
    private long current = 1;

    @Min(value = 1, message = "页面大小不能小于 1")
    @Max(value = 100, message = "页面大小不能超过 100")
    private long pageSize = 10;

    private String sortField;

    @Pattern(regexp = "asc|ascend|desc|descend", message = "排序方向不合法")
    private String sortOrder = "descend";
}
