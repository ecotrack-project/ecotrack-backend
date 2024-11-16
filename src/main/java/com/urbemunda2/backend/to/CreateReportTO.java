package com.urbemunda2.backend.to;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateReportTO {

    private String email;
    private Long trashcanId;
    private String description;

}
