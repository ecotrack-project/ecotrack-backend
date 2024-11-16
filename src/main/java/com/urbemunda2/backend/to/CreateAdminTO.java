package com.urbemunda2.backend.to;

import lombok.Data;

@Data
public class CreateAdminTO {

    private String name;
    private String surname;
    private String email;
    private String password;

}
