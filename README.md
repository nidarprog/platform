# AI Log Doctor

A small Kotlin project that analyzes system logs using n8n
and a locally hosted AI model.

I built this project to explore how local AI can be used
for IT troubleshooting without sending log data to external
AI services.

![n8n workflow](docs/ai-log-doctor-workflow.webp)

## How it works

Kotlin reads a log file and extracts errors and warnings.
These are sent to an n8n webhook, where Ollama analyzes
the messages and suggests possible causes and solutions.

The resulting report is saved locally as a Markdown file.

## Tech stack

- Kotlin
- Java HttpClient
- n8n
- Docker
- Ollama (Qwen 2.5 3B)

## Getting started

Start n8n:

```bash
docker run -d --name n8n -p 127.0.0.1:5678:5678 -v n8n_data:/home/node/.n8n docker.n8n.io/n8nio/n8n
```

Download the AI model:

```bash
ollama pull qwen2.5:3b
```

Open n8n at http://localhost:5678 and import
`workflows/ai-log-doctor.json`.

Configure the Ollama connection using:

```
http://host.docker.internal:11434
```

Select `qwen2.5:3b` and publish the workflow.

Open the project in IntelliJ IDEA with Kotlin and JDK
support, then run `src/Main.kt` from the project root.

Sample logs are included in `samples/`.
Generated reports are saved in `reports/`.

## Notes

The AI runs locally and requires no external API keys.
Generated recommendations should be reviewed before
applying them to real systems.

The webhook is intended for local development.