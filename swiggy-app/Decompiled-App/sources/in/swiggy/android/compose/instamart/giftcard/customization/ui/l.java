package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import in.swiggy.android.compose.screen.host.CornerRadius;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.dls.compose.theme.w;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f33304a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f33305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.h f33306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CornerRadius f33307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.shape.f f33308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f33309g;

    public l(ArrayList arrayList, String str, long j2, in.swiggy.android.dls.imageloading.h hVar, CornerRadius cornerRadius, androidx.compose.foundation.shape.f fVar, Function1 function1) {
        this.f33304a = arrayList;
        this.b = str;
        this.f33305c = j2;
        this.f33306d = hVar;
        this.f33307e = cornerRadius;
        this.f33308f = fVar;
        this.f33309g = function1;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        q qVarP;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            ThemeMap themeMap = (ThemeMap) this.f33304a.get(iIntValue);
            i0Var.j0(-1608789610);
            boolean zE = Intrinsics.e(themeMap.f34605a, this.b);
            String str = themeMap.f34606c;
            if (StringsKt.T(str)) {
                str = themeMap.b;
            }
            i0Var.j0(-1463270695);
            boolean zT = StringsKt.T(str);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            long j2 = this.f33305c;
            if (zT) {
                i0Var.s(false);
                str = "";
            } else {
                in.swiggy.android.dls.imageloading.h hVar = this.f33306d;
                if (hVar == null) {
                    i0Var.s(false);
                } else {
                    androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    boolean zG = i0Var.g(str) | i0Var.f(j2) | i0Var.g(dVar2);
                    Object objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = hVar.b(kotlin.math.c.b(dVar2.l0() * androidx.compose.ui.unit.i.a(j2)), kotlin.math.c.b(dVar2.l0() * androidx.compose.ui.unit.i.b(j2)), str);
                        i0Var.t0(objU);
                    }
                    str = (String) objU;
                    i0Var.s(false);
                }
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (zE) {
                i0Var.j0(-1608546633);
                k0 k0Var = n2.f3606a;
                q qVarP2 = n2.p(nVar, androidx.compose.ui.unit.i.b(j2), androidx.compose.ui.unit.i.a(j2));
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jI = wVar.I();
                CornerRadius cornerRadius = this.f33307e;
                qVarP = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.f(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.f(qVarP2, 1.0f, jI, n.s(cornerRadius, 4.0f)), 2.0f), 2.0f, a0.f7009e, n.s(cornerRadius, 2.0f)), 2.0f);
                i0Var.s(false);
            } else {
                i0Var.j0(-1607939033);
                i0Var.s(false);
                k0 k0Var2 = n2.f3606a;
                qVarP = n2.p(nVar, androidx.compose.ui.unit.i.b(j2), androidx.compose.ui.unit.i.a(j2));
            }
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarP);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str2 = themeMap.f34605a;
            k0 k0Var3 = n2.f3607c;
            androidx.compose.foundation.shape.f fVar = this.f33308f;
            q qVarA = androidx.compose.ui.draw.n.a(k0Var3, fVar);
            i0Var.j0(468356887);
            w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.foundation.p.f(qVarA, 1.0f, wVar2.m1(), fVar), a0.f7008d, androidx.compose.ui.graphics.i0.b);
            Function1 function1 = this.f33309g;
            boolean zG2 = i0Var.g(function1) | i0Var.i(themeMap);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.address.requestAddress.ui.g(2, function1, themeMap);
                i0Var.t0(objU2);
            }
            coil.compose.l.a(str, str2, androidx.compose.foundation.p.k(qVarD2, false, null, null, null, (Function0) objU2, 15), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572864, 952);
            i0Var.s(true);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
