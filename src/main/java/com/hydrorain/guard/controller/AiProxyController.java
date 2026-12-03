package com.hydrorain.guard.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiProxyController {
    private final RestClient client;
    public AiProxyController(@Value("${ai.service.base-url}") String baseUrl) { client=RestClient.builder().baseUrl(baseUrl).build(); }
    @GetMapping("/status") public Map<?,?> status() {
        try { return client.get().uri("/health").retrieve().body(Map.class); }
        catch (Exception e) { return Map.of("configured",false,"status","AI service unavailable","detail","Start the Python service to enable AI features."); }
    }
    @PostMapping("/chat") public ResponseEntity<?> chat(@RequestBody Map<String,Object> body) { return forward("/api/chat",body); }
    @PostMapping("/agent") public ResponseEntity<?> agent(@RequestBody Map<String,Object> body) { return forward("/api/agent",body); }
    private ResponseEntity<?> forward(String path, Map<String,Object> body) {
        try { var response=client.post().uri(path).contentType(MediaType.APPLICATION_JSON).body(body).retrieve().toEntity(Map.class); return ResponseEntity.status(response.getStatusCode()).body(response.getBody()); }
        catch (RestClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(Map.of(
                "error", "AI provider request failed",
                "detail", e.getResponseBodyAsString()
            ));
        }
        catch (Exception e) { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of("error","AI service unavailable","detail","Start the Python service and check its configuration.")); }
    }
}
