package rx;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j implements e, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rx.internal.util.f f91066a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f91067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f91068d;

    public j(j jVar, boolean z) {
        this.f91068d = Long.MIN_VALUE;
        this.b = jVar;
        this.f91066a = (!z || jVar == null) ? new rx.internal.util.f(0) : jVar.f91066a;
    }

    @Override // rx.k
    public final boolean a() {
        return this.f91066a.b;
    }

    @Override // rx.k
    public final void b() {
        this.f91066a.b();
    }

    public void c() {
    }

    public final void e(long j2) {
        if (j2 < 0) {
            com.google.gson.internal.c.t(l.k(j2, "number requested cannot be negative: "));
            return;
        }
        synchronized (this) {
            f fVar = this.f91067c;
            if (fVar != null) {
                fVar.request(j2);
                return;
            }
            long j3 = this.f91068d;
            if (j3 == Long.MIN_VALUE) {
                this.f91068d = j2;
            } else {
                long j4 = j3 + j2;
                if (j4 < 0) {
                    this.f91068d = Long.MAX_VALUE;
                } else {
                    this.f91068d = j4;
                }
            }
        }
    }

    public void f(f fVar) {
        long j2;
        j jVar;
        boolean z;
        synchronized (this) {
            j2 = this.f91068d;
            this.f91067c = fVar;
            jVar = this.b;
            z = jVar != null && j2 == Long.MIN_VALUE;
        }
        if (z) {
            jVar.f(fVar);
        } else if (j2 == Long.MIN_VALUE) {
            fVar.request(Long.MAX_VALUE);
        } else {
            fVar.request(j2);
        }
    }

    public j() {
        this(null, false);
    }
}
