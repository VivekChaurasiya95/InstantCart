package org.apache.commons.io.channels;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class FileChannels {
    private FileChannels() {
    }

    public static boolean contentEquals(FileChannel fileChannel, FileChannel fileChannel2, int i2) throws IOException {
        if (Objects.equals(fileChannel, fileChannel2)) {
            return true;
        }
        long size = size(fileChannel);
        long size2 = size(fileChannel2);
        if (size != size2) {
            return false;
        }
        if (size == 0 && size2 == 0) {
            return true;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i2);
        do {
            int i3 = fileChannel.read(byteBufferAllocateDirect);
            int i4 = fileChannel2.read(byteBufferAllocateDirect2);
            byteBufferAllocateDirect.clear();
            byteBufferAllocateDirect2.clear();
            if (i3 == -1 && i4 == -1) {
                return byteBufferAllocateDirect.equals(byteBufferAllocateDirect2);
            }
            if (i3 != i4) {
                return false;
            }
        } while (byteBufferAllocateDirect.equals(byteBufferAllocateDirect2));
        return false;
    }

    private static long size(FileChannel fileChannel) throws IOException {
        if (fileChannel != null) {
            return fileChannel.size();
        }
        return 0L;
    }
}
