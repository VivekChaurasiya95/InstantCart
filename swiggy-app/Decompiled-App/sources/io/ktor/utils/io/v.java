package io.ktor.utils.io;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements m {
    public final kotlinx.io.b b;
    private volatile s closed;

    public v(kotlinx.io.b bVar) {
        this.b = bVar;
    }

    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final void b(Throwable th) {
        String message;
        if (this.closed != null) {
            return;
        }
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new s(new IOException(message, th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final Throwable c() {
        Throwable th;
        s sVar = this.closed;
        if (sVar == null || (th = sVar.f86420a) == 0) {
            return null;
        }
        if (th instanceof kotlinx.coroutines.w) {
            return ((kotlinx.coroutines.w) th).a();
        }
        return th instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th).getMessage(), sVar.f86420a) : new ClosedByteChannelException(th);
    }

    @Override // io.ktor.utils.io.m
    public final kotlinx.io.b f() throws Throwable {
        Throwable thC = c();
        if (thC == null) {
            return this.b;
        }
        throw thC;
    }

    @Override // io.ktor.utils.io.m
    public final Object g(int i2, ContinuationImpl continuationImpl) throws Throwable {
        Throwable thC = c();
        if (thC == null) {
            return Boolean.valueOf(this.b.request(i2));
        }
        throw thC;
    }

    @Override // io.ktor.utils.io.m
    public final boolean h() {
        return this.b.g();
    }
}
