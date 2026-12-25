# AI Automation Platform

A Kotlin-based platform for local AI-powered IT automation,
using n8n, Docker and Ollama.

## Projects

| Project | Description | Status |
|---|---|---|
| AI Log Doctor | AI-powered system log analysis | Working MVP |
| Smart API Monitor | API monitoring and diagnostics | Planned |
| AI Security Scanner | AI-assisted security analysis | Planned |
| AI Helpdesk | AI-powered IT support | Planned |

## AI Log Doctor

AI Log Doctor analyzes system logs, identifies errors and
warnings, and generates troubleshooting reports using a
locally hosted large language model.

### Features

- System log parsing
- Error and warning detection
- REST API integration
- Automated n8n workflows
- Local AI inference with Ollama
- AI-generated troubleshooting reports
- Automatic Markdown report generation
- Timestamped report files
- HTTP error handling
- No external AI API keys required

### Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Application development |
| Java HttpClient | REST API communication |
| n8n | Workflow automation |
| Docker | Containerized n8n environment |
| Ollama | Local AI inference |
| Qwen 2.5 3B | Language model |
| Markdown | Report generation |
| Git and GitHub | Version control |

### Architecture

```mermaid
flowchart TD
    A[System Log File] --> B[Kotlin LogAnalyzer]
    B --> C[N8nClient]
    C -->|HTTP POST JSON| D[n8n Webhook]
    D --> E[Basic LLM Chain]
    F[Ollama Qwen 2.5 3B] --> E
    E --> G[Respond to Webhook]
    G -->|Markdown Report| H[Kotlin Main]
    H --> I[ReportWriter]
    I --> J[Local Markdown File]
```

### Project Structure

```text
multiplatform/
├── src/
│   ├── Main.kt
│   └── logdoctor/
│       ├── LogAnalyzer.kt
│       ├── N8nClient.kt
│       └── ReportWriter.kt
├── samples/
│   └── system-log.txt
├── workflows/
│   └── ai-log-doctor.json
├── reports/
├── .gitignore
└── README.md
```

The reports directory is generated at runtime and excluded
from version control.

### Prerequisites

- Java JDK 27 (tested version)
- IntelliJ IDEA with Kotlin support
- Docker Desktop
- Ollama
- Git

### Installation

Clone the repository:

```bash
git clone https://github.com/nidarprog/platform.git
cd platform
```

Start n8n using Docker:

```bash
docker run -d --name n8n --restart unless-stopped -p 127.0.0.1:5678:5678 -e N8N_DIAGNOSTICS_ENABLED=false -e N8N_VERSION_NOTIFICATIONS_ENABLED=false -e N8N_TEMPLATES_ENABLED=false -v n8n_data:/home/node/.n8n docker.n8n.io/n8nio/n8n
```

Install the local AI model:

```bash
ollama pull qwen2.5:3b
```

Ensure Ollama is running on the host machine.

Open n8n:

http://localhost:5678

Import the workflow:

```text
workflows/ai-log-doctor.json
```

Configure the Ollama credential in n8n:

```text
http://host.docker.internal:11434
```

Select the qwen2.5:3b model and publish the workflow.

### Running the Application

Open the Kotlin project in IntelliJ IDEA.

Configure the JDK and Kotlin support if necessary, and mark
the src directory as a Sources Root.

Run Main.kt with the project root as the working directory.

The application reads the sample log file, sends errors and
warnings to n8n, and receives an AI-generated report.

### API Endpoint

```http
POST http://127.0.0.1:5678/webhook/logdoctor
Content-Type: application/json
```

Example request:

```json
{
  "errors": [
    "Database connection timeout",
    "Authentication failed"
  ],
  "warnings": [
    "High memory usage",
    "Disk space below 10%"
  ]
}
```

The response contains a plain-text Markdown report.

### Generated Reports

Each report contains:

1. Problem summary
2. Severity level
3. Possible root causes
4. Recommended solutions

Reports are automatically saved in:

```text
reports/report-yyyy-MM-dd_HHmmss_SSS.md
```

### Privacy and Security

AI inference and workflow execution are performed locally.

The n8n service is bound to the loopback interface.
Generated reports are excluded from version control.

The included logs are synthetic sample data.

The webhook is intended for local development and does not
implement authentication.

AI-generated recommendations are advisory and must be
validated before making changes to production systems.

### Roadmap

- [x] Kotlin log analysis
- [x] n8n workflow integration
- [x] Local Ollama integration
- [x] REST API communication
- [x] Markdown report generation
- [x] Automatic report storage
- [x] Exportable n8n workflow
- [ ] Smart API Monitor
- [ ] AI Security Scanner
- [ ] AI Helpdesk