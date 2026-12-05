package in.swiggy.android.widget.grid.dish.first.compose;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.text.style.SuperscriptSpan;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.common.components.compose.MenuItemGradientDirection;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstBadgeSlotPosition;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstMenuTagLocalAsset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {
    public static final void a(in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function3;
        Function0 function4;
        Function0 function5;
        y1 y1VarW;
        h hVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(617217169);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function0;
            i3 |= i0Var.i(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i2 & 384) == 0) {
            function4 = function1;
            i3 |= i0Var.i(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i2 & 3072) == 0) {
            function5 = function2;
            i3 |= i0Var.i(function5) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function5 = function2;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z = aVar.z;
            boolean z2 = aVar.G;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            Integer numValueOf = null;
            strA = null;
            String strA = null;
            if (z) {
                i0Var.j0(761917153);
                String str = aVar.C;
                if (str != null && !StringsKt.T(str)) {
                    strA = str;
                }
                if (strA == null) {
                    i0Var.j0(440221155);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                    i0Var.s(false);
                } else {
                    i0Var.j0(440219202);
                    i0Var.s(false);
                }
                String str2 = strA;
                androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(8.0f, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 96.0f), 32.0f), i0Var, 468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.s(), androidx.compose.ui.graphics.i0.b);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD, 1.0f, wVar2.X1(), androidx.compose.foundation.shape.g.b(8.0f));
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarF);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.g(str2, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 4.0f, 2.0f), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8064);
                i0Var.s(true);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    hVar = new h(aVar, function3, function4, function5, i2, 0);
                }
            } else {
                i0Var.j0(729390961);
                i0Var.s(false);
                if (aVar.A) {
                    y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(aVar.D, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                    androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 84.0f), 40.0f);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function7 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function7);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                    int iIntValue = ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue();
                    in.swiggy.android.dls.addbutton.u uVar = in.swiggy.android.dls.addbutton.u.f43985c;
                    String str3 = aVar.B;
                    Integer numValueOf2 = z2 ? Integer.valueOf(in.swiggy.android.dls.i.ic_chevron_right_14x12) : null;
                    if (z2) {
                        i0Var.j0(1933682504);
                        int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(4.0f);
                        i0Var.s(false);
                        numValueOf = Integer.valueOf(iS);
                    } else {
                        i0Var.j0(1933765491);
                        i0Var.s(false);
                    }
                    in.swiggy.android.dish.dishviewmodels.s.c(iIntValue, function0, function1, function2, nVar, uVar, null, null, null, null, str3, numValueOf2, numValueOf, null, i0Var, (i4 & 112) | 24576 | (i4 & 896) | (i4 & 7168), 9152);
                    i0Var.s(true);
                } else {
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        hVar = new h(aVar, function0, function1, function2, i2, 1);
                    }
                }
            }
            y1VarW.f6839d = hVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            hVar = new h(aVar, function0, function1, function2, i2, 2);
            y1VarW.f6839d = hVar;
        }
    }

    public static final void b(GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2096759127);
        int i4 = (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            int i5 = i.b[gridDishFirstDietaryType.ordinal()];
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i5 == 1) {
                i3 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
            } else if (i5 == 2) {
                i3 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
            } else {
                if (i5 != 3) {
                    if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    y1 y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new c(gridDishFirstDietaryType, nVar, i2, 0);
                        return;
                    }
                    return;
                }
                i3 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new c(gridDishFirstDietaryType, qVar, i2, 1);
        }
    }

    public static final void c(final String str, final in.swiggy.android.dls.imageloading.a aVar, final boolean z, final float f2, final in.swiggy.android.widget.grid.dish.first.compose.kit.o oVar, final in.swiggy.android.widget.grid.dish.first.compose.kit.u uVar, final boolean z2, final Map map, final androidx.compose.foundation.interaction.l lVar, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final boolean z3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-195823302);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z3 = z;
            i3 |= i0Var2.h(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(oVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.g(uVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.h(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var2.i(map) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var2.g(lVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= i0Var2.i(function0) ? 536870912 : 268435456;
        }
        if (i0Var2.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            Float fValueOf = Float.valueOf(f2);
            if (!(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                fValueOf = null;
            }
            final float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            i0Var = i0Var2;
            androidx.compose.foundation.layout.z2.a(in.swiggy.android.widget.compose.kit.e.j(n2.e(androidx.compose.ui.n.b, 1.0f), "image_card"), null, false, androidx.compose.runtime.internal.g.d(-435344496, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.dish.first.compose.f
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.ui.g gVar;
                    String str2;
                    float f3;
                    androidx.compose.ui.g gVar2;
                    int i4;
                    Context context;
                    androidx.compose.runtime.i0 i0Var3;
                    boolean z4;
                    String strJ;
                    androidx.compose.ui.g gVar3;
                    in.swiggy.dls.componentkit.overlay.d dVar;
                    in.swiggy.android.dls.imageloading.a aVar2;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6880c;
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        Context context2 = (Context) i0Var4.k(AndroidCompositionLocals_androidKt.b);
                        androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h);
                        boolean z5 = z3;
                        boolean zH = i0Var4.h(z5);
                        Object objU = i0Var4.U();
                        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zH || objU == w0Var) {
                            if (z5) {
                                float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                                in.swiggy.android.accounts.utils.b.C(fArrG);
                                objU = new androidx.compose.ui.graphics.c0(fArrG);
                            } else {
                                objU = null;
                            }
                            i0Var4.t0(objU);
                        }
                        androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) objU;
                        float fN0 = dVar2.n0(1);
                        boolean zD = i0Var4.d(yVar.d()) | i0Var4.g(dVar2);
                        Object objU2 = i0Var4.U();
                        if (zD || objU2 == w0Var) {
                            int iV0 = (int) dVar2.v0(yVar.d());
                            if (iV0 < 3) {
                                iV0 = 3;
                            }
                            objU2 = Integer.valueOf(iV0);
                            i0Var4.t0(objU2);
                        }
                        int iIntValue2 = ((Number) objU2).intValue();
                        boolean zE = i0Var4.e(iIntValue2);
                        Object objU3 = i0Var4.U();
                        if (zE || objU3 == w0Var) {
                            objU3 = Integer.valueOf(iIntValue2 - 2);
                            i0Var4.t0(objU3);
                        }
                        int iIntValue3 = ((Number) objU3).intValue();
                        boolean zE2 = i0Var4.e(iIntValue3);
                        float f4 = fFloatValue;
                        boolean zD2 = zE2 | i0Var4.d(f4);
                        Object objU4 = i0Var4.U();
                        if (zD2 || objU4 == w0Var) {
                            int i5 = (int) (iIntValue3 * f4);
                            if (i5 < 1) {
                                i5 = 1;
                            }
                            objU4 = Integer.valueOf(i5);
                            i0Var4.t0(objU4);
                        }
                        int iIntValue4 = ((Number) objU4).intValue();
                        float fN1 = dVar2.n0(iIntValue3);
                        float fN2 = dVar2.n0(iIntValue4);
                        float fN3 = dVar2.n0(iIntValue2);
                        float fN4 = dVar2.n0(iIntValue4 + 2);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var4, 0);
                        androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6879a;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, n2.l(wVar.a(nVar, gVar5), fN3, fN4), i0Var4, 468356887);
                        z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(z2Var);
                        i0Var4.s(false);
                        androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(qVarI, wVar2.r0(), androidx.compose.ui.graphics.i0.b), lVar, null, false, null, null, function0, 28);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar5, false);
                        int iHashCode = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarI2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function1);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
                        String str3 = str;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str3;
                        if (StringsKt.T(str4) || (aVar2 = aVar) == null) {
                            gVar = gVar4;
                            str2 = "http";
                            f3 = fN1;
                            gVar2 = gVar5;
                            i4 = 468356887;
                            if (StringsKt.T(str4)) {
                                context = context2;
                                i0Var4.j0(624392184);
                                in.swiggy.android.dls.compose.imagecard.g.a(null, n2.p(n1.g(nVar, fN0, fN0), f3, fN2), cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 224774, 0, 1920);
                                i0Var3 = i0Var4;
                                z4 = false;
                                i0Var3.s(false);
                            } else {
                                i0Var4.j0(623383630);
                                BusinessLine businessLine = BusinessLine.Food;
                                context2.getClass();
                                businessLine.getClass();
                                if (kotlin.text.x.x(str4, str2, false)) {
                                    context = context2;
                                    strJ = str4;
                                } else {
                                    strJ = in.swiggy.android.commons.utils.imageutil.g.j(context2, str4, iIntValue3, iIntValue4, false, false, false, businessLine, false, false, 1536);
                                    context = context2;
                                }
                                coil.compose.l.b(in.swiggy.android.utils.toolargetool.d.C(strJ, ImageBucket.AGGRESSIVE, i0Var4, 48), null, n2.p(n1.g(nVar, fN0, fN0), f3, fN2), cVarA0, cVarA0, null, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var4, 36912, 6, 11232);
                                i0Var3 = i0Var4;
                                z4 = false;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var4.j0(622738427);
                            f3 = fN1;
                            gVar = gVar4;
                            gVar2 = gVar5;
                            i4 = 468356887;
                            str2 = "http";
                            in.swiggy.android.dls.compose.imagecard.g.b(str4, aVar2, n2.p(n1.g(nVar, fN0, fN0), fN1, fN2), cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 1798144, 16128);
                            i0Var3 = i0Var4;
                            z4 = false;
                            i0Var3.s(false);
                            context = context2;
                        }
                        androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                        i0Var3.j0(i4);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                        i0Var3.s(z4);
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(k0Var, fN0, wVar3.X1(), androidx.compose.foundation.shape.g.b(16.0f)), i0Var3, z4 ? 1 : 0);
                        in.swiggy.android.widget.grid.dish.first.compose.kit.o oVar2 = oVar;
                        if (oVar2 == null) {
                            i0Var3.j0(625228873);
                            i0Var3.s(z4);
                            gVar3 = gVar;
                        } else {
                            float f5 = oVar2.f72246c;
                            i0Var3.j0(625228874);
                            float f6 = f3 * oVar2.b;
                            String strJ2 = oVar2.f72245a;
                            int iV1 = (int) dVar2.v0(f6);
                            float f7 = f5 * f6;
                            int iV2 = (int) dVar2.v0(f7);
                            BusinessLine businessLine2 = BusinessLine.Food;
                            context.getClass();
                            strJ2.getClass();
                            businessLine2.getClass();
                            if (!kotlin.text.x.x(strJ2, str2, false)) {
                                strJ2 = in.swiggy.android.commons.utils.imageutil.g.j(context, strJ2, iV1, iV2, false, false, false, businessLine2, false, false, 1536);
                            }
                            gVar3 = gVar;
                            androidx.compose.runtime.i0 i0Var5 = i0Var3;
                            coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(strJ2, ImageBucket.AGGRESSIVE, i0Var3, 48), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, oVar2.f72247d, oVar2.f72248e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), f6), f7), null, null, androidx.compose.ui.layout.o.b, null, i0Var5, 1572912, 952);
                            i0Var3 = i0Var5;
                            z4 = false;
                            i0Var3.s(false);
                        }
                        in.swiggy.android.widget.grid.dish.first.compose.kit.u uVar2 = uVar;
                        boolean z6 = z2;
                        if (uVar2 != null || z6) {
                            i0Var3.j0(626405138);
                            if (uVar2 != null) {
                                String str5 = uVar2.f72262a;
                                if (str5 == null || StringsKt.T(str5)) {
                                    str5 = null;
                                }
                                dVar = new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z6), str5, false), uVar2.b, uVar2.f72263c, null, null, 56));
                            } else {
                                dVar = null;
                            }
                            androidx.camera.core.c.c(dVar, z6, n2.e(wVar.a(nVar, androidx.compose.ui.b.f6884g), 1.0f), i0Var3, 384);
                            z4 = false;
                        } else {
                            i0Var3.j0(600076652);
                        }
                        i0Var3.s(z4);
                        GridDishFirstBadgeSlotPosition gridDishFirstBadgeSlotPosition = GridDishFirstBadgeSlotPosition.IMAGE_TOP_LEFT;
                        androidx.compose.ui.q qVarA = wVar.a(nVar, gVar2);
                        Map map2 = map;
                        in.swiggy.android.discovery.viewmodels.l.a(gridDishFirstBadgeSlotPosition, map2, qVarA, i0Var3, 6, 0);
                        in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.IMAGE_TOP_RIGHT, map2, wVar.a(nVar, gVar3), i0Var3, 6, 0);
                        i0Var3.s(true);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 3072, 6);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j.c(str, aVar, z, f2, oVar, uVar, z2, map, lVar, function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        Integer numValueOf;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(540346653);
        final int i3 = 2;
        int i4 = (i0Var.g(sVar) ? 4 : 2) | i2;
        final int i5 = 1;
        final int i6 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            GridDishFirstMenuTagLocalAsset gridDishFirstMenuTagLocalAsset = sVar.b;
            int i7 = gridDishFirstMenuTagLocalAsset == null ? -1 : i.f72079a[gridDishFirstMenuTagLocalAsset.ordinal()];
            if (i7 == -1) {
                numValueOf = null;
            } else if (i7 == 1) {
                numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller);
            } else if (i7 == 2) {
                numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1);
            } else {
                if (i7 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.b;
            if (numValueOf != null) {
                i0Var.j0(-69861059);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(numValueOf.intValue(), i0Var, 0), null, n2.g(nVar, 13.0f), null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(sVar, i2, i6) { // from class: in.swiggy.android.widget.grid.dish.first.compose.d

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f71875a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.s b;

                        {
                            this.f71875a = i6;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.f71875a;
                            in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar2 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                case 1:
                                    j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                i0Var.j0(-89261851);
                i0Var.s(false);
                String str = sVar.f72259a;
                if (str != null) {
                    String strJ = !StringsKt.T(str) ? str : null;
                    if (strJ != null) {
                        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                        BusinessLine businessLine = BusinessLine.Food;
                        context.getClass();
                        businessLine.getClass();
                        if (!kotlin.text.x.x(strJ, "http", false)) {
                            strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, strJ, 160, 39, false, false, false, businessLine, false, false, 1536);
                        }
                        coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(strJ, ImageBucket.AGGRESSIVE, i0Var, 48), null, n2.g(nVar, 13.0f), null, null, nVar2, null, i0Var, 1573296, 952);
                    }
                }
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(sVar, i2, i5) { // from class: in.swiggy.android.widget.grid.dish.first.compose.d

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f71875a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.s b;

                        {
                            this.f71875a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.f71875a;
                            in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar2 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                case 1:
                                    j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(sVar, i2, i3) { // from class: in.swiggy.android.widget.grid.dish.first.compose.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71875a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.s b;

                {
                    this.f71875a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.f71875a;
                    in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar2 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        case 1:
                            j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            j.d(sVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void e(List list, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-207398364);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2;
        boolean z = false;
        boolean z2 = true;
        if (!i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.c0();
        } else {
            if (list.isEmpty()) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.compose.mrocart.n(i2, 7, list);
                    return;
                }
                return;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 2.0f, i0Var, nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            i0Var.j0(-1601824033);
            int i4 = 0;
            for (Object obj : CollectionsKt.w0(list, 2)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.widget.grid.dish.first.compose.kit.t tVar = (in.swiggy.android.widget.grid.dish.first.compose.kit.t) obj;
                com.facebook.internal.x.g(i4 == 0 ? tVar.f72260a : " • ".concat(tVar.f72260a), tVar.f72261c, tVar.b, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
                z2 = true;
                z = z;
                i4 = i5;
            }
            i0Var.s(z);
            i0Var.s(true);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.compose.mrocart.n(i2, 8, list);
        }
    }

    public static final void f(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, String str2, String str3, boolean z) {
        y1 y1VarW;
        in.swiggy.android.widget.compact.item.v2.compose.d dVar;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(257861667);
        int i3 = i0Var.S ? -i0Var.I.v : i0Var.G.f6392i;
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (str3 == null || StringsKt.T(str3)) ? 8.0f : 4.0f, 7);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-332958049);
            if (str3 == null || StringsKt.T(str3)) {
                i0Var.j0(-332943542);
                g(str, str2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, i0Var, (i4 & 14) | 3456 | (i4 & 112));
                i0Var.z(i3);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    dVar = new in.swiggy.android.widget.compact.item.v2.compose.d(str, str2, str3, z, qVar, i2, 1);
                }
            } else {
                i0Var.j0(-363000119);
                i0Var.s(false);
                com.facebook.internal.x.g(str3, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, ((i4 >> 6) & 14) | 1597872, 384, 4008);
                n1.a(i0Var, n2.g(androidx.compose.ui.n.b, 2.0f));
                if (z) {
                    i0Var.j0(-332184569);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.h.c(str, i0Var, i4 & 14);
                    z2 = false;
                    i0Var.s(false);
                } else {
                    z2 = false;
                    i0Var.j0(-332108526);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.h.b(str, TextStyleV2.BODY2_NEUTRAL_BOLD, null, str2, i0Var, (i4 & 14) | 48 | ((i4 << 6) & 7168));
                    i0Var.s(false);
                }
                i0Var.s(z2);
                i0Var.s(true);
            }
            y1VarW.f6839d = dVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            dVar = new in.swiggy.android.widget.compact.item.v2.compose.d(str, str2, str3, z, qVar, i2, 2);
            y1VarW.f6839d = dVar;
        }
    }

    public static final void g(String str, String str2, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.q qVar2;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(827877596);
        int i3 = (i2 & 6) == 0 ? (i0Var2.g(str) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.e(textStyleV2.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.e(textColor.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | 24576;
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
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
                        androidx.compose.ui.text.s0 s0Var = new androidx.compose.ui.text.s0(0L, com.google.android.gms.dynamite.f.o0(10), null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65277);
                        int spanStart = spannedFromHtml.getSpanStart(superscriptSpan);
                        int i5 = spanStart < 0 ? 0 : spanStart;
                        int spanEnd = spannedFromHtml.getSpanEnd(superscriptSpan);
                        int length = spannedFromHtml.length();
                        arrayList.add(new androidx.compose.ui.text.c(null, i5, spanEnd > length ? length : spanEnd, 8, s0Var));
                    }
                    String string = sb.toString();
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i6)).a(sb.length()));
                    }
                    objU = new androidx.compose.ui.text.h(string, arrayList2);
                } else {
                    objU = new androidx.compose.ui.text.h(str);
                }
                i0Var2.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            i0Var = i0Var2;
            com.facebook.internal.x.d(nVar, (androidx.compose.ui.text.h) objU, textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, ((i4 >> 12) & 14) | 1597440 | (i4 & 896) | (i4 & 7168), 1952);
            qVar2 = nVar;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(str, str2, textStyleV2, textColor, qVar2, i2, 11);
        }
    }

    public static final void h(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1477580914);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), EntityTileTextContainer.TITLE), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, n2.e(nVar, 1.0f), 2, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 15);
        }
    }

    public static final void i(final in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar, in.swiggy.android.dls.imageloading.a aVar2, androidx.compose.ui.q qVar, final Function0 function0, final Function0 function1, Function0 function2, final Function0 function3, final Function0 function4, Function0 function5, float f2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        in.swiggy.android.dls.imageloading.a aVar3;
        int i4;
        int i5;
        Function0 function6;
        int i6;
        int i7;
        final androidx.compose.ui.q qVar2;
        final Function0 function7;
        final Function0 function8;
        final in.swiggy.android.dls.imageloading.a aVar4;
        final float f3;
        Function0 function9;
        androidx.compose.ui.n nVar;
        MenuItemGradientDirection menuItemGradientDirection;
        boolean z;
        int i8;
        boolean z2;
        float f4;
        boolean z3;
        boolean z4;
        long jE;
        aVar.getClass();
        boolean z5 = aVar.t;
        in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar = aVar.v;
        GridDishFirstDietaryType gridDishFirstDietaryType = aVar.f72109e;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1472645916);
        int i9 = i2 | (i0Var.g(aVar) ? 4 : 2);
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 = i9 | 48;
            aVar3 = aVar2;
        } else {
            aVar3 = aVar2;
            i4 = i9 | (i0Var.g(aVar3) ? 32 : 16);
        }
        int i11 = i4 | 384 | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192);
        int i12 = i3 & 32;
        if (i12 != 0) {
            i5 = i11 | 196608;
        } else {
            i5 = i11 | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        int i13 = i5 | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304);
        int i14 = i3 & 256;
        if (i14 != 0) {
            i6 = i13 | 100663296;
            function6 = function5;
        } else {
            function6 = function5;
            i6 = i13 | (i0Var.i(function6) ? 67108864 : 33554432);
        }
        int i15 = i6;
        int i16 = i3 & 512;
        if (i16 != 0) {
            i16 = i16;
            i7 = i15 | 805306368;
        } else {
            if ((i2 & 805306368) == 0) {
                i15 |= i0Var.d(f2) ? 536870912 : 268435456;
            }
            i7 = i15;
        }
        if (i0Var.Z(i7 & 1, (i7 & 306783379) != 306783378)) {
            if (i10 != 0) {
                aVar3 = null;
            }
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (i12 != 0) {
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.dish.compose.kit.q(8);
                    i0Var.t0(objU);
                }
                function9 = (Function0) objU;
            } else {
                function9 = function2;
            }
            if (i14 != 0) {
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.dish.compose.kit.q(9);
                    i0Var.t0(objU2);
                }
                function6 = (Function0) objU2;
            }
            float f5 = i16 != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
            String str = aVar.q;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(2);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
            boolean zBooleanValue = ((Boolean) i0Var.k(in.swiggy.android.widget.compose.kit.l.f69923a)).booleanValue();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            Function0 function10 = function6;
            androidx.compose.ui.q qVarI = in.swiggy.android.widget.compose.kit.e.i(n2.e(nVar2, 1.0f).then(zBooleanValue ? n2.c(nVar2, 1.0f) : nVar2), lVar);
            int i17 = i7 & 14;
            String str2 = str;
            boolean z6 = i17 == 4;
            Object objU4 = i0Var.U();
            if (z6 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.faq.compose.a(aVar, 4);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU4);
            float f6 = f5;
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarB, lVar, null, false, null, null, function0, 28);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function11 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function11);
            } else {
                i0Var.w0();
            }
            Function2 function12 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function13);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function14 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function14);
            Function1 function15 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function15);
            in.swiggy.android.dls.imageloading.a aVar5 = aVar3;
            Function2 function16 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function16);
            c(aVar.f72110f, aVar5, aVar.z, aVar.E, aVar.w, aVar.x, aVar.y, aVar.H, lVar, function1, i0Var, 100663296 | (i7 & 112) | ((i7 << 15) & 1879048192));
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar2, 1.0f), 22.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function11);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function12);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function13);
            androidx.activity.a.u(iHashCode2, i0Var, function14, i0Var, function15);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function16);
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function11);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function12);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function13);
            androidx.activity.a.u(iHashCode3, i0Var, function14, i0Var, function15);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function16);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            i2 i2VarA2 = g2.a(fVar2, fVar3, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function11);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function12);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function13);
            androidx.activity.a.u(iHashCode4, i0Var, function14, i0Var, function15);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function16);
            b(gridDishFirstDietaryType, null, i0Var, 0);
            if (gridDishFirstDietaryType == GridDishFirstDietaryType.NONE || sVar == null) {
                nVar = nVar2;
                i0Var.j0(747698050);
            } else {
                nVar = nVar2;
                com.swiggy.assure.v1.x0.t(i0Var, 757714987, nVar, 4.0f, i0Var);
            }
            i0Var.s(false);
            if (sVar == null) {
                i0Var.j0(757834243);
            } else {
                i0Var.j0(757834244);
                d(sVar, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            float f7 = 4.0f;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(j2.a(nVar, 1.0f), 4.0f, 8.0f, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function11);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function12);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function13);
            androidx.activity.a.u(iHashCode5, i0Var, function14, i0Var, function15);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function16);
            androidx.compose.ui.n nVar3 = nVar;
            in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.ABOVE_TITLE, aVar.H, null, i0Var, 6, 4);
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            i0Var2.s(true);
            String str3 = aVar.f72111g;
            String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            if (str4 == null) {
                i0Var2.j0(1077814535);
                i0Var2.s(false);
                z = true;
                i8 = 0;
            } else {
                i0Var2.j0(1077814536);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                f7 = 4.0f;
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                String str5 = str4;
                int iHashCode6 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarO3);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function11);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD3, function12);
                androidx.compose.runtime.j.r(i0Var2, kVarM6, function13);
                androidx.activity.a.u(iHashCode6, i0Var2, function14, i0Var2, function15);
                androidx.compose.runtime.j.r(i0Var2, qVarD6, function16);
                String str6 = aVar.f72112h;
                List list = aVar.f72113i;
                switch (i.f72080c[aVar.f72114j.ordinal()]) {
                    case 1:
                        menuItemGradientDirection = MenuItemGradientDirection.LEFT_TO_RIGHT;
                        break;
                    case 2:
                        menuItemGradientDirection = MenuItemGradientDirection.RIGHT_TO_LEFT;
                        break;
                    case 3:
                        menuItemGradientDirection = MenuItemGradientDirection.TOP_TO_BOTTOM;
                        break;
                    case 4:
                        menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_TO_TOP;
                        break;
                    case 5:
                        menuItemGradientDirection = MenuItemGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT;
                        break;
                    case 6:
                        menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT;
                        break;
                    case 7:
                        menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT;
                        break;
                    case 8:
                        menuItemGradientDirection = MenuItemGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                org.slf4j.helpers.g.f(str5, str6, list, menuItemGradientDirection, aVar.f72115k, aVar.f72116l, aVar.f72117m, aVar.n, aVar.o, aVar.p, null, i0Var2, 0);
                i0Var2 = i0Var2;
                z = true;
                i0Var2.s(true);
                i8 = 0;
                i0Var2.s(false);
            }
            i0Var2.s(z);
            i0Var2.s(z);
            n1.a(i0Var2, n2.g(nVar3, 2.0f));
            androidx.compose.ui.q qVarI3 = n2.i(aVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar3);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, i8);
            int iHashCode7 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarI3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function11);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function12);
            androidx.compose.runtime.j.r(i0Var2, kVarM7, function13);
            androidx.activity.a.u(iHashCode7, i0Var2, function14, i0Var2, function15);
            androidx.compose.runtime.j.r(i0Var2, qVarD7, function16);
            h(aVar.f72106a, i0Var2, 0);
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.BELOW_DISH_TITLE, aVar.H, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var3, 390, 0);
            androidx.compose.runtime.i0 i0Var4 = i0Var3;
            Map map = aVar.H;
            GridDishFirstBadgeSlotPosition gridDishFirstBadgeSlotPosition = GridDishFirstBadgeSlotPosition.ABOVE_DESCRIPTION;
            if (map.containsKey(gridDishFirstBadgeSlotPosition)) {
                i0Var4.j0(1042429408);
                in.swiggy.android.discovery.viewmodels.l.a(gridDishFirstBadgeSlotPosition, aVar.H, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var4, 390, 0);
                i0Var4 = i0Var4;
                z2 = false;
                i0Var4.s(false);
            } else {
                i0Var4.j0(1042347475);
                z2 = false;
                e(aVar.u, i0Var4, 0);
                i0Var4.s(false);
            }
            i0Var4.s(true);
            if (zBooleanValue) {
                i0Var4.j0(1673503666);
                f4 = 1.0f;
                n1.a(i0Var4, new androidx.compose.foundation.layout.r1(1.0f, true));
            } else {
                f4 = 1.0f;
                i0Var4.j0(1660477776);
            }
            i0Var4.s(z2);
            n1.a(i0Var4, n2.g(r28, 8.0f - fN0));
            androidx.compose.ui.q qVarI4 = n2.i(38.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(r28, f4));
            i2 i2VarA3 = g2.a(fVar2, androidx.compose.ui.b.f6889l, i0Var4, 48);
            int iHashCode8 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var4.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var4, qVarI4);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function11);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA3, function12);
            androidx.compose.runtime.j.r(i0Var4, kVarM8, function13);
            androidx.activity.a.u(iHashCode8, i0Var4, function14, i0Var4, function15);
            androidx.compose.runtime.j.r(i0Var4, qVarD8, function16);
            f(0, i0Var4, j2.a(r28, 1.0f), aVar.f72107c, null, aVar.f72108d, false);
            androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode9 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM9 = i0Var4.m();
            androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var4, r28);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function11);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD4, function12);
            androidx.compose.runtime.j.r(i0Var4, kVarM9, function13);
            androidx.activity.a.u(iHashCode9, i0Var4, function14, i0Var4, function15);
            androidx.compose.runtime.j.r(i0Var4, qVarD9, function16);
            int i18 = i7 >> 15;
            i0Var = i0Var4;
            a(aVar, function3, function4, function10, i0Var, i17 | (i18 & 112) | (i18 & 896) | (i18 & 7168));
            i0Var.s(true);
            i0Var.s(true);
            n1.a(i0Var, n2.g(r28, f6));
            if (str2 != null) {
                i0Var.j0(1675819397);
                androidx.compose.ui.q qVarG2 = n2.g(n2.e(r28, 1.0f), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG2, wVar.m1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
                androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(r28, 6.0f, i0Var, r28, 1.0f);
                i2 i2VarA4 = g2.a(fVar2, fVar3, i0Var, 48);
                int iHashCode10 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM10 = i0Var.m();
                androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarL);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function11);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA4, function12);
                androidx.compose.runtime.j.r(i0Var, kVarM10, function13);
                androidx.activity.a.u(iHashCode10, i0Var, function14, i0Var, function15);
                androidx.compose.runtime.j.r(i0Var, qVarD10, function16);
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.foundation.p.i(j2.a(r28, 1.0f), lVar, null, false, null, null, function9, 28), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                String str7 = aVar.r;
                String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
                if (str8 == null) {
                    i0Var.j0(1652785908);
                    z4 = false;
                    i0Var.s(false);
                    i0Var = i0Var;
                } else {
                    com.swiggy.assure.v1.x0.t(i0Var, 1652785909, r28, 10.0f, i0Var);
                    com.facebook.internal.x.g(str8, textStyleV2, z5 ? TextColor.COLOR_SECONDARY_ONE_BLCK : textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
                    if (aVar.s) {
                        com.swiggy.assure.v1.x0.t(i0Var, 280140659, r28, 2.0f, i0Var);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(Icon.ONE_BLCK_EXPRESS_12_DP.getResId(), i0Var, 0);
                        if (z5) {
                            i0Var.j0(280482372);
                            jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_SECONDARY_ONE_BLCK, i0Var);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(280603365);
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            i0Var.s(false);
                        }
                        androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar3, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var, 440, 56);
                        i0Var = i0Var;
                        z4 = false;
                    } else {
                        i0Var = i0Var;
                        z4 = false;
                        i0Var.j0(263020568);
                    }
                    i0Var.s(z4);
                    i0Var.s(z4);
                }
                z3 = true;
                i0Var.s(true);
            } else {
                z3 = true;
                z4 = false;
                i0Var.j0(1660477776);
            }
            i0Var.s(z4);
            i0Var.s(z3);
            f3 = f6;
            function8 = function10;
            qVar2 = r28;
            function7 = function9;
            aVar4 = aVar5;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            function7 = function2;
            function8 = function6;
            aVar4 = aVar3;
            f3 = f2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j.i(aVar, aVar4, qVar2, function0, function1, function7, function3, function4, function8, f3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }
}
