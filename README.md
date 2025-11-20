# Spring Boot Cron Runnable

A minimal Spring Boot sample that uses `ScheduledExecutorService` to trigger `Runnable` tasks at different intervals:

- 5-second instant report (`ReportTask`)
- 5-minute report (`FiveMinuteReportTask`)
- Daily report (`DailyReportTask`)
- Weekly report (`WeeklyReportTask`)
- Monthly report (`MonthlyReportTask`)

Each task logs a timestamped message to the console via `ReportService`.  
Run the application:

```bash
./mvnw spring-boot:run
```

Run tests:

```bash
./mvnw test
```

## Author

ylcnfrht
