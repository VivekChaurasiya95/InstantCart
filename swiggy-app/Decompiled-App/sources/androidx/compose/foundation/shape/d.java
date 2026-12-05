package androidx.compose.foundation.shape;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.p;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.contextmenu.e f4509a;

    public d(androidx.compose.foundation.contextmenu.e eVar) {
        this.f4509a = eVar;
    }

    @Override // androidx.compose.ui.graphics.z0
    public final i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        l lVarA = p.a();
        this.f4509a.invoke(lVarA, new androidx.compose.ui.geometry.e(j2), layoutDirection);
        lVarA.e();
        return new o0(lVarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return (dVar != null ? dVar.f4509a : null) == this.f4509a;
    }

    public final int hashCode() {
        return this.f4509a.hashCode();
    }
}
