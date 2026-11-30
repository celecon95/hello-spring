package com.example.hellospring;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Hello", description = "Greeting endpoints")
public class HelloController {

    @Operation(summary = "Say hello", description = "Returns a plain-text greeting.")
    @ApiResponse(responseCode = "200", description = "Greeting returned",
            content = @Content(mediaType = MediaType.TEXT_PLAIN_VALUE,
                    examples = @ExampleObject(value = "Hello, World!")))
    @GetMapping(value = "/hello", produces = MediaType.TEXT_PLAIN_VALUE)
    public String hello() {
        return "Hello, World!";
    }
}
