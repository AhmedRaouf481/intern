package com.hypercell.orange.mff.intern.domain;

import lombok.*;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
}
