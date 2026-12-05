package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements androidx.compose.ui.layout.j0 {
    public final i2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.input.g0 f4562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f4563e;

    public a1(i2 i2Var, int i2, androidx.compose.ui.text.input.g0 g0Var, Function0 function0) {
        this.b = i2Var;
        this.f4561c = i2;
        this.f4562d = g0Var;
        this.f4563e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a1) {
            a1 a1Var = (a1) obj;
            if (this.b == a1Var.b && this.f4561c == a1Var.f4561c && this.f4562d.equals(a1Var.f4562d) && Intrinsics.e(this.f4563e, a1Var.f4563e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4563e.hashCode() + ((this.f4562d.hashCode() + androidx.camera.camera2.internal.l.b(this.f4561c, this.b.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.j0
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        long j3;
        if (y0Var.O(androidx.compose.ui.unit.b.h(j2)) < androidx.compose.ui.unit.b.i(j2)) {
            j3 = j2;
        } else {
            j3 = j2;
            j2 = androidx.compose.ui.unit.b.b(j3, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        int iMin = Math.min(t1VarR.f7711a, androidx.compose.ui.unit.b.i(j3));
        return b1Var.c0(iMin, t1VarR.b, kotlin.collections.p0.c(), new z0(this, b1Var, t1VarR, iMin, 0));
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.f4561c + ", transformedText=" + this.f4562d + ", textLayoutResultProvider=" + this.f4563e + ')';
    }
}
