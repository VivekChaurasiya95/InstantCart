package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5868a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5869c;

    public q0(long j2, long j3, long j4) {
        this.f5868a = j2;
        this.b = j3;
        this.f5869c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q0.class != obj.getClass()) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return androidx.compose.ui.graphics.a0.d(this.f5868a, q0Var.f5868a) && androidx.compose.ui.graphics.a0.d(this.b, q0Var.b) && androidx.compose.ui.graphics.a0.d(this.f5869c, q0Var.f5869c);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f5869c) + androidx.camera.camera2.internal.l.c(Long.hashCode(this.f5868a) * 31, 31, this.b);
    }
}
