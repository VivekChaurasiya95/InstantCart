package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2586a;
    public w b;

    public k0(Object obj, w wVar) {
        this.f2586a = obj;
        this.b = wVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(k0Var.f2586a, this.f2586a) && Intrinsics.e(k0Var.b, this.b);
    }

    public final int hashCode() {
        Object obj = this.f2586a;
        return this.b.hashCode() + androidx.camera.camera2.internal.l.b(0, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
