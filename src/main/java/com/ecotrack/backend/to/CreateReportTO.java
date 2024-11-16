package com.ecotrack.backend.to;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateReportTO {

    private String email;
    private Long trashcanId;
    private String description;

}
