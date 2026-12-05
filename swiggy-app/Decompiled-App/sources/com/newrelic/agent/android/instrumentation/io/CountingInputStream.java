package com.newrelic.agent.android.instrumentation.io;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public class CountingInputStream extends InputStream implements StreamCompleteListenerSource {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private ByteBuffer buffer;
    private long count;
    private final boolean enableBuffering;
    private final InputStream impl;
    private final StreamCompleteListenerManager listenerManager;

    public CountingInputStream(InputStream inputStream, ByteBuffer byteBuffer) throws IOException {
        this.count = 0L;
        if (inputStream == null) {
            a.B("CountingInputStream: input stream cannot be null");
            throw null;
        }
        this.impl = inputStream;
        this.buffer = byteBuffer;
        boolean z = byteBuffer != null;
        this.enableBuffering = z;
        this.listenerManager = new StreamCompleteListenerManager();
        if (z) {
            fillBuffer();
        }
    }

    private boolean bufferEmpty() {
        return !this.buffer.hasRemaining();
    }

    private boolean bufferHasBytes(long j2) {
        return ((long) this.buffer.remaining()) >= j2;
    }

    private void notifyStreamComplete() {
        if (this.listenerManager.isComplete()) {
            return;
        }
        this.listenerManager.notifyStreamComplete(new StreamCompleteEvent(this, this.count));
    }

    private void notifyStreamError(Exception exc) {
        if (this.listenerManager.isComplete()) {
            return;
        }
        this.listenerManager.notifyStreamError(new StreamCompleteEvent(this, this.count, exc));
    }

    private int readBuffer() {
        if (bufferEmpty()) {
            return -1;
        }
        return this.buffer.get();
    }

    private int readBufferBytes(byte[] bArr, int i2, int i3) {
        if (bufferEmpty()) {
            return -1;
        }
        int iRemaining = this.buffer.remaining();
        this.buffer.get(bArr, i2, i3);
        return iRemaining - this.buffer.remaining();
    }

    @Override // com.newrelic.agent.android.instrumentation.io.StreamCompleteListenerSource
    public void addStreamCompleteListener(StreamCompleteListener streamCompleteListener) {
        this.listenerManager.addStreamCompleteListener(streamCompleteListener);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return (this.enableBuffering ? this.buffer.remaining() : 0) + this.impl.available();
        } catch (IOException e2) {
            notifyStreamError(e2);
            throw e2;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.impl.close();
            notifyStreamComplete();
        } catch (IOException e2) {
            notifyStreamError(e2);
            throw e2;
        } catch (Exception e3) {
            log.error(e3.getLocalizedMessage());
        }
    }

    public void fillBuffer() {
        int i2;
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null || !byteBuffer.hasArray()) {
            return;
        }
        synchronized (this.buffer) {
            int i3 = 0;
            while (i3 < this.buffer.capacity() && (i2 = this.impl.read(this.buffer.array(), i3, this.buffer.capacity() - i3)) > 0) {
                try {
                    try {
                        try {
                            i3 += i2;
                        } catch (NoSuchMethodError e2) {
                            log.error(e2.toString());
                            try {
                                this.buffer.limit(i3);
                            } catch (NoSuchMethodError e3) {
                                log.error(e3.toString());
                                try {
                                    this.buffer = ByteBuffer.wrap(this.buffer.array(), 0, i3);
                                } catch (IndexOutOfBoundsException e4) {
                                    log.error(e4.toString());
                                }
                            }
                        }
                    } catch (Exception e5) {
                        log.error(e5.getLocalizedMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public String getBufferAsString() {
        String str;
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null) {
            return "";
        }
        synchronized (byteBuffer) {
            try {
                byte[] bArr = new byte[this.buffer.limit()];
                for (int i2 = 0; i2 < this.buffer.limit(); i2++) {
                    bArr[i2] = this.buffer.get(i2);
                }
                str = new String(bArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        if (markSupported()) {
            this.impl.mark(i2);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.impl.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int length = bArr.length;
        int bufferBytes = 0;
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    if (bufferHasBytes(length)) {
                        int bufferBytes2 = readBufferBytes(bArr);
                        if (bufferBytes2 < 0) {
                            throw new IOException("readBufferBytes failed");
                        }
                        this.count += (long) bufferBytes2;
                        return bufferBytes2;
                    }
                    int iRemaining = this.buffer.remaining();
                    if (iRemaining > 0) {
                        bufferBytes = readBufferBytes(bArr, 0, iRemaining);
                        if (bufferBytes < 0) {
                            throw new IOException("partial read from buffer failed");
                        }
                        length -= bufferBytes;
                        this.count += (long) bufferBytes;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            int i2 = this.impl.read(bArr, bufferBytes, length);
            if (i2 >= 0) {
                this.count += (long) i2;
                return i2 + bufferBytes;
            }
            if (bufferBytes > 0) {
                return bufferBytes;
            }
            notifyStreamComplete();
            return i2;
        } catch (IOException e2) {
            log.error(e2.toString());
            System.out.println("NOTIFY STREAM ERROR: ".concat(String.valueOf(e2)));
            e2.printStackTrace();
            notifyStreamError(e2);
            throw e2;
        }
    }

    @Override // com.newrelic.agent.android.instrumentation.io.StreamCompleteListenerSource
    public void removeStreamCompleteListener(StreamCompleteListener streamCompleteListener) {
        this.listenerManager.removeStreamCompleteListener(streamCompleteListener);
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (markSupported()) {
            try {
                this.impl.reset();
            } catch (IOException e2) {
                notifyStreamError(e2);
                throw e2;
            }
        }
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    boolean zBufferHasBytes = bufferHasBytes(j2);
                    ByteBuffer byteBuffer = this.buffer;
                    if (zBufferHasBytes) {
                        this.count += j2;
                        return j2;
                    }
                    j2 -= (long) byteBuffer.remaining();
                    if (j2 <= 0) {
                        throw new IOException("partial read from buffer (skip) failed");
                    }
                    ByteBuffer byteBuffer2 = this.buffer;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            long jSkip = this.impl.skip(j2);
            this.count += jSkip;
            return jSkip;
        } catch (IOException e2) {
            notifyStreamError(e2);
            throw e2;
        }
    }

    private int readBufferBytes(byte[] bArr) {
        return readBufferBytes(bArr, 0, bArr.length);
    }

    public CountingInputStream(InputStream inputStream, boolean z) throws IOException {
        this(inputStream, z, 4096);
    }

    public CountingInputStream(InputStream inputStream, boolean z, int i2) throws IOException {
        this(inputStream, z ? ByteBuffer.allocate(i2) : null);
    }

    public CountingInputStream(InputStream inputStream) throws IOException {
        this(inputStream, false);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    if (bufferHasBytes(1L)) {
                        int buffer = readBuffer();
                        if (buffer >= 0) {
                            this.count++;
                        }
                        return buffer;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            int i2 = this.impl.read();
            if (i2 >= 0) {
                this.count++;
                return i2;
            }
            notifyStreamComplete();
            return i2;
        } catch (IOException e2) {
            notifyStreamError(e2);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int bufferBytes = 0;
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    if (bufferHasBytes(i3)) {
                        int bufferBytes2 = readBufferBytes(bArr, i2, i3);
                        if (bufferBytes2 >= 0) {
                            this.count += (long) bufferBytes2;
                            return bufferBytes2;
                        }
                        throw new IOException("readBufferBytes failed");
                    }
                    int iRemaining = this.buffer.remaining();
                    if (iRemaining > 0) {
                        bufferBytes = readBufferBytes(bArr, i2, iRemaining);
                        if (bufferBytes >= 0) {
                            i3 -= bufferBytes;
                            this.count += (long) bufferBytes;
                        } else {
                            throw new IOException("partial read from buffer failed");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            int i4 = this.impl.read(bArr, i2 + bufferBytes, i3);
            if (i4 >= 0) {
                this.count += (long) i4;
                return i4 + bufferBytes;
            }
            if (bufferBytes > 0) {
                return bufferBytes;
            }
            notifyStreamComplete();
            return i4;
        } catch (IOException e2) {
            notifyStreamError(e2);
            throw e2;
        }
    }
}
