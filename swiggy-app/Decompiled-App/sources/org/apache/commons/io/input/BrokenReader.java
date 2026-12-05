package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes8.dex */
public class BrokenReader extends Reader {
    public static final BrokenReader INSTANCE = new BrokenReader();
    private final Supplier<IOException> exceptionSupplier;

    public BrokenReader() {
        this(new com.newrelic.com.google.flatbuffers.a(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$0() {
        return new IOException("Broken reader");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$1(IOException iOException) {
        return iOException;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Reader
    public void mark(int i2) throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i2, int i3) throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Reader
    public synchronized void reset() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Reader
    public long skip(long j2) throws IOException {
        throw this.exceptionSupplier.get();
    }

    public BrokenReader(IOException iOException) {
        this(new b(iOException, 1));
    }

    public BrokenReader(Supplier<IOException> supplier) {
        this.exceptionSupplier = supplier;
    }
}
