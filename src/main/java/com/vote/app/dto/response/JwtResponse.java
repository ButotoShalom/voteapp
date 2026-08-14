// package com.vote.app.dto.response;

// public class JwtResponse {

// }
// JwtResponse.java
package com.vote.app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private Long userId;
    private String role;
}