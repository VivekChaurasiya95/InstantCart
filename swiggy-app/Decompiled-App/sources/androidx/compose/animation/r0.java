package androidx.compose.animation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2832a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.b0 f2833c;

    public r0(float f2, long j2, androidx.compose.animation.core.b0 b0Var) {
        this.f2832a = f2;
        this.b = j2;
        this.f2833c = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Float.compare(this.f2832a, r0Var.f2832a) == 0 && androidx.compose.ui.graphics.f1.a(this.b, r0Var.b) && Intrinsics.e(this.f2833c, r0Var.f2833c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f2832a) * 31;
        int i2 = androidx.compose.ui.graphics.f1.f7099c;
        return this.f2833c.hashCode() + androidx.camera.camera2.internal.l.c(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.f2832a + ", transformOrigin=" + ((Object) androidx.compose.ui.graphics.f1.b(this.b)) + ", animationSpec=" + this.f2833c + ')';
    }
}
