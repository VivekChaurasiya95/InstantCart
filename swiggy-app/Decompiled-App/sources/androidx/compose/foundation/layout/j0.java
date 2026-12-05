package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2 f3584a;
    public final x2 b;

    public j0(x2 x2Var, x2 x2Var2) {
        this.f3584a = x2Var;
        this.b = x2Var2;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int a(androidx.compose.ui.unit.d dVar) {
        int iA = this.f3584a.a(dVar) - this.b.a(dVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int b(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        int iB = this.f3584a.b(dVar, layoutDirection) - this.b.b(dVar, layoutDirection);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int c(androidx.compose.ui.unit.d dVar) {
        int iC = this.f3584a.c(dVar) - this.b.c(dVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        int iD = this.f3584a.d(dVar, layoutDirection) - this.b.d(dVar, layoutDirection);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(j0Var.f3584a, this.f3584a) && Intrinsics.e(j0Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3584a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f3584a + " - " + this.b + ')';
    }
}
