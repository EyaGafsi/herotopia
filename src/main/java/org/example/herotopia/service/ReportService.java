package org.example.herotopia.service;

import org.example.herotopia.entity.Report;

import java.util.List;

public interface ReportService {
    Report createReport(Report report);

    Report getReportById(Long id);

    List<Report> getAllReports();

    Report updateReport(Long id, Report updatedReport);

    void deleteReport(Long id);
}
