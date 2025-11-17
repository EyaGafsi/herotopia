package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Report;
import org.example.herotopia.repository.ReportRepository;
import org.example.herotopia.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ReportServiceImpl implements ReportService {
    @Autowired
    private ReportRepository reportRepository;

    @Override
    public Report createReport(Report report) {
        report.setDate(new java.util.Date());
        return reportRepository.save(report);
    }

    @Override
    public Report getReportById(Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
    }

    @Override
    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    @Override
    public Report updateReport(Long id, Report updatedReport) {
        Report report = getReportById(id);

        report.setReason(updatedReport.getReason());
        report.setStatus(updatedReport.getStatus());

        return reportRepository.save(report);
    }

    @Override
    public void deleteReport(Long id) {
        reportRepository.deleteById(id);
    }
}
