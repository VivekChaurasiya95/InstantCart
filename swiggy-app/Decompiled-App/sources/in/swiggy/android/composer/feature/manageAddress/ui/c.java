package in.swiggy.android.composer.feature.manageAddress.ui;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.unit.o;
import com.facebook.appevents.codeless.i;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f38005a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(23), false, 1260744969);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    public static final void a(final in.swiggy.android.composer.feature.manageAddress.state.b bVar, m mVar, int i2) {
        final in.swiggy.android.composer.feature.manageAddress.state.b bVar2;
        i0 i0Var;
        Function2 function2;
        Function2 function3;
        androidx.compose.foundation.layout.f fVar;
        Function1 function1;
        float f2;
        int i3;
        boolean z;
        i0 i0Var2;
        Function1 function4;
        androidx.compose.foundation.layout.f fVar2;
        androidx.compose.ui.f fVar3;
        Function0 function0;
        Function2 function5;
        Function2 function6;
        Function2 function7;
        boolean z2;
        ?? r3;
        i0 i0Var3;
        final int i4;
        int i5;
        boolean z3;
        i0 i0Var4;
        boolean z4;
        Function0 function8;
        bVar.getClass();
        i0 i0Var5 = (i0) mVar;
        i0Var5.l0(51636305);
        int i6 = i2 | (i0Var5.g(bVar) ? 4 : 2);
        if (i0Var5.Z(i6 & 1, (i6 & 3) != 2)) {
            n nVar = n.b;
            q qVarO = k.o(p.d(n2.w(n2.e(f0.g(nVar, "address_layout_parent"), 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.android.commonsui.ui.f.white), androidx.compose.ui.graphics.i0.b), 20.0f, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar5 = k.f3586a;
            i2 i2VarA = g2.a(fVar5, fVar4, i0Var5, 54);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            q qVarD = j.d(i0Var5, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function9 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function9);
            } else {
                i0Var5.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, i2VarA, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function11);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function12);
            Function1 function13 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function13);
            Function2 function14 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function14);
            in.swiggy.android.dls.icon.compose.b bVar3 = (in.swiggy.android.dls.icon.compose.b) bVar.f37970a.getValue();
            if (bVar3 == null) {
                i0Var5.j0(1153470619);
                i0Var5.s(false);
                function1 = function13;
                function3 = function11;
                fVar = fVar5;
                f2 = 1.0f;
                function2 = function10;
            } else {
                i0Var5.j0(1153470620);
                function2 = function10;
                function3 = function11;
                fVar = fVar5;
                function1 = function13;
                f2 = 1.0f;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var5, 3504, 16);
                i0Var5.s(false);
            }
            q qVarO2 = k.o(n2.w(n2.e(nVar, f2), null, 3), 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var5, 0);
            int iHashCode2 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
            q qVarD2 = j.d(i0Var5, qVarO2);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function9);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var5, function12, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD2, function14);
            float f3 = 6.0f;
            q qVarO3 = k.o(i.H(com.mixpanel.android.sessionreplay.extensions.a.a(f0.g(nVar, "text_address_title"))), 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            String str = (String) bVar.b.getValue();
            if (str == null) {
                str = "";
            }
            v1 v1Var = s5.b;
            Function2 function15 = function3;
            Function2 function16 = function2;
            Function1 function17 = function1;
            n nVar2 = nVar;
            in.swiggy.android.commons.utils.c.p(str, qVarO3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.android.commonsui.ui.f.blackGrape90), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1.b(((r5) i0Var5.k(v1Var)).f5929f, 0L, com.google.android.gms.dynamite.f.o0(15), null, null, 0L, 0, 0L, null, null, 16777213), false, i0Var5, 0, 0, 196088);
            q qVarO4 = k.o(i.H(com.mixpanel.android.sessionreplay.extensions.a.a(f0.g(nVar2, "text_address_detail"))), 6.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            String str2 = (String) bVar.f37971c.getValue();
            if (str2 == null) {
                str2 = "";
            }
            in.swiggy.android.commons.utils.c.p(str2, qVarO4, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.android.commonsui.ui.f.blackGrape70), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), com.google.android.gms.dynamite.f.o0(16), 0, false, 0, 0, null, b1.b(((r5) i0Var5.k(v1Var)).f5927d, 0L, com.google.android.gms.dynamite.f.o0(13), null, null, 0L, 0, 0L, null, null, 16777213), false, i0Var5, 0, 6, 195064);
            i0 i0Var6 = i0Var5;
            String str3 = (String) bVar.f37972d.getValue();
            if (str3 == null) {
                str3 = "";
            }
            if (com.facebook.appevents.j.C(Boolean.valueOf(str3.length() == 0))) {
                i0Var6.j0(-2138979395);
                i3 = -2144464969;
                in.swiggy.android.commons.utils.c.p(str3, k.o(i.H(com.mixpanel.android.sessionreplay.extensions.a.a(f0.g(nVar2, "text_address_contact"))), 6.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var6, in.swiggy.android.commonsui.ui.f.blackGrape70), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), com.google.android.gms.dynamite.f.o0(3), 0, false, 0, 0, null, b1.b(((r5) i0Var6.k(v1Var)).f5927d, 0L, com.google.android.gms.dynamite.f.o0(13), null, null, 0L, 0, 0L, null, null, 16777213), false, i0Var6, 0, 6, 195064);
                i0Var2 = i0Var6;
                z = false;
            } else {
                i3 = -2144464969;
                z = false;
                i0Var6.j0(-2144464969);
                i0Var2 = i0Var6;
            }
            i0Var2.s(z);
            Boolean bool = (Boolean) bVar.f37973e.getValue();
            if (bool != null ? bool.booleanValue() : false) {
                i0Var2.j0(-2138123113);
                q qVarD3 = p.d(k.o(f0.g(nVar2, "address_inaccuracy_warning_layout"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), androidx.compose.ui.graphics.i0.c(4294962415L), androidx.compose.foundation.shape.g.b(12.0f));
                androidx.compose.foundation.layout.f fVar6 = fVar;
                i2 i2VarA2 = g2.a(fVar6, fVar4, i0Var2, 0);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD4 = j.d(i0Var2, qVarD3);
                i0Var2.n0();
                if (i0Var2.S) {
                    function8 = function9;
                    i0Var2.l(function8);
                } else {
                    function8 = function9;
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA2, function16);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function15);
                androidx.activity.a.u(iHashCode3, i0Var2, function12, i0Var2, function17);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function14);
                i0 i0Var7 = i0Var2;
                function4 = function17;
                function7 = function14;
                function6 = function15;
                function5 = function16;
                function0 = function8;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_warning, i0Var2, 0), null, k.o(nVar2, 8.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                q qVarN = k.n(nVar2, 4.0f, 4.0f, 6.0f, 4.0f);
                String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var7, in.swiggy.android.composer.d.address_inaccuracy_warning_string);
                b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1366d;
                long jO0 = com.google.android.gms.dynamite.f.o0(12);
                long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var7, in.swiggy.android.composer.a.red_error);
                long jN0 = com.google.android.gms.dynamite.f.n0(0.03d);
                com.google.android.gms.dynamite.f.M(jN0);
                nVar2 = nVar2;
                f3 = 6.0f;
                fVar2 = fVar6;
                fVar3 = fVar4;
                in.swiggy.android.commons.utils.c.p(strA, qVarN, jN, jO0, null, com.google.android.gms.dynamite.f.F0(jN0 & 1095216660480L, -o.c(jN0)), new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1Var, false, i0Var7, 3072, 0, 195952);
                i0 i0Var8 = i0Var7;
                z2 = true;
                i0Var8.s(true);
                r3 = 0;
                i0Var3 = i0Var8;
            } else {
                int i7 = i3;
                function4 = function17;
                fVar2 = fVar;
                fVar3 = fVar4;
                function0 = function9;
                function5 = function16;
                function6 = function15;
                function7 = function14;
                z2 = true;
                r3 = 0;
                i0Var2.j0(i7);
                i0Var3 = i0Var2;
            }
            i0Var3.s(r3);
            n nVar3 = nVar2;
            q qVarO5 = k.o(nVar3, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA3 = g2.a(fVar2, fVar3, i0Var3, r3);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            q qVarD5 = j.d(i0Var3, qVarO5);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA3, function5);
            androidx.compose.runtime.j.r(i0Var3, kVarM4, function6);
            androidx.activity.a.u(iHashCode4, i0Var3, function12, i0Var3, function4);
            androidx.compose.runtime.j.r(i0Var3, qVarD5, function7);
            q qVarO6 = k.o(f0.g(nVar3, "button_edit"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 5);
            Object objU = i0Var3.U();
            Object obj = l.f6605a;
            if (objU == obj) {
                objU = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            int i8 = i6 & 14;
            boolean z5 = i8 == 4 ? z2 : false;
            Object objU2 = i0Var3.U();
            if (z5 || objU2 == obj) {
                final int i9 = 0;
                objU2 = new Function0() { // from class: in.swiggy.android.composer.feature.manageAddress.ui.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i10 = i9;
                        in.swiggy.android.composer.feature.manageAddress.state.b bVar4 = bVar;
                        switch (i10) {
                            case 0:
                                bVar4.f37974f.invoke();
                                break;
                            case 1:
                                bVar4.f37975g.invoke();
                                break;
                            default:
                                bVar4.f37976h.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(objU2);
            }
            q qVarI = p.i(qVarO6, lVar, null, false, null, null, (Function0) objU2, 28);
            b1 b1VarK = in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var3.k(v1Var)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var3);
            i0Var3.j0(468356887);
            v1 v1Var2 = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var3.k(v1Var2);
            i0Var3.s(false);
            i0 i0Var9 = i0Var3;
            in.swiggy.android.commons.utils.c.p("EDIT", qVarI, wVar.T0(), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1VarK, false, i0Var9, 6, 0, 196088);
            q qVarO7 = k.o(f0.g(nVar3, "button_delete"), 24.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 4);
            Object objU3 = i0Var9.U();
            if (objU3 == obj) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var9);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU3;
            boolean z6 = i8 == 4;
            Object objU4 = i0Var9.U();
            if (z6 || objU4 == obj) {
                i4 = 1;
                objU4 = new Function0() { // from class: in.swiggy.android.composer.feature.manageAddress.ui.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i10 = i4;
                        in.swiggy.android.composer.feature.manageAddress.state.b bVar4 = bVar;
                        switch (i10) {
                            case 0:
                                bVar4.f37974f.invoke();
                                break;
                            case 1:
                                bVar4.f37975g.invoke();
                                break;
                            default:
                                bVar4.f37976h.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var9.t0(objU4);
            } else {
                i4 = 1;
            }
            q qVarI2 = p.i(qVarO7, lVar2, null, false, null, null, (Function0) objU4, 28);
            b1 b1VarK2 = in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var9.k(v1Var)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var9);
            i0Var9.j0(468356887);
            w wVar2 = (w) i0Var9.k(v1Var2);
            i0Var9.s(false);
            bVar2 = bVar;
            in.swiggy.android.commons.utils.c.p("DELETE", qVarI2, wVar2.T0(), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1VarK2, false, i0Var9, 6, 0, 196088);
            i0 i0Var10 = i0Var9;
            Boolean bool2 = (Boolean) bVar2.f37977i.getValue();
            if (bool2 != null ? bool2.booleanValue() : false) {
                i0Var10.j0(307349196);
                q qVarO8 = k.o(f0.g(nVar3, "button_share"), 24.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 4);
                Object objU5 = i0Var10.U();
                if (objU5 == obj) {
                    objU5 = androidx.camera.camera2.internal.l.e(i0Var10);
                }
                androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU5;
                i5 = 4;
                boolean z7 = i8 == 4;
                Object objU6 = i0Var10.U();
                if (z7 || objU6 == obj) {
                    final int i10 = 2;
                    objU6 = new Function0() { // from class: in.swiggy.android.composer.feature.manageAddress.ui.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i11 = i10;
                            in.swiggy.android.composer.feature.manageAddress.state.b bVar4 = bVar2;
                            switch (i11) {
                                case 0:
                                    bVar4.f37974f.invoke();
                                    break;
                                case 1:
                                    bVar4.f37975g.invoke();
                                    break;
                                default:
                                    bVar4.f37976h.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var10.t0(objU6);
                }
                q qVarI3 = p.i(qVarO8, lVar3, null, false, null, null, (Function0) objU6, 28);
                b1 b1VarK3 = in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var10.k(v1Var)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var10);
                i0Var10.j0(468356887);
                w wVar3 = (w) i0Var10.k(v1Var2);
                i0Var10.s(false);
                in.swiggy.android.commons.utils.c.p("SHARE", qVarI3, wVar3.T0(), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1VarK3, false, i0Var10, 6, 0, 196088);
                i0Var4 = i0Var10;
                z3 = false;
            } else {
                i5 = 4;
                z3 = false;
                i0Var10.j0(297506355);
                i0Var4 = i0Var10;
            }
            i0Var4.s(z3);
            i0Var4.s(true);
            Boolean bool3 = (Boolean) bVar2.f37978j.getValue();
            if (bool3 != null ? bool3.booleanValue() : false) {
                i0Var4.j0(-2133549156);
                in.swiggy.android.composer.common.g.d(in.swiggy.android.commonsui.ui.f.blackGrape10, 6, i5, i0Var4, null);
                z4 = false;
            } else {
                z4 = false;
                i0Var4.j0(-2144464969);
            }
            i0Var4.s(z4);
            i0Var4.s(true);
            i0Var4.s(true);
            i0Var = i0Var4;
        } else {
            bVar2 = bVar;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(bVar2, i2, 17);
        }
    }

    public static final void b(q qVar, in.swiggy.android.composer.feature.manageAddress.state.d dVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-464038936);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(dVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(dVar.f37984a, i0Var, 0);
            n nVar = n.b;
            p.a(cVarA0, null, n2.o(f0.g(n2.y(nVar, null, 3), "view_image"), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_240dp)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, dVar.b), f0.g(k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_52dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_28dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), "view_title"), b1.b(com.google.android.gms.dynamite.f.q0(i0Var).f44742k, com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 2, new androidx.compose.ui.text.style.j(3), 0, false, i0Var, 3072, 224);
            i.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, dVar.f37985c), f0.g(k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_52dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), "view_description"), b1.b(com.google.android.gms.dynamite.f.q0(i0Var).f44743l, com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 2, new androidx.compose.ui.text.style.j(3), 0, false, i0Var, 3072, 224);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(qVar, dVar, i2, 10);
        }
    }

    public static final void c(in.swiggy.android.composer.feature.manageAddress.state.g gVar, m mVar, int i2) {
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1037864358);
        int i3 = 2;
        int i4 = (i0Var.g(gVar) ? 4 : 2) | i2;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            q qVarO = k.o(p.d(n2.w(n2.e(n.b, 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, gVar.f38000f), androidx.compose.ui.graphics.i0.b), 2.0f, 12.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarO);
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
            in.swiggy.android.composer.common.g.j(androidx.compose.runtime.internal.g.d(-496381452, new in.swiggy.android.composer.feature.manageAddress.c(gVar, i5), i0Var), i0Var, 6);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(gVar, i2, i3);
        }
    }

    public static final void d(in.swiggy.android.composer.feature.manageAddress.state.g gVar, m mVar, int i2) {
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(407569563);
        int i3 = (i0Var.g(gVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1713812976, new g(gVar), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(gVar, i2, i4);
        }
    }

    public static final androidx.compose.ui.text.h e(String str) {
        int i2;
        int i3;
        StringBuilder sb = new StringBuilder(16);
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        int length = str.length();
        int i4 = 0;
        while (true) {
            i2 = -1;
            if (i4 >= length) {
                i3 = -1;
                break;
            }
            if (str.charAt(i4) == '{') {
                i3 = i4;
                break;
            }
            i4++;
        }
        int length2 = str.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i5 = length2 - 1;
                if (str.charAt(length2) == '}') {
                    i2 = length2;
                    break;
                }
                if (i5 < 0) {
                    break;
                }
                length2 = i5;
            }
        }
        if (i3 < 0 || i3 > str.length() || i2 < 0 || i2 > str.length() || i3 > i2) {
            sb.append(str);
        } else {
            sb.append(StringsKt.Y(StringsKt.Y(new StringBuilder(str), i2, i2 + 1), i3, i3 + 1).toString());
            arrayList.add(new androidx.compose.ui.text.c(null, i3, i2 - 1, 8, new s0(0L, 0L, t.f8456j, null, null, in.swiggy.android.composer.theme.a.f38994a, null, 0L, null, null, null, 0L, null, null, 65499)));
        }
        String string = sb.toString();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i6)).a(sb.length()));
        }
        return new androidx.compose.ui.text.h(string, arrayList2);
    }
}
