package com.hossain.receiver;

import com.hossain.protocol.integrity.IntegrityVerifier;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * Reassembles received chunks into the output file and verifies whole-file integrity.
 */
public class FileAssembler {

    private final IntegrityVerifier verifier = new IntegrityVerifier();

    public void writeChunk(File output, int sequenceNumber, int chunkSize, byte[] payload) throws IOException {
        try (var raf = new RandomAccessFile(output, "rw")) {
            raf.seek((long) sequenceNumber * chunkSize);
            raf.write(payload);
        }
    }

    public boolean verifyFile(File file, byte[] expectedHash) throws IOException {
        byte[] content = java.nio.file.Files.readAllBytes(file.toPath());
        return verifier.verify(content, expectedHash);
    }
}
