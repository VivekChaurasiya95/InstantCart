package kotlinx.io;

import defpackage.w;
import java.io.EOFException;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f88443a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f88444c = new b();

    public g(e eVar) {
        this.f88443a = eVar;
    }

    @Override // kotlinx.io.f
    public final long A0(b bVar, long j2) {
        if (this.b) {
            defpackage.e.f("Source is closed.");
            return 0L;
        }
        if (j2 < 0) {
            a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount: "));
            return 0L;
        }
        b bVar2 = this.f88444c;
        if (bVar2.f88432c == 0 && this.f88443a.A0(bVar2, 8192L) == -1) {
            return -1L;
        }
        return bVar2.A0(bVar, Math.min(j2, bVar2.f88432c));
    }

    @Override // kotlinx.io.k
    public final b c() {
        return this.f88444c;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.f88443a.f88441e = true;
        b bVar = this.f88444c;
        bVar.skip(bVar.f88432c);
    }

    @Override // kotlinx.io.k
    public final void f(long j2) throws EOFException {
        if (request(j2)) {
            return;
        }
        com.google.gson.internal.c.v(w.h(j2, "Source doesn't contain required number of bytes (", ")."));
    }

    @Override // kotlinx.io.k
    public final boolean g() {
        if (this.b) {
            defpackage.e.f("Source is closed.");
            return false;
        }
        b bVar = this.f88444c;
        return bVar.g() && this.f88443a.A0(bVar, 8192L) == -1;
    }

    @Override // kotlinx.io.k
    public final byte readByte() throws EOFException {
        f(1L);
        return this.f88444c.readByte();
    }

    @Override // kotlinx.io.k
    public final boolean request(long j2) {
        b bVar;
        if (this.b) {
            defpackage.e.f("Source is closed.");
            return false;
        }
        if (j2 < 0) {
            a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount: "));
            return false;
        }
        do {
            bVar = this.f88444c;
            if (bVar.f88432c >= j2) {
                return true;
            }
        } while (this.f88443a.A0(bVar, 8192L) != -1);
        return false;
    }

    public final String toString() {
        return "buffered(" + this.f88443a + ')';
    }
}
