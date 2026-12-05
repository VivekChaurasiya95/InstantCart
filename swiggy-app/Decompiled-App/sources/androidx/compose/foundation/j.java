package androidx.compose.foundation;

import android.view.View;
import androidx.compose.material.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import in.swiggy.android.accounts.components.data.header.ReferAndEarnUiMode;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3513a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3515d;

    public /* synthetic */ j(in.swiggy.android.compose.screen.host.composable.model.a aVar, androidx.compose.ui.q qVar, androidx.compose.ui.q qVar2) {
        this.f3513a = 25;
        this.f3514c = aVar;
        this.b = qVar;
        this.f3515d = qVar2;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x06e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v25 */
    private final Object a(Object obj, Object obj2) {
        boolean z;
        ?? r13;
        Object obj3;
        String icon;
        String str;
        ?? r15;
        Object obj4;
        Object obj5;
        androidx.compose.ui.n nVar;
        boolean z2;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2;
        boolean z3;
        Object obj6;
        final in.swiggy.android.accounts.components.data.header.t tVar = (in.swiggy.android.accounts.components.data.header.t) this.b;
        swiggy.android.tejas.feature.referral.model.a aVar = tVar.f29399m;
        Integer num = tVar.f29398l;
        String str2 = tVar.f29388a;
        final View view = (View) this.f3514c;
        final Haptic haptic = (Haptic) this.f3515d;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
            ReferAndEarnUiMode referAndEarnUiMode = tVar.q;
            ReferAndEarnUiMode referAndEarnUiMode2 = ReferAndEarnUiMode.V1;
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            Object obj7 = androidx.compose.runtime.l.f6605a;
            if (referAndEarnUiMode == referAndEarnUiMode2) {
                i0Var3.j0(1305728209);
                String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.double_tap_to_open, new Object[]{str2}, i0Var3);
                boolean zG = i0Var3.g(strZ);
                Object objU = i0Var3.U();
                Object obj8 = objU;
                if (zG || objU == obj7) {
                    Object i1Var = new androidx.compose.material.i1(strZ, 12);
                    i0Var3.t0(i1Var);
                    obj8 = i1Var;
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(nVar2, (Function1) obj8);
                Object objU2 = i0Var3.U();
                Object objE = objU2;
                if (objU2 == obj7) {
                    objE = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
                boolean zI = i0Var3.i(view) | i0Var3.e(haptic.ordinal()) | i0Var3.i(tVar);
                Object objU3 = i0Var3.U();
                Object obj9 = objU3;
                if (zI || objU3 == obj7) {
                    final int i2 = 1;
                    Object obj10 = new Function0() { // from class: in.swiggy.android.accounts.components.ui.header.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i3 = i2;
                            in.swiggy.android.accounts.components.data.header.t tVar2 = tVar;
                            Haptic haptic2 = haptic;
                            View view2 = view;
                            switch (i3) {
                                case 0:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic2);
                                    tVar2.f29395i.invoke();
                                    break;
                                default:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic2);
                                    tVar2.f29395i.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var3.t0(obj10);
                    obj9 = obj10;
                }
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(p.d(p.i(qVarA, lVar, null, false, null, null, (Function0) obj9, 28), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.white), u0Var), 16.0f, 14.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var3, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
                int i3 = in.swiggy.android.composer.d.test_tag_item_swiggy_cbcc;
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                androidx.compose.ui.q qVarG = androidx.compose.ui.platform.h2.g(nVar2, in.swiggy.android.widget.instamart.grid.di.a.z(i3, new Object[]{lowerCase}, i0Var3));
                Object objU4 = i0Var3.U();
                if (objU4 == obj7) {
                    Object eVar2 = new in.swiggy.android.accounts.components.ui.header.e(5);
                    i0Var3.t0(eVar2);
                    obj5 = eVar2;
                } else {
                    obj5 = objU4;
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) obj5);
                androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var3, 48);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarB);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function1);
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function5);
                if (tVar.f29396j != null) {
                    i0Var3.j0(-519280819);
                    nVar = nVar2;
                    in.swiggy.android.commons.utils.c.p(tVar.f29396j, androidx.compose.foundation.layout.n2.s(nVar2, 24.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.blackGrape90), ((androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h)).z(tVar.f29397k + 1), null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, (androidx.compose.ui.text.b1) in.swiggy.android.widget.list.label.di.a.B().f1368f, false, i0Var3, 48, 0, 196080);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                } else {
                    nVar = nVar2;
                    if (num != null) {
                        i0Var3.j0(-518631865);
                        z2 = false;
                        p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var3, 0), "", androidx.compose.foundation.layout.n2.s(nVar, 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 440, 120);
                        i0Var = i0Var3;
                    } else {
                        androidx.compose.runtime.i0 i0Var4 = i0Var3;
                        z2 = false;
                        i0Var4.j0(-525316612);
                        i0Var = i0Var4;
                    }
                    i0Var.s(z2);
                    i0Var2 = i0Var;
                }
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var2, 48);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                androidx.compose.runtime.i0 i0Var5 = i0Var2;
                com.facebook.internal.x.g(tVar.f29388a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8104);
                i0Var5.s(true);
                androidx.compose.ui.n nVar3 = nVar;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var5, 0), "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.android.commonsui.ui.f.blackGrape40), 5), i0Var5, 56, 60);
                i0Var5.s(true);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var5, 0);
                int iHashCode4 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var5.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var5, qVarO3);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, a0VarA2, function2);
                androidx.compose.runtime.j.r(i0Var5, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var5, function4, i0Var5, function1);
                androidx.compose.runtime.j.r(i0Var5, qVarD4, function5);
                boolean zI2 = i0Var5.i(tVar);
                Object objU5 = i0Var5.U();
                if (zI2 || objU5 == obj7) {
                    z3 = false;
                    final boolean z4 = false ? 1 : 0;
                    Object obj11 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj12) {
                            int i4 = z4;
                            in.swiggy.android.accounts.components.data.header.t tVar2 = tVar;
                            b0 b0Var = (b0) obj12;
                            switch (i4) {
                                case 0:
                                    b0Var.getClass();
                                    y.h(b0Var, tVar2.f29389c + ". " + tVar2.f29390d);
                                    break;
                                default:
                                    b0Var.getClass();
                                    y.h(b0Var, tVar2.f29389c + ". " + tVar2.f29390d);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var5.t0(obj11);
                    obj6 = obj11;
                } else {
                    z3 = false;
                    obj6 = objU5;
                }
                androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(nVar3, (Function1) obj6);
                i0Var5.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var5.s(z3);
                kotlin.jvm.internal.u.b(qVarA2, androidx.compose.foundation.shape.g.b(16.0f), 0L, 0L, com.facebook.appevents.j.a(wVar.m1(), 1.0f), 4.0f, in.swiggy.android.accounts.components.ui.header.g.f29443a, i0Var5, 1769472, 12);
                androidx.compose.foundation.layout.n1.a(i0Var5, androidx.compose.foundation.layout.n2.g(nVar3, 8.0f));
                i0Var5.s(true);
                i0Var5.s(true);
                i0Var5.s(false);
            } else if (referAndEarnUiMode == ReferAndEarnUiMode.V2) {
                i0Var3.j0(1309809142);
                boolean zI3 = i0Var3.i(view) | i0Var3.e(haptic.ordinal());
                Object objU6 = i0Var3.U();
                if (zI3 || objU6 == obj7) {
                    r15 = 0;
                    final boolean z5 = false ? 1 : 0;
                    Object obj12 = new Function0() { // from class: in.swiggy.android.accounts.components.ui.header.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (z5) {
                                case 0:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                                    break;
                                default:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var3.t0(obj12);
                    obj4 = obj12;
                } else {
                    r15 = 0;
                    obj4 = objU6;
                }
                in.swiggy.android.accounts.components.ui.header.t.i(tVar, (Function0) obj4, i0Var3, r15);
                i0Var3.s(r15);
            } else if (referAndEarnUiMode == ReferAndEarnUiMode.V3) {
                i0Var3.j0(1310011355);
                boolean zI4 = i0Var3.i(view) | i0Var3.e(haptic.ordinal());
                Object objU7 = i0Var3.U();
                Object obj13 = objU7;
                if (zI4 || objU7 == obj7) {
                    final int i4 = 1;
                    Object obj14 = new Function0() { // from class: in.swiggy.android.accounts.components.ui.header.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i4) {
                                case 0:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                                    break;
                                default:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var3.t0(obj14);
                    obj13 = obj14;
                }
                in.swiggy.android.accounts.components.ui.header.t.j(null, tVar, (Function0) obj13, i0Var3, 0, 1);
                i0Var3.s(false);
            } else {
                i0Var3.j0(1310362647);
                i0Var3.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                i0Var3.s(false);
                androidx.compose.ui.q qVarG2 = androidx.compose.ui.platform.h2.g(p.d(nVar2, wVar2.Q1(), u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.composer.d.test_tag_item_swiggy_refer_and_earn));
                Object objU8 = i0Var3.U();
                Object objE2 = objU8;
                if (objU8 == obj7) {
                    objE2 = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objE2;
                androidx.compose.material.z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
                boolean zI5 = i0Var3.i(view) | i0Var3.e(haptic.ordinal()) | i0Var3.i(tVar);
                Object objU9 = i0Var3.U();
                Object obj15 = objU9;
                if (zI5 || objU9 == obj7) {
                    final int i5 = 0;
                    Object obj16 = new Function0() { // from class: in.swiggy.android.accounts.components.ui.header.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i5;
                            in.swiggy.android.accounts.components.data.header.t tVar2 = tVar;
                            Haptic haptic2 = haptic;
                            View view2 = view;
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic2);
                                    tVar2.f29395i.invoke();
                                    break;
                                default:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic2);
                                    tVar2.f29395i.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var3.t0(obj16);
                    obj15 = obj16;
                }
                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(p.i(qVarG2, lVar2, z2VarA, false, null, null, (Function0) obj15, 28), 16.0f, in.swiggy.android.composer.utils.a.b(24.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                int iHashCode5 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarO4);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                Function2 function7 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var3, a0VarA3, function7);
                Function2 function8 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var3, kVarM5, function8);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                Function2 function9 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var3, numValueOf2, function9);
                Function1 function10 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var3, function10);
                Function2 function11 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var3, qVarD5, function11);
                androidx.compose.foundation.layout.i2 i2VarA3 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var3, 48);
                int iHashCode6 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var3.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var3, nVar2);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA3, function7);
                androidx.compose.runtime.j.r(i0Var3, kVarM6, function8);
                androidx.activity.a.u(iHashCode6, i0Var3, function9, i0Var3, function10);
                androidx.compose.foundation.layout.r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD6, function11, 1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                int iHashCode7 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var3.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var3, r1VarH);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, a0VarA4, function7);
                androidx.compose.runtime.j.r(i0Var3, kVarM7, function8);
                androidx.activity.a.u(iHashCode7, i0Var3, function9, i0Var3, function10);
                androidx.compose.runtime.j.r(i0Var3, qVarD7, function11);
                androidx.compose.foundation.layout.i2 i2VarA4 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var3, 48);
                int iHashCode8 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var3.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var3, nVar2);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA4, function7);
                androidx.compose.runtime.j.r(i0Var3, kVarM8, function8);
                androidx.activity.a.u(iHashCode8, i0Var3, function9, i0Var3, function10);
                androidx.compose.runtime.j.r(i0Var3, qVarD8, function11);
                com.facebook.internal.x.g(tVar.f29388a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8184);
                if (tVar.n) {
                    com.swiggy.assure.v1.x0.t(i0Var3, -1700998312, nVar2, 2.0f, i0Var3);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_new, i0Var3, 0);
                    i0Var3.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var3.s(false);
                    d0Var.getClass();
                    p.a(cVarA0, null, androidx.compose.foundation.layout.k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 56, 120);
                    z = false;
                } else {
                    z = false;
                    i0Var3.j0(-1711482791);
                }
                i0Var3.s(z);
                i0Var3.s(true);
                com.facebook.internal.x.g(tVar.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                i0Var3.s(true);
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var3, 0), "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.blackGrape40), 5), i0Var3, 56, 60);
                i0Var3.s(true);
                if (((Boolean) tVar.r.getF87262a()).booleanValue()) {
                    i0Var3.j0(1399514400);
                    String str3 = "";
                    if (aVar == null || (icon = aVar.getIcon()) == null) {
                        icon = "";
                    }
                    if (aVar != null && (str = aVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String()) != null) {
                        str3 = str;
                    }
                    r13 = 0;
                    in.swiggy.android.accounts.components.ui.header.t.k(icon, str3, i0Var3, 0);
                } else {
                    r13 = 0;
                    i0Var3.j0(1387790231);
                }
                i0Var3.s(r13);
                androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA5 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, r13);
                int iHashCode9 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM9 = i0Var3.m();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var3, qVarO5);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, a0VarA5, function7);
                androidx.compose.runtime.j.r(i0Var3, kVarM9, function8);
                androidx.activity.a.u(iHashCode9, i0Var3, function9, i0Var3, function10);
                androidx.compose.runtime.j.r(i0Var3, qVarD9, function11);
                boolean zI6 = i0Var3.i(tVar);
                Object objU10 = i0Var3.U();
                if (zI6) {
                    final int i6 = 1;
                    Object obj17 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj18) {
                            int i7 = i6;
                            in.swiggy.android.accounts.components.data.header.t tVar2 = tVar;
                            b0 b0Var = (b0) obj18;
                            switch (i7) {
                                case 0:
                                    b0Var.getClass();
                                    y.h(b0Var, tVar2.f29389c + ". " + tVar2.f29390d);
                                    break;
                                default:
                                    b0Var.getClass();
                                    y.h(b0Var, tVar2.f29389c + ". " + tVar2.f29390d);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var3.t0(obj17);
                    obj3 = obj17;
                } else {
                    obj3 = objU10;
                    if (objU10 == obj7) {
                        final int i7 = 1;
                        Object obj18 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.o
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj19) {
                                int i8 = i7;
                                in.swiggy.android.accounts.components.data.header.t tVar2 = tVar;
                                b0 b0Var = (b0) obj19;
                                switch (i8) {
                                    case 0:
                                        b0Var.getClass();
                                        y.h(b0Var, tVar2.f29389c + ". " + tVar2.f29390d);
                                        break;
                                    default:
                                        b0Var.getClass();
                                        y.h(b0Var, tVar2.f29389c + ". " + tVar2.f29390d);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var3.t0(obj18);
                        obj3 = obj18;
                    }
                }
                androidx.compose.ui.q qVarA3 = androidx.compose.ui.semantics.r.a(nVar2, (Function1) obj3);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                i0Var3.s(false);
                kotlin.jvm.internal.u.b(qVarA3, androidx.compose.foundation.shape.g.b(16.0f), 0L, 0L, com.facebook.appevents.j.a(wVar3.m1(), 1.0f), 4.0f, androidx.compose.runtime.internal.g.d(-2054484835, new androidx.compose.animation.core.g0(tVar, 25), i0Var3), i0Var3, 1769472, 12);
                androidx.compose.foundation.layout.n1.a(i0Var3, androidx.compose.foundation.layout.n2.g(nVar2, 8.0f));
                i0Var3.s(true);
                i0Var3.s(true);
                i0Var3.s(false);
            }
        } else {
            i0Var3.c0();
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v163, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v173 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v59 java.lang.Object, still in use, count: 2, list:
          (r3v59 java.lang.Object) from 0x013b: PHI (r3 I:??) = (r3v56 java.lang.Object), (r3v59 java.lang.Object) binds: [B:41:0x013a, B:291:0x013b] A[DONT_GENERATE, DONT_INLINE]
          (r3v59 java.lang.Object) from 0x012f: CHECK_CAST (in.swiggy.android.widget.discovery.facets.compose.kit.b) (r3v59 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r43, java.lang.Object r44) {
        /*
            Method dump skipped, instruction units count: 3186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.j.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2, Object obj3) {
        this.f3513a = i2;
        this.b = obj;
        this.f3514c = obj2;
        this.f3515d = obj3;
    }

    public /* synthetic */ j(in.swiggy.android.accounts.dataModel.d dVar, androidx.compose.ui.q qVar, Haptic haptic, int i2, int i3) {
        this.f3513a = i3;
        this.f3514c = dVar;
        this.b = qVar;
        this.f3515d = haptic;
    }

    public /* synthetic */ j(int i2, int i3, androidx.compose.ui.q qVar, Object obj, Object obj2) {
        this.f3513a = i3;
        this.f3514c = obj;
        this.f3515d = obj2;
        this.b = qVar;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f3513a = i3;
        this.b = obj;
        this.f3514c = obj2;
        this.f3515d = obj3;
    }
}
