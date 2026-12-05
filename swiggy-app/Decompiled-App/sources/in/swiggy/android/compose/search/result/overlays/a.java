package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f36987a = new androidx.compose.runtime.internal.f(new yf(5), false, 1141189568);

    public static final void a(final f0 f0Var, final boolean z, final Function0 function0, final Function0 function1, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Object searchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1;
        androidx.compose.animation.core.b bVar;
        Boolean bool;
        androidx.compose.animation.core.b bVar2;
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(64848524);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(f0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU2;
            final h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var);
            final h1 h1VarW2 = androidx.compose.runtime.t.w(function1, i0Var);
            final float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_12dp);
            final float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_16dp);
            float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(fJ);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i3 & 112) == 32) | i0Var.i(bVar3) | i0Var.i(bVar4) | i0Var.d(fV0);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                bVar = bVar3;
                bool = boolValueOf;
                bVar2 = bVar4;
                searchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1 = new SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1(z, bVar, bVar2, fV0, null);
                i0Var.t0(searchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1);
            } else {
                bVar = bVar3;
                searchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1 = objU3;
                bool = boolValueOf;
                bVar2 = bVar4;
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) searchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1);
            if (!z && ((Number) bVar.d()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.g0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            int i6 = i2;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    a.a(f0Var, z, function0, function1, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    a.a(f0Var, z, function0, function1, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            final androidx.compose.animation.core.b bVar5 = bVar2;
            final androidx.compose.animation.core.b bVar6 = bVar;
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(604128759, new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
                        float f2 = fJ2;
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 48.0f, 2);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function2 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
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
                        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "layout_feedback_toast");
                        androidx.compose.animation.core.b bVar7 = bVar6;
                        boolean zI2 = i0Var2.i(bVar7);
                        androidx.compose.animation.core.b bVar8 = bVar5;
                        boolean zI3 = zI2 | i0Var2.i(bVar8);
                        Object objU4 = i0Var2.U();
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zI3 || objU4 == w0Var2) {
                            z2 = false;
                            objU4 = new i0(bVar7, bVar8, 0);
                            i0Var2.t0(objU4);
                        } else {
                            z2 = false;
                        }
                        androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarJ, (Function1) objU4);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(z2);
                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarH, wVar.r0(), androidx.compose.foundation.shape.g.b(f2));
                        Object objU5 = i0Var2.U();
                        if (objU5 == w0Var2) {
                            objU5 = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU5;
                        h1 h1Var = h1VarW2;
                        boolean zG = i0Var2.g(h1Var);
                        h1 h1Var2 = h1VarW;
                        boolean zG2 = zG | i0Var2.g(h1Var2);
                        Object objU6 = i0Var2.U();
                        if (zG2 || objU6 == w0Var2) {
                            objU6 = new w(h1Var, h1Var2, 1);
                            i0Var2.t0(objU6);
                        }
                        androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarD2, lVar, null, z, null, null, (Function0) objU6, 24);
                        Object objU7 = i0Var2.U();
                        if (objU7 == w0Var2) {
                            objU7 = new x(2);
                            i0Var2.t0(objU7);
                        }
                        androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, true, (Function1) objU7);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarB);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function2);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
                        androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
                        f0 f0Var2 = f0Var;
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(f0Var2.b, i0Var2, 0);
                        float f3 = fJ;
                        androidx.compose.foundation.p.a(cVarA0, null, n2.o(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), "tick_icon"), 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
                        com.facebook.internal.x.g(f0Var2.f37035a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.k(in.swiggy.android.widget.compose.kit.e.j(new r1(1.0f, true), "crouton_primary_text"), f3), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                        i0Var2.s(true);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    int i7 = i2;
                    switch (i6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            a.a(f0Var, z, function0, function1, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            a.a(f0Var, z, function0, function1, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }
}
