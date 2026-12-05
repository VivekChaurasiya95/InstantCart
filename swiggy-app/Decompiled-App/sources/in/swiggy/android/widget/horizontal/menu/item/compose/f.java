package in.swiggy.android.widget.horizontal.menu.item.compose;

import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.work.impl.model.p;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemDietaryClassification;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemRatingPresentation;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemTagUiModel$LocalAsset;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.h;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.i;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.j;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.o;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.s;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.t;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.u;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.v;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:83:0x014c  */
    public static final void a(w wVar, Function1 function1, m mVar, int i2) {
        w wVar2;
        String str;
        h hVar;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6880c;
        wVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1990520035);
        int i3 = (i2 & 6) == 0 ? i2 | (i0Var.g(wVar) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            h hVar2 = wVar.f73236h;
            ArrayList<v> arrayList = wVar.f73238j;
            h hVar3 = (hVar2 == null || StringsKt.T(hVar2.f73183a)) ? null : hVar2;
            String str2 = wVar.o;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            arrayList.getClass();
            List listW0 = CollectionsKt.w0(arrayList, 2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listW0) {
                v vVar = (v) obj;
                if (vVar instanceof u) {
                    if (!StringsKt.T(((u) vVar).f73229a.f73183a)) {
                    }
                } else if (!(vVar instanceof HorizontalMenuItemTagUiModel$LocalAsset)) {
                    p.j();
                    return;
                }
                arrayList2.add(obj);
            }
            ArrayList arrayList3 = wVar.f73240l;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (!StringsKt.T(((i) obj2).f73186a)) {
                    arrayList4.add(obj2);
                }
            }
            j jVar = wVar.f73239k;
            String str4 = wVar.f73235g;
            if (jVar == null) {
                str = null;
            } else {
                if (str4 != null && !StringsKt.T(str4)) {
                    jVar = null;
                    break;
                }
                if (!arrayList.isEmpty()) {
                    for (v vVar2 : arrayList) {
                        if (vVar2 == HorizontalMenuItemTagUiModel$LocalAsset.BUY_ONE_GET_ONE || vVar2 == HorizontalMenuItemTagUiModel$LocalAsset.BUY_TWO_GET_ONE) {
                            jVar = null;
                            break;
                        }
                    }
                }
                if (jVar != null) {
                    List listJ = a0.j(jVar.b, jVar.f73189c);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : listJ) {
                        String str5 = (String) obj3;
                        if (str5 != null && !StringsKt.T(str5)) {
                            arrayList5.add(obj3);
                        }
                    }
                    String strK = x0.k(CollectionsKt.b0(arrayList5, " ", null, null, null, 62));
                    if (StringsKt.T(strK)) {
                        str = null;
                    } else {
                        str = strK;
                    }
                } else {
                    str = null;
                }
            }
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.g gVar2 = wVar.f73241m;
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.g gVar3 = (gVar2 == null || hVar3 == null || StringsKt.T(gVar2.f73180a.f73183a)) ? null : gVar2;
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.m mVar2 = wVar.n;
            if (mVar2 == null || mVar2.f73205a.isEmpty()) {
                mVar2 = null;
            }
            boolean zG = i0Var.g(arrayList2) | i0Var.g(str) | i0Var.g(gVar3) | i0Var.g(arrayList4);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new t(!arrayList2.isEmpty(), str != null, gVar3 != null, !arrayList4.isEmpty());
                i0Var.t0(objU);
            }
            t tVar = (t) objU;
            String str6 = wVar.f73231c;
            androidx.navigation.internal.f fVar = wVar.x;
            int i5 = i4 & 14;
            boolean zG2 = (i5 == 4) | i0Var.g(tVar);
            String str7 = str;
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new HorizontalMenuItemKt$HorizontalMenuItem$1$1(wVar, tVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.h(str6, tVar, fVar, (Function2) objU2, i0Var);
            float f2 = (wVar.t || !arrayList4.isEmpty()) ? 191.0f : 178.0f;
            n nVar = n.b;
            q qVarThen = n2.s(nVar, 312.0f).then(mVar2 != 0 ? n2.i(160.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar) : n2.g(nVar, f2));
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jX1 = wVar3.X1();
            float f3 = f2;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.f(qVarThen, 0.5f, jX1, androidx.compose.foundation.shape.g.b(12.0f)), "horizontal_menu_item");
            boolean z = i5 == 4;
            Object objU3 = i0Var.U();
            if (z || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.faq.compose.a(wVar, 12);
                i0Var.t0(objU3);
            }
            q qVarB = r.b(qVarJ, false, (Function1) objU3);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.g gVar4 = gVar3;
            k(wVar, hVar3 != null, str3 != null, arrayList2, str7, arrayList4, mVar2, wVar.v, n2.f3607c, i0Var, 805306368 | i5 | ((i4 << 18) & 234881024));
            wVar2 = wVar;
            i0Var = i0Var;
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
            if (hVar3 == null) {
                i0Var.j0(1500709777);
                i0Var.s(false);
                hVar = hVar3;
            } else {
                i0Var.j0(1500709778);
                boolean z2 = wVar2.p;
                boolean z3 = (i4 & 112) == 32;
                Object objU4 = i0Var.U();
                if (z3 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.widget.entity.masthead.compose.e(18, function1);
                    i0Var.t0(objU4);
                }
                hVar = hVar3;
                c(hVar, gVar4, z2, (Function0) objU4, androidx.compose.foundation.layout.k.o(wVar4.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), i0Var, 0);
                i0Var.s(false);
            }
            int i6 = i4 & 112;
            b(wVar2, function1, wVar2.p ? n1.g(wVar4.a(nVar, gVar), -16.0f, a1.a(f3, 24.0f, ((hVar != null) || wVar2.r) ? 0.62f : 0.71f, 12.0f)) : androidx.compose.foundation.layout.k.o(wVar4.a(nVar, androidx.compose.ui.b.f6886i), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 28.0f, 3), i0Var, i4 & 126);
            if (str3 == null) {
                i0Var.j0(1502031617);
            } else {
                i0Var.j0(1502031618);
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                q qVarI = com.swiggy.gandalf.widgets.v2.h.i(6.0f, androidx.compose.foundation.layout.k.o(wVar4.a(nVar, androidx.compose.ui.b.f6884g), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 6), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                q qVarF = androidx.compose.foundation.p.f(qVarI, 1.0f, wVar5.X1(), androidx.compose.foundation.shape.g.b(6.0f));
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                q qVarD2 = androidx.compose.foundation.p.d(qVarF, wVar6.Q1(), androidx.compose.ui.graphics.i0.b);
                boolean z4 = i6 == 32;
                Object objU5 = i0Var.U();
                if (z4 || objU5 == w0Var) {
                    objU5 = new in.swiggy.android.widget.entity.masthead.compose.e(19, function1);
                    i0Var.t0(objU5);
                }
                x.g(str3, textStyleV2, textColor, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(qVarD2, false, null, null, null, (Function0) objU5, 15), 8.0f, 4.0f), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            wVar2 = wVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(wVar2, function1, i2, 24);
        }
    }

    public static final void b(w wVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-168054679);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            String strA = null;
            if (wVar.p) {
                i0Var2.j0(1415123449);
                y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(wVar.u, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                int i4 = i3 & 112;
                boolean zG = (i4 == 32) | i0Var2.g(y2VarCollectAsStateWithLifecycle);
                Object objU = i0Var2.U();
                w0 w0Var = l.f6605a;
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.android.composer.feature.voiceSearch.ui.e(function1, y2VarCollectAsStateWithLifecycle, 2);
                    i0Var2.t0(objU);
                }
                Function0 function0 = (Function0) objU;
                boolean z = i4 == 32;
                Object objU2 = i0Var2.U();
                if (z || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.entity.masthead.compose.e(20, function1);
                    i0Var2.t0(objU2);
                }
                Function0 function2 = (Function0) objU2;
                boolean z2 = i4 == 32;
                Object objU3 = i0Var2.U();
                if (z2 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.widget.entity.masthead.compose.e(21, function1);
                    i0Var2.t0(objU3);
                }
                in.swiggy.android.dls.compose.addbutton.n.b(new in.swiggy.android.dls.compose.addbutton.a(function0, function2, (Function0) objU3, wVar.r ? wVar.s : null, 0, ItemEmphasis.LOW, ThemeColorMode.Light, false, 16), ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue(), qVar, ItemButtonSize.SMALL, Haptic.Weak, true, i0Var2, 224256 | (i3 & 896), 0);
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(1416285701);
                ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
                String str = wVar.q;
                if (str != null && !StringsKt.T(str)) {
                    strA = str;
                }
                if (strA == null) {
                    i0Var.j0(1708260219);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1708257491);
                    i0Var.s(false);
                }
                in.swiggy.android.dls.compose.addbutton.p.d(qVar, itemButtonSize, strA, i0Var, ((i3 >> 6) & 14) | 48, 248);
                i0Var.s(false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(wVar, function1, qVar, i2, 27);
        }
    }

    public static final void c(h hVar, in.swiggy.android.widget.horizontal.menu.item.compose.kit.g gVar, boolean z, Function0 function0, q qVar, m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1285602469);
        int i3 = i2 | (i0Var2.g(hVar) ? 4 : 2) | (i0Var2.g(gVar) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, n2.o(qVar, 120.0f), i0Var2, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            q qVarK = androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(qVarI, wVar.r0(), androidx.compose.ui.graphics.i0.b), false, null, null, null, function0, 15);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.g0(1687645084, i0Var2.L(hVar.f73183a, hVar.f73185d));
            k0 k0Var = n2.f3607c;
            i0Var2.j0(1866375751);
            z2 z2Var = c0.f44682a;
            b0 b0Var = (b0) i0Var2.k(z2Var);
            i0Var2.s(false);
            in.swiggy.android.dls.compose.imagecard.g.b(hVar.f73183a, hVar.b, k0Var, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var2, 0), hVar.f73184c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 4480, 16224);
            i0Var = i0Var2;
            i0Var.s(false);
            if (gVar == null) {
                i0Var.j0(777856634);
            } else {
                i0Var.j0(777856635);
                h hVar2 = gVar.f73180a;
                String str = hVar2.f73183a;
                in.swiggy.android.dls.imageloading.a aVar = hVar2.b;
                q qVarA = androidx.compose.foundation.layout.w.f3660a.a(n.b, androidx.compose.ui.b.f6880c);
                in.swiggy.android.widget.horizontal.menu.item.compose.kit.k kVar = gVar.f73182d;
                q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.n(qVarA, kVar.f73195a, kVar.b, kVar.f73196c, kVar.f73197d), gVar.b), gVar.f73181c);
                i0Var.j0(1866375751);
                b0 b0Var2 = (b0) i0Var.k(z2Var);
                i0Var.s(false);
                in.swiggy.android.dls.compose.imagecard.g.b(str, aVar, qVarG, com.google.android.play.core.appupdate.b.A0(b0Var2.f44669a, i0Var, 0), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 28672, 16352);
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
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(hVar, gVar, z, function0, qVar, i2, 12);
        }
    }

    public static final void d(String str, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1289988146);
        int i4 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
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
            i0Var.j0(-658407864);
            str.getClass();
            Float fG = kotlin.text.w.g(str);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float fC = fG != null ? kotlin.ranges.r.c(fG.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f) : 0.0f;
            int i5 = (int) fC;
            int i6 = ((int) (fC * 10.0f)) % 10;
            float f3 = i5;
            if (i6 > 2) {
                f2 = i6 <= 7 ? 0.5f : 1.0f;
            }
            float f4 = f3 + f2;
            ArrayList arrayList = new ArrayList(5);
            for (int i7 = 0; i7 < 5; i7++) {
                float f5 = i7;
                arrayList.add(f4 >= f5 + 1.0f ? LegacyRatingStarState.FILLED : f4 >= f5 + 0.5f ? LegacyRatingStarState.HALF : LegacyRatingStarState.EMPTY);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int i8 = d.b[((LegacyRatingStarState) it.next()).ordinal()];
                if (i8 == 1) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_star_filled;
                } else if (i8 == 2) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_star_semifilled;
                } else {
                    if (i8 != 3) {
                        p.j();
                        return;
                    }
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_star_unfilled;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 18);
        }
    }

    public static final void e(int i2, m mVar, q qVar, String str) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1203273842);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_sild_offer, i0Var, 0);
            n nVar = n.b;
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 15.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var = i0Var;
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 2.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 9);
        }
    }

    public static final void f(final w wVar, final String str, m mVar, final int i2) {
        final int i3;
        y1 y1VarW;
        Function2 function2;
        q qVarS;
        boolean z;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(268481673);
        int i4 = (i2 & 6) == 0 ? (i0Var.g(wVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            float f2 = wVar.t ? 6.0f : 8.0f;
            String str2 = wVar.f73235g;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            n nVar = n.b;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            if (str2 == null) {
                i0Var.j0(1108722682);
                q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
                x.g(wVar.f73234f, TextStyleV2.BODY2_NEUTRAL_MEDIUM, wVar.p ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
                if (str == null) {
                    i0Var.j0(-1927237456);
                    i0Var.s(false);
                    z = true;
                } else {
                    i0Var.j0(-1927237455);
                    z = true;
                    e(0, i0Var, a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), str);
                    i0Var.s(false);
                }
                i0Var.s(z);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.horizontal.menu.item.compose.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    f.f(wVar, str, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    f.f(wVar, str, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                i0Var.j0(1093652249);
                i0Var.s(false);
                q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                x.g(str2, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 432, 384, 4088);
                String str3 = wVar.f73234f;
                str3.getClass();
                int i6 = 0;
                for (int i7 = 0; i7 < str3.length(); i7++) {
                    if (Character.isDigit(str3.charAt(i7))) {
                        i6++;
                    }
                }
                Float fValueOf = i6 <= 3 ? Float.valueOf(35.0f) : null;
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                q qVarG = n2.g(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 19.0f);
                if (fValueOf == null || (qVarS = n2.s(nVar, fValueOf.floatValue())) == null) {
                    qVarS = nVar;
                }
                q qVarThen = qVarG.then(qVarS);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.bg_actual_price, i0Var, 0), null, n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                x.g(wVar.f73234f, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, fValueOf == null ? androidx.compose.foundation.layout.k.m(4.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar) : nVar, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
                i0Var = i0Var;
                i3 = 1;
                i0Var.s(true);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i3 = 1;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.horizontal.menu.item.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i3;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).intValue();
                    switch (i8) {
                        case 0:
                            f.f(wVar, str, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            f.f(wVar, str, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(final in.swiggy.android.widget.horizontal.menu.item.compose.kit.m mVar, final p0 p0Var, final q qVar, m mVar2, final int i2) {
        int i3;
        i0 i0Var;
        q qVar2;
        y1 y1VarW;
        Function2 function2;
        boolean z;
        int i4;
        androidx.compose.animation.core.b bVar;
        g1 g1Var;
        i0 i0Var2 = (i0) mVar2;
        i0Var2.l0(1866997606);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(p0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(null) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i5 = i3;
        if (i0Var2.Z(i5 & 1, (i5 & 1171) != 1170)) {
            ArrayList arrayList = mVar.f73205a;
            if (arrayList.isEmpty()) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.horizontal.menu.item.compose.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = i6;
                        m mVar3 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i7) {
                            case 0:
                                f.g(mVar, p0Var, qVar, mVar3, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                f.g(mVar, p0Var, qVar, mVar3, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                qVar2 = qVar;
                y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, (i5 >> 3) & 14, 7);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var2.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                boolean zG = i0Var2.g(lifecycleOwner);
                Object objU = i0Var2.U();
                w0 w0Var = l.f6605a;
                if (zG || objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)));
                    i0Var2.t0(objU);
                }
                h1 h1Var = (h1) objU;
                boolean zG2 = i0Var2.g(h1Var) | i0Var2.i(lifecycleOwner);
                Object objU2 = i0Var2.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.animated.carousel.compose.g(lifecycleOwner, h1Var, 4);
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.j.e(lifecycleOwner, (Function1) objU2, i0Var2);
                Boolean bool = (Boolean) h1Var.getValue();
                boolean zBooleanValue = bool.booleanValue();
                int i7 = i5 & 14;
                boolean z2 = i7 == 4;
                Object objU3 = i0Var2.U();
                if (z2 || objU3 == w0Var) {
                    objU3 = androidx.compose.runtime.j.p(0);
                    i0Var2.t0(objU3);
                }
                g1 g1Var2 = (g1) objU3;
                if (i7 == 4) {
                    i4 = 0;
                    z = true;
                } else {
                    z = false;
                    i4 = 0;
                }
                Object objU4 = i0Var2.U();
                if (z || objU4 == w0Var) {
                    objU4 = androidx.compose.runtime.j.p(i4);
                    i0Var2.t0(objU4);
                }
                g1 g1Var3 = (g1) objU4;
                int i8 = i7 == 4 ? 1 : i4;
                Object objU5 = i0Var2.U();
                if (i8 != 0 || objU5 == w0Var) {
                    objU5 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var2.t0(objU5);
                }
                androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU5;
                float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(22.0f);
                Boolean bool2 = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
                bool2.booleanValue();
                Object[] objArr = {mVar, bool2, bool, null};
                boolean z3 = ((((((((i0Var2.i(bVar2) ? 1 : 0) | ((i5 & 896) == 256 ? 1 : i4)) | (i0Var2.g(y2VarCollectAsStateWithLifecycle) ? 1 : 0)) == true ? 1 : 0) | (i0Var2.h(zBooleanValue) ? 1 : 0)) | (i7 == 4 ? 1 : i4)) | (i0Var2.g(g1Var3) ? 1 : 0)) == true ? 1 : 0) | (i0Var2.g(g1Var2) ? 1 : 0) | (i0Var2.d(fV0) ? 1 : 0);
                Object objU6 = i0Var2.U();
                if (z3 != 0 || objU6 == w0Var) {
                    i0Var = i0Var2;
                    bVar = bVar2;
                    g1Var = g1Var2;
                    HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1 horizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1 = new HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1(bVar, zBooleanValue, mVar, fV0, y2VarCollectAsStateWithLifecycle, g1Var3, g1Var, null);
                    i0Var.t0(horizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1);
                    objU6 = horizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1;
                } else {
                    i0Var = i0Var2;
                    bVar = bVar2;
                    g1Var = g1Var2;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) objU6, i0Var);
                int iE = kotlin.ranges.r.e(((s2) g1Var).i(), a0.h(arrayList));
                q qVarB = androidx.compose.ui.draw.n.b(n2.g(qVar2, 20.0f));
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, i4);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
                in.swiggy.android.widget.horizontal.menu.item.compose.kit.l lVar = (in.swiggy.android.widget.horizontal.menu.item.compose.kit.l) arrayList.get(iE);
                boolean zI = i0Var.i(bVar);
                Object objU7 = i0Var.U();
                if (zI || objU7 == w0Var) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 9);
                    i0Var.t0(objU7);
                }
                h(lVar, zBooleanValue, androidx.compose.ui.graphics.i0.h(n.b, (Function1) objU7), i0Var, 0);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var2;
        qVar2 = qVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i9 = 1;
            final q qVar3 = qVar2;
            function2 = new Function2() { // from class: in.swiggy.android.widget.horizontal.menu.item.compose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i10 = i9;
                    m mVar3 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i10) {
                        case 0:
                            f.g(mVar, p0Var, qVar3, mVar3, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            f.g(mVar, p0Var, qVar3, mVar3, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0130  */
    public static final void h(in.swiggy.android.widget.horizontal.menu.item.compose.kit.l lVar, boolean z, q qVar, m mVar, int i2) {
        boolean z2;
        boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-690671471);
        int i3 = i2 | (i0Var.g(lVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            q qVarO = n2.o(n.b, 20.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (z) {
                String str = lVar.b;
                String str2 = lVar.b;
                if (StringsKt.T(str)) {
                    z2 = false;
                    z3 = true;
                    i0Var.j0(363279547);
                } else {
                    i0Var.j0(399838994);
                    if (lVar.f73199c) {
                        i0Var.j0(399864414);
                        str2.getClass();
                        z2 = false;
                        z3 = true;
                        com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var, 0, 62).getValue(), n2.f3607c, false, null, 1, false, null, false, i0Var, 1572912, 0, 4194236);
                        i0Var.s(false);
                    } else {
                        z2 = false;
                        z3 = true;
                        i0Var.j0(400246024);
                        l(str2, lVar.f73204h.b, n2.f3607c, i0Var, 3456);
                        i0Var.s(false);
                    }
                }
            } else {
                z2 = false;
                z3 = true;
                i0Var.j0(363279547);
            }
            i0Var.s(z2);
            i0Var.s(z3);
            x.g(lVar.f73200d, lVar.f73201e, lVar.f73202f, null, lVar.f73203g, null, 2, false, null, false, null, null, null, i0Var, 806879232, 0, 7592);
            i0Var = i0Var;
            i0Var.s(z3);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(lVar, z, qVar, i2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x032a  */
    public static final void i(s sVar, boolean z, m mVar, int i2) {
        float f2;
        String str;
        q qVarThen;
        float f3;
        String str2;
        HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation;
        q qVarO;
        q qVarO2;
        n nVar;
        q qVarC;
        Object failure;
        m0 m0VarW;
        m0 m0Var;
        q qVarM;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1420089955);
        int i3 = (i0Var.g(sVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.q qVar = sVar.f73225m;
            boolean z2 = sVar.f73219g;
            HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation2 = sVar.f73218f;
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.p pVar = in.swiggy.android.widget.horizontal.menu.item.compose.kit.p.f73209a;
            boolean zE = Intrinsics.e(qVar, pVar);
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.r rVar = sVar.n;
            if (rVar == null || horizontalMenuItemRatingPresentation2 != HorizontalMenuItemRatingPresentation.PRESENTATION_CONFIG_V3) {
                rVar = null;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar2 = n.b;
            if (zE) {
                fVar = fVar;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                str = null;
                i0Var.j0(473284815);
                i0Var.s(false);
                qVarThen = nVar2;
            } else {
                i0Var.j0(472557586);
                q qVarA = androidx.compose.ui.draw.n.a(n2.g(nVar2, rVar != null ? rVar.f73210a : 16.0f), androidx.compose.foundation.shape.g.b(rVar != null ? rVar.f73211c : 6.0f));
                if (qVar instanceof o) {
                    i0Var.j0(-1297466996);
                    float f4 = ((o) qVar).f73208a;
                    int i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
                    if (3.0f <= f4 && f4 < 4.0f) {
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
                    } else if (f4 >= 4.0f) {
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
                    }
                    q qVarD = androidx.compose.foundation.p.d(qVarA, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i4), androidx.compose.ui.graphics.i0.b);
                    i0Var.s(false);
                    qVarC = qVarD;
                    fVar = fVar;
                    str = null;
                } else {
                    if (qVar instanceof in.swiggy.android.widget.horizontal.menu.item.compose.kit.n) {
                        i0Var.j0(-1297037615);
                        i0Var.s(false);
                        List list = ((in.swiggy.android.widget.horizontal.menu.item.compose.kit.n) qVar).f73207a;
                        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : arrayList) {
                            if (((Number) obj).intValue() != 0) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
                        for (Iterator it2 = arrayList2.iterator(); it2.hasNext(); it2 = it2) {
                            arrayList3.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Number) it2.next()).intValue())));
                        }
                        if (arrayList3.size() < 2) {
                            str = null;
                        } else {
                            try {
                                kotlin.k kVar = Result.b;
                                failure = GradientDrawable.Orientation.valueOf(((in.swiggy.android.widget.horizontal.menu.item.compose.kit.n) qVar).b);
                            } catch (Throwable th) {
                                kotlin.k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            Object obj2 = GradientDrawable.Orientation.TOP_BOTTOM;
                            if (failure instanceof Result.Failure) {
                                failure = obj2;
                            }
                            switch (d.f73120c[((GradientDrawable.Orientation) failure).ordinal()]) {
                                case 1:
                                    m0VarW = com.moengage.pushbase.a.W(arrayList3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 2:
                                    m0VarW = com.moengage.pushbase.a.W(CollectionsKt.n0(arrayList3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 3:
                                    m0VarW = com.moengage.pushbase.a.z(arrayList3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 4:
                                    m0VarW = com.moengage.pushbase.a.z(CollectionsKt.n0(arrayList3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 5:
                                    m0VarW = new m0(0, 0L, 9187343241974906880L, null, arrayList3);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 6:
                                    qVarA = qVarA;
                                    fVar = fVar;
                                    m0Var = new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(arrayList3));
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 7:
                                    m0VarW = new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), null, arrayList3);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                case 8:
                                    m0VarW = new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), null, arrayList3);
                                    m0Var = m0VarW;
                                    str = null;
                                    qVarC = androidx.compose.foundation.p.c(qVarA, m0Var, null, 6);
                                    break;
                                default:
                                    p.j();
                                    return;
                            }
                        }
                    } else {
                        str = null;
                        if (!Intrinsics.e(qVar, pVar)) {
                            throw defpackage.w.y(96692683, i0Var, false);
                        }
                        i0Var.j0(96765469);
                        i0Var.s(false);
                    }
                    qVarC = qVarA;
                }
                if (rVar == null) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2);
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    qVarM = nVar2;
                }
                qVarThen = qVarC.then(qVarM);
                i0Var.s(false);
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (z2 && horizontalMenuItemRatingPresentation2 == HorizontalMenuItemRatingPresentation.LEGACY) {
                i0Var.j0(-245615533);
                d(sVar.f73214a, i0Var, 0);
                i0Var.s(false);
                f3 = f2;
                str2 = str;
                horizontalMenuItemRatingPresentation = horizontalMenuItemRatingPresentation2;
                nVar2 = nVar2;
                rVar = rVar;
            } else {
                if (z2) {
                    i0Var.j0(-245479381);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0);
                    androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(sVar.f73220h, i0Var), 5);
                    if (rVar != null) {
                        in.swiggy.android.widget.horizontal.menu.item.compose.kit.k kVar3 = rVar.f73212d;
                        qVarO = n2.o(androidx.compose.foundation.layout.k.n(nVar2, kVar3.f73195a, kVar3.b, kVar3.f73196c, kVar3.f73197d), rVar.b);
                        if (qVarO == null) {
                            qVarO = n2.o(nVar2, 9.0f);
                        }
                    } else {
                        qVarO = n2.o(nVar2, 9.0f);
                    }
                    horizontalMenuItemRatingPresentation = horizontalMenuItemRatingPresentation2;
                    str2 = str;
                    f3 = f2;
                    androidx.compose.foundation.p.a(cVarA0, null, qVarO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var, 56, 56);
                } else {
                    f3 = f2;
                    str2 = str;
                    horizontalMenuItemRatingPresentation = horizontalMenuItemRatingPresentation2;
                    i0Var.j0(-270619389);
                }
                i0Var.s(false);
            }
            String str3 = sVar.f73214a;
            TextStyleV2 textStyleV2 = sVar.f73221i;
            TextColor textColor = sVar.f73222j;
            if (rVar != null) {
                n nVar3 = nVar2;
                q qVarO3 = androidx.compose.foundation.layout.k.o(nVar3, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                in.swiggy.android.widget.horizontal.menu.item.compose.kit.k kVar4 = rVar.f73213e;
                qVarO2 = androidx.compose.foundation.layout.k.n(qVarO3, kVar4.f73195a, kVar4.b, kVar4.f73196c, kVar4.f73197d);
                nVar = nVar3;
            } else {
                qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, z2 ? 2.0f : f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                nVar = nVar2;
            }
            in.swiggy.android.widget.horizontal.menu.item.compose.kit.r rVar2 = rVar;
            x.g(str3, textStyleV2, textColor, qVarO2, 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            i0Var = i0Var;
            String str4 = sVar.b;
            String str5 = (str4 == null || StringsKt.T(str4)) ? str2 : str4;
            if (str5 == null) {
                i0Var.j0(-244169787);
            } else {
                i0Var.j0(-244169786);
                x.g(str5, sVar.f73223k, (z || horizontalMenuItemRatingPresentation != HorizontalMenuItemRatingPresentation.LEGACY) ? sVar.f73224l : TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rVar2 != null ? 2.0f : f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.activeOrder.a(i2, z, sVar, 7);
        }
    }

    public static final void j(v vVar, m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(271098031);
        int i3 = i2 | (i0Var.i(vVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            boolean z2 = vVar instanceof u;
            n nVar = n.b;
            if (z2) {
                i0Var.j0(1743090118);
                u uVar = (u) vVar;
                h hVar = uVar.f73229a;
                in.swiggy.android.dls.imageloading.a aVar = hVar.b;
                q qVarThen = n2.g(nVar, 12.0f).then(nVar);
                String str = uVar.b;
                if (str == null || StringsKt.T(str)) {
                    i0Var.j0(1743402908);
                    String str2 = hVar.f73183a;
                    i0Var.j0(1866375751);
                    b0 b0Var = (b0) i0Var.k(c0.f44682a);
                    i0Var.s(false);
                    z = false;
                    in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, qVarThen, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 28672, 16352);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    i0Var.j0(1743791338);
                    l(str, aVar.b, qVarThen, i0Var, 384);
                    i0Var.s(false);
                    z = false;
                }
                i0Var.s(z);
            } else if (vVar == HorizontalMenuItemTagUiModel$LocalAsset.BESTSELLER) {
                i0Var.j0(-1467758180);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else if (vVar == HorizontalMenuItemTagUiModel$LocalAsset.BUY_ONE_GET_ONE) {
                i0Var.j0(-1467749066);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else {
                if (vVar != HorizontalMenuItemTagUiModel$LocalAsset.BUY_TWO_GET_ONE) {
                    throw defpackage.w.y(-1467793204, i0Var, false);
                }
                i0Var.j0(-1467740138);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(vVar, i2, 5);
        }
    }

    public static final void k(w wVar, boolean z, boolean z2, ArrayList arrayList, String str, ArrayList arrayList2, in.swiggy.android.widget.horizontal.menu.item.compose.kit.m mVar, p0 p0Var, q qVar, m mVar2, int i2) {
        i0 i0Var;
        in.swiggy.android.widget.horizontal.menu.item.compose.kit.m mVar3;
        p0 p0Var2;
        int i3;
        int i4;
        n nVar;
        float f2;
        int i5;
        String strZ;
        i0 i0Var2 = (i0) mVar2;
        i0Var2.l0(1904855734);
        int i6 = (i2 & 6) == 0 ? (i0Var2.g(wVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i6 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= i0Var2.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= i0Var2.i(arrayList) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= i0Var2.g(str) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i6 |= i0Var2.i(arrayList2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i6 |= i0Var2.g(mVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i6 |= i0Var2.i(p0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i6 |= i0Var2.g(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i6 |= i0Var2.g(qVar) ? 536870912 : 268435456;
        }
        if (i0Var2.Z(i6 & 1, (306783379 & i6) != 306783378)) {
            q qVarN = androidx.compose.foundation.layout.k.n(qVar, 12.0f, 18.0f, z ? 140.0f : 12.0f, (mVar == null ? !z2 : !z2) ? 12.0f : 38.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            int i7 = i6;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            k kVarM2 = i0Var2.m();
            n nVar2 = n.b;
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            HorizontalMenuItemDietaryClassification horizontalMenuItemDietaryClassification = wVar.f73233e;
            boolean z3 = wVar.p;
            int i8 = d.f73119a[horizontalMenuItemDietaryClassification.ordinal()];
            if (i8 != 1) {
                i3 = 2;
                if (i8 != 2) {
                    p.j();
                    return;
                }
                i4 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
            } else {
                i3 = 2;
                i4 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var2, 0), null, n2.o(nVar2, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
            i0 i0Var3 = i0Var2;
            i0Var3.j0(-1087387648);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j((v) it.next(), i0Var3, 0);
            }
            i0Var3.s(false);
            i0Var3.s(true);
            x.g(wVar.f73232d, TextStyleV2.BODY1_NEUTRAL_BOLD, z3 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, i0Var3, 1600560, 0, 8096);
            f(wVar, str, i0Var3, (i7 & 14) | ((i7 >> 9) & 112));
            float f3 = 1.0f;
            if (arrayList2.isEmpty()) {
                nVar = nVar2;
                f2 = 1.0f;
                i0Var = i0Var3;
                i5 = -2040296074;
                i0Var.j0(-2040296074);
                i0Var.s(false);
            } else {
                i0Var3.j0(-2027222041);
                q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                nVar = nVar2;
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 0);
                int iHashCode3 = Long.hashCode(i0Var3.T);
                k kVarM3 = i0Var3.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var3, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var3, qVarD3, androidx.compose.ui.node.f.f7794d);
                i0Var3.j0(-1381572752);
                int i9 = 0;
                for (Object obj : CollectionsKt.w0(arrayList2, i3)) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        a0.p();
                        throw null;
                    }
                    i iVar = (i) obj;
                    if (i9 == 0) {
                        i0Var3.j0(-1055850026);
                        i0Var3.s(false);
                        strZ = iVar.f73186a;
                    } else {
                        i0Var3.j0(-1055775719);
                        strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.dls_ck_text_with_dot, new Object[]{iVar.f73186a}, i0Var3);
                        i0Var3.s(false);
                    }
                    i0 i0Var4 = i0Var3;
                    x.g(strZ, iVar.b, iVar.f73187c, i9 == 0 ? nVar : new r1(f3, true), 1, null, 2, false, null, false, null, null, null, i0Var4, 1597440, 0, 8096);
                    f3 = f3;
                    i9 = i10;
                    i0Var3 = i0Var4;
                }
                f2 = f3;
                i0Var = i0Var3;
                i5 = -2040296074;
                a1.x(i0Var, false, true, false);
            }
            if (mVar == null) {
                i0Var.j0(-2026097207);
                i0Var.s(false);
                mVar3 = mVar;
                p0Var2 = p0Var;
            } else {
                i0Var.j0(-2026097206);
                int i11 = i7 >> 18;
                mVar3 = mVar;
                p0Var2 = p0Var;
                g(mVar3, p0Var2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, (i11 & 896) | (i11 & 112) | 3072);
                i0Var.s(false);
            }
            if (mVar3 == null) {
                i0Var.j0(-2025800040);
                n1.a(i0Var, new r1(f2, true));
            } else {
                i0Var.j0(i5);
            }
            i0Var.s(false);
            s sVar = wVar.f73237i;
            if (sVar == null) {
                i0Var.j0(-2025713768);
            } else {
                i0Var.j0(-2025713767);
                i(sVar, z3, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            mVar3 = mVar;
            p0Var2 = p0Var;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.f(wVar, z, z2, arrayList, str, arrayList2, mVar3, p0Var2, qVar, i2);
        }
    }

    public static final void l(String str, in.swiggy.android.dls.imageloading.c cVar, q qVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(695949401);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.i(cVar) ? 32 : 16);
        if ((i2 & 3072) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            qVar2 = qVar;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & 14;
            boolean zG = (i4 == 4) | i0Var.g(cVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zI = i0Var.i(cVar) | (i4 == 4) | i0Var.g(h1Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new HorizontalMenuItemKt$PrebuiltNetworkImage$1$1(cVar, str, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(str, cVar, (Function2) objU2, i0Var);
            androidx.compose.ui.graphics.painter.c cVarA0 = (androidx.compose.ui.graphics.painter.a) h1Var.getValue();
            if (cVarA0 == null) {
                i0Var.j0(-1207490914);
                i0Var.j0(1866375751);
                b0 b0Var = (b0) i0Var.k(c0.f44682a);
                i0Var.s(false);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-1207491782);
                i0Var.s(false);
            }
            androidx.compose.foundation.p.a(cVarA0, null, qVar2, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632 | ((i3 >> 3) & 896), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(str, cVar, qVar, i2, 26);
        }
    }
}
