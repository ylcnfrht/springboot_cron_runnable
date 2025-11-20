package com.ylcnfrht.springboot_cron_runnable;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ylcnfrht.springboot_cron_runnable.scheduler.DailyReportTask;
import com.ylcnfrht.springboot_cron_runnable.scheduler.FiveMinuteReportTask;
import com.ylcnfrht.springboot_cron_runnable.scheduler.MonthlyReportTask;
import com.ylcnfrht.springboot_cron_runnable.scheduler.ReportTask;
import com.ylcnfrht.springboot_cron_runnable.scheduler.WeeklyReportTask;
import com.ylcnfrht.springboot_cron_runnable.service.ReportService;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SpringbootCronRunnableApplication {
	private final ReportService reportService;

	public SpringbootCronRunnableApplication(ReportService reportService) {
		this.reportService = reportService;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringbootCronRunnableApplication.class, args);
	}

	@PostConstruct
	public void startScheduler() {
		ScheduledExecutorService executorService = Executors.newScheduledThreadPool(5);

		executorService.scheduleAtFixedRate(new ReportTask(reportService), 0, 5, TimeUnit.SECONDS);
		executorService.scheduleAtFixedRate(new FiveMinuteReportTask(reportService), 0, 5, TimeUnit.MINUTES);
		executorService.scheduleAtFixedRate(new DailyReportTask(reportService), 0, 1, TimeUnit.DAYS);
		executorService.scheduleAtFixedRate(new WeeklyReportTask(reportService), 0, 7, TimeUnit.DAYS);
		executorService.scheduleAtFixedRate(new MonthlyReportTask(reportService), 0, 30, TimeUnit.DAYS);
	}
}
