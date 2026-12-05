package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5669a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5671d;

    public j0(long j2, long j3, long j4, long j5) {
        this.f5669a = j2;
        this.b = j3;
        this.f5670c = j4;
        this.f5671d = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return androidx.compose.ui.graphics.a0.d(this.f5669a, j0Var.f5669a) && androidx.compose.ui.graphics.a0.d(this.b, j0Var.b) && androidx.compose.ui.graphics.a0.d(this.f5670c, j0Var.f5670c) && androidx.compose.ui.graphics.a0.d(this.f5671d, j0Var.f5671d);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f5671d) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(Long.hashCode(this.f5669a) * 31, 31, this.b), 31, this.f5670c);
    }
}
