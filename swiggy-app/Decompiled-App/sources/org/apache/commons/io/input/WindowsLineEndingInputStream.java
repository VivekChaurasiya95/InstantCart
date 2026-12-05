package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class WindowsLineEndingInputStream extends InputStream {
    private boolean atEos;
    private boolean atSlashCr;
    private boolean atSlashLf;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private final InputStream f88975in;
    private boolean injectSlashLf;
    private final boolean lineFeedAtEndOfFile;

    public WindowsLineEndingInputStream(InputStream inputStream, boolean z) {
        this.f88975in = inputStream;
        this.lineFeedAtEndOfFile = z;
    }

    private int handleEos() {
        if (!this.lineFeedAtEndOfFile) {
            return -1;
        }
        boolean z = this.atSlashLf;
        if (!z && !this.atSlashCr) {
            this.atSlashCr = true;
            return 13;
        }
        if (z) {
            return -1;
        }
        this.atSlashCr = false;
        this.atSlashLf = true;
        return 10;
    }

    private int readWithUpdate() throws IOException {
        int i2 = this.f88975in.read();
        boolean z = i2 == -1;
        this.atEos = z;
        if (z) {
            return i2;
        }
        this.atSlashCr = i2 == 13;
        this.atSlashLf = i2 == 10;
        return i2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f88975in.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        throw UnsupportedOperationExceptions.mark();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.atEos) {
            return handleEos();
        }
        if (this.injectSlashLf) {
            this.injectSlashLf = false;
            return 10;
        }
        boolean z = this.atSlashCr;
        int withUpdate = readWithUpdate();
        if (this.atEos) {
            return handleEos();
        }
        if (withUpdate != 10 || z) {
            return withUpdate;
        }
        this.injectSlashLf = true;
        return 13;
    }
}
