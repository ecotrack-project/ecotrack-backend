package com.urbemunda2.backend.to;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class MailTO {

    private String to;
    private String subject;
    private String body;

}
