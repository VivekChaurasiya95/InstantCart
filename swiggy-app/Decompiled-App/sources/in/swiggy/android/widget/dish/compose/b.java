package in.swiggy.android.widget.dish.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.dish.compose.kit.a0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import in.swiggy.android.widget.grid.dish.first.compose.z;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70735a = 0;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f70736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f70737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f70738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f70739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f70740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f70741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f70742i;

    public /* synthetic */ b(a0 a0Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6) {
        this.f70739f = a0Var;
        this.b = function0;
        this.f70736c = function1;
        this.f70737d = function2;
        this.f70738e = function3;
        this.f70740g = function4;
        this.f70741h = function5;
        this.f70742i = function6;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fD;
        androidx.compose.ui.n nVar;
        boolean z;
        int i2 = this.f70735a;
        kotlin.f fVar = this.f70742i;
        Object obj4 = this.f70741h;
        Object obj5 = this.f70740g;
        Object obj6 = this.f70739f;
        switch (i2) {
            case 0:
                a0 a0Var = (a0) obj6;
                Function0 function0 = (Function0) obj5;
                Function0 function1 = (Function0) obj4;
                Function0 function2 = (Function0) fVar;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).g(yVar) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    Float f2 = a0Var.E;
                    if (f2 != null) {
                        fD = (yVar.d() - 32.0f) * f2.floatValue();
                    } else {
                        fD = a0Var.C;
                    }
                    float f3 = fD;
                    Float f4 = a0Var.F;
                    a0 a0VarA = a0.a(a0Var, 0, f3, f4 != null ? f4.floatValue() * f3 : a0Var.D, null, -805306369, 33554431);
                    int i3 = s.f71037a[a0VarA.f70840a.ordinal()];
                    Function0 function3 = this.b;
                    Function0 function4 = this.f70736c;
                    Function0 function5 = this.f70737d;
                    Function0 function6 = this.f70738e;
                    if (i3 == 1) {
                        i0Var.j0(-221265383);
                        t.c(a0VarA, null, function3, function4, function5, function6, function0, function1, function2, i0Var, 0, 2);
                        i0Var.s(false);
                    } else if (i3 == 2) {
                        i0Var.j0(-221250945);
                        t.x(a0VarA, function3, function4, function5, function6, function0, function1, function2, i0Var, 48);
                        i0Var.s(false);
                    } else if (i3 == 3) {
                        i0Var.j0(-221235549);
                        t.J(a0VarA, function3, function4, function5, function6, function0, function1, i0Var, 48);
                        i0Var.s(false);
                    } else {
                        if (i3 != 4) {
                            throw defpackage.w.y(-221266299, i0Var, false);
                        }
                        i0Var.j0(-221221762);
                        t.c(a0VarA, androidx.compose.ui.n.b, function3, function4, function5, function6, function0, function1, function2, i0Var, 48, 0);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.griddishfirst.view.di.a aVar = (in.swiggy.android.widget.griddishfirst.view.di.a) obj6;
                j0 j0Var = (j0) obj5;
                in.swiggy.android.dls.imageloading.a aVar2 = (in.swiggy.android.dls.imageloading.a) obj4;
                Function1 function7 = (Function1) fVar;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
                yVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar2).g(yVar2) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    boolean zD = i0Var2.d(yVar2.d()) | i0Var2.g(dVar);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zD || objU == w0Var) {
                        int iB = kotlin.math.c.b(dVar.v0(yVar2.d()));
                        if (iB < 1) {
                            iB = 1;
                        }
                        objU = Integer.valueOf(iB);
                        i0Var2.t0(objU);
                    }
                    int iIntValue3 = ((Number) objU).intValue();
                    boolean zD2 = i0Var2.d(yVar2.d()) | i0Var2.d(yVar2.c()) | i0Var2.g(aVar) | i0Var2.g(dVar);
                    Object objU2 = i0Var2.U();
                    if (zD2 || objU2 == w0Var) {
                        int iB2 = aVar instanceof i2 ? (int) (iIntValue3 * ((i2) aVar).b) : kotlin.math.c.b(dVar.v0(yVar2.c()));
                        if (iB2 < 1) {
                            iB2 = 1;
                        }
                        objU2 = Integer.valueOf(iB2);
                        i0Var2.t0(objU2);
                    }
                    int iIntValue4 = ((Number) objU2).intValue();
                    boolean zE = i0Var2.e(iIntValue4) | i0Var2.g(dVar);
                    Object objU3 = i0Var2.U();
                    if (zE || objU3 == w0Var) {
                        objU3 = new androidx.compose.ui.unit.g(dVar.n0(iIntValue4));
                        i0Var2.t0(objU3);
                    }
                    float f5 = ((androidx.compose.ui.unit.g) objU3).f8729a;
                    Object objU4 = i0Var2.U();
                    if (objU4 == w0Var) {
                        objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
                    y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var2).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "immersive-dish-first-press", null, i0Var2, 3120, 20);
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarG = n2.g(n2.e(nVar2, 1.0f), f5);
                    boolean zG = i0Var2.g(y2VarB);
                    Object objU5 = i0Var2.U();
                    if (zG || objU5 == w0Var) {
                        objU5 = new defpackage.r(y2VarB, 21);
                        i0Var2.t0(objU5);
                    }
                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarG, (Function1) objU5);
                    boolean zG2 = i0Var2.g(j0Var);
                    Object objU6 = i0Var2.U();
                    if (zG2 || objU6 == w0Var) {
                        objU6 = new in.swiggy.android.widget.faq.compose.a(j0Var, 5);
                        i0Var2.t0(objU6);
                    }
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU6), lVar, null, false, null, null, this.b, 28);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarI);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function8 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function8);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function9 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function10);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function11 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function11);
                    Function1 function12 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function12);
                    Function2 function13 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function13);
                    String str = j0Var.f72191e;
                    String str2 = j0Var.f72193g;
                    List list = j0Var.n;
                    m0 m0Var = j0Var.o;
                    boolean z2 = j0Var.f72194h;
                    k0 k0Var = n2.f3607c;
                    z.d(str, aVar2, iIntValue3, iIntValue4, z2, androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(20.0f)), i0Var2, 0);
                    i0 i0Var3 = i0Var2;
                    androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(16.0f));
                    long j2 = androidx.compose.ui.graphics.a0.b;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA, androidx.compose.ui.graphics.a0.c(0.06f, j2, 14), androidx.compose.ui.graphics.i0.b), i0Var3, 0);
                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(16.0f));
                    long j3 = androidx.compose.ui.graphics.a0.f7014j;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarA2, com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j3), new androidx.compose.ui.graphics.a0(j3), new androidx.compose.ui.graphics.a0(j3), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.6f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.8f, j2, 14)), new androidx.compose.ui.graphics.a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var3, 0);
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(n2.e(nVar2, 1.0f), androidx.compose.ui.b.f6884g), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function8);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, a0VarA2, function9);
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, function10);
                    androidx.activity.a.u(iHashCode2, i0Var3, function11, i0Var3, function12);
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function13);
                    androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
                    androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
                    androidx.compose.foundation.layout.i2 i2VarA = g2.a(fVar4, fVar3, i0Var3, 48);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, nVar2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function8);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA, function9);
                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function10);
                    androidx.activity.a.u(iHashCode3, i0Var3, function11, i0Var3, function12);
                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function13);
                    z.c(j0Var.f72190d, i0Var3, 0);
                    String str3 = j0Var.f72199m;
                    String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
                    if (str4 == null) {
                        i0Var3.j0(-714318046);
                        i0Var3.s(false);
                        nVar = nVar2;
                    } else {
                        i0Var3.j0(-714318045);
                        nVar = nVar2;
                        coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(dVar.S(96.0f), dVar.S(16.0f), 232, null, str4, true, false, false, false), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 96.0f), 16.0f), null, androidx.compose.ui.b.f6881d, androidx.compose.ui.layout.o.b, null, i0Var3, 1769904, 920);
                        i0Var3 = i0Var3;
                        i0Var3.s(false);
                    }
                    x0.u(i0Var3, true, nVar, 2.0f, i0Var3);
                    i0 i0Var4 = i0Var3;
                    com.facebook.internal.x.g(j0Var.f72188a, m0Var == null ? TextStyleV2.BODY1_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 2, false, null, false, null, null, null, i0Var4, 1600896, 0, 8096);
                    i0 i0Var5 = i0Var4;
                    if (list.isEmpty()) {
                        i0Var5.j0(1996245992);
                        String str5 = (str2 == null || StringsKt.T(str2)) ? null : str2;
                        if (str5 == null) {
                            i0Var5.j0(1996245991);
                        } else {
                            x0.D(i0Var5, 1996245992, nVar, 3.0f, i0Var5);
                            com.facebook.internal.x.g(str5, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var5, 1600944, 0, 8096);
                            i0Var5 = i0Var5;
                        }
                        i0Var5.s(false);
                        i0Var5.s(false);
                    } else {
                        i0Var5.j0(1995196487);
                        androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.l(nVar, m0Var != null ? 8.0f : 3.0f, i0Var5, nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        androidx.compose.foundation.layout.i2 i2VarA2 = g2.a(fVar4, fVar2, i0Var5, 0);
                        int iHashCode4 = Long.hashCode(i0Var5.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var5.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var5, qVarO2);
                        i0Var5.n0();
                        if (i0Var5.S) {
                            i0Var5.l(function8);
                        } else {
                            i0Var5.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var5, i2VarA2, function9);
                        androidx.compose.runtime.j.r(i0Var5, kVarM4, function10);
                        androidx.activity.a.u(iHashCode4, i0Var5, function11, i0Var5, function12);
                        androidx.compose.runtime.j.r(i0Var5, qVarD4, function13);
                        i0Var5.j0(323454234);
                        Iterator it = CollectionsKt.w0(list, 2).iterator();
                        if (it.hasNext()) {
                            it.next().getClass();
                            defpackage.e.c();
                            return null;
                        }
                        a1.x(i0Var5, false, true, false);
                    }
                    Function0 function14 = this.f70736c;
                    Function0 function15 = this.f70737d;
                    Function0 function16 = this.f70738e;
                    if (m0Var == null) {
                        i0Var5.j0(1997017861);
                        androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 7), 40.0f);
                        androidx.compose.foundation.layout.i2 i2VarA3 = g2.a(fVar4, fVar2, i0Var5, 48);
                        int iHashCode5 = Long.hashCode(i0Var5.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var5.m();
                        androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var5, qVarG2);
                        i0Var5.n0();
                        if (i0Var5.S) {
                            i0Var5.l(function8);
                        } else {
                            i0Var5.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var5, i2VarA3, function9);
                        androidx.compose.runtime.j.r(i0Var5, kVarM5, function10);
                        androidx.activity.a.u(iHashCode5, i0Var5, function11, i0Var5, function12);
                        androidx.compose.runtime.j.r(i0Var5, qVarD5, function13);
                        z.e(0, i0Var5, n2.c(new r1(1.0f, true), 1.0f), j0Var.b, null, j0Var.f72189c);
                        androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(n2.c(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
                        int iHashCode6 = Long.hashCode(i0Var5.T);
                        androidx.compose.runtime.internal.k kVarM6 = i0Var5.m();
                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var5, qVarO3);
                        i0Var5.n0();
                        if (i0Var5.S) {
                            i0Var5.l(function8);
                        } else {
                            i0Var5.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var5, z0VarD2, function9);
                        androidx.compose.runtime.j.r(i0Var5, kVarM6, function10);
                        androidx.activity.a.u(iHashCode6, i0Var5, function11, i0Var5, function12);
                        androidx.compose.runtime.j.r(i0Var5, qVarD6, function13);
                        z.b(j0Var, function14, function15, function16, i0Var5, 0);
                        z = true;
                        a1.x(i0Var5, true, true, false);
                    } else {
                        i0Var5.j0(1998550501);
                        i0 i0Var6 = i0Var5;
                        z.f(j0Var, m0Var, list.isEmpty() && (str2 == null || StringsKt.T(str2)), function14, function15, function16, function7, i0Var6, 0);
                        i0Var5 = i0Var6;
                        i0Var5.s(false);
                        z = true;
                    }
                    i0Var5.s(z);
                    i0Var5.s(z);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(in.swiggy.android.widget.griddishfirst.view.di.a aVar, j0 j0Var, Function0 function0, in.swiggy.android.dls.imageloading.a aVar2, Function0 function1, Function0 function2, Function0 function3, Function1 function4) {
        this.f70739f = aVar;
        this.f70740g = j0Var;
        this.b = function0;
        this.f70741h = aVar2;
        this.f70736c = function1;
        this.f70737d = function2;
        this.f70738e = function3;
        this.f70742i = function4;
    }
}
