package androidx.compose.foundation.text.selection;

import androidx.compose.material.s2;
import androidx.compose.ui.layout.t1;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5159a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5160c;

    public /* synthetic */ h(Object obj, boolean z, int i2) {
        this.f5159a = i2;
        this.f5160c = obj;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f5159a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 0;
        Object obj4 = this.f5160c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj4;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(-196777734);
                long j2 = ((c1) i0Var.k(d1.f5144a)).f5135a;
                boolean zF = i0Var.f(j2) | i0Var.g(function0) | i0Var.h(z);
                Object objU = i0Var.U();
                if (zF || objU == w0Var) {
                    objU = new i(j2, function0, z);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(qVar, (Function1) objU);
                i0Var.s(false);
                return qVarB;
            case 1:
                com.swiggy.android.dw.renderer.compose.theme.typography.a aVar = (com.swiggy.android.dw.renderer.compose.theme.typography.a) obj4;
                androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj;
                androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) obj2;
                androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj3;
                b1Var.getClass();
                y0Var.getClass();
                int iS = b1Var.S(aVar.b - aVar.f25524a);
                if (!z) {
                    f2 = aVar.f25527e;
                }
                int iS2 = b1Var.S((aVar.f25525c - aVar.f25526d) + f2);
                long j3 = bVar.f8722a;
                t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j3, 0, 0, 0, 0, 11));
                int iD = kotlin.ranges.r.d(t1VarR.b + iS + iS2, androidx.compose.ui.unit.b.j(j3), androidx.compose.ui.unit.b.h(j3));
                androidx.compose.ui.layout.s sVar = androidx.compose.ui.layout.b.f7615a;
                int iG0 = t1VarR.g0(sVar);
                androidx.compose.ui.layout.s sVar2 = androidx.compose.ui.layout.b.b;
                int iG1 = t1VarR.g0(sVar2);
                MapBuilder mapBuilder = new MapBuilder();
                if (iG0 != Integer.MIN_VALUE) {
                    mapBuilder.put(sVar, Integer.valueOf(iG0 + iS));
                }
                if (iG1 != Integer.MIN_VALUE) {
                    mapBuilder.put(sVar2, Integer.valueOf(iG1 + iS));
                }
                return b1Var.c0(t1VarR.f7711a, iD, mapBuilder.b(), new s2(iS, 1, t1VarR));
            case 2:
                androidx.compose.animation.core.i iVar = (androidx.compose.animation.core.i) obj4;
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                qVar2.getClass();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var2.j0(1403459711);
                if (z) {
                    f2 = 8.0f;
                }
                androidx.compose.ui.q qVarThen = qVar2.then(androidx.compose.ui.draw.a.a(qVar2, ((androidx.compose.ui.unit.g) androidx.compose.animation.core.e.a(f2, iVar, "blurAnimation", i0Var2, 384, 8).getValue()).f8729a));
                i0Var2.s(false);
                return qVarThen;
            default:
                in.swiggy.address.v5.actionHandler.a aVar2 = (in.swiggy.address.v5.actionHandler.a) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(3);
                    boolean zI = i0Var3.i(aVar2);
                    Object objU2 = i0Var3.U();
                    if (zI || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.v5.ui.map.d(aVar2, i3);
                        i0Var3.t0(objU2);
                    }
                    in.swiggy.address.v5.ui.map.c.f(48, i0Var3, androidx.compose.foundation.selection.c.b(z, kVar, (Function0) objU2), "Select from Map", z);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ h(boolean z, Object obj, int i2) {
        this.f5159a = i2;
        this.b = z;
        this.f5160c = obj;
    }
}
