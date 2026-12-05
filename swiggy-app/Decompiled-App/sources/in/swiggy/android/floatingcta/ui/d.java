package in.swiggy.android.floatingcta.ui;

import android.content.Context;
import androidx.compose.animation.c0;
import androidx.compose.animation.o;
import androidx.compose.animation.p;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.f0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.y;
import com.facebook.internal.x;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final void a(final in.swiggy.android.floatingcta.g gVar, q qVar, m mVar, final int i2, final int i3) {
        q qVar2;
        int i4;
        final q qVar3;
        y1 y1VarW;
        Function2 function2;
        int i5;
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1065692528);
        int i6 = i2 | (i0Var.i(gVar) ? 4 : 2);
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 = i6 | 48;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i6 | (i0Var.g(qVar2) ? 32 : 16);
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            n nVar = n.b;
            q qVar4 = i7 != 0 ? nVar : qVar2;
            q0 q0Var = gVar.f50733e;
            in.swiggy.android.floatingcta.d dVar = gVar.f50732d;
            h1 h1VarD = t.d(q0Var, i0Var, 0);
            h1 h1VarD2 = t.d(dVar.f50723i, i0Var, 0);
            h1 h1VarD3 = t.d(dVar.f50721g, i0Var, 0);
            Boolean bool = (Boolean) h1VarD3.getValue();
            bool.getClass();
            boolean zG = i0Var.g(h1VarD3) | i0Var.i(gVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            final int i8 = 1;
            if (zG || objU == w0Var) {
                objU = new FloatingCtaContentKt$FloatingCtaContent$1$1(gVar, h1VarD3, null);
                i0Var.t0(objU);
            }
            j.g(i0Var, bool, (Function2) objU);
            if (((Boolean) h1VarD.getValue()).booleanValue() && ((Boolean) h1VarD2.getValue()).booleanValue() && !((Boolean) h1VarD3.getValue()).booleanValue()) {
                h1 h1VarD4 = t.d(gVar.f50734f, i0Var, 0);
                h1 h1VarD5 = t.d(dVar.f50722h, i0Var, 0);
                h1 h1VarD6 = t.d(dVar.f50718d, i0Var, 0);
                h1 h1VarD7 = t.d(dVar.f50720f, i0Var, 0);
                final h1 h1VarD8 = t.d(gVar.u, i0Var, 0);
                h1 h1VarD9 = t.d(gVar.v, i0Var, 0);
                final androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                boolean zG2 = i0Var.g(dVar2);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = t.h(new Function0() { // from class: in.swiggy.android.floatingcta.ui.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new androidx.compose.ui.unit.g(dVar2.n0(((Number) h1VarD8.getValue()).intValue()));
                        }
                    });
                    i0Var.t0(objU2);
                }
                y2 y2Var = (y2) objU2;
                int iS = dVar2.S(16.0f);
                int i9 = i4;
                boolean zE = i0Var.e(((Number) h1VarD9.getValue()).intValue()) | i0Var.g(dVar2) | i0Var.e(((Number) h1VarD5.getValue()).intValue()) | i0Var.e(((Number) h1VarD6.getValue()).intValue()) | i0Var.e(((Number) h1VarD7.getValue()).intValue()) | i0Var.e(iS);
                Object objU3 = i0Var.U();
                if (zE || objU3 == w0Var) {
                    int iIntValue = ((Number) h1VarD5.getValue()).intValue();
                    int iIntValue2 = ((Number) h1VarD6.getValue()).intValue();
                    int iIntValue3 = ((Number) h1VarD7.getValue()).intValue();
                    int iIntValue4 = ((Number) h1VarD9.getValue()).intValue();
                    if (iIntValue4 < 0) {
                        iIntValue4 = 0;
                    }
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    int i10 = iIntValue + (iIntValue2 <= 0 ? iIntValue4 : 0);
                    if (iIntValue3 > 0) {
                        if (iS < 0) {
                            iS = 0;
                        }
                        i5 = iIntValue3 + iS;
                    } else {
                        i5 = 0;
                    }
                    objU3 = new androidx.compose.ui.unit.g(dVar2.n0(Math.max(iIntValue4, Math.max(i10, i5))));
                    i0Var.t0(objU3);
                }
                y2 y2VarA = androidx.compose.animation.core.e.a(((androidx.compose.ui.unit.g) objU3).f8729a, androidx.compose.animation.core.c.i((((Number) h1VarD5.getValue()).intValue() > 0 || ((Number) h1VarD7.getValue()).intValue() > 0) ? 200 : 260, 0, null, 6), null, i0Var, 0, 12);
                k0 k0Var = n2.f3607c;
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                final int i11 = 0;
                o.d(((Boolean) h1VarD4.getValue()).booleanValue(), null, c0.e(androidx.compose.animation.core.c.i(280, 0, null, 6), 2), c0.f(androidx.compose.animation.core.c.i(280, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(48945646, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.floatingcta.ui.c
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int i12 = i11;
                        in.swiggy.android.floatingcta.g gVar2 = gVar;
                        p pVar = (p) obj;
                        m mVar2 = (m) obj2;
                        ((Integer) obj3).getClass();
                        switch (i12) {
                            case 0:
                                pVar.getClass();
                                q qVarD2 = androidx.compose.foundation.p.d(n2.f3607c, a0.c(0.56f, a0.b, 14), androidx.compose.ui.graphics.i0.b);
                                i0 i0Var2 = (i0) mVar2;
                                Object objU4 = i0Var2.U();
                                if (objU4 == l.f6605a) {
                                    objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                                }
                                r.a(androidx.compose.foundation.p.i(qVarD2, (androidx.compose.foundation.interaction.l) objU4, null, false, null, null, gVar2.H, 28), i0Var2, 0);
                                break;
                            default:
                                pVar.getClass();
                                d.b(gVar2, null, mVar2, 0);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 200064, 18);
                boolean zBooleanValue = ((Boolean) h1VarD4.getValue()).booleanValue();
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6886i;
                w wVar = w.f3660a;
                b0.d(gVar, zBooleanValue, androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar2).then(qVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) y2Var.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, 3), i0Var, i9 & 14);
                o.d(!((Boolean) h1VarD4.getValue()).booleanValue(), androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar2).then(qVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) y2Var.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, 3), c0.e(androidx.compose.animation.core.c.i(140, 0, null, 6), 2), c0.f(androidx.compose.animation.core.c.i(140, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(-491716059, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.floatingcta.ui.c
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int i12 = i8;
                        in.swiggy.android.floatingcta.g gVar3 = gVar;
                        p pVar = (p) obj;
                        m mVar2 = (m) obj2;
                        ((Integer) obj3).getClass();
                        switch (i12) {
                            case 0:
                                pVar.getClass();
                                q qVarD2 = androidx.compose.foundation.p.d(n2.f3607c, a0.c(0.56f, a0.b, 14), androidx.compose.ui.graphics.i0.b);
                                i0 i0Var2 = (i0) mVar2;
                                Object objU4 = i0Var2.U();
                                if (objU4 == l.f6605a) {
                                    objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                                }
                                r.a(androidx.compose.foundation.p.i(qVarD2, (androidx.compose.foundation.interaction.l) objU4, null, false, null, null, gVar3.H, 28), i0Var2, 0);
                                break;
                            default:
                                pVar.getClass();
                                d.b(gVar3, null, mVar2, 0);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 200064, 16);
                i0Var.s(true);
                qVar3 = qVar4;
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i12 = 0;
                final q qVar5 = qVar4;
                function2 = new Function2() { // from class: in.swiggy.android.floatingcta.ui.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i13 = i12;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i13) {
                            case 0:
                                d.a(gVar, qVar5, mVar2, j.t(i2 | 1), i3);
                                break;
                            default:
                                d.a(gVar, qVar5, mVar2, j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        qVar3 = qVar2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i13 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.floatingcta.ui.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i14 = i13;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i14) {
                        case 0:
                            d.a(gVar, qVar3, mVar2, j.t(i2 | 1), i3);
                            break;
                        default:
                            d.a(gVar, qVar3, mVar2, j.t(i2 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void b(final in.swiggy.android.floatingcta.g gVar, q qVar, m mVar, int i2) {
        in.swiggy.android.floatingcta.g gVar2;
        i0 i0Var;
        q qVar2;
        a0 a0VarM;
        gVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-203965324);
        int i3 = (i0Var2.i(gVar) ? 4 : 2) | i2 | 48;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            final h1 h1VarD = t.d(gVar.f50736h, i0Var2, 0);
            final h1 h1VarD2 = t.d(gVar.f50735g, i0Var2, 0);
            final h1 h1VarD3 = t.d(gVar.f50737i, i0Var2, 0);
            final h1 h1VarD4 = t.d(gVar.f50738j, i0Var2, 0);
            final h1 h1VarD5 = t.d(gVar.f50739k, i0Var2, 0);
            final h1 h1VarD6 = t.d(gVar.f50740l, i0Var2, 0);
            final h1 h1VarD7 = t.d(gVar.f50741m, i0Var2, 0);
            h1 h1VarD8 = t.d(gVar.o, i0Var2, 0);
            h1 h1VarD9 = t.d(gVar.p, i0Var2, 0);
            h1 h1VarD10 = t.d(gVar.q, i0Var2, 0);
            h1 h1VarD11 = t.d(gVar.r, i0Var2, 0);
            final h1 h1VarD12 = t.d(gVar.s, i0Var2, 0);
            final h1 h1VarD13 = t.d(gVar.t, i0Var2, 0);
            h1 h1VarD14 = t.d(gVar.x, i0Var2, 0);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var2.g((String) h1VarD11.getValue());
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                String str = (String) h1VarD11.getValue();
                objU = com.google.android.gms.internal.ads.a.c((str == null || (a0VarM = in.swiggy.android.discovery.b.M(context, str)) == null) ? a0.b : a0VarM.f7017a, i0Var2);
            }
            long j2 = ((a0) objU).f7017a;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) h1VarD14.getValue()).booleanValue() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, androidx.compose.animation.core.a0.f2462a, 2), null, null, i0Var2, 0, 28);
            float fU = in.swiggy.android.discovery.b.U(i0Var2, ((Number) h1VarD8.getValue()).intValue());
            float fU2 = in.swiggy.android.discovery.b.U(i0Var2, ((Number) h1VarD9.getValue()).intValue());
            n nVar = n.b;
            q qVarP = n2.p(nVar, fU, fU2);
            boolean zG2 = i0Var2.g(y2VarB);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new defpackage.r(y2VarB, 13);
                i0Var2.t0(objU2);
            }
            q qVarH = androidx.compose.ui.graphics.i0.h(qVarP, (Function1) objU2);
            boolean zG3 = i0Var2.g(h1VarD2) | i0Var2.g(h1VarD);
            Object objU3 = i0Var2.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new Function1() { // from class: in.swiggy.android.floatingcta.ui.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        b0Var.getClass();
                        String str2 = (String) h1VarD2.getValue();
                        if (str2 == null) {
                            str2 = (String) h1VarD.getValue();
                        }
                        y.h(b0Var, str2);
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU3);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU3);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(in.swiggy.android.discovery.b.U(i0Var2, ((Number) h1VarD10.getValue()).intValue()));
            i0Var = i0Var2;
            qVar2 = nVar;
            Function2 function2 = new Function2() { // from class: in.swiggy.android.floatingcta.ui.h
                /* JADX WARN: Code duplicated, block: B:24:0x0102  */
                /* JADX WARN: Code duplicated, block: B:26:0x010e  */
                /* JADX WARN: Code duplicated, block: B:28:0x0118  */
                /* JADX WARN: Code duplicated, block: B:31:0x0130  */
                /* JADX WARN: Code duplicated, block: B:34:0x0163  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    y2 y2Var;
                    boolean zI;
                    Object objU4;
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        k0 k0Var = n2.f3607c;
                        Object objU5 = i0Var3.U();
                        w0 w0Var2 = l.f6605a;
                        if (objU5 == w0Var2) {
                            objU5 = androidx.camera.camera2.internal.l.e(i0Var3);
                        }
                        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU5;
                        in.swiggy.android.floatingcta.g gVar3 = gVar;
                        q qVarK = androidx.compose.foundation.p.k(k0Var, false, null, null, lVar, gVar3.G, 7);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var3, 54);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        k kVarM = i0Var3.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var3, qVarK);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function0);
                        } else {
                            i0Var3.w0();
                        }
                        j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                        j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                        j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                        y2 y2Var2 = h1VarD6;
                        boolean zBooleanValue = ((Boolean) y2Var2.getValue()).booleanValue();
                        y2 y2Var3 = h1VarD12;
                        n nVar2 = n.b;
                        if (zBooleanValue) {
                            y2 y2Var4 = h1VarD3;
                            if (((String) y2Var4.getValue()) != null) {
                                i0Var3.j0(-1162197414);
                                String str2 = (String) y2Var4.getValue();
                                Integer num = (Integer) h1VarD5.getValue();
                                boolean zI2 = i0Var3.i(gVar3);
                                Object objU6 = i0Var3.U();
                                if (zI2 || objU6 == w0Var2) {
                                    objU6 = new FloatingCtaFabKt$FloatingCtaFab$3$2$1$1(0, gVar3, in.swiggy.android.floatingcta.g.class, "markAssetReady", "markAssetReady()V", 0);
                                    i0Var3.t0(objU6);
                                }
                                d.c(str2, num, (Function0) ((kotlin.reflect.f) objU6), n2.o(nVar2, in.swiggy.android.discovery.b.U(i0Var3, ((Number) y2Var3.getValue()).intValue())), i0Var3, 0);
                                i0Var3.s(false);
                            } else {
                                if (((Boolean) y2Var2.getValue()).booleanValue()) {
                                    y2Var = h1VarD4;
                                    if (((String) y2Var.getValue()) != null) {
                                        i0Var3.j0(-1162188238);
                                        String str3 = (String) y2Var.getValue();
                                        zI = i0Var3.i(gVar3);
                                        objU4 = i0Var3.U();
                                        if (zI || objU4 == w0Var2) {
                                            objU4 = new FloatingCtaFabKt$FloatingCtaFab$3$2$2$1(0, gVar3, in.swiggy.android.floatingcta.g.class, "markAssetReady", "markAssetReady()V", 0);
                                            i0Var3.t0(objU4);
                                        }
                                        d.d(str3, (Function0) ((kotlin.reflect.f) objU4), n2.o(nVar2, in.swiggy.android.discovery.b.U(i0Var3, ((Number) y2Var3.getValue()).intValue())), i0Var3, 0);
                                    } else {
                                        i0Var3.j0(-1673094859);
                                    }
                                } else {
                                    i0Var3.j0(-1673094859);
                                }
                                i0Var3.s(false);
                            }
                        } else {
                            if (((Boolean) y2Var2.getValue()).booleanValue()) {
                                y2Var = h1VarD4;
                                if (((String) y2Var.getValue()) != null) {
                                    i0Var3.j0(-1162188238);
                                    String str4 = (String) y2Var.getValue();
                                    zI = i0Var3.i(gVar3);
                                    objU4 = i0Var3.U();
                                    if (zI) {
                                        objU4 = new FloatingCtaFabKt$FloatingCtaFab$3$2$2$1(0, gVar3, in.swiggy.android.floatingcta.g.class, "markAssetReady", "markAssetReady()V", 0);
                                        i0Var3.t0(objU4);
                                    } else {
                                        objU4 = new FloatingCtaFabKt$FloatingCtaFab$3$2$2$1(0, gVar3, in.swiggy.android.floatingcta.g.class, "markAssetReady", "markAssetReady()V", 0);
                                        i0Var3.t0(objU4);
                                    }
                                    d.d(str4, (Function0) ((kotlin.reflect.f) objU4), n2.o(nVar2, in.swiggy.android.discovery.b.U(i0Var3, ((Number) y2Var3.getValue()).intValue())), i0Var3, 0);
                                } else {
                                    i0Var3.j0(-1673094859);
                                }
                            } else {
                                i0Var3.j0(-1673094859);
                            }
                            i0Var3.s(false);
                        }
                        if (((Boolean) h1VarD7.getValue()).booleanValue()) {
                            i0Var3.j0(-1667854123);
                            if (((Boolean) y2Var2.getValue()).booleanValue()) {
                                i0Var3.j0(-1162179737);
                                n1.a(i0Var3, n2.g(nVar2, in.swiggy.android.discovery.b.U(i0Var3, ((Number) h1VarD13.getValue()).intValue())));
                            } else {
                                i0Var3.j0(-1673094859);
                            }
                            i0Var3.s(false);
                            x.g((String) h1VarD.getValue(), TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8104);
                            i0Var3 = i0Var3;
                        } else {
                            i0Var3.j0(-1673094859);
                        }
                        i0Var3.s(false);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            };
            gVar2 = gVar;
            f0.c(qVarB, fVarB, j2, null, 4.0f, androidx.compose.runtime.internal.g.d(927139735, function2, i0Var), i0Var, 1769472, 24);
        } else {
            gVar2 = gVar;
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(gVar2, qVar2, i2);
        }
    }

    public static final void c(String str, Integer num, Function0 function0, q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1462024979);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(num) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.feature.menuv2.viewmodel.c(16);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(str, function0, num, 6);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.viewinterop.g.a(function1, qVar, (Function1) objU2, i0Var, ((i3 >> 6) & 112) | 6, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(str, num, function0, qVar, i2, 16);
        }
    }

    public static final void d(String str, Function0 function0, q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1637455988);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.g0(1637179095, str);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new i();
                i0Var.t0(objU);
            }
            i iVar = (i) objU;
            boolean zI = ((i3 & 14) == 4) | ((i3 & 112) == 32) | i0Var.i(iVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(str, function0, iVar, 7);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.viewinterop.g.a((Function1) objU2, qVar, null, i0Var, (i3 >> 3) & 112, 4);
            Unit unit = Unit.f87273a;
            boolean zI2 = i0Var.i(iVar);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.dodigitalmenu.navigator.b(iVar, 28);
                i0Var.t0(objU3);
            }
            j.e(unit, (Function1) objU3, i0Var);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.h(str, function0, qVar, i2, 1);
        }
    }
}
