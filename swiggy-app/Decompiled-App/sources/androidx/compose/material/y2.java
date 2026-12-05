package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.x f6084a = new androidx.compose.runtime.x(new l1(1));
    public static final z2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z2 f6085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.material.ripple.b f6086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.material.ripple.b f6087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.material.ripple.b f6088f;

    static {
        long j2 = androidx.compose.ui.graphics.a0.f7015k;
        b = new z2(Float.NaN, j2, true);
        f6085c = new z2(Float.NaN, j2, false);
        f6086d = new androidx.compose.material.ripple.b(0.16f, 0.24f, 0.08f, 0.24f);
        f6087e = new androidx.compose.material.ripple.b(0.08f, 0.12f, 0.04f, 0.12f);
        f6088f = new androidx.compose.material.ripple.b(0.08f, 0.12f, 0.04f, 0.1f);
    }

    public static z2 a(float f2, int i2, long j2, boolean z) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            j2 = androidx.compose.ui.graphics.a0.f7015k;
        }
        if (androidx.compose.ui.unit.g.c(f2, Float.NaN) && androidx.compose.ui.graphics.a0.d(j2, androidx.compose.ui.graphics.a0.f7015k)) {
            return z ? b : f6085c;
        }
        return new z2(f2, j2, z);
    }
}
