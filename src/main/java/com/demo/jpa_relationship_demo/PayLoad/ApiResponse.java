package com.demo.jpa_relationship_demo.PayLoad;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Getter
@Setter
public class ApiResponse {
        String message;
        boolean success;

}
