package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3412a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3413c;

    public q0(long j2, long j3, boolean z) {
        this.f3412a = j2;
        this.b = j3;
        this.f3413c = z;
    }

    public final q0 a(q0 q0Var) {
        return new q0(androidx.compose.ui.geometry.b.g(this.f3412a, q0Var.f3412a), Math.max(this.b, q0Var.b), this.f3413c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return androidx.compose.ui.geometry.b.b(this.f3412a, q0Var.f3412a) && this.b == q0Var.b && this.f3413c == q0Var.f3413c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3413c) + androidx.camera.camera2.internal.l.c(Long.hashCode(this.f3412a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MouseWheelScrollDelta(value=");
        sb.append((Object) androidx.compose.ui.geometry.b.i(this.f3412a));
        sb.append(", timeMillis=");
        sb.append(this.b);
        sb.append(", shouldApplyImmediately=");
        return androidx.camera.camera2.internal.l.x(sb, this.f3413c, ')');
    }
}
