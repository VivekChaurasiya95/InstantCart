package com.google.net.cronet.okhttptransport;

import com.newrelic.agent.android.logging.MessageValidator;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import okio.p0;
import okio.s0;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f23463a = ByteBuffer.allocateDirect(MessageValidator.MAX_MESSAGE_LEN);
    public volatile boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f23464c;

    public g(h hVar) {
        this.f23464c = hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        if (this.f23464c.b.get()) {
            return;
        }
        this.f23464c.f23472i.cancel();
    }

    @Override // okio.p0
    public final long read(okio.f fVar, long j2) throws IOException {
        f fVar2;
        if (this.f23464c.f23466c.get()) {
            kotlinx.io.a.B("The request was canceled!");
            return 0L;
        }
        com.google.android.gms.dynamite.f.L(fVar != null, "sink == null");
        if (!(j2 >= 0)) {
            com.google.gson.internal.c.t(in.swiggy.android.discovery.viewmodels.l.B("byteCount < 0: %s", Long.valueOf(j2)));
            return 0L;
        }
        com.google.android.gms.dynamite.f.R(!this.b, "closed");
        if (this.f23464c.b.get()) {
            return -1L;
        }
        if (j2 < this.f23463a.limit()) {
            this.f23463a.limit((int) j2);
        }
        this.f23464c.f23472i.read(this.f23463a);
        try {
            h hVar = this.f23464c;
            fVar2 = (f) hVar.f23467d.poll(hVar.f23469f, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            fVar2 = null;
        }
        if (fVar2 == null) {
            this.f23464c.f23472i.cancel();
            throw new CronetTimeoutException();
        }
        int i2 = e.f23460a[fVar2.f23461a.ordinal()];
        if (i2 == 1) {
            this.f23464c.b.set(true);
            this.f23463a = null;
            throw new IOException(fVar2.f23462c);
        }
        if (i2 == 2) {
            this.f23464c.b.set(true);
            this.f23463a = null;
            return -1L;
        }
        if (i2 == 3) {
            this.f23463a = null;
            kotlinx.io.a.B("The request was canceled!");
            return 0L;
        }
        if (i2 != 4) {
            kotlinx.io.a.d("The switch block above is exhaustive!");
            return 0L;
        }
        fVar2.b.flip();
        int iWrite = fVar.write(fVar2.b);
        fVar2.b.clear();
        return iWrite;
    }

    @Override // okio.p0
    public final s0 timeout() {
        return s0.NONE;
    }
}
