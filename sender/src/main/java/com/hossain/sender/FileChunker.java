package com.hossain.sender;

import com.hossain.protocol.integrity.IntegrityVerifier;
import com.hossain.protocol.message.DataMessage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/**
 * Splits a file into {@link DataMessage} chunks with per-chunk SHA-256 hashes.
 */
public class FileChunker {

    private final IntegrityVerifier verifier = new IntegrityVerifier();

    public List<DataMessage> chunk(File file, int sessionId, int chunkSize) throws IOException {
        var chunks = new ArrayList<DataMessage>();
        try (var raf = new RandomAccessFile(file, "r")) {
            int seq = 0;
            byte[] buffer = new byte[chunkSize];
            int bytesRead;
            while ((bytesRead = raf.read(buffer)) != -1) {
                byte[] payload = new byte[bytesRead];
                System.arraycopy(buffer, 0, payload, 0, bytesRead);
                byte[] hash = verifier.hash(payload);
                chunks.add(new DataMessage(sessionId, seq++, payload, hash));
            }
        }
        return chunks;
    }
}
