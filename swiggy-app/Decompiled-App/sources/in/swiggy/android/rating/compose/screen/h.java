package in.swiggy.android.rating.compose.screen;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.q;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62395a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f62397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f62398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f62399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f62400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f62401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f62402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f62403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y2 f62404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ y2 f62405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y2 f62406m;

    public /* synthetic */ h(y2 y2Var, y2 y2Var2, y2 y2Var3, y2 y2Var4, y2 y2Var5, y2 y2Var6, in.swiggy.android.composer.feature.deliveryInstructions.data.f fVar, Function0 function0, Function1 function1, Function2 function2, Function0 function3, ThemeType themeType, int i2) {
        this.f62395a = 2;
        this.f62399f = y2Var;
        this.f62401h = y2Var2;
        this.f62404k = y2Var3;
        this.f62405l = y2Var4;
        this.f62406m = y2Var5;
        this.b = y2Var6;
        this.f62396c = fVar;
        this.f62400g = function0;
        this.f62397d = function1;
        this.f62398e = function2;
        this.f62402i = function3;
        this.f62403j = themeType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f62395a;
        Object obj3 = this.f62403j;
        Object obj4 = this.f62398e;
        Object obj5 = this.f62397d;
        Object obj6 = this.f62396c;
        Object obj7 = this.b;
        switch (i2) {
            case 0:
                p pVar = (p) obj7;
                String str = (String) obj6;
                androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) obj5;
                f2 f2Var = (f2) obj4;
                d0 d0Var = (d0) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-1252828699, new h(pVar, str, jVar, f2Var, this.f62399f, this.f62400g, this.f62401h, this.f62402i, d0Var, this.f62404k, this.f62405l, this.f62406m, 1), i0Var), i0Var, 48, 1);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                p pVar2 = (p) obj7;
                String str2 = (String) obj6;
                androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) obj5;
                f2 f2Var2 = (f2) obj4;
                d0 d0Var2 = (d0) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.perfmetrics.i.a(pVar2.w, pVar2.x, (String) this.f62399f.getValue(), str2, null, i0Var2, 0, 16);
                    k0 k0Var = n2.f3607c;
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    q qVarD = androidx.compose.foundation.p.d(k0Var, wVar.r0(), androidx.compose.ui.graphics.i0.b);
                    Unit unit = Unit.f87273a;
                    boolean zI = i0Var2.i(jVar2) | i0Var2.g(f2Var2);
                    Object objU = i0Var2.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.compose.instamart.giftcard.customization.ui.k(1, jVar2, f2Var2);
                        i0Var2.t0(objU);
                    }
                    q qVarA = f0.a(qVarD, unit, (PointerInputEventHandler) objU);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
                    i.d((c) this.f62401h.getValue(), this.f62400g, null, i0Var2, 0);
                    r1 r1Var = new r1(1.0f, true);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var2, r1Var);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                    m mVar3 = (m) this.f62404k.getValue();
                    if (Intrinsics.e(mVar3, l.f62410a)) {
                        i0Var2.j0(799121855);
                        e.a(null, i0Var2, 0);
                        i0Var2.s(false);
                    } else if (Intrinsics.e(mVar3, k.f62409a)) {
                        i0Var2.j0(799124441);
                        b.b(((in.swiggy.android.viewmodelfactoryutils.error.j) pVar2.L.getF87262a()).c(), pVar2.v, null, i0Var2, 0);
                        i0Var2.s(false);
                    } else {
                        if (!Intrinsics.e(mVar3, j.f62408a)) {
                            throw defpackage.w.y(799120145, i0Var2, false);
                        }
                        i0Var2.j0(799132895);
                        i.a((kotlinx.collections.immutable.b) this.f62405l.getValue(), ((Boolean) this.f62406m.getValue()).booleanValue(), this.f62402i, d0Var2, null, i0Var2, 0);
                        i0Var2.s(false);
                    }
                    i0Var2.s(true);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.deliveryInstructions.ui.a.a(this.f62399f, this.f62401h, this.f62404k, this.f62405l, this.f62406m, (y2) obj7, (in.swiggy.android.composer.feature.deliveryInstructions.data.f) obj6, this.f62400g, (Function1) obj5, (Function2) obj4, this.f62402i, (ThemeType) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ h(p pVar, String str, androidx.compose.ui.focus.j jVar, f2 f2Var, y2 y2Var, Function0 function0, y2 y2Var2, Function0 function1, d0 d0Var, y2 y2Var3, y2 y2Var4, y2 y2Var5, int i2) {
        this.f62395a = i2;
        this.b = pVar;
        this.f62396c = str;
        this.f62397d = jVar;
        this.f62398e = f2Var;
        this.f62399f = y2Var;
        this.f62400g = function0;
        this.f62401h = y2Var2;
        this.f62402i = function1;
        this.f62403j = d0Var;
        this.f62404k = y2Var3;
        this.f62405l = y2Var4;
        this.f62406m = y2Var5;
    }
}
