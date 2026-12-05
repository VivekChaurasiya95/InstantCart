package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes8.dex */
public class BrokenInputStream extends InputStream {
    public static final BrokenInputStream INSTANCE = new BrokenInputStream();
    private final Supplier<IOException> exceptionSupplier;

    public BrokenInputStream() {
        this(new com.newrelic.com.google.flatbuffers.a(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$0() {
        return new IOException("Broken input stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$1(IOException iOException) {
        return iOException;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        throw this.exceptionSupplier.get();
    }

    public BrokenInputStream(IOException iOException) {
        this(new b(iOException, 0));
    }

    public BrokenInputStream(Supplier<IOException> supplier) {
        this.exceptionSupplier = supplier;
    }
}
