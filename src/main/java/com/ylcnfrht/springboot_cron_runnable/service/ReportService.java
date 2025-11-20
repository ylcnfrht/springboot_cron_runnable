package com.ylcnfrht.springboot_cron_runnable.service;

public interface ReportService {

  void generateReport();

  void generateFiveMinuteReport();

  void generateDailyReport();

  void generateWeeklyReport();

  void generateMonthlyReport();
}
