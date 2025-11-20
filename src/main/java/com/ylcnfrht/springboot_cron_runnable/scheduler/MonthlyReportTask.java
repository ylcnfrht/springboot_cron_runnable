package com.ylcnfrht.springboot_cron_runnable.scheduler;

import com.ylcnfrht.springboot_cron_runnable.service.ReportService;

public class MonthlyReportTask implements Runnable {
  private final ReportService reportService;

  public MonthlyReportTask(ReportService reportService) {
    this.reportService = reportService;
  }

  @Override
  public void run() {
    reportService.generateMonthlyReport();
  }
}
