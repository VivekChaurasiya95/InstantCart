package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u2 implements androidx.compose.ui.layout.j0 {
    public final i2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.input.g0 f5254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f5255e;

    public u2(i2 i2Var, int i2, androidx.compose.ui.text.input.g0 g0Var, Function0 function0) {
        this.b = i2Var;
        this.f5253c = i2;
        this.f5254d = g0Var;
        this.f5255e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u2) {
            u2 u2Var = (u2) obj;
            if (this.b == u2Var.b && this.f5253c == u2Var.f5253c && this.f5254d.equals(u2Var.f5254d) && Intrinsics.e(this.f5255e, u2Var.f5255e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5255e.hashCode() + ((this.f5254d.hashCode() + androidx.camera.camera2.internal.l.b(this.f5253c, this.b.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.j0
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(t1VarR.b, androidx.compose.ui.unit.b.h(j2));
        return b1Var.c0(t1VarR.f7711a, iMin, kotlin.collections.p0.c(), new androidx.compose.foundation.g2(this, t1VarR, iMin, 2));
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.f5253c + ", transformedText=" + this.f5254d + ", textLayoutResultProvider=" + this.f5255e + ')';
    }
}
