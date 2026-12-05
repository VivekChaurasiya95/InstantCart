package in.swiggy.address.searchLocation.ui;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.f0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.menu.header.compose.s;
import in.swiggy.android.widget.restaurant.card.compose.u0;
import in.swiggy.android.widget.restaurant.card.compose.v0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28831a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f28834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f28835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f28837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f28838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f28839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f28840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f28841l;

    public /* synthetic */ i(y2 y2Var, androidx.compose.foundation.interaction.l lVar, v0 v0Var, Function0 function0, u0 u0Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, y yVar) {
        this.f28836g = y2Var;
        this.f28837h = lVar;
        this.f28838i = v0Var;
        this.f28839j = function0;
        this.f28840k = u0Var;
        this.b = z;
        this.f28832c = z2;
        this.f28833d = z3;
        this.f28834e = z4;
        this.f28835f = z5;
        this.f28841l = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28831a;
        Object obj3 = this.f28841l;
        Object obj4 = this.f28840k;
        Object obj5 = this.f28839j;
        Object obj6 = this.f28838i;
        Object obj7 = this.f28837h;
        Object obj8 = this.f28836g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                n.b((List) obj8, (in.swiggy.address.searchLocation.actionHandler.a) obj7, (String) obj6, this.b, (in.swiggy.address.ui.addAddress.b) obj5, this.f28832c, this.f28833d, this.f28834e, (in.swiggy.koordinates.core.e) obj4, this.f28835f, (in.swiggy.address.searchLocation.sources.data.c) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(65));
                break;
            default:
                y2 y2Var = (y2) obj8;
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj7;
                final v0 v0Var = (v0) obj6;
                Function0 function0 = (Function0) obj5;
                final u0 u0Var = (u0) obj4;
                final y yVar = (y) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    long jQ1 = wVar.Q1();
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.n.b, "card_container"), 1.0f), 16.0f, 10.0f);
                    boolean zG = i0Var.g(y2Var);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new s(y2Var, 3);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(androidx.compose.ui.graphics.i0.h(qVarL, (Function1) objU), lVar, null, !v0Var.L, null, null, function0, 24);
                    final boolean z = this.b;
                    final boolean z2 = this.f28832c;
                    final boolean z3 = this.f28833d;
                    final boolean z4 = this.f28834e;
                    final boolean z5 = this.f28835f;
                    f0.c(qVarI, fVarB, jQ1, null, 4.0f, androidx.compose.runtime.internal.g.d(-1539545650, new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.r0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj9, Object obj10) {
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj9;
                            int iIntValue2 = ((Integer) obj10).intValue();
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                final v0 v0Var2 = v0Var;
                                final u0 u0Var2 = u0Var;
                                final boolean z6 = z;
                                final boolean z7 = z2;
                                final boolean z8 = z3;
                                final boolean z9 = z4;
                                final boolean z10 = z5;
                                final in.swiggy.android.widget.compose.kit.y yVar2 = yVar;
                                z2.a(null, null, false, androidx.compose.runtime.internal.g.d(-1779066844, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.s0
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
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                        String str;
                                        float f2;
                                        boolean z11;
                                        androidx.compose.foundation.layout.y yVar3 = (androidx.compose.foundation.layout.y) obj11;
                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj12;
                                        int iIntValue3 = ((Integer) obj13).intValue();
                                        float f3 = u0.f77103c;
                                        yVar3.getClass();
                                        if ((iIntValue3 & 6) == 0) {
                                            iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).g(yVar3) ? 4 : 2;
                                        }
                                        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                                        if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h);
                                            v0 v0Var3 = v0Var2;
                                            String str2 = v0Var3.f77121c;
                                            int i3 = v0Var3.p;
                                            String str3 = v0Var3.f77128j;
                                            boolean zG2 = i0Var3.g(str2);
                                            Object objU2 = i0Var3.U();
                                            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                            if (zG2 || objU2 == w0Var) {
                                                objU2 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0L));
                                                i0Var3.t0(objU2);
                                            }
                                            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU2;
                                            boolean zG3 = i0Var3.g(v0Var3.f77121c);
                                            Object objU3 = i0Var3.U();
                                            if (zG3 || objU3 == w0Var) {
                                                objU3 = androidx.compose.runtime.t.p(0);
                                                i0Var3.t0(objU3);
                                            }
                                            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU3;
                                            boolean z12 = ((str3 == null || StringsKt.T(str3)) && ((str = v0Var3.f77129k) == null || StringsKt.T(str))) ? false : true;
                                            float fN0 = dVar.n0((int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a >> 32));
                                            if (z12) {
                                                if (androidx.compose.ui.unit.g.b(fN0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 0) {
                                                    fN0 = u0.f77107g;
                                                }
                                                f2 = fN0;
                                            } else {
                                                f2 = f3;
                                            }
                                            if (z12) {
                                                f3 = f2 + f3;
                                            }
                                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7);
                                            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                                            int iHashCode = Long.hashCode(i0Var3.T);
                                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarO);
                                            androidx.compose.ui.node.g.N0.getClass();
                                            Function0 function1 = androidx.compose.ui.node.f.b;
                                            i0Var3.n0();
                                            if (i0Var3.S) {
                                                i0Var3.l(function1);
                                            } else {
                                                i0Var3.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                                            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                                            boolean zG4 = i0Var3.g(h1Var2);
                                            Object objU4 = i0Var3.U();
                                            if (zG4 || objU4 == w0Var) {
                                                objU4 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(7, h1Var2);
                                                i0Var3.t0(objU4);
                                            }
                                            androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(nVar, (Function1) objU4);
                                            u0 u0Var3 = u0Var2;
                                            u0Var3.o(v0Var3, z6, z7, z8, z9, z10, yVar2, f2, qVarH, i0Var3, 0);
                                            u0Var3.n(v0Var3, f2, i0Var3, 0);
                                            u0Var3.q(v0Var3, f3, i0Var3, 0);
                                            u0Var3.p(v0Var3, i0Var3, 0);
                                            i0Var3.s(true);
                                            if (!z12 || ((Number) h1Var2.getValue()).intValue() <= 0) {
                                                z11 = false;
                                                i0Var3.j0(-292164450);
                                            } else {
                                                i0Var3.j0(-282020940);
                                                int iS = ((int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a & 4294967295L)) > 0 ? (int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a & 4294967295L) : dVar.S(36.0f);
                                                boolean z13 = i3 != 0;
                                                int iIntValue4 = ((Number) h1Var2.getValue()).intValue() - (iS / 2);
                                                if (iIntValue4 < 0) {
                                                    iIntValue4 = 0;
                                                }
                                                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6880c;
                                                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                                                androidx.compose.ui.q qVarA = wVar2.a(nVar, gVar);
                                                boolean zE = i0Var3.e(iIntValue4);
                                                Object objU5 = i0Var3.U();
                                                if (zE || objU5 == w0Var) {
                                                    objU5 = new in.swiggy.android.cappingsdk.data.dao.b(iIntValue4, 10);
                                                    i0Var3.t0(objU5);
                                                }
                                                androidx.compose.ui.q qVarL2 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.layout.n1.f(qVarA, (Function1) objU5), 1.0f);
                                                boolean zG5 = i0Var3.g(h1Var);
                                                Object objU6 = i0Var3.U();
                                                if (zG5 || objU6 == w0Var) {
                                                    objU6 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(8, h1Var);
                                                    i0Var3.t0(objU6);
                                                }
                                                u0Var3.s(v0Var3, androidx.compose.ui.layout.f0.h(qVarL2, (Function1) objU6), i0Var3, 0);
                                                if (z13) {
                                                    i0Var3.j0(-280978937);
                                                    int iS2 = (iIntValue4 - (dVar.S(u0.f77109i) - dVar.S(u0.f77110j))) + ((str3 == null || StringsKt.T(str3)) ? dVar.S(-4.0f) : 0);
                                                    androidx.compose.ui.q qVarA2 = wVar2.a(nVar, gVar);
                                                    boolean zE2 = i0Var3.e(iS2);
                                                    Object objU7 = i0Var3.U();
                                                    if (zE2 || objU7 == w0Var) {
                                                        objU7 = new in.swiggy.android.cappingsdk.data.dao.b(iS2, 11);
                                                        i0Var3.t0(objU7);
                                                    }
                                                    z11 = false;
                                                    u0Var3.r(i3, 0, i0Var3, com.facebook.appevents.codeless.i.L(androidx.compose.foundation.layout.n1.f(qVarA2, (Function1) objU7), 2.0f));
                                                } else {
                                                    z11 = false;
                                                    i0Var3.j0(-292164450);
                                                }
                                                i0Var3.s(z11);
                                            }
                                            i0Var3.s(z11);
                                        } else {
                                            i0Var3.c0();
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var2), i0Var2, 3072, 7);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 1769472, 24);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(List list, in.swiggy.address.searchLocation.actionHandler.a aVar, String str, boolean z, in.swiggy.address.ui.addAddress.b bVar, boolean z2, boolean z3, boolean z4, in.swiggy.koordinates.core.e eVar, boolean z5, in.swiggy.address.searchLocation.sources.data.c cVar, int i2) {
        this.f28836g = list;
        this.f28837h = aVar;
        this.f28838i = str;
        this.b = z;
        this.f28839j = bVar;
        this.f28832c = z2;
        this.f28833d = z3;
        this.f28834e = z4;
        this.f28840k = eVar;
        this.f28835f = z5;
        this.f28841l = cVar;
    }
}
