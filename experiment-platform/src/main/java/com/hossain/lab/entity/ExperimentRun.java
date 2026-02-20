package com.hossain.lab.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "experiment_runs")
public class ExperimentRun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "experiment_id", nullable = false)
    private Experiment experiment;

    @Column(name = "run_number")
    private int runNumber;

    @Column(name = "throughput_mbps")
    private double throughputMbps;

    @Column(name = "total_retransmissions")
    private long totalRetransmissions;

    @Column(name = "avg_rtt_ms")
    private double avgRttMs;

    @Column(name = "duration_ms")
    private long durationMs;

    @Lob
    @Column(name = "cwnd_trace")
    private String cwndTrace; // JSON array of [timestamp, cwnd] pairs

    @Column(name = "completed_at")
    private Instant completedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Experiment getExperiment() { return experiment; }
    public void setExperiment(Experiment experiment) { this.experiment = experiment; }
    public int getRunNumber() { return runNumber; }
    public void setRunNumber(int runNumber) { this.runNumber = runNumber; }
    public double getThroughputMbps() { return throughputMbps; }
    public void setThroughputMbps(double throughputMbps) { this.throughputMbps = throughputMbps; }
    public long getTotalRetransmissions() { return totalRetransmissions; }
    public void setTotalRetransmissions(long totalRetransmissions) { this.totalRetransmissions = totalRetransmissions; }
    public double getAvgRttMs() { return avgRttMs; }
    public void setAvgRttMs(double avgRttMs) { this.avgRttMs = avgRttMs; }
    public long getDurationMs() { return durationMs; }
    public void setDurationMs(long durationMs) { this.durationMs = durationMs; }
    public String getCwndTrace() { return cwndTrace; }
    public void setCwndTrace(String cwndTrace) { this.cwndTrace = cwndTrace; }
    public Instant getCompletedAt() { return completedAt; }
    public void setCompletedAt(Instant completedAt) { this.completedAt = completedAt; }
}
