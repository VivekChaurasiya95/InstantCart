package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.f f3569i;

    public g0(androidx.compose.ui.f fVar) {
        this.f3569i = fVar;
    }

    @Override // androidx.compose.foundation.layout.k
    public final int e(int i2, int i3, LayoutDirection layoutDirection, androidx.compose.ui.layout.t1 t1Var, int i4) {
        return this.f3569i.a(i3, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && Intrinsics.e(this.f3569i, ((g0) obj).f3569i);
    }

    public final int hashCode() {
        return Float.hashCode(this.f3569i.f6937a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f3569i + ')';
    }
}
