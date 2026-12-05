package in.swiggy.android.dls.compose.addbutton;

import android.view.View;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ItemButtonSize f44140a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f44141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f44142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Haptic f44143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f44144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f44145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f44146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f44147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f44148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f44149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f44150l;

    public l(ItemButtonSize itemButtonSize, int i2, androidx.compose.foundation.interaction.l lVar, View view, Haptic haptic, a aVar, kotlinx.coroutines.d0 d0Var, boolean z, int i3, float f2, int i4, h1 h1Var) {
        this.f44140a = itemButtonSize;
        this.b = i2;
        this.f44141c = lVar;
        this.f44142d = view;
        this.f44143e = haptic;
        this.f44144f = aVar;
        this.f44145g = d0Var;
        this.f44146h = z;
        this.f44147i = i3;
        this.f44148j = f2;
        this.f44149k = i4;
        this.f44150l = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    /* JADX WARN: Code duplicated, block: B:11:0x0051  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:35:0x011c  */
    /* JADX WARN: Code duplicated, block: B:38:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0171  */
    /* JADX WARN: Code duplicated, block: B:40:0x0173  */
    /* JADX WARN: Code duplicated, block: B:43:0x018c  */
    /* JADX WARN: Code duplicated, block: B:46:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x01da  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0226  */
    /* JADX WARN: Code duplicated, block: B:56:0x025d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iHashCode;
        androidx.compose.ui.q qVarI;
        Function0 function0;
        i0 i0Var;
        Function2 function2;
        ItemButtonSize itemButtonSize;
        int iHashCode2;
        int i2;
        boolean z;
        Object objU;
        w0 w0Var;
        Object objU2;
        float f2;
        l lVar;
        w0 w0Var2;
        boolean z2;
        i0 i0Var2;
        l lVar2;
        boolean z3;
        ItemButtonSize itemButtonSize2;
        View view;
        Haptic haptic;
        a aVar;
        kotlinx.coroutines.d0 d0Var;
        boolean zI;
        Object objU3;
        boolean z4;
        Object objU4;
        Object objU5;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var3 = (i0) mVar;
            if (i0Var3.I()) {
                i0Var3.c0();
            } else {
                int i3 = 0;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                i0 i0Var4 = (i0) mVar;
                iHashCode = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                qVarI = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar, qVarI);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var = (i0) mVar;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(mVar, z0VarD, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(mVar, kVarM, function4);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                }
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(mVar, qVarD, function5);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                itemButtonSize = this.f44140a;
                androidx.compose.ui.q qVarG = n2.g(n2.s(qVarI, kotlin.jvm.internal.m.j(mVar, itemButtonSize.getWidth())), kotlin.jvm.internal.m.j(mVar, itemButtonSize.getHeight()));
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, mVar, 48);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(mVar, qVarG);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(mVar, i2VarA, function3);
                androidx.compose.runtime.j.r(mVar, kVarM2, function4);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode2))) {
                    defpackage.w.A(iHashCode2, i0Var, iHashCode2, function2);
                }
                androidx.compose.runtime.j.r(mVar, qVarD2, function5);
                i2 = this.b;
                if (i2 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(qVarI);
                w1 w1VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new in.swiggy.android.dish.dishviewmodels.f0(15);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                androidx.compose.animation.f0 f0VarO = androidx.compose.animation.c0.o(w1VarI, (Function1) objU);
                w1 w1VarI2 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var.j0(1849434622);
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.dish.dishviewmodels.f0(16);
                    i0Var.t0(objU2);
                }
                i0Var.s(false);
                androidx.compose.animation.g0 g0VarR = androidx.compose.animation.c0.r(w1VarI2, (Function1) objU2);
                int i4 = this.f44147i;
                f2 = this.f44148j;
                androidx.compose.animation.o.e(z, qVarB, f0VarO, g0VarR, null, androidx.compose.runtime.internal.g.d(-1216635286, new k(i4, f2, i3), mVar), mVar, 1600902, 16);
                n1.a(mVar, j2.a(qVarI, 1.0f));
                i0Var.j0(-865832600);
                if (i2 < 9999) {
                    if (i2 > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(qVarI);
                    w1 w1VarI3 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    i0Var.j0(1849434622);
                    objU4 = i0Var.U();
                    if (objU4 == w0Var) {
                        objU4 = new com.mixpanel.android.sessionreplay.models.a(22);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.animation.f0 f0VarO2 = androidx.compose.animation.c0.o(w1VarI3, (Function1) objU4);
                    w1 w1VarI4 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    i0Var.j0(1849434622);
                    objU5 = i0Var.U();
                    if (objU5 == w0Var) {
                        objU5 = new com.mixpanel.android.sessionreplay.models.a(22);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    lVar = this;
                    z2 = true;
                    w0Var2 = w0Var;
                    androidx.compose.animation.o.e(z4, qVarB2, f0VarO2, androidx.compose.animation.c0.r(w1VarI4, (Function1) objU5), null, androidx.compose.runtime.internal.g.d(2112072325, new k(lVar.f44149k, f2, 1 == true ? 1 : 0), mVar), mVar, 1600902, 16);
                } else {
                    lVar = this;
                    w0Var2 = w0Var;
                    z2 = true;
                }
                i0Var.s(false);
                i0Var.s(z2);
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.ui.q qVarA = wVar.a(wVar.b(qVarI), androidx.compose.ui.b.f6882e);
                i0Var.j0(1261853751);
                if (i2 == 0) {
                    i0Var.j0(-1224400529);
                    view = lVar.f44142d;
                    boolean zI2 = i0Var.i(view);
                    haptic = lVar.f44143e;
                    boolean zE = zI2 | i0Var.e(haptic.ordinal());
                    aVar = lVar.f44144f;
                    boolean zG = zE | i0Var.g(aVar);
                    d0Var = lVar.f44145g;
                    zI = zG | i0Var.i(d0Var);
                    objU3 = i0Var.U();
                    if (zI || objU3 == w0Var2) {
                        objU3 = new j(view, haptic, aVar, d0Var, lVar.f44150l, 0);
                        i0Var.t0(objU3);
                    }
                    Function0 function1 = (Function0) objU3;
                    i0Var.s(false);
                    i0Var2 = i0Var;
                    z3 = z2;
                    itemButtonSize2 = itemButtonSize;
                    lVar2 = this;
                    qVarI = androidx.compose.foundation.p.i(qVarI, lVar.f44141c, null, false, null, null, function1, 28);
                } else {
                    i0Var2 = i0Var;
                    lVar2 = lVar;
                    z3 = z2;
                    itemButtonSize2 = itemButtonSize;
                }
                i0Var2.s(false);
                n.g(i2, qVarA.then(qVarI), itemButtonSize2, lVar2.f44146h, TextColor.TEXT_COLOR_ADD_BUTTON, mVar, 24576);
                i0Var2.s(z3);
            }
        } else {
            int i5 = 0;
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            i0 i0Var5 = (i0) mVar;
            iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var5.m();
            qVarI = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(mVar, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var = (i0) mVar;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(mVar, z0VarD2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(mVar, kVarM3, function7);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
            } else {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
            }
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(mVar, qVarD3, function8);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            itemButtonSize = this.f44140a;
            androidx.compose.ui.q qVarG2 = n2.g(n2.s(qVarI, kotlin.jvm.internal.m.j(mVar, itemButtonSize.getWidth())), kotlin.jvm.internal.m.j(mVar, itemButtonSize.getHeight()));
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar2, mVar, 48);
            iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(mVar, qVarG2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(mVar, i2VarA2, function6);
            androidx.compose.runtime.j.r(mVar, kVarM4, function7);
            if (i0Var.S) {
                defpackage.w.A(iHashCode2, i0Var, iHashCode2, function2);
            } else {
                defpackage.w.A(iHashCode2, i0Var, iHashCode2, function2);
            }
            androidx.compose.runtime.j.r(mVar, qVarD4, function8);
            i2 = this.b;
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            androidx.compose.ui.q qVarB3 = androidx.compose.ui.draw.n.b(qVarI);
            w1 w1VarI5 = androidx.compose.animation.core.c.i(100, 0, null, 6);
            i0Var.j0(1849434622);
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.dish.dishviewmodels.f0(15);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            androidx.compose.animation.f0 f0VarO3 = androidx.compose.animation.c0.o(w1VarI5, (Function1) objU);
            w1 w1VarI6 = androidx.compose.animation.core.c.i(100, 0, null, 6);
            i0Var.j0(1849434622);
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.dish.dishviewmodels.f0(16);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            androidx.compose.animation.g0 g0VarR2 = androidx.compose.animation.c0.r(w1VarI6, (Function1) objU2);
            int i6 = this.f44147i;
            f2 = this.f44148j;
            androidx.compose.animation.o.e(z, qVarB3, f0VarO3, g0VarR2, null, androidx.compose.runtime.internal.g.d(-1216635286, new k(i6, f2, i5), mVar), mVar, 1600902, 16);
            n1.a(mVar, j2.a(qVarI, 1.0f));
            i0Var.j0(-865832600);
            if (i2 < 9999) {
                if (i2 > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.draw.n.b(qVarI);
                w1 w1VarI7 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var.j0(1849434622);
                objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.animation.f0 f0VarO4 = androidx.compose.animation.c0.o(w1VarI7, (Function1) objU4);
                w1 w1VarI8 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var.j0(1849434622);
                objU5 = i0Var.U();
                if (objU5 == w0Var) {
                    objU5 = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                lVar = this;
                z2 = true;
                w0Var2 = w0Var;
                androidx.compose.animation.o.e(z4, qVarB4, f0VarO4, androidx.compose.animation.c0.r(w1VarI8, (Function1) objU5), null, androidx.compose.runtime.internal.g.d(2112072325, new k(lVar.f44149k, f2, 1 == true ? 1 : 0), mVar), mVar, 1600902, 16);
            } else {
                lVar = this;
                w0Var2 = w0Var;
                z2 = true;
            }
            i0Var.s(false);
            i0Var.s(z2);
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarA2 = wVar2.a(wVar2.b(qVarI), androidx.compose.ui.b.f6882e);
            i0Var.j0(1261853751);
            if (i2 == 0) {
                i0Var.j0(-1224400529);
                view = lVar.f44142d;
                boolean zI3 = i0Var.i(view);
                haptic = lVar.f44143e;
                boolean zE2 = zI3 | i0Var.e(haptic.ordinal());
                aVar = lVar.f44144f;
                boolean zG2 = zE2 | i0Var.g(aVar);
                d0Var = lVar.f44145g;
                zI = zG2 | i0Var.i(d0Var);
                objU3 = i0Var.U();
                if (zI) {
                    objU3 = new j(view, haptic, aVar, d0Var, lVar.f44150l, 0);
                    i0Var.t0(objU3);
                } else {
                    objU3 = new j(view, haptic, aVar, d0Var, lVar.f44150l, 0);
                    i0Var.t0(objU3);
                }
                Function0 function9 = (Function0) objU3;
                i0Var.s(false);
                i0Var2 = i0Var;
                z3 = z2;
                itemButtonSize2 = itemButtonSize;
                lVar2 = this;
                qVarI = androidx.compose.foundation.p.i(qVarI, lVar.f44141c, null, false, null, null, function9, 28);
            } else {
                i0Var2 = i0Var;
                lVar2 = lVar;
                z3 = z2;
                itemButtonSize2 = itemButtonSize;
            }
            i0Var2.s(false);
            n.g(i2, qVarA2.then(qVarI), itemButtonSize2, lVar2.f44146h, TextColor.TEXT_COLOR_ADD_BUTTON, mVar, 24576);
            i0Var2.s(z3);
        }
        return Unit.f87273a;
    }
}
