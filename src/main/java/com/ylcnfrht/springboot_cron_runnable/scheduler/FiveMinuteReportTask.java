package com.ylcnfrht.springboot_cron_runnable.scheduler;

import com.ylcnfrht.springboot_cron_runnable.service.ReportService;

public class FiveMinuteReportTask implements Runnable {
  private final ReportService reportService;

  public FiveMinuteReportTask(ReportService reportService) {
    this.reportService = reportService;
  }

  @Override
  public void run() {
    reportService.generateFiveMinuteReport();
  }
}
