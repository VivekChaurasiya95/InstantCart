package in.swiggy.android.widget.dish.compose;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.Html;
import android.text.Spanned;
import android.text.style.SuperscriptSpan;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.material.b3;
import androidx.compose.material.w4;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.screen.host.k7;
import in.swiggy.android.compose.screen.host.u6;
import in.swiggy.android.composer.common.d0;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.common.components.compose.MenuItemGradientDirection;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.dish.compose.kit.DishBadgeSlotPosition;
import in.swiggy.android.widget.dish.compose.kit.DishBuyMoreSaveMoreBadge;
import in.swiggy.android.widget.dish.compose.kit.DishDietaryType;
import in.swiggy.android.widget.dish.compose.kit.DishPresentation;
import in.swiggy.android.widget.dish.compose.kit.DishRatingPresentation;
import in.swiggy.android.widget.dish.compose.kit.DishValueOfferKind;
import in.swiggy.android.widget.dish.compose.kit.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.x f71041a = new androidx.compose.runtime.x(new a0(26));

    public static final void A(String str, boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1145512125);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            float f2 = z ? 8.0f : 16.0f;
            float f3 = z ? 6.0f : 12.0f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(6.0f, n2.g(nVar, 24.0f), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.f(qVarI, 1.0f, wVar.X1(), androidx.compose.foundation.shape.g.b(6.0f)), function0), f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597872, 0, 8104);
            i0Var = i0Var;
            if (z) {
                x0.t(i0Var, -1943213009, nVar, 4.0f, i0Var);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_right_12dp, i0Var, 0), null, n2.p(nVar, 11.0f, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
            } else {
                i0Var.j0(-2016430917);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(str, z, function0, i2, 0);
        }
    }

    public static final void B(float f2, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-136554563);
        int i3 = i2 | (i0Var.d(f2) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar, 14.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_border_star, i0Var, 0), null, androidx.compose.foundation.layout.w.f3660a.b(nVar), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.COLOR_SLATE_ALPHA_45, i0Var), 5), i0Var, 56, 56);
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(1253528560);
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(n2.c(n2.e(nVar, f2), 1.0f));
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                z2 = false;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_item_rating_16dp, i0Var, 0), null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                z = true;
                i0Var.s(true);
            } else {
                z = true;
                z2 = false;
                i0Var.j0(1217521099);
            }
            i0Var.s(z2);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.p(f2, i2, 4);
        }
    }

    public static final void C(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float fC;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1255723379);
        int i4 = (i2 & 6) == 0 ? i2 | (i0Var.g(str) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str2) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Float fG = kotlin.text.w.g(str);
            if (fG != null) {
                float fFloatValue = fG.floatValue();
                float f2 = (int) fFloatValue;
                float f3 = (fFloatValue - f2) * 10.0f;
                if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > f3 || f3 > 2.0f) {
                    f2 = (3.0f > f3 || f3 > 7.0f) ? f2 + 1.0f : f2 + 0.5f;
                }
                fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f);
            } else {
                fC = 0.0f;
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1432708195);
            for (int i5 = 0; i5 < 5; i5++) {
                B(kotlin.ranges.r.c(fC - i5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), i0Var, 0);
                if (i5 < 4) {
                    x0.t(i0Var, -2099263808, nVar, 2.0f, i0Var);
                } else {
                    i0Var.j0(-687514807);
                }
                i0Var.s(false);
            }
            i0Var.s(false);
            n1.a(i0Var, n2.s(nVar, 4.0f));
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            com.facebook.internal.x.g(str, textStyleV2, TextColor.RATING_LOW, null, 1, null, 1, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8104);
            String str3 = null;
            if (str2 != null && !StringsKt.T(str2)) {
                str3 = str2;
            }
            if (str3 == null) {
                i0Var.j0(1464794043);
            } else {
                i0Var.j0(1464794044);
                n1.a(i0Var, n2.s(nVar, 4.0f));
                com.facebook.internal.x.g(defpackage.w.D("(", str3, ")"), textStyleV2, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            }
            i3 = 0;
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q(i2, i3, str, str2);
        }
    }

    public static final void D(final String str, final String str2, final in.swiggy.android.widget.dish.compose.kit.w wVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        in.swiggy.android.widget.dish.compose.kit.w wVar2;
        y1 y1VarW;
        Function2 function2;
        MenuItemGradientDirection menuItemGradientDirection;
        i0 i0Var = (i0) mVar;
        i0Var.l0(111877561);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(wVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (wVar == null) {
                i0Var.j0(49934922);
                z(str, str2, false, i0Var, (i3 & 112) | (i3 & 14) | 384);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.dish.compose.p
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = i4;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).intValue();
                        switch (i5) {
                            case 0:
                                t.D(str, str2, wVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                t.D(str, str2, wVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                wVar2 = wVar;
                i0Var.j0(18261385);
                i0Var.s(false);
                String strD = null;
                if (str2 != null) {
                    String str3 = !StringsKt.T(str2) ? str2 : null;
                    if (str3 != null) {
                        strD = defpackage.w.D("(", str3, ")");
                    }
                }
                List list = wVar2.f70973a;
                int i5 = s.f71038c[wVar2.b.ordinal()];
                if (i5 == 1) {
                    menuItemGradientDirection = MenuItemGradientDirection.LEFT_TO_RIGHT;
                } else if (i5 == 2) {
                    menuItemGradientDirection = MenuItemGradientDirection.RIGHT_TO_LEFT;
                } else if (i5 == 3) {
                    menuItemGradientDirection = MenuItemGradientDirection.TOP_TO_BOTTOM;
                } else {
                    if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_TO_TOP;
                }
                org.slf4j.helpers.g.f(str, strD, list, menuItemGradientDirection, wVar2.f70974c, wVar2.f70975d, wVar2.f70976e, wVar2.f70977f, wVar2.f70978g, true, null, i0Var, (i3 & 14) | 805306368);
            }
            y1VarW.f6839d = function2;
        }
        wVar2 = wVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            final in.swiggy.android.widget.dish.compose.kit.w wVar3 = wVar2;
            function2 = new Function2() { // from class: in.swiggy.android.widget.dish.compose.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i7) {
                        case 0:
                            t.D(str, str2, wVar3, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            t.D(str, str2, wVar3, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void E(in.swiggy.android.widget.dish.compose.kit.v vVar, String str, BusinessLine businessLine, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-891358647);
        int i3 = i2 | (i0Var2.g(vVar) ? 4 : 2) | (i0Var2.g(str) ? 32 : 16) | (i0Var2.e(businessLine.ordinal()) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(16.0f);
            boolean zE = ((i3 & 112) == 32) | ((i3 & 896) == 256) | i0Var2.e(iS);
            Object objU = i0Var2.U();
            if (zE || objU == androidx.compose.runtime.l.f6605a) {
                objU = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 224, businessLine, str, true, false, false, false);
                i0Var2.t0(objU);
            }
            String str2 = (String) objU;
            boolean z = vVar.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.b;
            if (z) {
                i0Var2.j0(1317749949);
                str2.getClass();
                i0Var = i0Var2;
                com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var2, 0, 62).getValue(), n2.o(nVar, 16.0f), false, null, 1, false, nVar2, false, i0Var, 1572912, 1572864, 4128700);
                i0Var.s(false);
            } else {
                i0Var2.j0(1318049068);
                coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(str2, ImageBucket.AGGRESSIVE, i0Var2, 48), null, n2.o(nVar, 16.0f), null, null, nVar2, null, i0Var2, 1573296, 952);
                i0Var = i0Var2;
                i0Var.s(false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(vVar, str, businessLine, i2, 14);
        }
    }

    public static final void F(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        h hVar;
        List list = a0Var.z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-325667857);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(a0Var) ? 4 : 2) | i2 : i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            List list2 = a0Var.y;
            boolean zG = i0Var.g(list) | i0Var.g(list2);
            List listU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || listU == w0Var) {
                List list3 = list;
                if (list3.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (!StringsKt.T((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new in.swiggy.android.widget.dish.compose.kit.v("", false, (String) it.next(), TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, 14, 1));
                    }
                    list3 = arrayList2;
                }
                listU = list3;
                i0Var.t0(listU);
            }
            List list4 = (List) listU;
            if (list4.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    hVar = new h(a0Var, i2, 4);
                }
            } else {
                boolean zG2 = i0Var.g(list4);
                Object objU = i0Var.U();
                if (zG2 || objU == w0Var) {
                    objU = androidx.compose.runtime.j.p(0);
                    i0Var.t0(objU);
                }
                g1 g1Var = (g1) objU;
                Boolean boolValueOf = Boolean.valueOf(a0Var.A);
                Integer numValueOf = Integer.valueOf(a0Var.B);
                boolean zI = i0Var.i(list4) | ((i3 & 14) == 4) | i0Var.g(g1Var);
                Object objU2 = i0Var.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new DishRendererKt$PriceComparisonStrip$2$1(a0Var, list4, g1Var, null);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.h(list4, boolValueOf, numValueOf, (Function2) objU2, i0Var);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                n1.a(i0Var, n2.g(nVar, 8.0f));
                int i4 = ((s2) g1Var).i();
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.b(4.0f));
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.r0(), androidx.compose.ui.graphics.i0.b);
                Integer numValueOf2 = Integer.valueOf(i4);
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(9);
                    i0Var.t0(objU3);
                }
                androidx.compose.animation.f.b(numValueOf2, qVarD, (Function1) objU3, null, "dish-price-comparison-flip", null, androidx.compose.runtime.internal.g.d(2043664697, new in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a(3, list4, a0Var), i0Var), i0Var, 1597824, 40);
            }
            y1VarW.f6839d = hVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            hVar = new h(a0Var, i2, 5);
            y1VarW.f6839d = hVar;
        }
    }

    public static final void G(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        DishPresentation dishPresentation;
        boolean z;
        boolean z2;
        boolean z3;
        String str = a0Var.f70842d;
        c0 c0Var = a0Var.b0;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-665274428);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(a0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            DishPresentation dishPresentation2 = a0Var.f70840a;
            boolean z4 = a0Var.T;
            c0 c0Var2 = (c0Var == null || c0Var.f70863a != DishValueOfferKind.DEAL_RUSH) ? null : c0Var;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            c0 c0Var3 = c0Var2;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str2 = a0Var.f70844f;
            if (str2 == null || StringsKt.T(str2)) {
                if (c0Var3 == null) {
                    i0Var.j0(166690696);
                    dishPresentation = dishPresentation2;
                    o(224256, 64, i0Var, null, TextColor.TEXT_COLOR_HIGH_EMPHASIS, (dishPresentation == DishPresentation.TAB || dishPresentation == DishPresentation.TAB_SMALL) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM, str, a0Var.f70843e);
                    z = false;
                } else {
                    dishPresentation = dishPresentation2;
                    z = false;
                    i0Var.j0(109594276);
                }
                i0Var.s(z);
            } else {
                i0Var.j0(166371303);
                z = false;
                I(0, i0Var, str2, z4);
                n1.a(i0Var, n2.s(nVar, 8.0f));
                if (c0Var3 == null) {
                    i0Var.j0(166521746);
                    f(str, a0Var.f70843e, z4, i0Var, 0);
                } else {
                    i0Var.j0(109594276);
                }
                i0Var.s(false);
                i0Var.s(false);
                dishPresentation = dishPresentation2;
            }
            if (c0Var3 == null) {
                i0Var.j0(167272689);
            } else {
                i0Var.j0(167272690);
                String str3 = c0Var3.f70865d;
                if (str3 == null) {
                    str3 = "";
                }
                d(str3, c0Var3.b, c0Var3.f70864c, a0Var.T, i0Var, 0);
                i0Var = i0Var;
                z = false;
            }
            i0Var.s(z);
            String str4 = a0Var.f70845g;
            if (str4 == null || StringsKt.T(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                i0Var.j0(167630398);
                z2 = false;
            } else {
                z2 = false;
                x0.t(i0Var, 167630399, nVar, 4.0f, i0Var);
                n(str4, dishPresentation, i0Var, 0);
            }
            i0Var.s(z2);
            i0Var.s(true);
            c0 c0Var4 = (c0Var == null || c0Var.f70863a != DishValueOfferKind.VALUE_SAVER) ? null : c0Var;
            if (c0Var4 == null) {
                i0Var.j0(315158340);
                z3 = false;
            } else {
                z3 = false;
                x0.D(i0Var, 315158341, nVar, 4.0f, i0Var);
                L(c0Var4, null, i0Var, 0);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(a0Var, i2, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    public static final void H(in.swiggy.android.widget.dish.compose.kit.x xVar, BusinessLine businessLine, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        String str;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        androidx.compose.ui.f fVar;
        ?? r4;
        char c2;
        byte b;
        androidx.compose.ui.n nVar;
        int i4;
        Function2 function5;
        Function2 function6;
        Function1 function1;
        Function2 function7;
        androidx.compose.ui.f fVar2;
        Function0 function8;
        i0 i0Var2;
        i0 i0Var3;
        androidx.compose.ui.n nVar2;
        Function2 function9;
        Function1 function10;
        Function2 function11;
        androidx.compose.ui.f fVar3;
        Function2 function12;
        float f2;
        i0 i0Var4;
        androidx.compose.ui.n nVar3;
        androidx.compose.ui.layout.n nVar4;
        i0 i0Var5;
        boolean z;
        i0 i0Var6;
        Function0 function13;
        androidx.compose.ui.n nVar5;
        i0 i0Var7 = (i0) mVar;
        i0Var7.l0(1495304358);
        if ((i2 & 6) == 0) {
            i3 = (i0Var7.g(xVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var7.e(businessLine.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var7.i(function0) ? 256 : 128;
        }
        if (i0Var7.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var7.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var7);
            }
            androidx.compose.ui.n nVar6 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar6, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var7, 0);
            int iHashCode = Long.hashCode(i0Var7.T);
            androidx.compose.runtime.internal.k kVarM = i0Var7.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var7, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function14 = androidx.compose.ui.node.f.b;
            i0Var7.n0();
            if (i0Var7.S) {
                i0Var7.l(function14);
            } else {
                i0Var7.w0();
            }
            Function2 function15 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var7, a0VarA, function15);
            Function2 function16 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var7, kVarM, function16);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function17 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var7, numValueOf, function17);
            Function1 function18 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var7, function18);
            Function2 function19 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var7, qVarD, function19);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar6, 1.0f), 16.0f, 14.0f);
            androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar5 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar5, fVar4, i0Var7, 48);
            int iHashCode2 = Long.hashCode(i0Var7.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVarL);
            i0Var7.n0();
            if (i0Var7.S) {
                i0Var7.l(function14);
            } else {
                i0Var7.w0();
            }
            androidx.compose.runtime.j.r(i0Var7, i2VarA, function15);
            androidx.compose.runtime.j.r(i0Var7, kVarM2, function16);
            androidx.activity.a.u(iHashCode2, i0Var7, function17, i0Var7, function18);
            androidx.compose.runtime.j.r(i0Var7, qVarD2, function19);
            boolean z2 = xVar.o;
            String str2 = xVar.f70988k;
            if (z2) {
                i0Var7.j0(-1320691859);
                fVar = fVar4;
                str = str2;
                function2 = function17;
                function3 = function15;
                function4 = function19;
                c2 = 0;
                r4 = 0;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dishkit.c0.dls_ic_ad_label_20dp_light, i0Var7, 0), null, n2.p(nVar6, 18.0f, 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                com.swiggy.gandalf.widgets.v2.h.v(nVar6, 4.0f, i0Var7, false);
                b = -1364153642;
            } else {
                str = str2;
                function2 = function17;
                function3 = function15;
                function4 = function19;
                fVar = fVar4;
                r4 = 0;
                c2 = 0;
                i0Var7.j0(-1364153642);
                i0Var7.s(false);
                b = -1364153642;
            }
            com.facebook.internal.x.g(xVar.f70979a, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8096);
            i0 i0Var8 = i0Var7;
            if (xVar.p) {
                i0Var8.j0(-1320004062);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_right_12dp, i0Var8, r4), null, n2.o(nVar6, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var8, 440, 120);
            } else {
                i0Var8.j0(-1364153642);
            }
            i0Var8.s(r4);
            i0Var8.s(true);
            String str3 = xVar.f70981d;
            String str4 = xVar.f70982e;
            String strB0 = CollectionsKt.b0(kotlin.collections.x.v(new String[]{str3, str4 != null ? defpackage.w.D("(", str4, " ratings)") : null}), " ", null, null, null, 62);
            if (StringsKt.T(strB0)) {
                strB0 = null;
            }
            String str5 = xVar.f70984g;
            if (str5 == null) {
                Integer num = xVar.f70983f;
                if (num != null) {
                    str5 = num.intValue() + " mins";
                } else {
                    str5 = null;
                }
            }
            List listV = kotlin.collections.x.v(new String[]{strB0, str5, xVar.b});
            if (listV.isEmpty()) {
                nVar = nVar6;
                i4 = -2090970414;
                function5 = function3;
                function6 = function2;
                function1 = function18;
                function7 = function4;
                fVar2 = fVar;
                function8 = function14;
                i0Var8.j0(-2090970414);
                i0Var8.s(r4);
                i0Var2 = i0Var8;
            } else {
                i0Var8.j0(-2046175135);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar6, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2);
                androidx.compose.ui.f fVar6 = fVar;
                i2 i2VarA2 = g2.a(fVar5, fVar6, i0Var8, 48);
                int iHashCode3 = Long.hashCode(i0Var8.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var8.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var8, qVarO);
                i0Var8.n0();
                if (i0Var8.S) {
                    function13 = function14;
                    i0Var8.l(function13);
                } else {
                    function13 = function14;
                    i0Var8.w0();
                }
                Function2 function20 = function3;
                androidx.compose.runtime.j.r(i0Var8, i2VarA2, function20);
                androidx.compose.runtime.j.r(i0Var8, kVarM3, function16);
                Function2 function21 = function2;
                androidx.activity.a.u(iHashCode3, i0Var8, function21, i0Var8, function18);
                Function2 function22 = function4;
                androidx.compose.runtime.j.r(i0Var8, qVarD3, function22);
                if (xVar.f70985h) {
                    i0Var8.j0(-9152273);
                    nVar5 = nVar6;
                    function8 = function13;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(Icon.ONE_BLCK_EXPRESS_12_DP.getResId(), i0Var8, r4), null, n2.o(nVar6, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var8, 440, 120);
                    com.swiggy.gandalf.widgets.v2.h.v(nVar5, 2.0f, i0Var8, r4);
                } else {
                    nVar5 = nVar6;
                    function8 = function13;
                    i0Var8.j0(-54260559);
                    i0Var8.s(r4);
                }
                nVar = nVar5;
                function5 = function20;
                function6 = function21;
                function1 = function18;
                function7 = function22;
                fVar2 = fVar6;
                com.facebook.internal.x.g(CollectionsKt.b0(listV, " • ", null, null, null, 62), TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var8, 1597872, 0, 8104);
                i0 i0Var9 = i0Var8;
                i0Var9.s(true);
                i0Var9.s(r4);
                i4 = -2090970414;
                i0Var2 = i0Var9;
            }
            String strB1 = CollectionsKt.b0(kotlin.collections.x.v(new String[]{xVar.f70980c, xVar.f70986i}), " • ", null, null, null, 62);
            if (StringsKt.T(strB1)) {
                i0Var2.j0(i4);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-2045045092);
                androidx.compose.ui.n nVar7 = nVar;
                nVar = nVar7;
                i0 i0Var10 = i0Var2;
                com.facebook.internal.x.g(strB1, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar7, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 10.0f, 2), 1, null, 2, false, null, false, null, null, null, i0Var10, 1600944, 0, 8096);
                i0Var3 = i0Var10;
            }
            i0Var3.s(r4);
            String str6 = xVar.f70989l;
            String str7 = (str6 == null || StringsKt.T(str6)) ? null : str6;
            androidx.compose.ui.layout.n nVar8 = androidx.compose.ui.layout.o.b;
            if (str7 == null) {
                i0Var3.j0(-2044504670);
                i0Var3.s(r4);
                nVar2 = nVar;
            } else {
                i0Var3.j0(-2044504669);
                nVar2 = nVar;
                coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(240, 48, 224, businessLine, str7, true, false, false, false), null, n2.g(androidx.compose.foundation.layout.k.o(nVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2), 24.0f), null, null, nVar8, null, i0Var3, 1573296, 952);
                i0Var3.s(r4);
            }
            if (str == null || StringsKt.T(str)) {
                androidx.compose.ui.n nVar9 = nVar2;
                i0Var3.j0(-2043953024);
                String str8 = xVar.f70987j;
                String str9 = (str8 == null || StringsKt.T(str8)) ? null : str8;
                if (str9 == null) {
                    i0Var3.j0(-2043949801);
                    i0Var3.s(r4);
                    function12 = function5;
                    function9 = function6;
                    function10 = function1;
                    function11 = function7;
                    fVar3 = fVar2;
                    f2 = 4.0f;
                    i0Var4 = i0Var3;
                } else {
                    i0Var3.j0(-2043949800);
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar9, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2);
                    androidx.compose.ui.f fVar7 = fVar2;
                    i2 i2VarA3 = g2.a(fVar5, fVar7, i0Var3, 48);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarO2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function8);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function23 = function5;
                    androidx.compose.runtime.j.r(i0Var3, i2VarA3, function23);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function16);
                    Function2 function24 = function6;
                    Function1 function25 = function1;
                    androidx.activity.a.u(iHashCode4, i0Var3, function24, i0Var3, function25);
                    Function2 function26 = function7;
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function26);
                    function9 = function24;
                    function10 = function25;
                    function11 = function26;
                    fVar3 = fVar7;
                    function12 = function23;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_sild_offer, i0Var3, r4), null, n2.o(nVar9, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 440, 120);
                    n1.a(i0Var3, n2.s(nVar9, 4.0f));
                    i0 i0Var11 = i0Var3;
                    nVar9 = nVar9;
                    f2 = 4.0f;
                    com.facebook.internal.x.g(str9, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var11, 1597872, 0, 8104);
                    i0 i0Var12 = i0Var11;
                    i0Var12.s(true);
                    i0Var12.s(false);
                    i0Var4 = i0Var12;
                }
                String str10 = xVar.n;
                if (str10 == null || StringsKt.T(str10)) {
                    str10 = null;
                }
                if (str10 == null) {
                    i0Var4.j0(-2042876178);
                    i0Var4.s(false);
                    nVar3 = nVar9;
                    nVar4 = nVar8;
                    i0Var5 = i0Var4;
                } else {
                    i0Var4.j0(-2042876177);
                    androidx.compose.ui.n nVar10 = nVar9;
                    androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar10, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2);
                    i2 i2VarA4 = g2.a(fVar5, fVar3, i0Var4, 48);
                    int iHashCode5 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarO3);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function8);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, i2VarA4, function12);
                    androidx.compose.runtime.j.r(i0Var4, kVarM5, function16);
                    androidx.activity.a.u(iHashCode5, i0Var4, function9, i0Var4, function10);
                    androidx.compose.runtime.j.r(i0Var4, qVarD5, function11);
                    i0 i0Var13 = i0Var4;
                    nVar3 = nVar10;
                    com.facebook.internal.x.g(str10, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var13, 1597872, 0, 8104);
                    i0 i0Var14 = i0Var13;
                    n1.a(i0Var14, n2.s(nVar3, f2));
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.pocket_hero_black, i0Var14, 0), null, n2.s(nVar3, 70.0f), null, nVar8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var14, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    nVar4 = nVar8;
                    i0Var14.s(true);
                    i0Var14.s(false);
                    i0Var5 = i0Var14;
                }
                String str11 = xVar.f70990m;
                String str12 = (str11 == null || StringsKt.T(str11)) ? null : str11;
                if (str12 == null) {
                    i0Var5.j0(-2041749762);
                } else {
                    i0Var5.j0(-2041749761);
                    coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(160, 40, 224, businessLine, str12, true, false, false, false), null, n2.g(androidx.compose.foundation.layout.k.o(nVar3, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2), 20.0f), null, null, nVar4, null, i0Var5, 1573296, 952);
                }
                z = 0;
                i0Var5.s(false);
                i0Var5.s(false);
                i0Var6 = i0Var5;
            } else {
                i0Var3.j0(-2041267742);
                i0 i0Var15 = i0Var3;
                com.facebook.internal.x.g(str == null ? "" : str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2), 2, null, 2, false, null, false, null, null, null, i0Var15, 1600944, 0, 8096);
                i0 i0Var16 = i0Var15;
                i0Var16.s(r4);
                z = r4;
                nVar3 = nVar2;
                i0Var6 = i0Var16;
            }
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar3, 1.0f), 1.0f);
            i0Var6.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var6.s(z);
            n1.a(i0Var6, androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b));
            i0Var6.s(true);
            i0Var = i0Var6;
        } else {
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) xVar, (Object) businessLine, (Object) function0, i2, 21);
        }
    }

    public static final void I(int i2, androidx.compose.runtime.m mVar, String str, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1915016768);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jM1 = wVar.M1();
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            androidx.compose.ui.q qVarY = n2.y(androidx.compose.ui.n.b, null, 3);
            boolean zF = i0Var.f(jM1) | i0Var.g(dVar);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.lazy.layout.c0(jM1, dVar, 5);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarY, (Function1) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            com.facebook.internal.x.g(str, z ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597824, 0, 8104);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(i2, 2, str, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v16 */
    public static final void J(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        long jA;
        Function2 function6;
        androidx.compose.ui.n nVar;
        Function0 function7;
        float f2;
        boolean z;
        i0 i0Var2;
        ?? r8;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1530583801);
        int i3 = i2 | (i0Var3.g(a0Var) ? 4 : 2) | (i0Var3.i(function0) ? 256 : 128) | (i0Var3.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.i(function2) ? 16384 : 8192) | (i0Var3.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.i(function4) ? 1048576 : 524288) | (i0Var3.i(function5) ? 8388608 : 4194304);
        if (i0Var3.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar2, 1.0f), "container");
            if (a0Var.d0 == BusinessLine.DigitalMenu) {
                i0Var3.j0(-2012202414);
                i0Var3.s(false);
                jA = androidx.compose.ui.graphics.a0.f7014j;
            } else {
                i0Var3.j0(-2012200744);
                i0Var3.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var3, false, (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarJ, jA, androidx.compose.ui.graphics.i0.b);
            Object objU = i0Var3.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarD, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var.U, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function8 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function8);
            } else {
                i0Var3.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function10);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function13);
            String str = a0Var.f70847i;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var3.j0(-1103111270);
                i0Var3.s(false);
                function6 = function10;
                function7 = function8;
                nVar = nVar2;
                f2 = 1.0f;
            } else {
                i0Var3.j0(-1103111269);
                function6 = function10;
                androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, androidx.compose.foundation.layout.c.a(1.5f, n2.e(androidx.compose.foundation.layout.k.o(nVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f), false), i0Var3, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarI, 1.0f, wVar.X1(), androidx.compose.foundation.shape.g.b(16.0f));
                Object objU2 = i0Var3.U();
                if (objU2 == obj) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                nVar = nVar2;
                function7 = function8;
                f2 = 1.0f;
                z2.a(androidx.compose.foundation.p.i(qVarF, (androidx.compose.foundation.interaction.l) objU2, null, false, null, null, function1, 28), null, false, androidx.compose.runtime.internal.g.d(883060325, new androidx.compose.foundation.contextmenu.i(29, str, a0Var), i0Var3), i0Var3, 3072, 6);
                i0Var3.s(false);
            }
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, f2), 16.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var.V, 4);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarO2);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function7);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function9);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var3, function11, i0Var3, function12);
            l(a0Var, androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD3, function13, f2, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), function5, i0Var3, (i3 & 14) | ((i3 >> 15) & 896));
            if (a0Var.n) {
                i0Var3.j0(-1951288949);
                int i4 = i3 >> 3;
                a(a0Var.p, null, ItemButtonSize.SMALL, function2, function3, function4, a0Var.r, i0Var3, (i4 & 7168) | 384 | (57344 & i4) | (i4 & 458752), 2);
                i0 i0Var4 = i0Var3;
                r8 = 0;
                i0Var4.s(false);
                i0Var2 = i0Var4;
            } else {
                i0Var3.j0(-1950805194);
                String str2 = a0Var.u;
                if (str2 == null || StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    i0Var3.j0(-1950805195);
                    z = false;
                } else {
                    z = false;
                    i0Var3.j0(-1950805194);
                    K(0, 2, i0Var3, null, str2);
                }
                i0Var3.s(z);
                i0Var3.s(z);
                r8 = z;
                i0Var2 = i0Var3;
            }
            i0Var2.s(true);
            if (a0Var.v) {
                i0Var2.j0(1627071214);
                s(a0Var.Z, i0Var2, r8);
            } else {
                i0Var2.j0(-1117336239);
            }
            i0Var2.s(r8);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(a0Var, function0, function1, function2, function3, function4, function5, i2, 6);
        }
    }

    public static final void K(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        int i4;
        String str2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1568302360);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            androidx.compose.ui.q qVar2 = qVar;
            str2 = str;
            in.swiggy.android.dls.compose.addbutton.p.d(qVar2, ItemButtonSize.NORMAL, str2, i0Var, ((i4 >> 3) & 14) | 48 | ((i4 << 6) & 896), 248);
            qVar = qVar2;
        } else {
            str2 = str;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u6(str2, qVar, i2, i3);
        }
    }

    public static final void L(c0 c0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-343998301);
        int i3 = (i0Var.g(c0Var) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarG = in.swiggy.android.widget.compose.kit.e.g(!c0Var.f70867f, (Function1) i0Var.k(f71041a), i0Var, 0);
            String str = c0Var.f70865d;
            String str2 = str == null ? "" : str;
            String str3 = c0Var.f70866e;
            com.google.android.play.core.splitinstall.l.d(str2, str3 == null ? "" : str3, str3 == null ? "" : str3, c0Var.f70867f, qVarG, false, c0Var.f70871j, i0Var, 0, 32);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(c0Var, qVar, i2, 20);
        }
    }

    public static final androidx.compose.ui.graphics.painter.c M(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        boolean zG = i0Var.g(context);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
            typedArrayObtainStyledAttributes.getClass();
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, in.swiggy.android.dls.i.imagecard_placeholder_light);
                typedArrayObtainStyledAttributes.recycle();
                objU = Integer.valueOf(resourceId);
                i0Var.t0(objU);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        return com.google.android.play.core.appupdate.b.A0(((Number) objU).intValue(), i0Var, 0);
    }

    public static final androidx.compose.ui.graphics.c0 N() {
        float[] fArrG = in.swiggy.android.accounts.utils.b.g();
        in.swiggy.android.accounts.utils.b.C(fArrG);
        return new androidx.compose.ui.graphics.c0(fArrG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    public static final List O(in.swiggy.android.widget.dish.compose.kit.a0 a0Var) {
        List arrayList = a0Var.Y;
        if (arrayList.isEmpty()) {
            List list = a0Var.f70850l;
            arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new in.swiggy.android.widget.dish.compose.kit.z(TextColor.COLOR_HIGHLIGHT, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, (String) it.next()));
            }
        }
        return (List) arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void a(final int i2, androidx.compose.ui.q qVar, final ItemButtonSize itemButtonSize, final Function0 function0, final Function0 function1, final Function0 function2, final String str, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        final androidx.compose.ui.q qVar2;
        Function0 function3;
        Function0 function4;
        Function0 function5;
        String str2;
        boolean z;
        y1 y1VarW;
        androidx.compose.ui.q qVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iOrdinal;
        int i11;
        i0 i0Var = (i0) mVar;
        i0Var.l0(948827150);
        if ((i3 & 6) == 0) {
            i5 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                qVar2 = qVar;
                i5 |= i0Var.g(qVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if (itemButtonSize == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = itemButtonSize.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i5 |= i11;
            }
            if ((i3 & 3072) == 0) {
                function3 = function0;
                if (i0Var.i(function3)) {
                    i10 = Barcode.FORMAT_PDF417;
                } else {
                    i10 = 1024;
                }
                i5 |= i10;
            } else {
                function3 = function0;
            }
            if ((i3 & 24576) == 0) {
                function4 = function1;
                if (i0Var.i(function4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            } else {
                function4 = function1;
            }
            if ((i3 & 196608) == 0) {
                function5 = function2;
                if (i0Var.i(function5)) {
                    i8 = 131072;
                } else {
                    i8 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i8;
            } else {
                function5 = function2;
            }
            if ((1572864 & i3) == 0) {
                str2 = str;
                if (i0Var.g(str2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            } else {
                str2 = str;
            }
            if ((12582912 & i3) == 0) {
                if (i0Var.e(-1)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i5 |= i6;
            }
            if ((4793491 & i5) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                if (i12 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                int i13 = i5 << 3;
                in.swiggy.android.dls.compose.addbutton.p.a(new in.swiggy.android.dls.compose.addbutton.a(function4, function5, function3, str2, 0, null, null, false, 176), i2, qVar3, itemButtonSize, null, true, i0Var, (i13 & 112) | 196608 | (i13 & 896) | (i13 & 7168), 16);
                qVar2 = qVar3;
            } else {
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t.a(i2, qVar2, itemButtonSize, function0, function1, function2, str, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 48;
        qVar2 = qVar;
        if ((i3 & 384) == 0) {
            if (itemButtonSize == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = itemButtonSize.ordinal();
            }
            if (i0Var.e(iOrdinal)) {
                i11 = 256;
            } else {
                i11 = 128;
            }
            i5 |= i11;
        }
        if ((i3 & 3072) == 0) {
            function3 = function0;
            if (i0Var.i(function3)) {
                i10 = Barcode.FORMAT_PDF417;
            } else {
                i10 = 1024;
            }
            i5 |= i10;
        } else {
            function3 = function0;
        }
        if ((i3 & 24576) == 0) {
            function4 = function1;
            if (i0Var.i(function4)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i5 |= i9;
        } else {
            function4 = function1;
        }
        if ((i3 & 196608) == 0) {
            function5 = function2;
            if (i0Var.i(function5)) {
                i8 = 131072;
            } else {
                i8 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i8;
        } else {
            function5 = function2;
        }
        if ((1572864 & i3) == 0) {
            str2 = str;
            if (i0Var.g(str2)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i5 |= i7;
        } else {
            str2 = str;
        }
        if ((12582912 & i3) == 0) {
            if (i0Var.e(-1)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            i5 |= i6;
        }
        if ((4793491 & i5) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            if (i12 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            int i14 = i5 << 3;
            in.swiggy.android.dls.compose.addbutton.p.a(new in.swiggy.android.dls.compose.addbutton.a(function4, function5, function3, str2, 0, null, null, false, 176), i2, qVar3, itemButtonSize, null, true, i0Var, (i14 & 112) | 196608 | (i14 & 896) | (i14 & 7168), 16);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t.a(i2, qVar2, itemButtonSize, function0, function1, function2, str, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1021409919);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.z(y.dish_allergen_info, new Object[]{str}, i0Var), TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 13);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r11v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v10 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v8 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v9 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v12 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v12 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v17 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v18 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v20 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v21 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v23 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v15 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v16 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v5 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void c(in.swiggy.android.widget.dish.compose.kit.a0 r39, androidx.compose.ui.q r40, kotlin.jvm.functions.Function0 r41, kotlin.jvm.functions.Function0 r42, kotlin.jvm.functions.Function0 r43, kotlin.jvm.functions.Function0 r44, kotlin.jvm.functions.Function0 r45, kotlin.jvm.functions.Function0 r46, kotlin.jvm.functions.Function0 r47, androidx.compose.runtime.m r48, int r49, int r50) {
        /*
            Method dump skipped, instruction units count: 1305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.dish.compose.t.c(in.swiggy.android.widget.dish.compose.kit.a0, androidx.compose.ui.q, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.m, int, int):void");
    }

    public static final void d(String str, String str2, String str3, boolean z, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        int i3;
        boolean z2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1645504630);
        int i4 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.g(str3) ? 256 : 128) | (i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z) ? 16384 : 8192);
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            if (z) {
                i3 = (str2 == null || StringsKt.T(str2)) ? in.swiggy.dls.componentkit.f.dls_ck_price_crash_without_comms_bg : in.swiggy.dls.componentkit.f.dls_ck_price_crash_with_comms_bg;
            } else {
                i3 = in.swiggy.dls.componentkit.f.dls_ck_deal_rush_item_price_bg;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var2, 0), null, androidx.compose.foundation.layout.w.f3660a.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            com.facebook.internal.x.g(str, z ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, z ? androidx.compose.foundation.layout.k.n(nVar, 5.0f, 1.0f, 6.0f, 1.0f) : androidx.compose.foundation.layout.k.n(nVar, 3.0f, 3.0f, 7.0f, 3.0f), 1, null, 1, false, null, false, null, null, null, i0Var2, (i4 & 14) | 1597824, 0, 8096);
            i0Var = i0Var2;
            i0Var.j0(565389078);
            i0Var.s(false);
            boolean z3 = true;
            i0Var.s(true);
            if (str2 == null || StringsKt.T(str2) || str3 == null || StringsKt.T(str3)) {
                z2 = false;
                i0Var.j0(1498635952);
            } else {
                i0Var.j0(1559665311);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                com.facebook.internal.x.g(str2, z ? TextStyleV2.CAPTION_NEUTRAL_MEDIUM : TextStyleV2.CAPTION_NEUTRAL_BOLD, z ? TextColor.SPECIAL_PRICE_TEXT : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, null, i0Var, ((i4 >> 3) & 14) | 1597440, 0, 8104);
                com.facebook.internal.x.g(str3, TextStyleV2.CAPTION_NEUTRAL_BOLD, z ? TextColor.SPECIAL_PRICE_TEXT : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, null, i0Var, ((i4 >> 6) & 14) | 1597488, 0, 8104);
                i0Var = i0Var;
                z3 = true;
                i0Var.s(true);
                z2 = false;
            }
            i0Var.s(z2);
            i0Var.s(z3);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(str, str2, i2, str3, z);
        }
    }

    public static final void e(final DishDietaryType dishDietaryType, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1987082760);
        final int i4 = 2;
        int i5 = (i0Var.e(dishDietaryType.ordinal()) ? 4 : 2) | i2;
        final int i6 = 0;
        final int i7 = 1;
        if (i0Var.Z(i5 & 1, (i5 & 3) != 2)) {
            if (dishDietaryType == DishDietaryType.NONE) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(dishDietaryType, i2, i6) { // from class: in.swiggy.android.widget.dish.compose.n

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f71014a;
                        public final /* synthetic */ DishDietaryType b;

                        {
                            this.f71014a = i6;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.f71014a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                case 1:
                                    t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                int i8 = s.f71040e[dishDietaryType.ordinal()];
                if (i8 == 1) {
                    i3 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
                } else if (i8 == 2) {
                    i3 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
                } else if (i8 == 3) {
                    i3 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
                } else {
                    if (i8 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        function2 = new Function2(dishDietaryType, i2, i7) { // from class: in.swiggy.android.widget.dish.compose.n

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f71014a;
                            public final /* synthetic */ DishDietaryType b;

                            {
                                this.f71014a = i7;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i9 = this.f71014a;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).getClass();
                                switch (i9) {
                                    case 0:
                                        t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    case 1:
                                        t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    default:
                                        t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(androidx.compose.ui.n.b, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(dishDietaryType, i2, i4) { // from class: in.swiggy.android.widget.dish.compose.n

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71014a;
                public final /* synthetic */ DishDietaryType b;

                {
                    this.f71014a = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f71014a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        case 1:
                            t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            t.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void f(final String str, final String str2, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(406303914);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(982178594);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                o((i3 & 14) | 224640 | (i3 & 112), 0, i0Var, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.b(16.0f)), androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_BACKGROUND, i0Var), androidx.compose.ui.graphics.i0.b), 1.0f, androidx.compose.ui.graphics.i0.b(652738715), androidx.compose.foundation.shape.g.b(16.0f)), 6.0f, 1.0f), TextColor.SPECIAL_PRICE_TEXT, textStyleV2, str, str2);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(i2, i4, str, str2, z) { // from class: in.swiggy.android.widget.dish.compose.o

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f71015a;
                    public final /* synthetic */ String b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ String f71016c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f71017d;

                    {
                        this.f71015a = i4;
                        this.b = str;
                        this.f71016c = str2;
                        this.f71017d = z;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f71015a;
                        boolean z2 = this.f71017d;
                        String str3 = this.f71016c;
                        String str4 = this.b;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                t.f(str4, str3, z2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                t.f(str4, str3, z2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(914047352);
                i0Var.s(false);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jB = wVar.B();
                long jC = androidx.compose.ui.graphics.i0.c(4294956289L);
                androidx.compose.ui.q qVarG = n2.g(nVar, 19.0f);
                boolean zF = i0Var.f(jB);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    k7 k7Var = new k7(5, jB, jC);
                    i0Var.t0(k7Var);
                    objU = k7Var;
                }
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.h.a(qVarG, (Function1) objU));
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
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
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                o((i3 & 112) | (i3 & 14) | 224640, 64, i0Var, null, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, TextStyleV2.BODY2_NEUTRAL_BOLD, str, str2);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(i2, i5, str, str2, z) { // from class: in.swiggy.android.widget.dish.compose.o

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71015a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f71016c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f71017d;

                {
                    this.f71015a = i5;
                    this.b = str;
                    this.f71016c = str2;
                    this.f71017d = z;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f71015a;
                    boolean z2 = this.f71017d;
                    String str3 = this.f71016c;
                    String str4 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            t.f(str4, str3, z2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            t.f(str4, str3, z2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    /* JADX WARN: Code duplicated, block: B:83:0x016c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0170  */
    /* JADX WARN: Code duplicated, block: B:87:0x017b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0194  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void g(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, TextColor textColor, TextStyleV2 textStyleV2, String str, String str2) {
        androidx.compose.ui.q qVar2;
        int i4;
        int iOrdinal;
        int i5;
        boolean z;
        androidx.compose.ui.q qVar3;
        TextColor textColor2;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        TextColor textColor3;
        int i6;
        boolean z2;
        Object objU;
        h1 h1Var;
        boolean z3;
        Object objU2;
        h1 h1Var2;
        Function0 function0;
        boolean zG;
        Object objU3;
        boolean zG2;
        Object objU4;
        String str3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(310679996);
        int i7 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(str2) ? 32 : 16);
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                qVar2 = qVar;
                i7 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i4 = i3 & 16;
            if (i4 != 0) {
                i7 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (textColor == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = textColor.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i7 |= i5;
            }
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i7 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i8 != 0) {
                    qVar2 = nVar;
                }
                if (i4 != 0) {
                    textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                } else {
                    textColor3 = textColor;
                }
                i6 = i7 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z2 || objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(null);
                    i0Var.t0(objU);
                }
                h1Var = (h1) objU;
                if (i6 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU2);
                }
                h1Var2 = (h1) objU2;
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                int i9 = i7;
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
                zG = i0Var.g(h1Var);
                objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(18, h1Var);
                    i0Var.t0(objU3);
                }
                Function1 function1 = (Function1) objU3;
                zG2 = i0Var.g(h1Var2);
                objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(19, h1Var2);
                    i0Var.t0(objU4);
                }
                TextColor textColor4 = textColor3;
                y(str, textStyleV2, null, textColor4, function1, (Function1) objU4, i0Var, i6 | 48 | ((i9 >> 3) & 7168));
                if (str2 == null && !StringsKt.T(str2) && (Intrinsics.e((Boolean) h1Var.getValue(), Boolean.FALSE) || ((Boolean) h1Var2.getValue()).booleanValue())) {
                    str3 = str2;
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    i0Var.j0(1206978618);
                } else {
                    i0Var.j0(1206978619);
                    n1.a(i0Var, n2.g(nVar, 12.0f));
                    b(str3, i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(true);
                qVar3 = qVar2;
                textColor2 = textColor4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                textColor2 = textColor;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new e(str, str2, textStyleV2, qVar3, textColor2, i2, i3);
            }
        }
        i7 |= 3072;
        qVar2 = qVar;
        i4 = i3 & 16;
        if (i4 != 0) {
            i7 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if (textColor == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = textColor.ordinal();
            }
            if (i0Var.e(iOrdinal)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i7 |= i5;
        }
        if ((i7 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i7 & 1, z)) {
            nVar = androidx.compose.ui.n.b;
            if (i8 != 0) {
                qVar2 = nVar;
            }
            if (i4 != 0) {
                textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            } else {
                textColor3 = textColor;
            }
            i6 = i7 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (z2) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            } else {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            }
            h1Var = (h1) objU;
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objU2 = i0Var.U();
            if (z3) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            } else {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1Var2 = (h1) objU2;
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            int i10 = i7;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            zG = i0Var.g(h1Var);
            objU3 = i0Var.U();
            if (zG) {
                objU3 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(18, h1Var);
                i0Var.t0(objU3);
            } else {
                objU3 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(18, h1Var);
                i0Var.t0(objU3);
            }
            Function1 function2 = (Function1) objU3;
            zG2 = i0Var.g(h1Var2);
            objU4 = i0Var.U();
            if (zG2) {
                objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(19, h1Var2);
                i0Var.t0(objU4);
            } else {
                objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(19, h1Var2);
                i0Var.t0(objU4);
            }
            TextColor textColor5 = textColor3;
            y(str, textStyleV2, null, textColor5, function2, (Function1) objU4, i0Var, i6 | 48 | ((i10 >> 3) & 7168));
            if (str2 == null) {
                str3 = null;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                i0Var.j0(1206978618);
            } else {
                i0Var.j0(1206978619);
                n1.a(i0Var, n2.g(nVar, 12.0f));
                b(str3, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar3 = qVar2;
            textColor2 = textColor5;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            textColor2 = textColor;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(str, str2, textStyleV2, qVar3, textColor2, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public static final void h(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        float f3;
        float f4;
        androidx.compose.ui.n nVar;
        int i4;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(228843406);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(a0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            DishPresentation dishPresentation = a0Var.f70840a;
            DishBuyMoreSaveMoreBadge dishBuyMoreSaveMoreBadge = a0Var.J;
            boolean z = a0Var.H;
            boolean z2 = a0Var.T;
            float f5 = 60.0f;
            if (dishPresentation == DishPresentation.COMPACT || dishPresentation == DishPresentation.ENLARGED) {
                if (z2) {
                    f2 = 60.0f;
                } else {
                    f2 = 75.0f;
                }
            } else if (z2) {
                f2 = 38.0f;
            } else {
                f2 = 60.0f;
            }
            float f6 = dishPresentation == DishPresentation.TAB ? 12.0f : 17.0f;
            int[] iArr = s.f71037a;
            int i6 = iArr[dishPresentation.ordinal()];
            if (i6 != 3) {
                f3 = i6 != 4 ? 5.0f : 2.0f;
            } else {
                f3 = 4.0f;
            }
            int i7 = iArr[dishPresentation.ordinal()];
            if (i7 != 3) {
                f5 = i7 != 4 ? 72.0f : 55.0f;
            }
            float f7 = f5;
            float f8 = dishPresentation == DishPresentation.TAB_SMALL ? 3.0f : 4.0f;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            e(a0Var.f70846h, i0Var, 0);
            if (z) {
                x0.t(i0Var, 1440765534, nVar2, f3, i0Var);
                float f9 = f2;
                f4 = f6;
                nVar = nVar2;
                i4 = 48;
                i5 = 3;
                i(a0Var.I ? x.ic_promoted : in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller, f9, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 0, 8);
            } else {
                f4 = f6;
                nVar = nVar2;
                i4 = 48;
                i5 = 3;
                i0Var.j0(1376163952);
            }
            i0Var.s(false);
            int i8 = s.f71039d[dishBuyMoreSaveMoreBadge.ordinal()];
            if (i8 == 1) {
                i0Var.j0(600680190);
                i(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1, f7, f4, f8, i0Var, 0, 0);
                i0Var.s(false);
            } else if (i8 == 2) {
                i0Var.j0(600689214);
                i(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1, f7, f4, f8, i0Var, 0, 0);
                i0Var.s(false);
            } else {
                if (i8 != i5) {
                    throw defpackage.w.y(600678052, i0Var, false);
                }
                i0Var.j0(600698006);
                i0Var.s(false);
            }
            String str = a0Var.K;
            String str2 = (str == null || (z && dishBuyMoreSaveMoreBadge != DishBuyMoreSaveMoreBadge.NONE)) ? null : str;
            if (str2 == null) {
                i0Var.j0(1441953608);
            } else {
                i0Var.j0(1441953609);
                coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(0, 0, 224, a0Var.d0, str2, false, false, false, false), ImageBucket.PASSIVE, i0Var, i4), null, n2.p(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 48.0f, 16.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(a0Var, i2, 0);
        }
    }

    public static final void i(final int i2, final float f2, final float f3, float f4, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        final float f5;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2068715884);
        int i6 = i3 | (i0Var.e(i2) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.d(f3) ? 256 : 128);
        int i7 = i4 & 8;
        if (i7 != 0) {
            i5 = i6 | 3072;
            f5 = f4;
        } else {
            f5 = f4;
            i5 = i6 | (i0Var.d(f5) ? Barcode.FORMAT_PDF417 : 1024);
        }
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            float f6 = i7 != 0 ? 0.0f : f5;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14), null, n2.p(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2, f3), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            f5 = f6;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i2, f2, f3, f5, i3, i4) { // from class: in.swiggy.android.widget.dish.compose.l

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71000a;
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f71001c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f71002d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f71003e;

                {
                    this.f71003e = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    t.i(this.f71000a, this.b, this.f71001c, this.f71002d, (androidx.compose.runtime.m) obj, iT, this.f71003e);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void j(final in.swiggy.android.widget.dish.compose.kit.s sVar, float f2, final boolean z, final BusinessLine businessLine, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        float f3;
        int i5;
        boolean z2;
        final androidx.compose.ui.q qVar2;
        final float f4;
        y1 y1VarW;
        float f5;
        androidx.compose.ui.graphics.c0 c0VarN;
        int i6;
        int i7;
        i0 i0Var = (i0) mVar;
        i0Var.l0(558380652);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(sVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 == 0) {
            if ((i2 & 48) == 0) {
                f3 = f2;
                i4 |= i0Var.d(f3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (i0Var.h(z)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i4 |= i7;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.e(businessLine.ordinal())) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i5 = i4 | 24576;
            if ((i5 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i5 & 1, z2)) {
                if (i8 != 0) {
                    f5 = 156.0f;
                } else {
                    f5 = f3;
                }
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float fO0 = dVar.o0(kotlin.ranges.r.c(sVar.b, 0.1f, 0.8f) * dVar.v0(f5));
                float fC = kotlin.ranges.r.c(sVar.f70949c, 0.1f, 2.0f) * fO0;
                String strA = in.swiggy.android.widget.compose.kit.r.a(dVar.S(fO0), dVar.S(fC), 224, businessLine, sVar.f70948a, true, false, false, false);
                if (z) {
                    i0Var.j0(-267078243);
                    c0VarN = N();
                    i0Var.s(false);
                } else {
                    i0Var.j0(310531473);
                    i0Var.s(false);
                    c0VarN = null;
                }
                androidx.compose.ui.graphics.c0 c0Var = c0VarN;
                float f6 = sVar.f70950d;
                float f7 = sVar.f70951e;
                float f8 = sVar.f70952f;
                float f9 = sVar.f70953g;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                coil.compose.l.a(strA, null, n2.p(androidx.compose.foundation.layout.k.n(nVar, f6, f7, f8, f9), fO0, fC), null, null, androidx.compose.ui.layout.o.b, c0Var, i0Var, 1572912, 696);
                qVar2 = nVar;
                f4 = f5;
            } else {
                i0Var.c0();
                qVar2 = qVar;
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t.j(sVar, f4, z, businessLine, qVar2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        f3 = f2;
        if ((i2 & 384) == 0) {
            if (i0Var.h(z)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i4 |= i7;
        }
        if ((i2 & 3072) == 0) {
            if (i0Var.e(businessLine.ordinal())) {
                i6 = Barcode.FORMAT_PDF417;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i5 = i4 | 24576;
        if ((i5 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i5 & 1, z2)) {
            if (i8 != 0) {
                f5 = 156.0f;
            } else {
                f5 = f3;
            }
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fO1 = dVar2.o0(kotlin.ranges.r.c(sVar.b, 0.1f, 0.8f) * dVar2.v0(f5));
            float fC2 = kotlin.ranges.r.c(sVar.f70949c, 0.1f, 2.0f) * fO1;
            String strA2 = in.swiggy.android.widget.compose.kit.r.a(dVar2.S(fO1), dVar2.S(fC2), 224, businessLine, sVar.f70948a, true, false, false, false);
            if (z) {
                i0Var.j0(-267078243);
                c0VarN = N();
                i0Var.s(false);
            } else {
                i0Var.j0(310531473);
                i0Var.s(false);
                c0VarN = null;
            }
            androidx.compose.ui.graphics.c0 c0Var2 = c0VarN;
            float f10 = sVar.f70950d;
            float f11 = sVar.f70951e;
            float f12 = sVar.f70952f;
            float f13 = sVar.f70953g;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            coil.compose.l.a(strA2, null, n2.p(androidx.compose.foundation.layout.k.n(nVar2, f10, f11, f12, f13), fO1, fC2), null, null, androidx.compose.ui.layout.o.b, c0Var2, i0Var, 1572912, 696);
            qVar2 = nVar2;
            f4 = f5;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            f4 = f3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t.j(sVar, f4, z, businessLine, qVar2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 androidx.compose.runtime.i0, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    public static final void k(final String str, final in.swiggy.android.widget.dish.compose.kit.s sVar, final boolean z, final boolean z2, final String str2, final int i2, String str3, final String str4, final float f2, final float f3, final String str5, final ItemButtonSize itemButtonSize, final BusinessLine businessLine, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        final String str6;
        float f4;
        androidx.compose.ui.graphics.c0 c0VarN;
        ?? r4;
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.w wVar;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6880c;
        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6879a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1876762763);
        int i6 = i3 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(sVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.h(z2) ? 2048 : 1024);
        boolean zE = i0Var.e(i2);
        int i7 = Streams.DEFAULT_BUFFER_SIZE;
        int i8 = i6 | (zE ? 131072 : 65536) | (i0Var.g(str3) ? 1048576 : 524288) | (i0Var.g(str4) ? 8388608 : 4194304) | (i0Var.d(f2) ? 67108864 : 33554432) | (i0Var.d(f3) ? 536870912 : 268435456);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.g(str5) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.e(itemButtonSize.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.e(-1) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.e(businessLine.ordinal()) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= i0Var.i(function0) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if (i0Var.i(function1)) {
                i7 = 131072;
            }
            i5 |= i7;
        }
        if ((i4 & 1572864) == 0) {
            i5 |= i0Var.i(function2) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i5 |= i0Var.i(function3) ? 8388608 : 4194304;
        }
        if (i0Var.Z(i8 & 1, ((i8 & 306775187) == 306775186 && (4793491 & i5) == 4793490) ? false : true)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int iS = dVar.S(f2);
            int iS2 = dVar.S(f3);
            if (!z2 || str5 == null || StringsKt.T(str5)) {
                f4 = (z2 || !(str3 == null || StringsKt.T(str3))) ? 20.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                f4 = 32.0f;
            }
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar2, eVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            float f5 = f4;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            int i9 = i5;
            androidx.compose.ui.q qVarG = n2.g(n2.s(nVar2, f2), f3 + f5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.b, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, n2.p(nVar2, f2, f3), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarI, 1.0f, wVar2.X1(), androidx.compose.foundation.shape.g.b(16.0f));
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarF, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar3, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarI2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            String strA = in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 224, businessLine, str, true, false, false, false);
            androidx.compose.ui.graphics.painter.c cVarM = M(i0Var);
            androidx.compose.ui.graphics.painter.c cVarM2 = M(i0Var);
            if (z) {
                i0Var.j0(951224676);
                c0VarN = N();
                i0Var.s(false);
            } else {
                i0Var.j0(-576783702);
                i0Var.s(false);
                c0VarN = null;
            }
            androidx.compose.ui.graphics.c0 c0Var = c0VarN;
            androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3660a;
            coil.compose.l.b(strA, null, wVar3.b(nVar2), cVarM, cVarM2, null, null, null, null, androidx.compose.ui.layout.o.f7679a, c0Var, i0Var, 36912, 6, 11232);
            androidx.compose.ui.q qVarA = wVar3.a(nVar2, gVar2);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar2, androidx.compose.ui.b.f6890m, i0Var, 0);
            androidx.compose.foundation.layout.w wVar4 = wVar3;
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function6);
            androidx.activity.a.u(iHashCode4, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function9);
            i0Var.j0(-1665430068);
            Iterator it = kotlin.collections.a0.k(sVar).iterator();
            while (it.hasNext()) {
                j((in.swiggy.android.widget.dish.compose.kit.s) it.next(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, businessLine, null, i0Var, (i8 & 896) | (i9 & 7168), 18);
                wVar4 = wVar4;
            }
            androidx.compose.foundation.layout.w wVar5 = wVar4;
            i0Var.s(false);
            i0Var.s(true);
            in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.IMAGE_TOP_LEFT, wVar5.a(nVar2, gVar3), null, i0Var, 6, 4);
            in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.IMAGE_TOP_RIGHT, wVar5.a(nVar2, gVar2), null, i0Var, 6, 4);
            if (str4 == null) {
                i0Var.j0(-575888546);
                r4 = 0;
                i0Var.s(false);
                wVar = wVar5;
                nVar = nVar2;
            } else {
                r4 = 0;
                i0Var.j0(-575888545);
                nVar = nVar2;
                wVar = wVar5;
                coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 224, businessLine, str4, true, false, false, false), null, n2.o(wVar.a(nVar, androidx.compose.ui.b.f6882e), 100.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
            i0Var.s(r0);
            if (z2) {
                i0Var.j0(-1241751830);
                int i10 = i9 >> 6;
                a(i2, n1.h(0.0f, -2.0f, 1, wVar.a(nVar, gVar)), itemButtonSize, function1, function2, function3, str5, i0Var, ((i8 >> 15) & 14) | ((i9 << 3) & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752) | ((i9 << 18) & 3670016) | (29360128 & (i9 << 15)), 0);
                i0Var.s(r4);
                str6 = str3;
            } else {
                if (str3 == null || StringsKt.T(str3)) {
                    str6 = str3;
                    i0Var.j0(-1319701175);
                } else {
                    i0Var.j0(-1241196496);
                    str6 = str3;
                    K((i8 >> 18) & 14, r4, i0Var, n1.h(r13, -2.0f, r0, wVar.a(nVar, r31)), str6);
                }
                i0Var.s(r4);
            }
            i0Var.s(r0);
            i0Var.s(r0);
        } else {
            str6 = str3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, sVar, z, z2, str2, i2, str6, str4, f2, f3, str5, itemButtonSize, businessLine, function0, function1, function2, function3, i3, i4) { // from class: in.swiggy.android.widget.dish.compose.r

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f71025a;
                public final /* synthetic */ in.swiggy.android.widget.dish.compose.kit.s b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f71026c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f71027d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f71028e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f71029f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ String f71030g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ String f71031h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ float f71032i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f71033j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ String f71034k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ ItemButtonSize f71035l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ BusinessLine f71036m;
                public final /* synthetic */ Function0 n;
                public final /* synthetic */ Function0 o;
                public final /* synthetic */ Function0 p;
                public final /* synthetic */ Function0 q;
                public final /* synthetic */ int r;

                {
                    this.r = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    int iT2 = androidx.compose.runtime.j.t(this.r);
                    t.k(this.f71025a, this.b, this.f71026c, this.f71027d, this.f71028e, this.f71029f, this.f71030g, this.f71031h, this.f71032i, this.f71033j, this.f71034k, this.f71035l, this.f71036m, this.n, this.o, this.p, this.q, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void l(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.ui.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1398672094);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(a0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = i3 & 14;
            h(a0Var, i0Var, i4);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.g(nVar, 4.0f));
            String str = a0Var.b;
            String str2 = a0Var.f70841c;
            String str3 = a0Var.q;
            DishPresentation dishPresentation = a0Var.f70840a;
            com.facebook.internal.x.g(str, (dishPresentation == DishPresentation.TAB || dishPresentation == DishPresentation.TAB_SMALL) ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 3, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8104);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar, 8.0f));
            G(a0Var, i0Var, i4);
            F(a0Var, i0Var, i4);
            p(a0Var, i0Var, i4);
            in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.BELOW_DISH_RATING, null, null, i0Var, 6, 6);
            if (O(a0Var).isEmpty()) {
                z = false;
                i0Var.j0(-361576934);
            } else {
                i0Var.j0(-310116810);
                n1.a(i0Var, n2.g(nVar, a0Var.X));
                z = false;
                t(O(a0Var), i0Var, 0);
            }
            i0Var.s(z);
            in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.ABOVE_DESCRIPTION, null, null, i0Var, 6, 6);
            String str4 = null;
            String str5 = (str2 == null || StringsKt.T(str2) || str3 != null) ? null : str2;
            if (str5 == null) {
                i0Var.j0(-309810221);
                z2 = false;
            } else {
                z2 = false;
                x0.D(i0Var, -309810220, nVar, 8.0f, i0Var);
                g(384, 24, i0Var, null, null, TextStyleV2.BODY2_NEUTRAL_REGULAR, str5, a0Var.x);
                i0Var = i0Var;
            }
            i0Var.s(z2);
            String str6 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            if (str6 == null) {
                i0Var.j0(-309461719);
                z3 = false;
            } else {
                z3 = false;
                x0.D(i0Var, -309461718, nVar, 12.0f, i0Var);
                A(str6, a0Var.a0, function0, i0Var, i3 & 896);
            }
            i0Var.s(z3);
            String str7 = a0Var.x;
            if (str7 != null && !StringsKt.T(str7) && str3 == null && (str2 == null || StringsKt.T(str2))) {
                str4 = str7;
            }
            if (str4 == null) {
                i0Var.j0(-308993154);
                z4 = false;
            } else {
                z4 = false;
                x0.D(i0Var, -308993153, nVar, 12.0f, i0Var);
                b(str4, i0Var, 0);
            }
            i0Var.s(z4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(a0Var, qVar, function0, i2, 1);
        }
    }

    public static final void m(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1127884351);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(a0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (a0Var.n) {
                i0Var.j0(-795802961);
                int i4 = (i3 << 3) & 523264;
                z = true;
                a(a0Var.p, null, a0Var.S, function0, function1, function2, a0Var.r, i0Var, i4, 2);
                i0Var.s(false);
            } else {
                z = true;
                i0Var.j0(-795405355);
                String str = a0Var.u;
                if (str == null) {
                    i0Var.j0(-795405356);
                } else {
                    i0Var.j0(-795405355);
                    K(0, 2, i0Var, null, str);
                }
                i0Var.s(false);
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(a0Var, qVar, function0, function1, function2, i2, 10);
        }
    }

    public static final void n(String str, DishPresentation dishPresentation, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1914686571);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.e(dishPresentation.ordinal()) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_sild_offer, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            com.facebook.internal.x.g(upperCase, dishPresentation == DishPresentation.TAB_SMALL ? TextStyleV2.CAPTION_NEUTRAL_BOLD : TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(str, dishPresentation, i2, 21);
        }
    }

    public static final void o(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, TextColor textColor, TextStyleV2 textStyleV2, String str, String str2) {
        androidx.compose.ui.q qVar2;
        int i4;
        i0 i0Var;
        androidx.compose.ui.q qVar3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1567140386);
        int i5 = (i0Var2.g(str) ? 4 : 2) | i2 | (i0Var2.g(str2) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= i0Var2.e(textStyleV2.ordinal()) ? 256 : 128;
        }
        int i6 = i3 & 64;
        if (i6 != 0) {
            i4 = i5 | 1572864;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i5 | (i0Var2.g(qVar2) ? 1048576 : 524288);
        }
        if (i0Var2.Z(i4 & 1, (599187 & i4) != 599186)) {
            if (i6 != 0) {
                qVar2 = androidx.compose.ui.n.b;
            }
            boolean z = ((i4 & 14) == 4) | ((i4 & 112) == 32);
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                if (str2 != null) {
                    Spanned spannedFromHtml = Html.fromHtml(str2, 63);
                    spannedFromHtml.getClass();
                    StringBuilder sb = new StringBuilder(16);
                    new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(spannedFromHtml.toString());
                    Object[] spans = spannedFromHtml.getSpans(0, spannedFromHtml.length(), SuperscriptSpan.class);
                    spans.getClass();
                    for (Object obj : spans) {
                        SuperscriptSpan superscriptSpan = (SuperscriptSpan) obj;
                        s0 s0Var = new s0(0L, com.google.android.gms.dynamite.f.o0(10), null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65277);
                        int spanStart = spannedFromHtml.getSpanStart(superscriptSpan);
                        int i7 = spanStart < 0 ? 0 : spanStart;
                        int spanEnd = spannedFromHtml.getSpanEnd(superscriptSpan);
                        int length = spannedFromHtml.length();
                        arrayList.add(new androidx.compose.ui.text.c(null, i7, spanEnd > length ? length : spanEnd, 8, s0Var));
                    }
                    String string = sb.toString();
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                    }
                    objU = new androidx.compose.ui.text.h(string, arrayList2);
                } else {
                    objU = new androidx.compose.ui.text.h(str);
                }
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            androidx.compose.ui.q qVar4 = qVar2;
            com.facebook.internal.x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, (i4 & 896) | ((i4 >> 18) & 14) | 1600512, 1952);
            qVar3 = qVar4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(str, str2, textStyleV2, textColor, qVar3, i2, i3, 1);
        }
    }

    public static final void p(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        y1 y1VarW;
        h hVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-816214402);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(a0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = a0Var.s;
            if (str == null || StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    hVar = new h(a0Var, i2, 1);
                }
            } else {
                n1.a(i0Var, n2.g(androidx.compose.ui.n.b, a0Var.W));
                q(a0Var, str, i0Var, i3 & 14);
            }
            y1VarW.f6839d = hVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            hVar = new h(a0Var, i2, 2);
            y1VarW.f6839d = hVar;
        }
    }

    public static final void q(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2105213452);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(a0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            DishRatingPresentation dishRatingPresentation = a0Var.L;
            String str2 = a0Var.t;
            int i4 = s.b[dishRatingPresentation.ordinal()];
            if (i4 == 1) {
                i0Var.j0(-180526242);
                C(str, str2, i0Var, (i3 >> 3) & 14);
                i0Var.s(false);
            } else if (i4 == 2) {
                i0Var.j0(-180523458);
                z(str, str2, true, i0Var, ((i3 >> 3) & 14) | 384);
                i0Var.s(false);
            } else if (i4 == 3) {
                i0Var.j0(-180517633);
                z(str, str2, false, i0Var, ((i3 >> 3) & 14) | 384);
                i0Var.s(false);
            } else {
                if (i4 != 4) {
                    throw defpackage.w.y(-180527942, i0Var, false);
                }
                i0Var.j0(-180511642);
                D(str, str2, a0Var.M, i0Var, (i3 >> 3) & 14);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(a0Var, str, i2, 19);
        }
    }

    public static final void r(final in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.ui.q qVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, final Function0 function6, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.ui.q qVar2;
        a0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1802299764);
        int i3 = i2 | (i0Var.g(a0Var) ? 4 : 2) | 48 | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function4) ? 1048576 : 524288) | (i0Var.i(function5) ? 8388608 : 4194304) | (i0Var.i(function6) ? 67108864 : 33554432);
        if (i0Var.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(406473186, new b(a0Var, function0, function1, function2, function3, function4, function5, function6), i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            z2.a(nVar, null, false, fVarD, i0Var, 3078, 6);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(qVar2, function0, function1, function2, function3, function4, function5, function6, i2) { // from class: in.swiggy.android.widget.dish.compose.f
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f70760c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f70761d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f70762e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f70763f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f70764g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f70765h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f70766i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    t.r(this.f70759a, this.b, this.f70760c, this.f70761d, this.f70762e, this.f70763f, this.f70764g, this.f70765h, this.f70766i, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void s(in.swiggy.android.widget.dish.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        long jE;
        androidx.compose.ui.q qVarD;
        i0 i0Var = (i0) mVar;
        i0Var.l0(837871831);
        int i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = yVar.b;
            androidx.compose.ui.graphics.a0 a0Var = null;
            if (str != null) {
                try {
                    kotlin.k kVar = Result.b;
                    failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                a0Var = (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
            }
            if (a0Var == null) {
                i0Var.j0(2035949440);
                jE = androidx.compose.ui.text.android.k.e(yVar.f70991a, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(2035947363);
                i0Var.s(false);
                jE = a0Var.f7017a;
            }
            boolean z = yVar.f70997h;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(-1310008598);
                boolean zF = i0Var.f(jE);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new androidx.compose.foundation.text.c(jE, 24);
                    i0Var.t0(objU);
                }
                qVarD = androidx.compose.ui.draw.h.a(nVar, (Function1) objU);
                i0Var.s(false);
            } else {
                i0Var.j0(2035964072);
                i0Var.s(false);
                qVarD = androidx.compose.foundation.p.d(nVar, jE, androidx.compose.ui.graphics.i0.b);
            }
            n1.a(i0Var, n2.g(androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), yVar.f70993d, yVar.f70994e, yVar.f70995f, yVar.f70996g), yVar.f70992c).then(qVarD));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(yVar, i2, 23);
        }
    }

    public static final void t(List list, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1389749560);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            List<in.swiggy.android.widget.dish.compose.kit.z> listW0 = CollectionsKt.w0(list, 2);
            ArrayList arrayList = new ArrayList(b0.q(listW0, 10));
            for (in.swiggy.android.widget.dish.compose.kit.z zVar : listW0) {
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(zVar.b, zVar.f70999c, zVar.f70998a));
            }
            k.a.b(new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList), null, i0Var, 8, 2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.n(i2, 6, list);
        }
    }

    public static final void u(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        String str3;
        String str4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1736352663);
        int i3 = 4;
        int i4 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(str2) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            int i5 = (i4 & 14) | 28032 | (i4 & 112);
            str3 = str;
            str4 = str2;
            g(i5, 0, i0Var, androidx.compose.foundation.layout.k.n(androidx.compose.ui.n.b, 16.0f, 10.0f, 16.0f, 20.0f), TextColor.TEXT_COLOR_MED_EMPHASIS, TextStyleV2.BODY2_NEUTRAL_REGULAR, str3, str4);
        } else {
            str3 = str;
            str4 = str2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.ui.tooling.a(i2, i3, str3, str4);
        }
    }

    public static final void v(String str, List list, boolean z, String str2, BusinessLine businessLine, float f2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(15077686);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(str2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.e(businessLine.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.d(f2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.i(function0) ? 1048576 : 524288;
        }
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            float f3 = businessLine == BusinessLine.DigitalMenu ? 60.0f : 16.0f;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, androidx.compose.foundation.layout.c.a(1.5f, androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), f3, f2, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), false), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarI, 1.0f, wVar.X1(), androidx.compose.foundation.shape.g.b(16.0f));
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            z2.a(androidx.compose.foundation.p.i(qVarF, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28), null, false, androidx.compose.runtime.internal.g.d(2031856544, new c(str, businessLine, z, str2, list), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.primary.filters.compose.c(str, list, z, str2, businessLine, f2, function0, i2);
        }
    }

    public static final void w(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, androidx.compose.ui.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1123481734);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(a0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = i3 & 14;
            h(a0Var, i0Var, i4);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.g(nVar, 4.0f));
            String str2 = a0Var.b;
            String str3 = a0Var.q;
            com.facebook.internal.x.g(str2, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 3, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar, 8.0f));
            G(a0Var, i0Var, i4);
            F(a0Var, i0Var, i4);
            p(a0Var, i0Var, i4);
            in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.BELOW_DISH_RATING, null, null, i0Var, 6, 6);
            if (O(a0Var).isEmpty()) {
                z = false;
                i0Var.j0(67688958);
            } else {
                i0Var.j0(96644570);
                n1.a(i0Var, n2.g(nVar, a0Var.X));
                z = false;
                t(O(a0Var), i0Var, 0);
            }
            i0Var.s(z);
            in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.ABOVE_DESCRIPTION, null, null, i0Var, 6, 6);
            String str4 = null;
            String str5 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            if (str5 == null) {
                i0Var.j0(96902892);
                z2 = false;
            } else {
                z2 = false;
                x0.D(i0Var, 96902893, nVar, 12.0f, i0Var);
                A(str5, a0Var.a0, function0, i0Var, i3 & 896);
            }
            i0Var.s(z2);
            String str6 = a0Var.x;
            if (str6 != null && !StringsKt.T(str6) && str3 == null && ((str = a0Var.f70841c) == null || StringsKt.T(str))) {
                str4 = str6;
            }
            if (str4 == null) {
                i0Var.j0(97310914);
                z3 = false;
            } else {
                z3 = false;
                x0.D(i0Var, 97310915, nVar, 12.0f, i0Var);
                b(str4, i0Var, 0);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(a0Var, qVar, function0, i2, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    public static final void x(in.swiggy.android.widget.dish.compose.kit.a0 a0Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        long jA;
        Function1 function7;
        Function2 function8;
        Function0 function9;
        Function2 function10;
        i0 i0Var2;
        boolean z;
        androidx.compose.ui.n nVar;
        i0 i0Var3;
        ?? r3;
        Unit unit;
        BusinessLine businessLine = a0Var.d0;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(-1738719942);
        int i3 = i2 | (i0Var4.g(a0Var) ? 4 : 2) | (i0Var4.i(function0) ? 256 : 128) | (i0Var4.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var4.i(function2) ? 16384 : 8192) | (i0Var4.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var4.i(function4) ? 1048576 : 524288) | (i0Var4.i(function5) ? 8388608 : 4194304) | (i0Var4.i(function6) ? 67108864 : 33554432);
        if (i0Var4.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objU = i0Var4.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var4);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar2, 1.0f), "container");
            if (businessLine == BusinessLine.DigitalMenu) {
                i0Var4.j0(-167567195);
                i0Var4.s(false);
                jA = androidx.compose.ui.graphics.a0.f7014j;
            } else {
                i0Var4.j0(-167565525);
                i0Var4.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            boolean z2 = false;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(qVarJ, jA, androidx.compose.ui.graphics.i0.b), lVar, null, false, null, null, function0, 28);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function11 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function11);
            } else {
                i0Var4.w0();
            }
            Function2 function12 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function13);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function14 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function14);
            Function1 function15 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function15);
            Function2 function16 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function16);
            in.swiggy.android.widget.dish.compose.kit.x xVar = a0Var.R;
            if (xVar == null) {
                i0Var4.j0(-1110739107);
            } else {
                i0Var4.j0(-1110739106);
                H(xVar, businessLine, function6, i0Var4, (i3 >> 18) & 896);
                z2 = false;
            }
            i0Var4.s(z2);
            String str = a0Var.f70847i;
            String str2 = (str == null || StringsKt.T(str)) ? null : str;
            if (str2 == null) {
                i0Var4.j0(-1110532895);
                i0Var4.s(false);
                i0Var2 = i0Var4;
                function7 = function15;
                function8 = function14;
                function9 = function11;
                function10 = function12;
            } else {
                i0Var4.j0(-1110532894);
                function7 = function15;
                function8 = function14;
                function9 = function11;
                function10 = function12;
                v(str2, kotlin.collections.a0.k(a0Var.f70848j), a0Var.f70849k, a0Var.G, a0Var.d0, a0Var.U, function1, i0Var4, (i3 << 9) & 3670016);
                i0 i0Var5 = i0Var4;
                i0Var5.s(false);
                i0Var2 = i0Var5;
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), 16.0f, ((androidx.compose.ui.unit.g) kotlin.ranges.r.a(new androidx.compose.ui.unit.g(a0Var.U), new androidx.compose.ui.unit.g(12.0f))).f8729a, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function9);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function10);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function13);
            androidx.activity.a.u(iHashCode2, i0Var2, function8, i0Var2, function7);
            w(a0Var, com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD2, function16, 1.0f, true), function5, i0Var2, (i3 & 14) | ((i3 >> 15) & 896));
            if (a0Var.n) {
                i0Var2.j0(-1764721479);
                i0 i0Var6 = i0Var2;
                int i4 = i3 >> 3;
                a(a0Var.p, androidx.compose.foundation.layout.k.o(nVar2, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), a0Var.S, function2, function3, function4, a0Var.r, i0Var6, (i4 & 7168) | 48 | (57344 & i4) | (i4 & 458752), 0);
                i0 i0Var7 = i0Var6;
                i0Var7.s(false);
                nVar = nVar2;
                i0Var3 = i0Var7;
            } else {
                i0Var2.j0(-1764177398);
                String str3 = a0Var.u;
                if (str3 == null || StringsKt.T(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    i0Var2.j0(-1764177399);
                    z = false;
                    i0Var2.s(false);
                    nVar = nVar2;
                } else {
                    z = false;
                    i0Var2.j0(-1764177398);
                    nVar = nVar2;
                    K(48, 0, i0Var2, androidx.compose.foundation.layout.k.o(nVar, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), str3);
                    i0Var2.s(false);
                }
                i0Var2.s(z);
                i0Var3 = i0Var2;
            }
            i0Var3.s(true);
            String str4 = a0Var.f70841c;
            if (str4 == null || StringsKt.T(str4) || a0Var.q != null) {
                str4 = null;
            }
            if (str4 == null) {
                i0Var3.j0(-1108622830);
                r3 = 0;
                i0Var3.s(false);
                unit = null;
            } else {
                r3 = 0;
                i0Var3.j0(-1108622829);
                u(str4, a0Var.x, i0Var3, 0);
                i0Var3.s(false);
                unit = Unit.f87273a;
            }
            if (unit == null) {
                x0.D(i0Var3, 1903904729, nVar, 20.0f, i0Var3);
                i0Var3.s(r3);
            } else {
                i0Var3.j0(1903898343);
                i0Var3.s(r3);
            }
            if (a0Var.v) {
                i0Var3.j0(-1108423747);
                s(a0Var.Z, i0Var3, r3);
            } else {
                i0Var3.j0(-1133009134);
            }
            i0Var3.s(r3);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0 i0Var8 = i0Var4;
            i0Var8.c0();
            i0Var = i0Var8;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.c(a0Var, function0, function1, function2, function3, function4, function5, function6, i2, 3);
        }
    }

    public static final void y(final String str, final TextStyleV2 textStyleV2, androidx.compose.ui.q qVar, final TextColor textColor, final Function1 function1, final Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1420916451);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.e(textColor == null ? -1 : textColor.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            boolean z = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            final h1 h1Var = (h1) objU;
            final androidx.compose.ui.text.z0 z0VarE = in.swiggy.android.discovery.viewmodels.l.E(i0Var);
            final b1 b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
            final b1 b1VarF2 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_BOLD, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            z2.a(n2.e(nVar, 1.0f), null, false, androidx.compose.runtime.internal.g.d(-497505549, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.dish.compose.j
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i5;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(yVar.d());
                        String str2 = str;
                        boolean zG = i0Var2.g(str2);
                        b1 b1Var = b1VarF;
                        boolean zG2 = zG | i0Var2.g(b1Var);
                        b1 b1Var2 = b1VarF2;
                        boolean zG3 = zG2 | i0Var2.g(b1Var2) | i0Var2.e(iS);
                        androidx.compose.ui.text.z0 z0Var = z0VarE;
                        boolean zG4 = zG3 | i0Var2.g(z0Var);
                        Object objU2 = i0Var2.U();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zG4 || objU2 == w0Var) {
                            long jB = androidx.compose.ui.unit.c.b(0, iS, 0, 0, 13);
                            b1 b1Var3 = b1Var;
                            if (androidx.compose.ui.text.z0.a(z0Var, str2, b1Var3, 1, 2, jB, null, 968).d()) {
                                int length = str2.length();
                                String str3 = "… more";
                                int i6 = 0;
                                String str4 = "… more";
                                while (i6 <= length) {
                                    int i7 = (i6 + length) / 2;
                                    StringBuilder sb = new StringBuilder(16);
                                    new ArrayList();
                                    ArrayList arrayList = new ArrayList();
                                    new ArrayList();
                                    sb.append(StringsKt.w0(kotlin.text.b0.I(i7, str2)).toString());
                                    sb.append(StringsKt.Z(str3, "more"));
                                    int length2 = sb.length();
                                    sb.append("more");
                                    arrayList.add(new androidx.compose.ui.text.c(null, length2, sb.length(), 8, b1Var2.f8379a));
                                    String string = sb.toString();
                                    b1Var2 = b1Var2;
                                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                                    int i8 = length;
                                    int i9 = 0;
                                    for (int size = arrayList.size(); i9 < size; size = size) {
                                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i9)).a(sb.length()));
                                        i9++;
                                    }
                                    androidx.compose.ui.text.h hVar = new androidx.compose.ui.text.h(string, arrayList2);
                                    long j2 = jB;
                                    str3 = str3;
                                    int i10 = i6;
                                    b1 b1Var4 = b1Var3;
                                    b1Var3 = b1Var4;
                                    jB = j2;
                                    if (androidx.compose.ui.text.z0.b(z0Var, hVar, b1Var4, 1, false, 2, j2, null, null, null, 1960).d()) {
                                        length = i7 - 1;
                                        i6 = i10;
                                    } else {
                                        i6 = i7 + 1;
                                        str4 = hVar.b;
                                        length = i8;
                                    }
                                }
                                objU2 = str4;
                            } else {
                                objU2 = null;
                            }
                            i5 = 2;
                            i0Var2.t0(objU2);
                        } else {
                            i5 = 2;
                        }
                        String str5 = (String) objU2;
                        h1 h1Var2 = h1Var;
                        if (!((Boolean) h1Var2.getValue()).booleanValue() && str5 != null) {
                            str2 = str5;
                        }
                        boolean z2 = str5 != null;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        Function1 function3 = function1;
                        boolean zG5 = i0Var2.g(function3) | i0Var2.h(z2);
                        Object objU3 = i0Var2.U();
                        if (zG5 || objU3 == w0Var) {
                            objU3 = new DishRendererKt$ExpandableDishDescription$3$1$1(function3, z2, null);
                            i0Var2.t0(objU3);
                        }
                        androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU3);
                        androidx.compose.ui.text.h hVarJ = coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(1132770191, new w4(z2, str2, h1Var2, 6), i0Var2), i0Var2);
                        int i11 = ((Boolean) h1Var2.getValue()).booleanValue() ? Integer.MAX_VALUE : i5;
                        androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarE = n2.e(qVarI, 1.0f);
                        if (!z2 || ((Boolean) h1Var2.getValue()).booleanValue()) {
                            i0Var2.j0(-1361337541);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(747812825);
                            Object objU4 = i0Var2.U();
                            if (objU4 == w0Var) {
                                objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                            }
                            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
                            boolean zG6 = i0Var2.g(h1Var2);
                            Function1 function4 = function2;
                            boolean zG7 = zG6 | i0Var2.g(function4);
                            Object objU5 = i0Var2.U();
                            if (zG7 || objU5 == w0Var) {
                                objU5 = new in.swiggy.android.composer.feature.referral.ui.i0(h1Var2, function4);
                                i0Var2.t0(objU5);
                            }
                            qVarI = androidx.compose.foundation.p.i(qVarI, lVar, null, false, null, null, (Function0) objU5, 28);
                            i0Var2.s(false);
                        }
                        com.facebook.internal.x.d(qVarE.then(qVarI), hVarJ, textStyleV2, textColor, i11, null, 1, false, null, null, false, i0Var2, 1572864, 1952);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(str, textStyleV2, qVar2, textColor, function1, function2, i2, 13);
        }
    }

    public static final void z(String str, String str2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        TextColor textColor;
        androidx.compose.ui.q qVarG;
        androidx.compose.ui.graphics.q qVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1017094132);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            Float fG = str != null ? kotlin.text.w.g(str) : null;
            if (fG == null || fG.floatValue() < 4.0f) {
                textColor = (fG == null || fG.floatValue() < 3.0f) ? TextColor.RATING_LOW : TextColor.RATING_VERY_GOOD;
            } else {
                textColor = TextColor.RATING_EXCELLENT;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var2.j0(743253687);
                qVarG = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(nVar, 22.0f), androidx.compose.foundation.shape.g.b(8.0f)), androidx.compose.ui.text.android.k.e(textColor, i0Var2), androidx.compose.ui.graphics.i0.b), 8.0f, 2.0f);
                i0Var2.s(false);
            } else {
                i0Var2.j0(743475368);
                i0Var2.s(false);
                qVarG = n2.g(nVar, 22.0f);
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var2, 0);
            if (z) {
                i0Var2.j0(587142389);
                i0Var2.s(false);
                qVar = null;
            } else {
                i0Var2.j0(-1089437853);
                androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var2), 5);
                i0Var2.s(false);
                qVar = qVar2;
            }
            TextColor textColor2 = textColor;
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
            n1.a(i0Var2, n2.s(nVar, 2.0f));
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : textColor2, null, 1, null, 1, false, null, false, null, null, null, i0Var2, (i4 & 14) | 1597488, 0, 8104);
            i0Var = i0Var2;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            if (str3 == null) {
                i0Var.j0(587764156);
            } else {
                i0Var.j0(587764157);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                com.facebook.internal.x.g(defpackage.w.D("(", str3, ")"), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(str, str2, z, i2, 7);
        }
    }
}
