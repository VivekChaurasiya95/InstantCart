package in.swiggy.android.compose.instamart.print.composable;

import androidx.compose.animation.c0;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.d0;
import androidx.compose.material.n0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import com.facebook.internal.x;
import in.swiggy.android.compose.instamart.print.viewmodel.b0;
import in.swiggy.android.compose.instamart.print.viewmodel.z;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33520a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33521c;

    public /* synthetic */ c(z zVar, Function0 function0, int i2) {
        this.b = zVar;
        this.f33521c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33520a;
        Object obj3 = this.f33521c;
        Object obj4 = this.b;
        final int i3 = 1;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                q.a((z) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                final b0 b0Var = (b0) obj4;
                final in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                final int i4 = 0;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
                    float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1, qVarE);
                    a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(2053126103);
                    Iterator it = b0Var.b.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zHasNext) {
                            final in.swiggy.android.compose.instamart.print.viewmodel.a aVar = (in.swiggy.android.compose.instamart.print.viewmodel.a) it.next();
                            in.swiggy.android.commons.utils.a aVar2 = kVar.v;
                            boolean zI = i0Var.i(kVar) | i0Var.i(aVar);
                            Object objU = i0Var.U();
                            if (zI || objU == w0Var) {
                                objU = new Function0() { // from class: in.swiggy.android.compose.instamart.print.composable.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        in.swiggy.android.compose.instamart.print.viewmodel.d dVar;
                                        int i5 = i4;
                                        in.swiggy.android.compose.instamart.print.viewmodel.a aVar3 = aVar;
                                        in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = kVar;
                                        switch (i5) {
                                            case 0:
                                                kVar2.getClass();
                                                aVar3.getClass();
                                                in.swiggy.android.compose.instamart.print.viewmodel.f fVar = aVar3.f33656f;
                                                dVar = fVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.d ? (in.swiggy.android.compose.instamart.print.viewmodel.d) fVar : null;
                                                if (dVar != null) {
                                                    int i6 = dVar.f33672a;
                                                    int i7 = i6 + 1;
                                                    int i8 = dVar.f33673c;
                                                    if (i7 > i8) {
                                                        i7 = i8;
                                                    }
                                                    if (i7 != i6) {
                                                        kVar2.S3(aVar3.f33652a, new in.swiggy.android.feature.print.model.c(i7));
                                                    }
                                                }
                                                break;
                                            default:
                                                kVar2.getClass();
                                                aVar3.getClass();
                                                in.swiggy.android.compose.instamart.print.viewmodel.f fVar2 = aVar3.f33656f;
                                                dVar = fVar2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.d ? (in.swiggy.android.compose.instamart.print.viewmodel.d) fVar2 : null;
                                                if (dVar != null) {
                                                    int i9 = dVar.f33672a;
                                                    int i10 = dVar.b;
                                                    String str = aVar3.f33652a;
                                                    if (i9 > i10) {
                                                        kVar2.S3(str, new in.swiggy.android.feature.print.model.c(i9 - 1));
                                                    } else {
                                                        kVar2.f4(str);
                                                    }
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var.t0(objU);
                            }
                            Function0 function1 = (Function0) objU;
                            boolean zI2 = i0Var.i(kVar) | i0Var.i(aVar);
                            Object objU2 = i0Var.U();
                            if (zI2 || objU2 == w0Var) {
                                objU2 = new Function0() { // from class: in.swiggy.android.compose.instamart.print.composable.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        in.swiggy.android.compose.instamart.print.viewmodel.d dVar;
                                        int i5 = i3;
                                        in.swiggy.android.compose.instamart.print.viewmodel.a aVar3 = aVar;
                                        in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = kVar;
                                        switch (i5) {
                                            case 0:
                                                kVar2.getClass();
                                                aVar3.getClass();
                                                in.swiggy.android.compose.instamart.print.viewmodel.f fVar = aVar3.f33656f;
                                                dVar = fVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.d ? (in.swiggy.android.compose.instamart.print.viewmodel.d) fVar : null;
                                                if (dVar != null) {
                                                    int i6 = dVar.f33672a;
                                                    int i7 = i6 + 1;
                                                    int i8 = dVar.f33673c;
                                                    if (i7 > i8) {
                                                        i7 = i8;
                                                    }
                                                    if (i7 != i6) {
                                                        kVar2.S3(aVar3.f33652a, new in.swiggy.android.feature.print.model.c(i7));
                                                    }
                                                }
                                                break;
                                            default:
                                                kVar2.getClass();
                                                aVar3.getClass();
                                                in.swiggy.android.compose.instamart.print.viewmodel.f fVar2 = aVar3.f33656f;
                                                dVar = fVar2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.d ? (in.swiggy.android.compose.instamart.print.viewmodel.d) fVar2 : null;
                                                if (dVar != null) {
                                                    int i9 = dVar.f33672a;
                                                    int i10 = dVar.b;
                                                    String str = aVar3.f33652a;
                                                    if (i9 > i10) {
                                                        kVar2.S3(str, new in.swiggy.android.feature.print.model.c(i9 - 1));
                                                    } else {
                                                        kVar2.f4(str);
                                                    }
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var.t0(objU2);
                            }
                            Function0 function2 = (Function0) objU2;
                            boolean zI3 = i0Var.i(kVar) | i0Var.i(aVar);
                            Object objU3 = i0Var.U();
                            if (zI3 || objU3 == w0Var) {
                                objU3 = new i(kVar, aVar, 0);
                                i0Var.t0(objU3);
                            }
                            Function1 function3 = (Function1) objU3;
                            boolean zI4 = i0Var.i(kVar) | i0Var.i(aVar);
                            Object objU4 = i0Var.U();
                            if (zI4 || objU4 == w0Var) {
                                objU4 = new i(kVar, aVar, 1);
                                i0Var.t0(objU4);
                            }
                            q.c(aVar, aVar2, function1, function2, function3, (Function1) objU4, i0Var, 0);
                            f2 = 0.0f;
                        } else {
                            i0Var.s(false);
                            androidx.compose.animation.core.s sVar = new androidx.compose.animation.core.s(0.4f, f2, 1.0f, 1.0f);
                            Object objU5 = i0Var.U();
                            if (objU5 == w0Var) {
                                objU5 = c0.d(androidx.compose.animation.core.c.i(220, 0, sVar, 2), 14).a(c0.e(androidx.compose.animation.core.c.i(220, 0, sVar, 2), 2));
                                i0Var.t0(objU5);
                            }
                            f0 f0Var = (f0) objU5;
                            Object objU6 = i0Var.U();
                            if (objU6 == w0Var) {
                                objU6 = c0.n(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, sVar, 2), 14).a(c0.f(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, sVar, 2), 2));
                                i0Var.t0(objU6);
                            }
                            androidx.compose.animation.o.f(b0Var.f33664c, null, f0Var, (g0) objU6, null, androidx.compose.runtime.internal.g.d(-869330687, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.instamart.print.composable.j
                                /* JADX WARN: Code duplicated, block: B:23:0x018a  */
                                /* JADX WARN: Code duplicated, block: B:26:0x01c6  */
                                /* JADX WARN: Code duplicated, block: B:28:0x01ee  */
                                /* JADX WARN: Code duplicated, block: B:30:0x01f7  */
                                /* JADX WARN: Code duplicated, block: B:32:0x0200  */
                                /* JADX WARN: Code duplicated, block: B:35:0x0221  */
                                /* JADX WARN: Code duplicated, block: B:37:0x022a  */
                                /* JADX WARN: Code duplicated, block: B:41:0x026a  */
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                                    w0 w0Var2;
                                    long jG;
                                    long jG2;
                                    z2 z2Var;
                                    long jC;
                                    long jG3;
                                    i0 i0Var2;
                                    long j2;
                                    long jC2;
                                    boolean zF;
                                    i0 i0Var3;
                                    Object objU7;
                                    i0 i0Var4;
                                    long j3;
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj6;
                                    ((Integer) obj7).getClass();
                                    ((androidx.compose.animation.p) obj5).getClass();
                                    a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, mVar2, 0);
                                    i0 i0Var5 = (i0) mVar2;
                                    int iHashCode2 = Long.hashCode(i0Var5.T);
                                    androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(mVar2, nVar);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function4 = androidx.compose.ui.node.f.b;
                                    i0 i0Var6 = (i0) mVar2;
                                    i0Var6.n0();
                                    if (i0Var6.S) {
                                        i0Var6.l(function4);
                                    } else {
                                        i0Var6.w0();
                                    }
                                    Function2 function5 = androidx.compose.ui.node.f.f7797g;
                                    androidx.compose.runtime.j.r(mVar2, a0VarA2, function5);
                                    Function2 function6 = androidx.compose.ui.node.f.f7796f;
                                    androidx.compose.runtime.j.r(mVar2, kVarM2, function6);
                                    Integer numValueOf = Integer.valueOf(iHashCode2);
                                    Function2 function7 = androidx.compose.ui.node.f.f7800j;
                                    androidx.compose.runtime.j.r(mVar2, numValueOf, function7);
                                    Function1 function8 = androidx.compose.ui.node.f.f7801k;
                                    androidx.compose.runtime.j.q(mVar2, function8);
                                    Function2 function9 = androidx.compose.ui.node.f.f7794d;
                                    androidx.compose.runtime.j.r(mVar2, qVarD2, function9);
                                    q.f(mVar2, 6);
                                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, mVar2, 48);
                                    int iHashCode3 = Long.hashCode(i0Var6.T);
                                    androidx.compose.runtime.internal.k kVarM3 = i0Var6.m();
                                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(mVar2, qVarO);
                                    i0Var6.n0();
                                    if (i0Var6.S) {
                                        i0Var6.l(function4);
                                    } else {
                                        i0Var6.w0();
                                    }
                                    androidx.compose.runtime.j.r(mVar2, i2VarA, function5);
                                    androidx.compose.runtime.j.r(mVar2, kVarM3, function6);
                                    androidx.compose.runtime.j.r(mVar2, Integer.valueOf(iHashCode3), function7);
                                    androidx.compose.runtime.j.q(mVar2, function8);
                                    androidx.compose.runtime.j.r(mVar2, qVarD3, function9);
                                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(mVar2, in.swiggy.android.print.v.apply_customisation_to_all_documents);
                                    TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                    TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                                    r1 r1Var = new r1(1.0f, true);
                                    b0 b0Var2 = b0Var;
                                    boolean z = b0Var2.f33666e;
                                    in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = kVar;
                                    boolean zI5 = i0Var6.i(kVar2) | i0Var6.i(b0Var2);
                                    Object objU8 = i0Var6.U();
                                    w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (zI5 || objU8 == w0Var3) {
                                        objU8 = new f(1, kVar2, b0Var2);
                                        i0Var6.t0(objU8);
                                    }
                                    x.g(strA, textStyleV2, textColor, androidx.compose.foundation.p.k(r1Var, z, null, null, null, (Function0) objU8, 14), 0, null, 0, false, null, false, null, null, null, mVar2, 432, 0, 8176);
                                    boolean z2 = b0Var2.f33665d;
                                    boolean z3 = b0Var2.f33666e;
                                    boolean zI6 = i0Var6.i(kVar2);
                                    Object objU9 = i0Var6.U();
                                    if (!zI6) {
                                        w0Var2 = w0Var3;
                                        if (objU9 == w0Var2) {
                                        }
                                        kotlin.reflect.f fVar = (kotlin.reflect.f) objU9;
                                        i0Var6.j0(468356887);
                                        z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                                        w wVar = (w) i0Var6.k(z2Var2);
                                        i0Var6.s(false);
                                        jG = wVar.g();
                                        i0Var6.j0(468356887);
                                        w wVar2 = (w) i0Var6.k(z2Var2);
                                        i0Var6.s(false);
                                        jG2 = wVar2.g();
                                        if ((22 & 1) != 0) {
                                            jG = ((androidx.compose.material.c0) ((i0) mVar2).k(d0.f5512a)).f();
                                        }
                                        z2Var = d0.f5512a;
                                        jC = androidx.compose.ui.graphics.a0.c(0.6f, ((androidx.compose.material.c0) ((i0) mVar2).k(z2Var)).c(), 14);
                                        jG3 = ((androidx.compose.material.c0) ((i0) mVar2).k(z2Var)).g();
                                        if ((22 & 8) != 0) {
                                            i0Var4 = (i0) mVar2;
                                            long jC3 = ((androidx.compose.material.c0) i0Var4.k(z2Var)).c();
                                            j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(androidx.compose.material.i0.f5646a)).f7017a;
                                            if (((androidx.compose.material.c0) i0Var4.k(z2Var)).h()) {
                                                androidx.compose.ui.graphics.i0.l(j3);
                                            } else {
                                                androidx.compose.ui.graphics.i0.l(j3);
                                            }
                                            jG2 = androidx.compose.ui.graphics.a0.c(0.38f, jC3, 14);
                                        }
                                        i0Var2 = (i0) mVar2;
                                        j2 = ((androidx.compose.ui.graphics.a0) i0Var2.k(androidx.compose.material.i0.f5646a)).f7017a;
                                        if (((androidx.compose.material.c0) i0Var2.k(z2Var)).h()) {
                                            androidx.compose.ui.graphics.i0.l(j2);
                                        } else {
                                            androidx.compose.ui.graphics.i0.l(j2);
                                        }
                                        jC2 = androidx.compose.ui.graphics.a0.c(0.38f, jG, 14);
                                        zF = ((i0) mVar2).f(jG) | ((i0) mVar2).f(jC) | ((i0) mVar2).f(jG3) | ((i0) mVar2).f(jG2) | ((i0) mVar2).f(jC2);
                                        i0Var3 = (i0) mVar2;
                                        objU7 = i0Var3.U();
                                        if (zF || objU7 == w0Var2) {
                                            long j4 = jG;
                                            objU7 = new n0(jG3, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG3, 14), j4, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG, 14), jG2, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG2, 14), jC2, jG, jC, jG2, jC2);
                                            i0Var3.t0(objU7);
                                        }
                                        Function1 function10 = (Function1) fVar;
                                        androidx.compose.material.f0.e(z2, function10, n2.o(nVar, 36.0f), z3, (n0) objU7, mVar2, 384);
                                        i0Var6.s(true);
                                        i0Var6.s(true);
                                        return Unit.f87273a;
                                    }
                                    w0Var2 = w0Var3;
                                    objU9 = new InstamartPrintPreviewScreenKt$ConfigControllersCard$1$1$2$1$1$2$1(1, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onApplyToAllChecked", "onApplyToAllChecked(Z)V", 0);
                                    i0Var6.t0(objU9);
                                    kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU9;
                                    i0Var6.j0(468356887);
                                    z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                                    w wVar3 = (w) i0Var6.k(z2Var3);
                                    i0Var6.s(false);
                                    jG = wVar3.g();
                                    i0Var6.j0(468356887);
                                    w wVar4 = (w) i0Var6.k(z2Var3);
                                    i0Var6.s(false);
                                    jG2 = wVar4.g();
                                    if ((22 & 1) != 0) {
                                        jG = ((androidx.compose.material.c0) ((i0) mVar2).k(d0.f5512a)).f();
                                    }
                                    z2Var = d0.f5512a;
                                    jC = androidx.compose.ui.graphics.a0.c(0.6f, ((androidx.compose.material.c0) ((i0) mVar2).k(z2Var)).c(), 14);
                                    jG3 = ((androidx.compose.material.c0) ((i0) mVar2).k(z2Var)).g();
                                    if ((22 & 8) != 0) {
                                        i0Var4 = (i0) mVar2;
                                        long jC4 = ((androidx.compose.material.c0) i0Var4.k(z2Var)).c();
                                        j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(androidx.compose.material.i0.f5646a)).f7017a;
                                        if (((androidx.compose.material.c0) i0Var4.k(z2Var)).h()) {
                                            androidx.compose.ui.graphics.i0.l(j3);
                                        } else {
                                            androidx.compose.ui.graphics.i0.l(j3);
                                        }
                                        jG2 = androidx.compose.ui.graphics.a0.c(0.38f, jC4, 14);
                                    }
                                    i0Var2 = (i0) mVar2;
                                    j2 = ((androidx.compose.ui.graphics.a0) i0Var2.k(androidx.compose.material.i0.f5646a)).f7017a;
                                    if (((androidx.compose.material.c0) i0Var2.k(z2Var)).h()) {
                                        androidx.compose.ui.graphics.i0.l(j2);
                                    } else {
                                        androidx.compose.ui.graphics.i0.l(j2);
                                    }
                                    jC2 = androidx.compose.ui.graphics.a0.c(0.38f, jG, 14);
                                    zF = ((i0) mVar2).f(jG) | ((i0) mVar2).f(jC) | ((i0) mVar2).f(jG3) | ((i0) mVar2).f(jG2) | ((i0) mVar2).f(jC2);
                                    i0Var3 = (i0) mVar2;
                                    objU7 = i0Var3.U();
                                    if (zF) {
                                        long j5 = jG;
                                        objU7 = new n0(jG3, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG3, 14), j5, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG, 14), jG2, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG2, 14), jC2, jG, jC, jG2, jC2);
                                        i0Var3.t0(objU7);
                                    } else {
                                        long j6 = jG;
                                        objU7 = new n0(jG3, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG3, 14), j6, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG, 14), jG2, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jG2, 14), jC2, jG, jC, jG2, jC2);
                                        i0Var3.t0(objU7);
                                    }
                                    Function1 function11 = (Function1) fVar2;
                                    androidx.compose.material.f0.e(z2, function11, n2.o(nVar, 36.0f), z3, (n0) objU7, mVar2, 384);
                                    i0Var6.s(true);
                                    i0Var6.s(true);
                                    return Unit.f87273a;
                                }
                            }, i0Var), i0Var, 1600518, 18);
                            i0Var.s(true);
                        }
                    }
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(b0 b0Var, in.swiggy.android.compose.instamart.print.viewmodel.k kVar) {
        this.b = b0Var;
        this.f33521c = kVar;
    }
}
