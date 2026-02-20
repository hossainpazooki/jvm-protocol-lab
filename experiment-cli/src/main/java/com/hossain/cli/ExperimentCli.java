package com.hossain.cli;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.concurrent.Callable;

@Command(name = "experiment-cli", mixinStandardHelpOptions = true, version = "1.0",
        description = "CLI for running congestion control experiments.")
public class ExperimentCli implements Callable<Integer> {

    @Option(names = {"-a", "--algorithm"}, required = true,
            description = "Congestion algorithm: reno, veno, cubic")
    private String algorithm;

    @Option(names = {"-l", "--loss-rate"}, defaultValue = "0.0",
            description = "Simulated packet loss rate (0.0 - 1.0)")
    private double lossRate;

    @Option(names = {"--sweep"}, description = "Run loss-rate sweep (0%%, 5%%, 10%%, 20%%)")
    private boolean sweep;

    @Option(names = {"-r", "--runs"}, defaultValue = "3",
            description = "Number of runs per configuration")
    private int runs;

    @Option(names = {"--api-url"}, defaultValue = "http://localhost:8080",
            description = "Experiment platform API URL")
    private String apiUrl;

    @Override
    public Integer call() throws Exception {
        if (sweep) {
            double[] rates = {0.0, 0.05, 0.10, 0.20};
            for (double rate : rates) {
                System.out.printf("Running %s at %.0f%% loss (%d runs)...%n",
                        algorithm, rate * 100, runs);
                // TODO: POST to experiment-platform API
            }
        } else {
            System.out.printf("Running %s at %.1f%% loss (%d runs)...%n",
                    algorithm, lossRate * 100, runs);
            // TODO: POST to experiment-platform API
        }
        return 0;
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new ExperimentCli()).execute(args);
        System.exit(exitCode);
    }
}
