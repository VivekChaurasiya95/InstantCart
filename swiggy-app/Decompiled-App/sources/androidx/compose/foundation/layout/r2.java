package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r2 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2 f3637a;
    public final x2 b;

    public r2(x2 x2Var, x2 x2Var2) {
        this.f3637a = x2Var;
        this.b = x2Var2;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int a(androidx.compose.ui.unit.d dVar) {
        return Math.max(this.f3637a.a(dVar), this.b.a(dVar));
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int b(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        return Math.max(this.f3637a.b(dVar, layoutDirection), this.b.b(dVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int c(androidx.compose.ui.unit.d dVar) {
        return Math.max(this.f3637a.c(dVar), this.b.c(dVar));
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        return Math.max(this.f3637a.d(dVar, layoutDirection), this.b.d(dVar, layoutDirection));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return Intrinsics.e(r2Var.f3637a, this.f3637a) && Intrinsics.e(r2Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.f3637a.hashCode();
    }

    public final String toString() {
        return "(" + this.f3637a + " ∪ " + this.b + ')';
    }
}
