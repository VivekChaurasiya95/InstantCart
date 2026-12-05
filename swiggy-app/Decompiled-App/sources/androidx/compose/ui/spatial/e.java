package androidx.compose.ui.spatial;

import androidx.collection.b0;
import androidx.collection.q;
import androidx.compose.ui.unit.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f8295a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f8300g;

    public e() {
        b0 b0Var = q.f2187a;
        this.f8295a = new b0();
        this.f8296c = -1L;
        this.f8297d = 0L;
        this.f8298e = 0L;
    }

    public final void a(d dVar, long j2, long j3, float[] fArr, long j4) {
        long j5 = dVar.f8293g;
        if (j4 - j5 > 0 || j5 == Long.MIN_VALUE) {
            dVar.f8293g = j4;
            dVar.a(dVar.f8291e, dVar.f8292f, j2, j3, fArr);
        }
    }

    public final boolean b(long j2, long j3, float[] fArr, int i2, int i3) {
        boolean z;
        if (k.b(j3, this.f8297d)) {
            z = false;
        } else {
            this.f8297d = j3;
            z = true;
        }
        if (!k.b(j2, this.f8298e)) {
            this.f8298e = j2;
            z = true;
        }
        if (fArr != null) {
            this.f8300g = fArr;
            z = true;
        }
        long j4 = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        if (j4 == this.f8299f) {
            return z;
        }
        this.f8299f = j4;
        return true;
    }
}
