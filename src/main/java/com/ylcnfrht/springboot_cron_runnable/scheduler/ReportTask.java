package com.ylcnfrht.springboot_cron_runnable.scheduler;

import org.springframework.stereotype.Component;

import com.ylcnfrht.springboot_cron_runnable.service.ReportService;

@Component
public class ReportTask implements Runnable {
  private final ReportService reportService;

  public ReportTask(ReportService reportService) {
    this.reportService = reportService;
  }

  @Override
  public void run() {
    reportService.generateReport();
  }
}
