package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2 f3585a;
    public final androidx.compose.ui.unit.d b;

    public j1(x2 x2Var, androidx.compose.ui.unit.d dVar) {
        this.f3585a = x2Var;
        this.b = dVar;
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float a() {
        x2 x2Var = this.f3585a;
        androidx.compose.ui.unit.d dVar = this.b;
        return dVar.n0(x2Var.c(dVar));
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float b(LayoutDirection layoutDirection) {
        x2 x2Var = this.f3585a;
        androidx.compose.ui.unit.d dVar = this.b;
        return dVar.n0(x2Var.d(dVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float c(LayoutDirection layoutDirection) {
        x2 x2Var = this.f3585a;
        androidx.compose.ui.unit.d dVar = this.b;
        return dVar.n0(x2Var.b(dVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float d() {
        x2 x2Var = this.f3585a;
        androidx.compose.ui.unit.d dVar = this.b;
        return dVar.n0(x2Var.a(dVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return Intrinsics.e(this.f3585a, j1Var.f3585a) && Intrinsics.e(this.b, j1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3585a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f3585a + ", density=" + this.b + ')';
    }
}
