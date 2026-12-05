package androidx.compose.animation.core;

import com.google.mlkit.common.MlKitException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class w1 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2690a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f2691c;

    public w1(int i2, w wVar, int i3) {
        this((i3 & 1) != 0 ? MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE : i2, 0, (i3 & 4) != 0 ? a0.f2462a : wVar);
    }

    @Override // androidx.compose.animation.core.i
    public final y1 a(x1 x1Var) {
        return new j2(this.f2690a, this.b, this.f2691c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w1) {
            w1 w1Var = (w1) obj;
            if (w1Var.f2690a == this.f2690a && w1Var.b == this.b && Intrinsics.e(w1Var.f2691c, this.f2691c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2691c.hashCode() + (this.f2690a * 31)) * 31) + this.b;
    }

    @Override // androidx.compose.animation.core.v, androidx.compose.animation.core.b0, androidx.compose.animation.core.i
    public final a2 a(x1 x1Var) {
        return new j2(this.f2690a, this.b, this.f2691c);
    }

    @Override // androidx.compose.animation.core.b0, androidx.compose.animation.core.i
    public final b2 a(x1 x1Var) {
        return new j2(this.f2690a, this.b, this.f2691c);
    }

    public w1(int i2, int i3, w wVar) {
        this.f2690a = i2;
        this.b = i3;
        this.f2691c = wVar;
    }
}
