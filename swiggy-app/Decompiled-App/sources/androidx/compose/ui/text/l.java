package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f8553d = com.google.android.gms.dynamite.f.F0(8589934592L, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f8554e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8555a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8556c;

    static {
        long jH0 = com.google.android.gms.dynamite.f.h0(0.25d);
        f8554e = new l(jH0, jH0, com.google.android.gms.dynamite.f.h0(0.25d));
    }

    public l(long j2, long j3, long j4) {
        this.f8555a = j2;
        this.b = j3;
        this.f8556c = j4;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.f8556c;
    }

    public final long c() {
        return this.f8555a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!androidx.compose.ui.unit.o.a(this.f8555a, lVar.f8555a) || !androidx.compose.ui.unit.o.a(this.b, lVar.b)) {
            return false;
        }
        androidx.compose.ui.unit.o.a(this.f8556c, lVar.f8556c);
        return false;
    }

    public final int hashCode() {
        int iHashCode = o.f8563a.hashCode() * 31;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        return androidx.compose.ui.graphics.drawscope.g.f7088a.hashCode() + androidx.appcompat.widget.a1.c(Float.NaN, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(iHashCode, 31, this.f8555a), 31, this.b), 961, this.f8556c), 31);
    }

    public final String toString() {
        return "Bullet(shape=" + o.f8563a + ", size=(" + ((Object) androidx.compose.ui.unit.o.e(this.f8555a)) + ", " + ((Object) androidx.compose.ui.unit.o.e(this.b)) + "), padding=" + ((Object) androidx.compose.ui.unit.o.e(this.f8556c)) + ", brush=null, alpha=NaN, drawStyle=" + androidx.compose.ui.graphics.drawscope.g.f7088a + ')';
    }
}
