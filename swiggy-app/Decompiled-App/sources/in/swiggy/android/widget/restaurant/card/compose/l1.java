package in.swiggy.android.widget.restaurant.card.compose;

import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.y2;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76991a;
    public final /* synthetic */ t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x1 f76992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f76994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f76995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2 f76996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f76997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f76998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f76999j;

    public /* synthetic */ l1(t1 t1Var, x1 x1Var, boolean z, androidx.compose.foundation.interaction.l lVar, Function0 function0, y2 y2Var, in.swiggy.android.widget.compose.kit.y yVar, boolean z2, boolean z3, int i2) {
        this.f76991a = i2;
        this.b = t1Var;
        this.f76992c = x1Var;
        this.f76993d = z;
        this.f76994e = lVar;
        this.f76995f = function0;
        this.f76996g = y2Var;
        this.f76997h = yVar;
        this.f76998i = z2;
        this.f76999j = z3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f2;
        androidx.compose.foundation.interaction.l lVar;
        Function0 function0;
        androidx.compose.ui.q qVarO;
        androidx.compose.ui.q qVarH;
        boolean z;
        androidx.compose.ui.q qVarH2;
        androidx.compose.ui.q qVar;
        boolean z2;
        switch (this.f76991a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(1971226274, new l1(this.b, this.f76992c, this.f76993d, this.f76994e, this.f76995f, this.f76996g, this.f76997h, this.f76998i, this.f76999j, 1), i0Var), i0Var, 54, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    x1 x1Var = this.f76992c;
                    boolean z3 = x1Var.f77146f;
                    k.a aVar = x1Var.x;
                    boolean z4 = x1Var.Q;
                    _COROUTINE.a aVar2 = x1Var.H;
                    boolean z5 = x1Var.R;
                    if (z3 || (aVar2 instanceof v1)) {
                        f2 = 136.0f;
                    } else {
                        f2 = (!(x1Var.y == null && x1Var.L.isEmpty()) && (aVar != null || (aVar2 instanceof u1))) ? 175.0f : 164.0f;
                    }
                    boolean z6 = (!x1Var.C || x1Var.D.isEmpty() || x1Var.f77146f) ? false : true;
                    boolean z7 = (aVar == null || (aVar2 instanceof u1) || (aVar2 instanceof v1)) ? false : true;
                    androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                    boolean z8 = this.f76993d;
                    androidx.compose.foundation.interaction.l lVar2 = this.f76994e;
                    Function0 function1 = this.f76995f;
                    if (z5) {
                        i0Var2.j0(-284979844);
                        float f3 = z4 ? 24.0f : 0.0f;
                        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarI, androidx.compose.foundation.shape.g.d(f3, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        function0 = function1;
                        lVar = lVar2;
                        qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b), !z8, null, null, lVar2, function0, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z4 ? 8.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        i0Var2 = i0Var2;
                        i0Var2.s(false);
                    } else {
                        lVar = lVar2;
                        function0 = function1;
                        i0Var2.j0(267920938);
                        i0Var2.s(false);
                        qVarO = qVarI;
                    }
                    androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(n2.e(qVarI, 1.0f), z8 ? 0.72f : 1.0f);
                    y2 y2Var = this.f76996g;
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (z5) {
                        i0Var2.j0(-283864960);
                        i0Var2.s(false);
                        qVarH = qVarI;
                    } else {
                        i0Var2.j0(-283790932);
                        boolean zG = i0Var2.g(y2Var);
                        Object objU = i0Var2.U();
                        if (zG || objU == w0Var) {
                            objU = new in.swiggy.android.widget.menu.header.compose.s(y2Var, 4);
                            i0Var2.t0(objU);
                        }
                        qVarH = androidx.compose.ui.graphics.i0.h(qVarI, (Function1) objU);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.q qVarThen = qVarJ.then(qVarH).then(qVarO);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    float f4 = f2;
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    boolean z9 = z7;
                    if (i0Var2.S) {
                        i0Var2.l(function2);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function3 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
                    Function2 function4 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function5 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
                    Function1 function6 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
                    androidx.compose.ui.q qVarE = n2.e(qVarI, 1.0f);
                    if (z5) {
                        i0Var2.j0(-200539406);
                        boolean zG2 = i0Var2.g(y2Var);
                        Object objU2 = i0Var2.U();
                        if (zG2 || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.widget.menu.header.compose.s(y2Var, 5);
                            i0Var2.t0(objU2);
                        }
                        qVarH2 = androidx.compose.ui.graphics.i0.h(qVarI, (Function1) objU2);
                        z = false;
                        i0Var2.s(false);
                    } else {
                        z = false;
                        i0Var2.j0(-200308270);
                        i0Var2.s(false);
                        qVarH2 = qVarI;
                    }
                    androidx.compose.ui.q qVarThen2 = qVarE.then(qVarH2);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarThen2);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function2);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
                    androidx.compose.ui.q qVarE2 = n2.e(qVarI, 1.0f);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarE2);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function2);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
                    androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
                    androidx.compose.ui.q qVarE3 = n2.e(qVarI, 1.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    androidx.compose.ui.q qVarE4 = androidx.compose.foundation.layout.n1.e(androidx.compose.foundation.layout.k.k(qVarE3, 16.0f), IntrinsicSize.Max);
                    if (z5) {
                        qVar = qVarI;
                    } else {
                        qVar = qVarI;
                        qVarI = androidx.compose.foundation.p.i(qVar, lVar, null, !z8, null, null, function0, 24);
                    }
                    androidx.compose.ui.q qVarThen3 = qVarE4.then(qVarI);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, z9 ? androidx.compose.ui.b.f6887j : androidx.compose.ui.b.f6888k, i0Var2, 0);
                    int iHashCode4 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarThen3);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function2);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
                    androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
                    androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function6);
                    androidx.compose.runtime.j.r(i0Var2, qVarD4, function7);
                    t1 t1Var = this.b;
                    boolean z10 = this.f76998i;
                    boolean z11 = this.f76999j;
                    in.swiggy.android.widget.compose.kit.y yVar = this.f76997h;
                    androidx.compose.ui.q qVar2 = qVar;
                    t1Var.s(x1Var, f4, z10, z8, z11, yVar, i0Var2, 0);
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    androidx.compose.foundation.layout.n1.a(i0Var2, n2.s(qVar2, 16.0f));
                    boolean z12 = z6;
                    t1Var.h(x1Var, z8, z12, z9, yVar, new androidx.compose.foundation.layout.r1(1.0f, true).then(z9 ? n2.c(qVar2, 1.0f) : qVar2), i0Var2, 0);
                    i0Var2.s(true);
                    t1Var.o(x1Var, yVar, i0Var2, 0);
                    i0Var2.s(true);
                    if (z12) {
                        i0Var2.j0(-1028999104);
                        androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(qVar2, androidx.compose.ui.b.f6880c);
                        com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
                        t1Var.j(x1Var, yVar, androidx.compose.foundation.layout.k.o(qVarA2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), i0Var2, 0);
                        z2 = false;
                    } else {
                        z2 = false;
                        i0Var2.j0(-1041963180);
                    }
                    i0Var2.s(z2);
                    i0Var2.s(true);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
