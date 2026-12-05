package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2 f3651a;

    public t1(x2 x2Var) {
        this.f3651a = x2Var;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int a(androidx.compose.ui.unit.d dVar) {
        return 0;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int b(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        return 0;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int c(androidx.compose.ui.unit.d dVar) {
        return this.f3651a.c(dVar);
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t1) {
            return Intrinsics.e(this.f3651a, ((t1) obj).f3651a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(32) + (this.f3651a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f3651a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i2 = c.f3547d;
        if ((32 & i2) == i2) {
            c.i(sb3, "Start");
        }
        int i3 = c.f3549f;
        if ((32 & i3) == i3) {
            c.i(sb3, "Left");
        }
        int i4 = c.f3548e;
        if ((32 & i4) == i4) {
            c.i(sb3, "End");
        }
        int i5 = c.f3550g;
        if ((32 & i5) == i5) {
            c.i(sb3, "Right");
        }
        c.i(sb3, "Bottom");
        sb2.append(sb3.toString());
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
