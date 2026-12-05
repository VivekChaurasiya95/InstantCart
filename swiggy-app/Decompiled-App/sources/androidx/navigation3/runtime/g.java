package androidx.navigation3.runtime;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11133a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f11134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f11135d;

    public g(Object obj, Object obj2, Map map, androidx.compose.runtime.internal.f fVar) {
        this.f11133a = obj;
        this.b = obj2;
        this.f11134c = map;
        this.f11135d = fVar;
    }

    public final void a(m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(295512821);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            this.f11135d.invoke(this.f11133a, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(this, i2, i4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f11133a, gVar.f11133a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f11134c, gVar.f11134c) && this.f11135d == gVar.f11135d;
    }

    public final int hashCode() {
        return (this.f11135d.hashCode() * 31) + (this.f11134c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.f11133a.hashCode() * 31);
    }

    public final String toString() {
        return "NavEntry(key=" + this.f11133a + ", contentKey=" + this.b + ", metadata=" + this.f11134c + ", content=" + this.f11135d + ')';
    }

    public g(g gVar, androidx.compose.runtime.internal.f fVar) {
        this(gVar.f11133a, gVar.b, gVar.f11134c, fVar);
    }
}
