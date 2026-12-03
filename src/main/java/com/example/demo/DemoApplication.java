package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    @Value("${app.open-browser:true}")
    private boolean openBrowser;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping(
            value = {"/", "/helloworld"},
            produces = MediaType.TEXT_HTML_VALUE)
    public String helloWorld() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Hello World</title>
                    <style>
                        * {
                            box-sizing: border-box;
                        }
                        body {
                            margin: 0;
                            height: 100vh;
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
                            background: linear-gradient(135deg, #1e1e2f 0%, #11111b 100%);
                            color: #cdd6f4;
                        }
                        .card {
                            background: rgba(255, 255, 255, 0.05);
                            backdrop-filter: blur(12px);
                            border: 1px solid rgba(255, 255, 255, 0.12);
                            border-radius: 20px;
                            padding: 48px 64px;
                            text-align: center;
                            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.4);
                        }
                        h1 {
                            font-size: 3.5rem;
                            margin: 0 0 16px;
                            background: linear-gradient(90deg, #89b4fa, #cba6f7);
                            -webkit-background-clip: text;
                            -webkit-text-fill-color: transparent;
                        }
                        p {
                            font-size: 1.25rem;
                            margin: 0 0 24px;
                            color: #a6adc8;
                        }
                        .badge {
                            display: inline-block;
                            padding: 8px 18px;
                            background: rgba(137, 180, 250, 0.15);
                            color: #89b4fa;
                            border: 1px solid rgba(137, 180, 250, 0.3);
                            border-radius: 9999px;
                            font-family: ui-monospace, SFMono-Regular, Menlo, Monaco, Consolas, monospace;
                            font-size: 0.95rem;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <h1>Hello, World!</h1>
                        <p>Your Spring Boot application is running on port 8080.</p>
                        <div class="badge">http://localhost:8080</div>
                    </div>
                </body>
                </html>
                """;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowserOnStartup() {
        if (!openBrowser) {
            return;
        }
        try {
            String url = "http://localhost:8080";
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("win")) {
                new ProcessBuilder("cmd", "/c", "start", url).start();
            } else if (os.contains("mac")) {
                new ProcessBuilder("open", url).start();
            } else if (os.contains("nix") || os.contains("nux")) {
                new ProcessBuilder("xdg-open", url).start();
            }
        } catch (Exception ignored) {
            // Fall back silently if the desktop/browser environment cannot be accessed
        }
    }
}
