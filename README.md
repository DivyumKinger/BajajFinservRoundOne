# BFHL (Bajaj Finserv Health Ltd) Challenge API

This Spring Boot application provides a REST API that processes various input data (numbers, alphabets) and integrates with Google's Gemini AI.

**🚀 Deployed URL:** [https://bajajfinservroundone-production.up.railway.app/bfhl](https://bajajfinservroundone-production.up.railway.app/bfhl)

## Features
- **Data Processing**: Separates numbers and alphabets from input arrays.
- **Analysis**: Finds the highest alphabet.
- **Mathematical Operations**: Calculates LCM and HCF.
- **Number Generation**: Generates Fibonacci sequences.
- **Prime Filtering**: Identifies prime numbers.
- **AI Integration**: Answers questions using Google Gemini 2.0 Flash.

## API Documentation

### 1. POST /bfhl
Main endpoint for all operations. Send a JSON body with **one** of the following keys.

#### a) AI Interaction
Ask any question to the AI.
```bash
curl -X POST https://bajajfinservroundone-production.up.railway.app/bfhl \
-H "Content-Type: application/json" \
-d '{"AI": "What is Spring Boot?"}'
```

#### b) Number Analysis (Prime Numbers)
Filter prime numbers from a list.
```bash
curl -X POST https://bajajfinservroundone-production.up.railway.app/bfhl \
-H "Content-Type: application/json" \
-d '{"prime": [2, 4, 7, 9, 11, 13]}'
```

#### c) Fibonacci Sequence
Generate logical Fibonacci sequence up to `n`.
```bash
curl -X POST https://bajajfinservroundone-production.up.railway.app/bfhl \
-H "Content-Type: application/json" \
-d '{"fibonacci": 10}'
```

#### d) LCM Calculation
Calculate Least Common Multiple.
```bash
curl -X POST https://bajajfinservroundone-production.up.railway.app/bfhl \
-H "Content-Type: application/json" \
-d '{"lcm": [12, 15, 20]}'
```

#### e) HCF Calculation
Calculate Highest Common Factor.
```bash
curl -X POST https://bajajfinservroundone-production.up.railway.app/bfhl \
-H "Content-Type: application/json" \
-d '{"hcf": [24, 36, 60]}'
```

### 2. GET /health
Check API status.
```bash
curl https://bajajfinservroundone-production.up.railway.app/health
```

## Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.0
- **AI Model**: Google Gemini 2.0 Flash / Flash-Latest
- **Deployment**: Railway (Docker)
- **Build Tool**: Maven

## Local Setup
1. Clone repository.
2. Set the environment variable `GEMINI_API_KEY` with your Google AI API key.
   - Mac/Linux: `export GEMINI_API_KEY=your_key_here`
   - Windows: `set GEMINI_API_KEY=your_key_here`
3. Run `mvn spring-boot:run`.
