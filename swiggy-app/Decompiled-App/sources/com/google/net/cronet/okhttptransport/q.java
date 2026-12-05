package com.google.net.cronet.okhttptransport;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okio.n0;
import okio.s0;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayBlockingQueue f23491a = new ArrayBlockingQueue(1);
    public final AtomicBoolean b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f23492c = new AtomicReference();

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.set(true);
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.n0
    public final s0 timeout() {
        return s0.NONE;
    }

    @Override // okio.n0
    public final void write(okio.f fVar, long j2) throws IOException {
        if (this.b.get()) {
            kotlinx.io.a.z();
            return;
        }
        while (j2 != 0) {
            try {
                Pair pair = (Pair) this.f23491a.take();
                ByteBuffer byteBuffer = (ByteBuffer) pair.first;
                com.google.common.util.concurrent.o oVar = (com.google.common.util.concurrent.o) pair.second;
                int iLimit = byteBuffer.limit();
                byteBuffer.limit((int) Math.min(iLimit, j2));
                try {
                    long j3 = fVar.read(byteBuffer);
                    if (j3 == -1) {
                        IOException iOException = new IOException("The source has been exhausted but we expected more!");
                        oVar.s(iOException);
                        throw iOException;
                    }
                    j2 -= j3;
                    byteBuffer.limit(iLimit);
                    oVar.r(UploadBodyDataBroker$ReadResult.SUCCESS);
                } catch (IOException e2) {
                    oVar.s(e2);
                    throw e2;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                kotlinx.io.a.B("Interrupted while waiting for a read to finish!");
                return;
            }
        }
    }
}
