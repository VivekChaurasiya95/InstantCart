package androidx.compose.ui.text;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f8715a;
    public final androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutDirection f8716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.ktor.client.plugins.api.c f8717d = new io.ktor.client.plugins.api.c(4);

    public z0(androidx.compose.ui.text.font.h hVar, androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        this.f8715a = hVar;
        this.b = dVar;
        this.f8716c = layoutDirection;
    }

    public static x0 a(z0 z0Var, String str, b1 b1Var, int i2, int i3, long j2, androidx.compose.ui.unit.e eVar, int i4) {
        int i5 = (i4 & 4) != 0 ? 1 : i2;
        boolean z = (i4 & 8) != 0;
        int i6 = (i4 & 16) != 0 ? Integer.MAX_VALUE : i3;
        long jB = (i4 & 32) != 0 ? androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15) : j2;
        LayoutDirection layoutDirection = z0Var.f8716c;
        androidx.compose.ui.unit.d dVar = (i4 & 128) != 0 ? z0Var.b : eVar;
        androidx.compose.ui.text.font.h hVar = z0Var.f8715a;
        z0Var.getClass();
        return b(z0Var, new h(str), b1Var, i5, z, i6, jB, layoutDirection, dVar, hVar, 32);
    }

    public static x0 b(z0 z0Var, h hVar, b1 b1Var, int i2, boolean z, int i3, long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.font.h hVar2, int i4) {
        x0 x0Var;
        boolean z2 = (i4 & 8) != 0 ? true : z;
        EmptyList emptyList = EmptyList.f87280a;
        LayoutDirection layoutDirection2 = (i4 & 128) != 0 ? z0Var.f8716c : layoutDirection;
        androidx.compose.ui.unit.d dVar2 = (i4 & 256) != 0 ? z0Var.b : dVar;
        androidx.compose.ui.text.font.h hVar3 = (i4 & 512) != 0 ? z0Var.f8715a : hVar2;
        io.ktor.client.plugins.api.c cVar = z0Var.f8717d;
        androidx.compose.ui.text.font.h hVar4 = hVar3;
        w0 w0Var = new w0(hVar, b1Var, emptyList, i3, z2, i2, dVar2, layoutDirection2, hVar4, j2);
        boolean z3 = z2;
        x0 x0Var2 = null;
        if (cVar != null) {
            n nVar = new n(w0Var);
            androidx.collection.w wVar = (androidx.collection.w) cVar.b;
            if (wVar != null) {
                x0Var = (x0) wVar.get(nVar);
            } else if (Intrinsics.e((n) cVar.f85983c, nVar)) {
                x0Var = (x0) cVar.f85984d;
            }
            if (x0Var != null && !x0Var.b.f8693a.a()) {
                x0Var2 = x0Var;
            }
        }
        if (x0Var2 != null) {
            x xVar = x0Var2.b;
            return new x0(w0Var, xVar, androidx.compose.ui.unit.c.d(j2, (((long) ((int) Math.ceil(xVar.f8696e))) & 4294967295L) | (((long) ((int) Math.ceil(xVar.f8695d))) << 32)));
        }
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b(hVar, com.facebook.appevents.c.S(b1Var, layoutDirection2), emptyList, dVar2, hVar4);
        int iK = androidx.compose.ui.unit.b.k(j2);
        int i5 = ((z3 || i2 == 2 || i2 == 4 || i2 == 5) && androidx.compose.ui.unit.b.e(j2)) ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE;
        int i6 = (z3 || !(i2 == 2 || i2 == 4 || i2 == 5)) ? i3 : 1;
        if (iK != i5) {
            i5 = kotlin.ranges.r.d((int) Math.ceil(bVar.b()), iK, i5);
        }
        x xVar2 = new x(bVar, com.facebook.appevents.f.r(0, i5, 0, androidx.compose.ui.unit.b.h(j2)), i6, i2);
        x0 x0Var3 = new x0(w0Var, xVar2, androidx.compose.ui.unit.c.d(j2, (((long) ((int) Math.ceil(xVar2.f8696e))) & 4294967295L) | (((long) ((int) Math.ceil(xVar2.f8695d))) << 32)));
        if (cVar != null) {
            androidx.collection.w wVar2 = (androidx.collection.w) cVar.b;
            if (wVar2 != null) {
                wVar2.put(new n(w0Var), x0Var3);
                return x0Var3;
            }
            cVar.f85983c = new n(w0Var);
            cVar.f85984d = x0Var3;
        }
        return x0Var3;
    }
}
