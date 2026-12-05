package org.apache.commons.io.input;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes8.dex */
public class NullReader extends Reader {
    public static final NullReader INSTANCE = new NullReader();
    private boolean eof;
    private long mark;
    private final boolean markSupported;
    private long position;
    private long readLimit;
    private final long size;
    private final boolean throwEofException;

    public NullReader(long j2, boolean z, boolean z2) {
        this.mark = -1L;
        this.size = j2;
        this.markSupported = z;
        this.throwEofException = z2;
    }

    private int doEndOfFile() throws EOFException {
        this.eof = true;
        if (!this.throwEofException) {
            return -1;
        }
        kotlinx.io.a.o();
        return 0;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.eof = false;
        this.position = 0L;
        this.mark = -1L;
    }

    public long getPosition() {
        return this.position;
    }

    public long getSize() {
        return this.size;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i2) {
        if (!this.markSupported) {
            throw UnsupportedOperationExceptions.mark();
        }
        this.mark = this.position;
        this.readLimit = i2;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return this.markSupported;
    }

    public int processChar() {
        return 0;
    }

    public void processChars(char[] cArr, int i2, int i3) {
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i2, int i3) throws IOException {
        if (this.eof) {
            kotlinx.io.a.B("Read after end of file");
            return 0;
        }
        long j2 = this.position;
        long j3 = this.size;
        if (j2 == j3) {
            return doEndOfFile();
        }
        long j4 = j2 + ((long) i3);
        this.position = j4;
        if (j4 > j3) {
            i3 -= (int) (j4 - j3);
            this.position = j3;
        }
        processChars(cArr, i2, i3);
        return i3;
    }

    @Override // java.io.Reader
    public synchronized void reset() throws IOException {
        if (!this.markSupported) {
            throw UnsupportedOperationExceptions.reset();
        }
        long j2 = this.mark;
        if (j2 < 0) {
            throw new IOException("No position has been marked");
        }
        if (this.position > this.readLimit + j2) {
            throw new IOException("Marked position [" + this.mark + "] is no longer valid - passed the read limit [" + this.readLimit + "]");
        }
        this.position = j2;
        this.eof = false;
    }

    @Override // java.io.Reader
    public long skip(long j2) throws IOException {
        if (this.eof) {
            kotlinx.io.a.B("Skip after end of file");
            return 0L;
        }
        long j3 = this.position;
        long j4 = this.size;
        if (j3 == j4) {
            return doEndOfFile();
        }
        long j5 = j3 + j2;
        this.position = j5;
        if (j5 <= j4) {
            return j2;
        }
        long j6 = j2 - (j5 - j4);
        this.position = j4;
        return j6;
    }

    public NullReader(long j2) {
        this(j2, true, false);
    }

    public NullReader() {
        this(0L, true, false);
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        return read(cArr, 0, cArr.length);
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (!this.eof) {
            long j2 = this.position;
            if (j2 == this.size) {
                return doEndOfFile();
            }
            this.position = j2 + 1;
            return processChar();
        }
        kotlinx.io.a.B("Read after end of file");
        return 0;
    }
}
