# SonarQube scan of the Books API

Needs Docker Desktop (running) and Python 3. On Windows use Git Bash. Copy this `sonar` folder into the
Books API root and run every command from that root.

1. Start: `docker compose -f sonar/docker-compose.yml up -d` (wait a few minutes on first start).
2. Open http://localhost:9000, log in with `admin` / `admin` and set a new password.
3. Under My Account > Security, create a token of type **User Token**.
4. `export SONAR_TOKEN=your-token` (never commit it).
5. Scan: `bash sonar/scan.sh`
6. When the dashboard shows the results: `python sonar/top10.py` (saves the "before" list).
7. Save a dashboard screenshot as `sonar/screenshots/before.png`.
8. Fix the listed issues, run your tests, then repeat steps 5 and 6.
9. Save the new dashboard as `sonar/screenshots/after.png`.
10. Stop: `docker compose -f sonar/docker-compose.yml down`

For Java, the scan runs `mvn verify`, so the project must build and its tests must pass.
Coverage appears in SonarQube only if the build produces a JaCoCo XML report.
