package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes8.dex */
public final class MemoryMappedFileInputStream extends InputStream {
    private static final int DEFAULT_BUFFER_SIZE = 262144;
    private static final ByteBuffer EMPTY_BUFFER = ByteBuffer.wrap(new byte[0]).asReadOnlyBuffer();
    private ByteBuffer buffer;
    private final int bufferSize;
    private final FileChannel channel;
    private boolean closed;
    private long nextBufferPosition;

    public static class Builder extends AbstractStreamBuilder<MemoryMappedFileInputStream, Builder> {
        public Builder() {
            setBufferSizeDefault(MemoryMappedFileInputStream.DEFAULT_BUFFER_SIZE);
            setBufferSize(MemoryMappedFileInputStream.DEFAULT_BUFFER_SIZE);
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public MemoryMappedFileInputStream get() throws IOException {
            return new MemoryMappedFileInputStream(getPath(), getBufferSize());
        }
    }

    private MemoryMappedFileInputStream(Path path, int i2) throws IOException {
        this.buffer = EMPTY_BUFFER;
        this.bufferSize = i2;
        this.channel = FileChannel.open(path, StandardOpenOption.READ);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void cleanBuffer() {
        if (ByteBufferCleaner.isSupported() && this.buffer.isDirect()) {
            ByteBufferCleaner.clean(this.buffer);
        }
    }

    private void ensureOpen() throws IOException {
        if (this.closed) {
            kotlinx.io.a.B("Stream closed");
        }
    }

    private void nextBuffer() throws IOException {
        long size = this.channel.size() - this.nextBufferPosition;
        if (size <= 0) {
            this.buffer = EMPTY_BUFFER;
            return;
        }
        long jMin = Math.min(size, this.bufferSize);
        cleanBuffer();
        this.buffer = this.channel.map(FileChannel.MapMode.READ_ONLY, this.nextBufferPosition, jMin);
        this.nextBufferPosition += jMin;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.buffer.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        cleanBuffer();
        this.buffer = null;
        this.channel.close();
        this.closed = true;
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        ensureOpen();
        if (!this.buffer.hasRemaining()) {
            nextBuffer();
            if (!this.buffer.hasRemaining()) {
                return -1;
            }
        }
        int iMin = Math.min(this.buffer.remaining(), i3);
        this.buffer.get(bArr, i2, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        ensureOpen();
        if (j2 <= 0) {
            return 0L;
        }
        if (j2 <= this.buffer.remaining()) {
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.position((int) (((long) byteBuffer.position()) + j2));
            return j2;
        }
        long jMin = Math.min(this.channel.size() - this.nextBufferPosition, j2 - ((long) this.buffer.remaining())) + ((long) this.buffer.remaining());
        this.nextBufferPosition = (jMin - ((long) this.buffer.remaining())) + this.nextBufferPosition;
        nextBuffer();
        return jMin;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        ensureOpen();
        if (!this.buffer.hasRemaining()) {
            nextBuffer();
            if (!this.buffer.hasRemaining()) {
                return -1;
            }
        }
        return this.buffer.get() & 65535;
    }
}
