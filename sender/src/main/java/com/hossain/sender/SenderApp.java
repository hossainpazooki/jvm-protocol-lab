package com.hossain.sender;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.io.File;
import java.util.concurrent.Callable;

@Command(name = "sender", mixinStandardHelpOptions = true, version = "1.0",
        description = "Sends a file using the reliable UDP protocol.")
public class SenderApp implements Callable<Integer> {

    @Option(names = {"-t", "--target"}, required = true, description = "Target host:port")
    private String target;

    @Option(names = {"-f", "--file"}, required = true, description = "File to send")
    private File file;

    @Option(names = {"-a", "--algorithm"}, defaultValue = "reno",
            description = "Congestion algorithm: reno, veno, cubic")
    private String algorithm;

    @Option(names = {"-c", "--chunk-size"}, defaultValue = "1400",
            description = "Chunk size in bytes")
    private int chunkSize;

    @Override
    public Integer call() throws Exception {
        // TODO: Build Netty pipeline via SenderPipeline, chunk file, begin transfer
        System.out.printf("Sending %s to %s using %s (chunk=%d)%n",
                file.getName(), target, algorithm, chunkSize);
        return 0;
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new SenderApp()).execute(args);
        System.exit(exitCode);
    }
}
