package uk.ac.westminste.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * Week 1 starter controller.
 * Already provided:
 *   GET /hello   -> a simple greeting
 *   GET /status  -> a simple status message
 */

@RestController
public class HelloController {

    @Operation(summary = "Say hello",
            description = "Returns a fixed greeting.")
    @GetMapping("/hello")
    public String hello(){
        return "Hello from Spring Boots!";
    }

    @Operation(summary = "Check the API is running",
            description = "Returns a status message with today's date.")
    @GetMapping("/status")
    public String status(){
        return "API running -" + LocalDate.now().toString();
    }

    @Operation(summary = "Say goodbye",
            description = "Returns a fixed farewell.")
    @GetMapping("/goodbye")
    public String goodbye() {return "Goodbye from Spring Boot!";}

}
