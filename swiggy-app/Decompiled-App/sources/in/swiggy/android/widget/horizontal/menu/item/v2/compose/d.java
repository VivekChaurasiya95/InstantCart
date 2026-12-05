package in.swiggy.android.widget.horizontal.menu.item.v2.compose;

import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.y;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.g;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.work.impl.model.p;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2DietaryClassification;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2ExtraOfferStyle;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2RatingPresentation;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2TagUiModel$LocalAsset;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.f;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.i;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.j;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.o;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.r;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.s;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.t;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    public static final void a(u uVar, Function1 function1, m mVar, int i2) {
        int i3;
        String strK;
        g gVar;
        androidx.compose.ui.g gVar2;
        h hVar;
        float f2;
        h1 h1Var;
        float f3;
        boolean z;
        q qVarB;
        boolean z2;
        q qVarU;
        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6880c;
        uVar.getClass();
        String str = uVar.f73354c;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1544453418);
        int i4 = (i2 & 6) == 0 ? i2 | (i0Var.g(uVar) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function1) ? 32 : 16;
        }
        int i5 = i4;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            h hVar2 = uVar.f73359h;
            ArrayList<t> arrayList = uVar.f73361j;
            f fVar = uVar.n;
            h hVar3 = (hVar2 == null || StringsKt.T(hVar2.f73315a)) ? null : hVar2;
            arrayList.getClass();
            List listW0 = CollectionsKt.w0(arrayList, 2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listW0) {
                t tVar = (t) obj;
                if (tVar instanceof s) {
                    if (!StringsKt.T(((s) tVar).f73352a.f73315a)) {
                    }
                } else if (!(tVar instanceof HorizontalMenuItemV2TagUiModel$LocalAsset)) {
                    p.j();
                    return;
                }
                arrayList2.add(obj);
            }
            ArrayList arrayList3 = uVar.f73363l;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (!StringsKt.T(((i) obj2).f73318a)) {
                    arrayList4.add(obj2);
                }
            }
            j jVar = uVar.f73362k;
            String str2 = uVar.f73358g;
            if (jVar == null) {
                strK = null;
            } else {
                if (str2 != null && !StringsKt.T(str2)) {
                    jVar = null;
                    break;
                }
                if (!arrayList.isEmpty()) {
                    for (t tVar2 : arrayList) {
                        if (tVar2 == HorizontalMenuItemV2TagUiModel$LocalAsset.BUY_ONE_GET_ONE || tVar2 == HorizontalMenuItemV2TagUiModel$LocalAsset.BUY_TWO_GET_ONE) {
                            jVar = null;
                            break;
                        }
                    }
                }
                if (jVar != null) {
                    List listJ = a0.j(jVar.b, jVar.f73321c);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : listJ) {
                        String str3 = (String) obj3;
                        if (str3 != null && !StringsKt.T(str3)) {
                            arrayList5.add(obj3);
                        }
                    }
                    strK = x0.k(CollectionsKt.b0(arrayList5, " ", null, null, null, 62));
                    if (StringsKt.T(strK)) {
                        strK = null;
                    }
                } else {
                    strK = null;
                }
            }
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g gVar4 = uVar.f73364m;
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g gVar5 = (gVar4 == null || hVar3 == null || StringsKt.T(gVar4.f73312a.f73315a)) ? null : gVar4;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(uVar.o, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean zG = i0Var.g(arrayList2) | i0Var.g(strK) | i0Var.g(gVar5) | i0Var.g(arrayList4);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new r(!arrayList2.isEmpty(), strK != null, gVar5 != null, !arrayList4.isEmpty());
                i0Var.t0(objU);
            }
            r rVar = (r) objU;
            androidx.navigation.internal.f fVar2 = uVar.w;
            int i6 = i5 & 14;
            boolean zG2 = (i6 == 4) | i0Var.g(rVar);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new HorizontalMenuItemV2Kt$HorizontalMenuItemV2$1$1(uVar, rVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.h(str, rVar, fVar2, (Function2) objU2, i0Var);
            float f4 = (uVar.t || !arrayList4.isEmpty()) ? 191.0f : 178.0f;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
            y2 y2VarB = e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "horizontal-menu-item-v2-press", null, i0Var, 3120, 20);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            boolean zG3 = i0Var.g(str);
            Object objU4 = i0Var.U();
            if (zG3 || objU4 == w0Var) {
                gVar = null;
                objU4 = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU4);
            } else {
                gVar = null;
            }
            h1 h1Var2 = (h1) objU4;
            Float f5 = (Float) h1Var2.getValue();
            if (f5 != null) {
                float fFloatValue = f5.floatValue() - dVar.v0(12.0f);
                if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = 0.0f;
                }
                gVar = new g(dVar.o0(fFloatValue));
            }
            n nVar = n.b;
            q qVarG = n2.g(n2.s(nVar, 312.0f), f4);
            boolean zG4 = i0Var.g(y2VarB);
            Object objU5 = i0Var.U();
            if (zG4 || objU5 == w0Var) {
                objU5 = new defpackage.r(y2VarB, 25);
                i0Var.t0(objU5);
            }
            q qVarH = androidx.compose.ui.graphics.i0.h(qVarG, (Function1) objU5);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            float f6 = 12.0f;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.f(qVarH, 1.0f, wVar.X1(), androidx.compose.foundation.shape.g.b(12.0f)), "horizontal_menu_item");
            boolean z3 = i6 == 4;
            Object objU6 = i0Var.U();
            if (z3 || objU6 == w0Var) {
                objU6 = new in.swiggy.android.widget.faq.compose.a(uVar, 13);
                i0Var.t0(objU6);
            }
            q qVarB2 = androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU6);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB2);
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
            float f7 = f4;
            String str4 = strK;
            j(uVar, hVar3 != null, arrayList2, arrayList4, n2.f3607c, i0Var, i6 | 24576);
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (hVar3 == null) {
                i0Var.j0(324493124);
                i0Var.s(false);
                h1Var = h1Var2;
                gVar2 = gVar3;
                f3 = 12.0f;
                i0Var = i0Var;
                f2 = f7;
                hVar = hVar3;
            } else {
                i0Var.j0(324493125);
                boolean z4 = uVar.p;
                boolean z5 = (i5 & 112) == 32;
                Object objU7 = i0Var.U();
                if (z5 || objU7 == w0Var) {
                    objU7 = new in.swiggy.android.widget.entity.masthead.compose.e(22, function1);
                    i0Var.t0(objU7);
                }
                gVar2 = gVar3;
                hVar = hVar3;
                f6 = 12.0f;
                f2 = f7;
                h1Var = h1Var2;
                f3 = 12.0f;
                d(hVar, gVar5, z4, lVar, (Function0) objU7, androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), i0Var, 3072);
                i0Var = i0Var;
                i0Var.s(false);
            }
            if (uVar.p) {
                i0Var.j0(325099702);
                q qVarG2 = n1.g(wVar2.a(nVar, gVar2), -16.0f, a1.a(f2, 24.0f, ((hVar != null) || uVar.r) ? 0.62f : 0.71f, f3));
                boolean zG5 = i0Var.g(h1Var);
                Object objU8 = i0Var.U();
                if (zG5 || objU8 == w0Var) {
                    objU8 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(29, h1Var);
                    i0Var.t0(objU8);
                }
                qVarB = j1.b(qVarG2, (Function1) objU8);
                i0Var.s(false);
            } else {
                i0Var.j0(325699707);
                q qVarO = androidx.compose.foundation.layout.k.o(wVar2.a(nVar, androidx.compose.ui.b.f6886i), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 28.0f, 3);
                boolean zG6 = i0Var.g(h1Var);
                Object objU9 = i0Var.U();
                if (zG6 || objU9 == r14) {
                    z = false;
                    objU9 = new b(0, h1Var);
                    i0Var.t0(objU9);
                } else {
                    z = false;
                }
                qVarB = j1.b(qVarO, (Function1) objU9);
                i0Var.s(z);
            }
            b(uVar, function1, qVarB, i0Var, i5 & 126);
            boolean z6 = (fVar != null) && ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue();
            androidx.compose.ui.g gVar6 = androidx.compose.ui.b.f6884g;
            i3 = 25;
            g gVar7 = gVar;
            g(uVar, str4, z6, androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar6), f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 144.0f, fVar == null ? 18.0f : 37.0f, 2), i0Var, i6);
            if (fVar == null) {
                i0Var.j0(326754977);
                i0Var.s(false);
                z2 = true;
            } else {
                i0Var.j0(326754978);
                boolean zBooleanValue = ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue();
                q qVarO2 = androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar6), f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 6);
                if (gVar7 != null) {
                    z2 = true;
                    qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVar7.f8729a, 1, nVar);
                    if (qVarU == null) {
                    }
                    c(fVar, zBooleanValue, qVarO2.then(qVarU), i0Var, 0);
                    i0Var.s(false);
                } else {
                    z2 = true;
                }
                qVarU = nVar;
                c(fVar, zBooleanValue, qVarO2.then(qVarU), i0Var, 0);
                i0Var.s(false);
            }
            i0Var.s(z2);
        } else {
            i3 = 25;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(uVar, function1, i2, i3);
        }
    }

    public static final void b(u uVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(996658055);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(uVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            qVar2 = qVar;
            i3 |= i0Var2.g(qVar2) ? 256 : 128;
        } else {
            qVar2 = qVar;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            String strA = null;
            if (uVar.p) {
                i0Var2.j0(331396698);
                y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(uVar.u, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                int i4 = i3 & 112;
                boolean zG = (i4 == 32) | i0Var2.g(y2VarCollectAsStateWithLifecycle);
                Object objU = i0Var2.U();
                w0 w0Var = l.f6605a;
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.android.composer.feature.voiceSearch.ui.e(function1, y2VarCollectAsStateWithLifecycle, 3);
                    i0Var2.t0(objU);
                }
                Function0 function0 = (Function0) objU;
                boolean z = i4 == 32;
                Object objU2 = i0Var2.U();
                if (z || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.entity.masthead.compose.e(23, function1);
                    i0Var2.t0(objU2);
                }
                Function0 function2 = (Function0) objU2;
                boolean z2 = i4 == 32;
                Object objU3 = i0Var2.U();
                if (z2 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.widget.entity.masthead.compose.e(24, function1);
                    i0Var2.t0(objU3);
                }
                in.swiggy.android.dls.compose.addbutton.p.a(new in.swiggy.android.dls.compose.addbutton.a(function0, function2, (Function0) objU3, uVar.r ? uVar.s : null, 0, null, null, false, 240), ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue(), qVar2, ItemButtonSize.SMALL, null, true, i0Var2, 199680 | (i3 & 896), 16);
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(332406151);
                ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
                String str = uVar.q;
                if (str != null && !StringsKt.T(str)) {
                    strA = str;
                }
                if (strA == null) {
                    i0Var.j0(10728377);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                    i0Var.s(false);
                } else {
                    i0Var.j0(10725649);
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
            y1VarW.f6839d = new je(uVar, function1, qVar, i2, 28);
        }
    }

    public static final void c(f fVar, boolean z, q qVar, m mVar, int i2) {
        TextColor textColor;
        List listJ;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1868045640);
        int i3 = i2 | (i0Var.g(fVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            HorizontalMenuItemV2ExtraOfferStyle horizontalMenuItemV2ExtraOfferStyle = fVar.f73311d;
            int[] iArr = c.b;
            int i4 = iArr[horizontalMenuItemV2ExtraOfferStyle.ordinal()];
            if (i4 == 1) {
                textColor = TextColor.COLOR_PRIMARY;
            } else {
                if (i4 != 2) {
                    p.j();
                    return;
                }
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            }
            long jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
            int i5 = iArr[fVar.f73311d.ordinal()];
            if (i5 == 1) {
                i0Var.j0(104486463);
                listJ = a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color)), new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color)));
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw defpackage.w.y(104484413, i0Var, false);
                }
                i0Var.j0(104496745);
                listJ = a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck)), new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck)));
                i0Var.s(false);
            }
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.a(50)), com.moengage.pushbase.a.z(listJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 4.0f, 5.0f, 4.0f, 4.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar2, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            n nVar = n.b;
            if (z) {
                i0Var.j0(-347479922);
            } else {
                i0Var.j0(-329305521);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_lock_primary, i0Var, 0), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 6), 11.0f), 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var, 440, 56);
            }
            i0Var.s(false);
            TextColor textColor2 = textColor;
            x.g(fVar.f73309a, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor2, null, 0, null, 0, false, null, false, null, null, null, i0Var, 805306416, 0, 7672);
            q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 12.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.K(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            x.g(z ? fVar.f73310c : fVar.b, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor2, androidx.compose.foundation.layout.k.o(nVar, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, 806906928, 0, 7584);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(fVar, z, qVar, i2, 10);
        }
    }

    public static final void d(h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g gVar, boolean z, androidx.compose.foundation.interaction.l lVar, Function0 function0, q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(725521596);
        int i3 = i2 | (i0Var.g(hVar) ? 4 : 2) | (i0Var.g(gVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            q qVarI = androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(qVar, 120.0f), androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var).r0(), androidx.compose.ui.graphics.i0.b), lVar, null, false, null, null, function0, 28);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.g0(491708146, i0Var.L(hVar.f73315a, hVar.f73317d));
            in.swiggy.android.dls.compose.imagecard.g.b(hVar.f73315a, hVar.b, androidx.compose.foundation.p.f(n2.f3607c, 1.0f, com.google.android.gms.dynamite.f.b0(i0Var).X1(), androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.play.core.appupdate.b.A0(com.google.android.gms.dynamite.f.m0(i0Var).f44669a, i0Var, 0), hVar.f73316c, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 1773568, 16128);
            i0Var.s(false);
            if (gVar == null) {
                i0Var.j0(-1936153127);
            } else {
                i0Var.j0(-1936153126);
                h hVar2 = gVar.f73312a;
                String str = hVar2.f73315a;
                in.swiggy.android.dls.imageloading.a aVar = hVar2.b;
                q qVarA = androidx.compose.foundation.layout.w.f3660a.a(n.b, androidx.compose.ui.b.f6880c);
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar = gVar.f73314d;
                in.swiggy.android.dls.compose.imagecard.g.b(str, aVar, n2.g(n2.s(androidx.compose.foundation.layout.k.n(qVarA, kVar.f73327a, kVar.b, kVar.f73328c, kVar.f73329d), gVar.b), gVar.f73313c), com.google.android.play.core.appupdate.b.A0(com.google.android.gms.dynamite.f.m0(i0Var).f44669a, i0Var, 0), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 28672, 16352);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.screen.a(hVar, gVar, z, lVar, function0, qVar, i2);
        }
    }

    public static final void e(String str, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1058872794);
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
            i0Var.j0(187204328);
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
                int i8 = c.f73252c[((LegacyRatingStarState) it.next()).ordinal()];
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
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 19);
        }
    }

    public static final void f(int i2, m mVar, q qVar, String str) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(413142814);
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
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 10);
        }
    }

    public static final void g(final u uVar, final String str, final boolean z, final q qVar, m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        boolean z2;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-813008990);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(uVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str2 = uVar.f73358g;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            n nVar = n.b;
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.b;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.ui.text.style.k kVar2 = androidx.compose.ui.text.style.k.f8661d;
            if (str3 == null) {
                i0Var.j0(-1029929192);
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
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
                x.g(uVar.f73357f, TextStyleV2.BODY2_NEUTRAL_BOLD, uVar.p ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, z ? kVar2 : kVar, i0Var, 48, 0, 4088);
                if (str == null) {
                    i0Var.j0(1082121013);
                    i0Var.s(false);
                    z2 = true;
                } else {
                    i0Var.j0(1082121014);
                    z2 = true;
                    f(0, i0Var, a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), str);
                    i0Var.s(false);
                }
                i0Var.s(z2);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.horizontal.menu.item.v2.compose.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i4) {
                            case 0:
                                ((Integer) obj2).intValue();
                                d.g(uVar, str, z, qVar, (m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                d.g(uVar, str, z, qVar, (m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-1044563424);
                i0Var.s(false);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar);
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
                x.g(uVar.f73357f, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 0, false, null, false, null, null, z ? kVar2 : kVar, i0Var, 25008, 0, 4072);
                x.g(str3, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, kVar2, i0Var, 28080, 384, 4064);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.horizontal.menu.item.v2.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i5) {
                        case 0:
                            ((Integer) obj2).intValue();
                            d.g(uVar, str, z, qVar, (m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            d.g(uVar, str, z, qVar, (m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x033b  */
    public static final void h(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.q qVar, boolean z, q qVar2, m mVar, int i2) {
        float f2;
        String str;
        q qVarThen;
        float f3;
        String str2;
        HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation;
        q qVarO;
        q qVarO2;
        n nVar;
        q qVarC;
        Object failure;
        m0 m0VarW;
        m0 m0Var;
        q qVarM;
        i0 i0Var = (i0) mVar;
        i0Var.l0(996675160);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.g(qVar2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            o oVar = qVar.f73348m;
            boolean z2 = qVar.f73342g;
            HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation2 = qVar.f73341f;
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.n nVar2 = in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.n.f73332a;
            boolean zE = Intrinsics.e(oVar, nVar2);
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.p pVar = qVar.n;
            if (pVar == null || horizontalMenuItemV2RatingPresentation2 != HorizontalMenuItemV2RatingPresentation.PRESENTATION_CONFIG_V3) {
                pVar = null;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar3 = n.b;
            if (zE) {
                fVar = fVar;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                str = null;
                i0Var.j0(842117978);
                i0Var.s(false);
                qVarThen = nVar3;
            } else {
                i0Var.j0(841390749);
                q qVarA = androidx.compose.ui.draw.n.a(n2.g(nVar3, pVar != null ? pVar.f73333a : 16.0f), androidx.compose.foundation.shape.g.b(pVar != null ? pVar.f73334c : 6.0f));
                if (oVar instanceof in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.m) {
                    i0Var.j0(751843890);
                    float f4 = ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.m) oVar).f73331a;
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
                    if (oVar instanceof in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l) {
                        i0Var.j0(752277363);
                        i0Var.s(false);
                        List list = ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l) oVar).f73330a;
                        ArrayList arrayList = new ArrayList(b0.q(list, 10));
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
                        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                        for (Iterator it2 = arrayList2.iterator(); it2.hasNext(); it2 = it2) {
                            arrayList3.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Number) it2.next()).intValue())));
                        }
                        if (arrayList3.size() < 2) {
                            str = null;
                        } else {
                            try {
                                kotlin.k kVar = Result.b;
                                failure = GradientDrawable.Orientation.valueOf(((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l) oVar).b);
                            } catch (Throwable th) {
                                kotlin.k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            Object obj2 = GradientDrawable.Orientation.TOP_BOTTOM;
                            if (failure instanceof Result.Failure) {
                                failure = obj2;
                            }
                            switch (c.f73253d[((GradientDrawable.Orientation) failure).ordinal()]) {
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
                        if (!Intrinsics.e(oVar, nVar2)) {
                            throw defpackage.w.y(-668484497, i0Var, false);
                        }
                        i0Var.j0(-668409417);
                        i0Var.s(false);
                    }
                    qVarC = qVarA;
                }
                if (pVar == null) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar3);
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    qVarM = nVar3;
                }
                qVarThen = qVarC.then(qVarM);
                i0Var.s(false);
            }
            q qVarThen2 = qVar2.then(qVarThen);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen2);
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
            if (z2 && horizontalMenuItemV2RatingPresentation2 == HorizontalMenuItemV2RatingPresentation.LEGACY) {
                i0Var.j0(-1042499780);
                e(qVar.f73337a, i0Var, 0);
                i0Var.s(false);
                f3 = f2;
                str2 = str;
                horizontalMenuItemV2RatingPresentation = horizontalMenuItemV2RatingPresentation2;
                nVar3 = nVar3;
                pVar = pVar;
            } else {
                if (z2) {
                    i0Var.j0(-1042361706);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0);
                    androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(qVar.f73343h, i0Var), 5);
                    if (pVar != null) {
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar3 = pVar.f73335d;
                        qVarO = n2.o(androidx.compose.foundation.layout.k.n(nVar3, kVar3.f73327a, kVar3.b, kVar3.f73328c, kVar3.f73329d), pVar.b);
                        if (qVarO == null) {
                            qVarO = n2.o(nVar3, 9.0f);
                        }
                    } else {
                        qVarO = n2.o(nVar3, 9.0f);
                    }
                    horizontalMenuItemV2RatingPresentation = horizontalMenuItemV2RatingPresentation2;
                    str2 = str;
                    f3 = f2;
                    androidx.compose.foundation.p.a(cVarA0, null, qVarO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var, 56, 56);
                } else {
                    f3 = f2;
                    str2 = str;
                    horizontalMenuItemV2RatingPresentation = horizontalMenuItemV2RatingPresentation2;
                    i0Var.j0(-1069989650);
                }
                i0Var.s(false);
            }
            String str3 = qVar.f73337a;
            TextStyleV2 textStyleV2 = qVar.f73344i;
            TextColor textColor = qVar.f73345j;
            if (pVar != null) {
                n nVar4 = nVar3;
                q qVarO3 = androidx.compose.foundation.layout.k.o(nVar4, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar4 = pVar.f73336e;
                qVarO2 = androidx.compose.foundation.layout.k.n(qVarO3, kVar4.f73327a, kVar4.b, kVar4.f73328c, kVar4.f73329d);
                nVar = nVar4;
            } else {
                qVarO2 = androidx.compose.foundation.layout.k.o(nVar3, z2 ? 2.0f : f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                nVar = nVar3;
            }
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.p pVar2 = pVar;
            x.g(str3, textStyleV2, textColor, qVarO2, 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            i0Var = i0Var;
            String str4 = qVar.b;
            String str5 = (str4 == null || StringsKt.T(str4)) ? str2 : str4;
            if (str5 == null) {
                i0Var.j0(-1041052050);
            } else {
                i0Var.j0(-1041052049);
                x.g(str5, qVar.f73346k, (z || horizontalMenuItemV2RatingPresentation != HorizontalMenuItemV2RatingPresentation.LEGACY) ? qVar.f73347l : TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, pVar2 != null ? 2.0f : f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(qVar, z, qVar2, i2, 11);
        }
    }

    public static final void i(t tVar, m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1003626441);
        int i3 = i2 | (i0Var.i(tVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            boolean z2 = tVar instanceof s;
            n nVar = n.b;
            if (z2) {
                i0Var.j0(1768127404);
                s sVar = (s) tVar;
                h hVar = sVar.f73352a;
                in.swiggy.android.dls.imageloading.a aVar = hVar.b;
                q qVarThen = n2.g(nVar, 12.0f).then(nVar);
                String str = sVar.b;
                if (str == null || StringsKt.T(str)) {
                    i0Var.j0(1768440194);
                    String str2 = hVar.f73315a;
                    i0Var.j0(1866375751);
                    in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var.k(c0.f44682a);
                    i0Var.s(false);
                    z = false;
                    in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, qVarThen, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 28672, 16352);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    i0Var.j0(1768828624);
                    k(str, aVar.b, qVarThen, i0Var, 384);
                    i0Var.s(false);
                    z = false;
                }
                i0Var.s(z);
            } else if (tVar == HorizontalMenuItemV2TagUiModel$LocalAsset.BESTSELLER) {
                i0Var.j0(-1882592458);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else if (tVar == HorizontalMenuItemV2TagUiModel$LocalAsset.BUY_ONE_GET_ONE) {
                i0Var.j0(-1882583280);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else {
                if (tVar != HorizontalMenuItemV2TagUiModel$LocalAsset.BUY_TWO_GET_ONE) {
                    throw defpackage.w.y(-1882627602, i0Var, false);
                }
                i0Var.j0(-1882574288);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(tVar, i2, 6);
        }
    }

    public static final void j(u uVar, boolean z, ArrayList arrayList, ArrayList arrayList2, q qVar, m mVar, int i2) {
        int i3;
        String strZ;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1465571822);
        int i4 = (i2 & 6) == 0 ? (i0Var.g(uVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(arrayList) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(arrayList2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            q qVarN = androidx.compose.foundation.layout.k.n(qVar, 12.0f, 18.0f, z ? 140.0f : 12.0f, 56.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            n nVar = n.b;
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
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
            HorizontalMenuItemV2DietaryClassification horizontalMenuItemV2DietaryClassification = uVar.f73356e;
            boolean z2 = uVar.p;
            int i5 = c.f73251a[horizontalMenuItemV2DietaryClassification.ordinal()];
            if (i5 == 1) {
                i3 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
            } else {
                if (i5 != 2) {
                    p.j();
                    return;
                }
                i3 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.j0(1781201386);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i((t) it.next(), i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            x.g(uVar.f73355d, TextStyleV2.BODY1_NEUTRAL_BOLD, z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, i0Var, 1600560, 0, 8096);
            i0Var = i0Var;
            if (arrayList2.isEmpty()) {
                i0Var.j0(-1624030746);
                i0Var.s(false);
            } else {
                i0Var.j0(-1611202729);
                q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(1121762498);
                int i6 = 0;
                for (Object obj : CollectionsKt.w0(arrayList2, 2)) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        a0.p();
                        throw null;
                    }
                    i iVar = (i) obj;
                    if (i6 == 0) {
                        i0Var.j0(-821877110);
                        i0Var.s(false);
                        strZ = iVar.f73318a;
                    } else {
                        i0Var.j0(-821802803);
                        strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.dls_ck_text_with_dot, new Object[]{iVar.f73318a}, i0Var);
                        i0Var.s(false);
                    }
                    i0 i0Var2 = i0Var;
                    x.g(strZ, iVar.b, iVar.f73319c, i6 == 0 ? nVar : new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i6 = i7;
                }
                a1.x(i0Var, false, true, false);
            }
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.q qVar2 = uVar.f73360i;
            if (qVar2 == null) {
                i0Var.j0(-1610079104);
            } else {
                i0Var.j0(-1610079103);
                HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation = qVar2.f73341f;
                horizontalMenuItemV2RatingPresentation.getClass();
                h(qVar2, z2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, horizontalMenuItemV2RatingPresentation == HorizontalMenuItemV2RatingPresentation.PRESENTATION_CONFIG_V3 ? 6.0f : 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(uVar, z, arrayList, arrayList2, qVar, i2, 7);
        }
    }

    public static final void k(String str, in.swiggy.android.dls.imageloading.c cVar, q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1641167255);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(cVar) ? 32 : 16) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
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
                objU2 = new HorizontalMenuItemV2Kt$PrebuiltNetworkImage$1$1(cVar, str, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(str, cVar, (Function2) objU2, i0Var);
            androidx.compose.ui.graphics.painter.c cVarA0 = (androidx.compose.ui.graphics.painter.a) h1Var.getValue();
            if (cVarA0 == null) {
                i0Var.j0(908767324);
                i0Var.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var.k(c0.f44682a);
                i0Var.s(false);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(908766456);
                i0Var.s(false);
            }
            androidx.compose.foundation.p.a(cVarA0, null, qVar, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632 | ((i3 >> 3) & 896), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.overlays.m0(str, cVar, qVar, i2, 1);
        }
    }
}
