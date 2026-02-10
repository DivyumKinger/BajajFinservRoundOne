package com.chitkara.bfhl.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BfhlService {

    @Value("${google.ai.api.key:}")
    private String googleApiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Logic for Fibonacci
    public List<Integer> generateFibonacci(int n) {
        List<Integer> fib = new ArrayList<>();
        if (n <= 0)
            return fib;
        fib.add(0);
        if (n == 1)
            return fib;
        fib.add(1);
        for (int i = 2; i < n; i++) {
            fib.add(fib.get(i - 1) + fib.get(i - 2));
        }
        return fib;
    }

    // Logic for Prime
    public List<Integer> filterPrimes(List<Integer> numbers) {
        return numbers.stream().filter(this::isPrime).collect(Collectors.toList());
    }

    private boolean isPrime(Integer num) {
        if (num == null || num <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    // Logic for LCM
    public int calculateLcm(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty())
            return 0;
        int result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result = lcm(result, numbers.get(i));
        }
        return result;
    }

    private int lcm(int a, int b) {
        if (a == 0 || b == 0)
            return 0;
        return Math.abs(a * b) / gcd(a, b);
    }

    // Logic for HCF
    public int calculateHcf(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty())
            return 0;
        int result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result = gcd(result, numbers.get(i));
        }
        return result;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // Logic for AI
    public String getAiResponse(String question) {
        if (googleApiKey == null || googleApiKey.isEmpty()) {
            return "AI API Key not configured";
        }

        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent?key="
                + googleApiKey;

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String modifiedQuestion = question + " Answer in a single word.";
            String requestBody = "{\"contents\": [{\"parts\": [{\"text\": \"" + modifiedQuestion + "\"}]}]}";
            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                JsonNode root = objectMapper.readTree(response.getBody());
                return root.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText();
            }
        } catch (org.springframework.web.client.HttpClientErrorException e) {
            e.printStackTrace();
            return "AI Error: " + e.getResponseBodyAsString();
        } catch (Exception e) {
            e.printStackTrace();
            return "Error connecting to AI service: " + e.getMessage();
        }
        return "No response from AI";
    }
}
