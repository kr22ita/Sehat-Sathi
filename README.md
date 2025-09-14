Sehat-Sathi — Minimal Java (JDK21) Project
=========================================

What's included
- Minimal Spring Boot (Maven) app (Java 21)
- A simple in-memory patient "store" (no database) with REST API:
  GET  /api/patients
  POST /api/patients
- Frontend (Thymeleaf) with a form and a unique feature:
  - Voice-to-text symptom input using the browser Web Speech API (click the 🎤 button).
- Intended for quick demo in a hackathon (2 hours). Runs locally.

How to run (IntelliJ)
1. Unzip the project and open the folder in IntelliJ as a Maven project.
2. Ensure your JDK is set to Java 21.
3. Import Maven changes if prompted.
4. Run the main class: com.example.sehatsathi.SehatSathiApplication
5. Open http://localhost:8080 in your browser.
   - Use the Voice Input (works on Chrome/Edge) to dictate symptoms.

Notes
- This is intentionally minimal (no persistence). If you want MongoDB or external DB, I can add it next.
- If your browser blocks microphone access, allow it for the site.

Good luck with your hackathon! — If you want, I can now:
- Add MongoDB Atlas persistence (quick),
- Add a demo user authentication,
- Convert to a single-file runnable JAR with embedded DB.
