package com.manish.momentumOS.dto.response;

import com.manish.momentumOS.enums.Role;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserResponse {

    private Long id ;
    private String name;
    private String email;
    private Role role;
    private Boolean enabled;

}

