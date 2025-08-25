package edu.ut.sales.sales_analyst.model.dtos.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ImageNewCreateRequest {
    @NotBlank(message = "typeContent is required")
    private String typeContent;

    @Schema(type = "string", format = "binary", description = "Image file to upload", required = true)
    private MultipartFile file;

    @NotBlank(message = "newId is required")
    private String newId;
}
