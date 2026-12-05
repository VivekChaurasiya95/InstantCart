package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u2 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3658a;
    public final androidx.compose.runtime.h1 b;

    public u2(k1 k1Var, String str) {
        this.f3658a = str;
        this.b = androidx.compose.runtime.t.p(k1Var);
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int a(androidx.compose.ui.unit.d dVar) {
        return e().b;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int b(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        return e().f3595c;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int c(androidx.compose.ui.unit.d dVar) {
        return e().f3596d;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        return e().f3594a;
    }

    public final k1 e() {
        return (k1) ((androidx.compose.runtime.w2) this.b).getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u2) {
            return Intrinsics.e(e(), ((u2) obj).e());
        }
        return false;
    }

    public final void f(k1 k1Var) {
        ((androidx.compose.runtime.w2) this.b).setValue(k1Var);
    }

    public final int hashCode() {
        return this.f3658a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3658a);
        sb.append("(left=");
        sb.append(e().f3594a);
        sb.append(", top=");
        sb.append(e().b);
        sb.append(", right=");
        sb.append(e().f3595c);
        sb.append(", bottom=");
        return defpackage.w.o(sb, e().f3596d, ')');
    }
}
