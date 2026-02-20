package com.hossain.receiver;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.io.File;
import java.util.concurrent.Callable;

@Command(name = "receiver", mixinStandardHelpOptions = true, version = "1.0",
        description = "Receives a file using the reliable UDP protocol.")
public class ReceiverApp implements Callable<Integer> {

    @Option(names = {"-p", "--port"}, required = true, description = "Port to listen on")
    private int port;

    @Option(names = {"-o", "--output"}, required = true, description = "Output file path")
    private File output;

    @Override
    public Integer call() throws Exception {
        // TODO: Build Netty pipeline via ReceiverPipeline, listen for transfers
        System.out.printf("Listening on port %d, writing to %s%n", port, output.getPath());
        return 0;
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new ReceiverApp()).execute(args);
        System.exit(exitCode);
    }
}
