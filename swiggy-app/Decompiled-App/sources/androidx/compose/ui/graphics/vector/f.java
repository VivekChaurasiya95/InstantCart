package androidx.compose.ui.graphics.vector;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f7308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.moengage.firebase.a f7309l = new com.moengage.firebase.a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7310a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f7314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7318j;

    public f(String str, float f2, float f3, float f4, float f5, h0 h0Var, long j2, int i2, boolean z) {
        int i3;
        synchronized (f7309l) {
            i3 = f7308k;
            f7308k = i3 + 1;
        }
        this.f7310a = str;
        this.b = f2;
        this.f7311c = f3;
        this.f7312d = f4;
        this.f7313e = f5;
        this.f7314f = h0Var;
        this.f7315g = j2;
        this.f7316h = i2;
        this.f7317i = z;
        this.f7318j = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f7310a, fVar.f7310a) && androidx.compose.ui.unit.g.c(this.b, fVar.b) && androidx.compose.ui.unit.g.c(this.f7311c, fVar.f7311c) && this.f7312d == fVar.f7312d && this.f7313e == fVar.f7313e && this.f7314f.equals(fVar.f7314f) && androidx.compose.ui.graphics.a0.d(this.f7315g, fVar.f7315g) && this.f7316h == fVar.f7316h && this.f7317i == fVar.f7317i;
    }

    public final int hashCode() {
        int iHashCode = (this.f7314f.hashCode() + androidx.appcompat.widget.a1.c(this.f7313e, androidx.appcompat.widget.a1.c(this.f7312d, androidx.appcompat.widget.a1.c(this.f7311c, androidx.appcompat.widget.a1.c(this.b, this.f7310a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Boolean.hashCode(this.f7317i) + androidx.camera.camera2.internal.l.b(this.f7316h, androidx.camera.camera2.internal.l.c(iHashCode, 31, this.f7315g), 31);
    }
}
