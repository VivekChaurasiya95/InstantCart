package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2693a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2694c;

    public x0(float f2, float f3, Object obj) {
        this.f2693a = f2;
        this.b = f3;
        this.f2694c = obj;
    }

    @Override // androidx.compose.animation.core.i
    public final y1 a(x1 x1Var) {
        Object obj = this.f2694c;
        return new i2(this.f2693a, this.b, obj == null ? null : (o) x1Var.f2695a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0) {
            x0 x0Var = (x0) obj;
            if (x0Var.f2693a == this.f2693a && x0Var.b == this.b && Intrinsics.e(x0Var.f2694c, this.f2694c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f2694c;
        return Float.hashCode(this.b) + androidx.appcompat.widget.a1.c(this.f2693a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ x0(Object obj) {
        this(1.0f, 1500.0f, obj);
    }

    @Override // androidx.compose.animation.core.b0, androidx.compose.animation.core.i
    public final b2 a(x1 x1Var) {
        Object obj = this.f2694c;
        return new i2(this.f2693a, this.b, obj == null ? null : (o) x1Var.f2695a.invoke(obj));
    }
}
