package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3540a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3541c = androidx.compose.runtime.t.p(androidx.core.graphics.c.f9750e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3542d = androidx.compose.runtime.t.p(Boolean.TRUE);

    public b(int i2, String str) {
        this.f3540a = i2;
        this.b = str;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int a(androidx.compose.ui.unit.d dVar) {
        return e().b;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int b(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        return e().f9752c;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int c(androidx.compose.ui.unit.d dVar) {
        return e().f9753d;
    }

    @Override // androidx.compose.foundation.layout.x2
    public final int d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        return e().f9751a;
    }

    public final androidx.core.graphics.c e() {
        return (androidx.core.graphics.c) ((androidx.compose.runtime.w2) this.f3541c).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f3540a == ((b) obj).f3540a;
        }
        return false;
    }

    public final void f(boolean z) {
        ((androidx.compose.runtime.w2) this.f3542d).setValue(Boolean.valueOf(z));
    }

    public final void g(androidx.core.view.k2 k2Var, int i2) {
        int i3 = this.f3540a;
        if (i2 == 0 || (i2 & i3) != 0) {
            ((androidx.compose.runtime.w2) this.f3541c).setValue(k2Var.f9964a.g(i3));
            f(k2Var.f9964a.q(i3));
        }
    }

    public final int hashCode() {
        return this.f3540a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append('(');
        sb.append(e().f9751a);
        sb.append(", ");
        sb.append(e().b);
        sb.append(", ");
        sb.append(e().f9752c);
        sb.append(", ");
        return defpackage.w.o(sb, e().f9753d, ')');
    }
}
