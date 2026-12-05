package org.apache.commons.io.input;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes8.dex */
public final class BufferedFileChannelInputStream extends InputStream {
    private final ByteBuffer byteBuffer;
    private final FileChannel fileChannel;

    public static class Builder extends AbstractStreamBuilder<BufferedFileChannelInputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public BufferedFileChannelInputStream get() throws IOException {
            return new BufferedFileChannelInputStream(getPath(), getBufferSize());
        }
    }

    @Deprecated
    public BufferedFileChannelInputStream(Path path, int i2) throws IOException {
        Objects.requireNonNull(path, "path");
        this.fileChannel = FileChannel.open(path, StandardOpenOption.READ);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
        this.byteBuffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.flip();
    }

    public static Builder builder() {
        return new Builder();
    }

    private void clean(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            cleanDirectBuffer(byteBuffer);
        }
    }

    private void cleanDirectBuffer(ByteBuffer byteBuffer) {
        if (ByteBufferCleaner.isSupported()) {
            ByteBufferCleaner.clean(byteBuffer);
        }
    }

    private boolean refill() throws IOException {
        if (this.byteBuffer.hasRemaining()) {
            return true;
        }
        this.byteBuffer.clear();
        int i2 = 0;
        while (i2 == 0) {
            i2 = this.fileChannel.read(this.byteBuffer);
        }
        this.byteBuffer.flip();
        return i2 >= 0;
    }

    private long skipFromFileChannel(long j2) throws IOException {
        long jPosition = this.fileChannel.position();
        long size = this.fileChannel.size();
        long j3 = size - jPosition;
        FileChannel fileChannel = this.fileChannel;
        if (j2 > j3) {
            fileChannel.position(size);
            return j3;
        }
        fileChannel.position(jPosition + j2);
        return j2;
    }

    @Override // java.io.InputStream
    public synchronized int available() throws IOException {
        return this.byteBuffer.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            this.fileChannel.close();
            clean(this.byteBuffer);
        } catch (Throwable th) {
            clean(this.byteBuffer);
            throw th;
        }
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        if (i2 >= 0 && i3 >= 0 && (i4 = i2 + i3) >= 0) {
            if (i4 <= bArr.length) {
                if (!refill()) {
                    return -1;
                }
                int iMin = Math.min(i3, this.byteBuffer.remaining());
                this.byteBuffer.get(bArr, i2, iMin);
                return iMin;
            }
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j2) throws IOException {
        if (j2 <= 0) {
            return 0L;
        }
        long jRemaining = this.byteBuffer.remaining();
        ByteBuffer byteBuffer = this.byteBuffer;
        if (jRemaining >= j2) {
            byteBuffer.position(byteBuffer.position() + ((int) j2));
            return j2;
        }
        long jRemaining2 = byteBuffer.remaining();
        this.byteBuffer.position(0);
        this.byteBuffer.flip();
        return jRemaining2 + skipFromFileChannel(j2 - jRemaining2);
    }

    @Deprecated
    public BufferedFileChannelInputStream(File file, int i2) throws IOException {
        this(file.toPath(), i2);
    }

    @Deprecated
    public BufferedFileChannelInputStream(Path path) throws IOException {
        this(path, 8192);
    }

    @Deprecated
    public BufferedFileChannelInputStream(File file) throws IOException {
        this(file, 8192);
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        if (!refill()) {
            return -1;
        }
        return this.byteBuffer.get() & 255;
    }
}
