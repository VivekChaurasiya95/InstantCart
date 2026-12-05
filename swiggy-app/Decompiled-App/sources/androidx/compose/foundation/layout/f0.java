package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.e f3562i;

    public f0(androidx.compose.ui.e eVar) {
        this.f3562i = eVar;
    }

    @Override // androidx.compose.foundation.layout.k
    public final int e(int i2, int i3, LayoutDirection layoutDirection, androidx.compose.ui.layout.t1 t1Var, int i4) {
        return this.f3562i.a(i3, i2, layoutDirection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && Intrinsics.e(this.f3562i, ((f0) obj).f3562i);
    }

    public final int hashCode() {
        return Float.hashCode(this.f3562i.f6936a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f3562i + ')';
    }
}
