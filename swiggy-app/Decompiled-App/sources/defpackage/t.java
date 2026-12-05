package defpackage;

import androidx.compose.animation.p;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.y;
import androidx.compose.material.f0;
import androidx.compose.material.pullrefresh.d;
import androidx.compose.material.pullrefresh.g;
import androidx.compose.material.t2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.ui.b;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import com.facebook.appevents.codeless.i;
import com.google.android.gms.dynamite.f;
import in.swiggy.android.widget.grid.open.item.v4.compose.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91092a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f91093c;

    public /* synthetic */ t(Float f2, long j2) {
        this.f91092a = 3;
        this.f91093c = f2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f91092a;
        n nVar = n.b;
        Object obj4 = this.f91093c;
        switch (i2) {
            case 0:
                String str = (String) obj4;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b1 b1Var = f.q0(i0Var).x;
                    i0Var.j0(-1187623243);
                    i0Var.s(false);
                    b1 b1VarB = b1.b(b1Var, this.b, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                    f.p0(i0Var).getClass();
                    f.p0(i0Var).getClass();
                    f.p0(i0Var).getClass();
                    i0Var.j0(-1187611821);
                    f.p0(i0Var).getClass();
                    i0Var.s(false);
                    i.a(str, k.n(nVar, 16.0f, 12.0f, 12.0f, 12.0f), b1VarB, 0, null, 0, false, i0Var, 0, 248);
                    i0Var.j0(1838800160);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                g gVar = (g) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar2).h(zBooleanValue) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k0 k0Var = n2.f3607c;
                    z0 z0VarD = r.d(b.f6882e, false);
                    int iJ = androidx.compose.runtime.t.j(i0Var2);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = j.d(i0Var2, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                        w.A(iJ, i0Var2, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    float f2 = d.b;
                    float f3 = d.f5838c;
                    float f4 = (f2 + f3) * 2.0f;
                    long j2 = this.b;
                    if (zBooleanValue) {
                        i0Var2.j0(-1916589279);
                        t2.a(n2.o(nVar, f4), j2, f3, 0L, 0, i0Var2, 390, 24);
                        i0Var2 = i0Var2;
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(-1916362142);
                        d.a(gVar, j2, n2.o(nVar, f4), i0Var2, 384);
                        i0Var2.s(false);
                    }
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                m mVar3 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                f0.c(n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 324.0f, 1, n2.s(nVar, 310.0f)), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(mVar3, in.swiggy.android.commonsui.ui.g.dimen_16dp)), this.b, null, kotlin.jvm.internal.m.j(mVar3, in.swiggy.android.commonsui.ui.g.dimen_8dp), androidx.compose.runtime.internal.g.d(-1287743549, new in.swiggy.android.composer.feature.onboarding.compose.otp.f((y2) obj4), mVar3), mVar3, 1573254, 24);
                break;
            default:
                Float f5 = (Float) obj4;
                y yVar = (y) obj;
                m mVar4 = (m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((i0) mVar4).g(yVar) ? 4 : 2;
                }
                i0 i0Var3 = (i0) mVar4;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    q qVarO = n2.o(n1.g(nVar, (f5.floatValue() * yVar.d()) - 6.0f, 1.0f), 12.0f);
                    long j3 = this.b;
                    boolean zF = i0Var3.f(j3);
                    Object objU = i0Var3.U();
                    if (zF || objU == l.f6605a) {
                        objU = new o(j3, 2);
                        i0Var3.t0(objU);
                    }
                    n1.a(i0Var3, h.a(qVarO, (Function1) objU));
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ t(long j2, Object obj, int i2) {
        this.f91092a = i2;
        this.b = j2;
        this.f91093c = obj;
    }
}
