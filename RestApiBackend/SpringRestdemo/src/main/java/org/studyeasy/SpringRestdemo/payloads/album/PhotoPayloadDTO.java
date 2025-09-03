package org.studyeasy.SpringRestdemo.payloads.album;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class PhotoPayloadDTO {

    @NotBlank
    @Schema(description="Photo Name",example = "Selfie",requiredMode = RequiredMode.REQUIRED)
    private String name;

    @NotBlank
    @Schema(description="Description of the Photo",example = "Description",requiredMode = RequiredMode.REQUIRED)
    private String description;
    
}
