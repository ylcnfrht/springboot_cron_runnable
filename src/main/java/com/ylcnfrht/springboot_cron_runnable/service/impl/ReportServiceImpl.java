package com.ylcnfrht.springboot_cron_runnable.service.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.ylcnfrht.springboot_cron_runnable.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {

  @Override
  public void generateReport() {
    System.out.println("Instant report generated at " + LocalDateTime.now());
  }

  @Override
  public void generateFiveMinuteReport() {
    System.out.println("Five-minute report generated at " + LocalDateTime.now());
  }

  @Override
  public void generateDailyReport() {
    System.out.println("Daily report generated at " + LocalDateTime.now());
  }

  @Override
  public void generateWeeklyReport() {
    System.out.println("Weekly report generated at " + LocalDateTime.now());
  }

  @Override
  public void generateMonthlyReport() {
    System.out.println("Monthly report generated at " + LocalDateTime.now());
  }
}
