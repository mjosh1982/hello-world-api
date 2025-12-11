package com.example.helloworld.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Hello World API", description = "Simple Hello World endpoint")
public class HelloController {

    @GetMapping("/hello")
    @Operation(summary = "Get Hello World message", description = "Returns a simple Hello World greeting")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved greeting")
    })
    public String hello() {
        return "Hello World";
    }

}
