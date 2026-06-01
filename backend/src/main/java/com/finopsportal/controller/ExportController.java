package com.finopsportal.controller;

import com.finopsportal.model.Incident;
import com.finopsportal.model.ReleaseRecord;
import com.finopsportal.model.DRReport;
import com.finopsportal.model.SLAReport;
import com.finopsportal.repository.IncidentRepository;
import com.finopsportal.repository.ReleaseRepository;
import com.finopsportal.repository.DRReportRepository;
import com.finopsportal.repository.SLAReportRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/export")
public class ExportController {
    private final IncidentRepository incidentRepository;
    private final ReleaseRepository releaseRepository;
    private final DRReportRepository drReportRepository;
    private final SLAReportRepository slaReportRepository;

    public ExportController(IncidentRepository incidentRepository, ReleaseRepository releaseRepository, DRReportRepository drReportRepository, SLAReportRepository slaReportRepository) {
        this.incidentRepository = incidentRepository;
        this.releaseRepository = releaseRepository;
        this.drReportRepository = drReportRepository;
        this.slaReportRepository = slaReportRepository;
    }

    @GetMapping(value = "/incidents", produces = "text/csv")
    public ResponseEntity<org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody> exportIncidentsStream() {
        StreamingResponseBody stream = out -> {
            out.write("incidentId,title,description,severity,status,createdDate,bank\n".getBytes(StandardCharsets.UTF_8));
            incidentRepository.findAll().forEach(i -> {
                try {
                    String line = escape(i.getIncidentId()) + ',' + escape(i.getTitle()) + ',' + escape(i.getDescription()) + ',' + escape(i.getSeverity()) + ',' + escape(i.getStatus()) + ',' + (i.getCreatedDate() == null ? "" : i.getCreatedDate().toString()) + ',' + (i.getBank() != null ? escape(i.getBank().getName()) : "") + '\n';
                    out.write(line.getBytes(StandardCharsets.UTF_8));
                    out.flush();
                } catch (Exception e) {
                    // ignore per-row errors
                }
            });
        };
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=incidents.csv").contentType(MediaType.parseMediaType("text/csv; charset=UTF-8")).body(stream);
    }

    @GetMapping(value = "/releases", produces = "text/csv")
    public ResponseEntity<org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody> exportReleasesStream() {
        StreamingResponseBody stream = out -> {
            out.write("releaseId,applicationName,version,deploymentDate,status,bank\n".getBytes(StandardCharsets.UTF_8));
            releaseRepository.findAll().forEach(r -> {
                try {
                    String line = escape(r.getReleaseId()) + ',' + escape(r.getApplicationName()) + ',' + escape(r.getVersion()) + ',' + (r.getDeploymentDate() == null ? "" : r.getDeploymentDate().toString()) + ',' + escape(r.getStatus()) + ',' + (r.getBank() != null ? escape(r.getBank().getName()) : "") + '\n';
                    out.write(line.getBytes(StandardCharsets.UTF_8));
                    out.flush();
                } catch (Exception e) {}
            });
        };
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=releases.csv").contentType(MediaType.parseMediaType("text/csv; charset=UTF-8")).body(stream);
    }

    @GetMapping(value = "/dr", produces = "text/csv")
    public ResponseEntity<org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody> exportDrStream() {
        StreamingResponseBody stream = out -> {
            out.write("drillId,systemName,testDate,rto,result,observations,bank\n".getBytes(StandardCharsets.UTF_8));
            drReportRepository.findAll().forEach(r -> {
                try {
                    String line = escape(r.getDrillId()) + ',' + escape(r.getSystemName()) + ',' + (r.getTestDate() == null ? "" : r.getTestDate().toString()) + ',' + escape(r.getRto()) + ',' + escape(r.getResult()) + ',' + escape(r.getObservations()) + ',' + (r.getBank() != null ? escape(r.getBank().getName()) : "") + '\n';
                    out.write(line.getBytes(StandardCharsets.UTF_8));
                    out.flush();
                } catch (Exception e) {}
            });
        };
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=dr_reports.csv").contentType(MediaType.parseMediaType("text/csv; charset=UTF-8")).body(stream);
    }

    @GetMapping(value = "/sla", produces = "text/csv")
    public ResponseEntity<org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody> exportSlaStream() {
        StreamingResponseBody stream = out -> {
            out.write("serviceName,slaTarget,actualPerformance,breach,month,bank\n".getBytes(StandardCharsets.UTF_8));
            slaReportRepository.findAll().forEach(r -> {
                try {
                    String line = escape(r.getServiceName()) + ',' + escape(r.getSlaTarget()) + ',' + escape(r.getActualPerformance()) + ',' + r.isBreach() + ',' + escape(r.getMonth()) + ',' + (r.getBank() != null ? escape(r.getBank().getName()) : "") + '\n';
                    out.write(line.getBytes(StandardCharsets.UTF_8));
                    out.flush();
                } catch (Exception e) {}
            });
        };
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sla_reports.csv").contentType(MediaType.parseMediaType("text/csv; charset=UTF-8")).body(stream);
    }

    private String escape(String s) {
        if (s == null) return "";
        return '"' + s.replace("\"", "\"\"") + '"';
    }
}
