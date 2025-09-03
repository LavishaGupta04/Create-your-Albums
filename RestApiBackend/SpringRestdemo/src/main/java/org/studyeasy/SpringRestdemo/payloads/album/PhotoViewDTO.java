package org.studyeasy.SpringRestdemo.payloads.album;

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
public class PhotoViewDTO {
    
     private long id;
    private String name;
    private String description;
}
