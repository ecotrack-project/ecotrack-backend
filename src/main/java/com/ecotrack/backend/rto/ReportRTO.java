package com.ecotrack.backend.rto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportRTO {

    private String userEmail;
    private Long trashcanId;
    private String description;

}
