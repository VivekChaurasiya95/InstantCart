package in.swiggy.android.widget.quick.item.compose;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.android.k;
import com.facebook.internal.x;
import com.google.android.gms.dynamite.f;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.g;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.grid.open.item.v4.compose.o;
import in.swiggy.android.widget.quick.item.compose.kit.QuickOneBadge;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static final void a(q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1021896928);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jX1 = wVar.X1();
            q qVarG = n2.g(n2.e(qVar, 1.0f), 1.0f);
            boolean zF = i0Var.f(jX1);
            Object objU = i0Var.U();
            if (zF || objU == l.f6605a) {
                objU = new o(jX1, 9);
                i0Var.t0(objU);
            }
            n1.a(i0Var, h.a(qVarG, (Function1) objU));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 20);
        }
    }

    public static final void b(q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-32733495);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarG = n2.g(n2.e(qVar, 1.0f), 1.0f);
            TextColor textColor = TextColor.COLOR_HIGHLIGHT;
            n1.a(i0Var, p.c(qVarG, com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.10980392f, k.e(textColor, i0Var), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, k.e(textColor, i0Var), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 19);
        }
    }

    public static final void c(int i2, Function0 function0, Function0 function1, Function0 function2, m mVar, int i3) {
        int i4;
        Function0 function3;
        Function0 function4;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1274837444);
        if ((i3 & 6) == 0) {
            i4 = (i0Var2.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var2.i(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            function3 = function2;
            i4 |= i0Var2.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function3 = function2;
        }
        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var = i0Var2;
            int i5 = i4;
            g gVar = new g(new v(u.f43985c), function0, function1, function3, "", i2, null, ItemEmphasis.LOW, null, null, null, null, null, null, null, null, null, 261952);
            function4 = function0;
            q qVarC = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVarC, "add_button");
            if (i2 == 0) {
                qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarC, function4);
            }
            in.swiggy.android.dls.compose.addbutton.n.d(gVar, i2, qVarJ.then(qVarC), null, "Add item", i0Var, 221192 | ((i5 << 3) & 112), 8);
        } else {
            function4 = function0;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(i2, function4, function1, function2, i3, 18);
        }
    }

    public static final void d(in.swiggy.android.widget.quick.item.compose.kit.a aVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, m mVar, int i2) {
        int i3;
        boolean z;
        in.swiggy.android.widget.quick.item.compose.kit.a aVar2 = aVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1486681161);
        int i4 = i2 | (i0Var.g(aVar2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            boolean z2 = aVar2.f76529f;
            q qVarThen = qVarE.then(z2 ? n2.i(54.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar) : nVar);
            boolean z3 = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z3 || objU == l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.a0(aVar2, 3);
                i0Var.t0(objU);
            }
            q qVarThen2 = r.b(qVarThen, false, (Function1) objU).then(z2 ? in.swiggy.android.widget.compose.kit.e.c(nVar, function0) : nVar);
            f.p0(i0Var).getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarThen2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            int i5 = d.f76496c[aVar2.f76528e.ordinal()];
            if (i5 == 1) {
                i3 = i.dls_ic_veg_12dp;
            } else if (i5 == 2) {
                i3 = i.dls_ic_non_veg_12dp;
            } else if (i5 == 3) {
                i3 = i.dls_ic_egg_12dp;
            } else {
                if (i5 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = i.dls_ic_non_veg_12dp;
            }
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0);
            f.p0(i0Var).getClass();
            p.a(cVarA0, null, n2.o(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "dish_identifier"), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            r1 r1Var = new r1(1.0f, true);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            q qVarO2 = androidx.compose.foundation.layout.k.o(r1Var, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            String str = aVar.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            x.g(str, textStyleV2, z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_DISABLED, in.swiggy.android.widget.compose.kit.e.j(nVar, "dish_name"), aVar.f76531h, null, 2, false, null, false, null, null, null, i0Var, 1572912, 0, 8096);
            f.p0(i0Var).getClass();
            q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            aVar2 = aVar;
            x.g(aVar2.f76526c, TextStyleV2.BODY3_NEUTRAL_MEDIUM, z2 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_DISABLED, in.swiggy.android.widget.compose.kit.e.j(nVar, "dish_price"), 1, null, 0, false, null, false, null, null, null, i0Var, 24624, 0, 8160);
            i0Var = i0Var;
            String str2 = aVar2.f76527d;
            String str3 = null;
            if (str2 != null && !StringsKt.T(str2)) {
                str3 = str2;
            }
            if (str3 == null) {
                i0Var.j0(1010171557);
                z = false;
            } else {
                z = false;
                i0Var.j0(1010171558);
                f.p0(i0Var).getClass();
                n1.a(i0Var, n2.s(nVar, 4.0f));
                x.g(str3, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, z2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_DISABLED, in.swiggy.android.widget.compose.kit.e.j(nVar, "strike_dish_price"), 1, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 24624, 384, 4064);
                i0Var = i0Var;
            }
            i0Var.s(z);
            i0Var.s(true);
            i0Var.s(true);
            if (z2) {
                i0Var.j0(838378710);
                c(aVar2.f76530g, function1, function2, function3, i0Var, (i4 >> 3) & 8176);
            } else {
                i0Var.j0(813149639);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(aVar2, function0, function1, function2, function3, i2, 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f  */
    public static final void e(int i2, m mVar, q qVar, Function0 function0, boolean z) {
        int i3;
        i0 i0Var;
        com.airbnb.lottie.compose.l lVar;
        h1 h1Var;
        Object quickItemRendererKt$QuickFavouriteIcon$1$1;
        h1 h1Var2;
        com.airbnb.lottie.compose.f fVar;
        com.airbnb.lottie.compose.l lVar2;
        w0 w0Var;
        Object quickItemRendererKt$QuickFavouriteIcon$2$1;
        Object[] objArr;
        boolean zG;
        Object objU;
        Object objU2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-269360431);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_like_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_unlike_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
            com.airbnb.lottie.j value = z ? lVarG.getValue() : lVarG2.getValue();
            Object objU3 = i0Var2.U();
            w0 w0Var2 = l.f6605a;
            if (objU3 == w0Var2) {
                objU3 = t.p(Boolean.FALSE);
                i0Var2.t0(objU3);
            }
            h1 h1Var3 = (h1) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var2) {
                objU4 = t.p(null);
                i0Var2.t0(objU4);
            }
            h1 h1Var4 = (h1) objU4;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i4 = i3 & 14;
            boolean zI = i0Var2.i(value) | i0Var2.g(fVarB) | (i4 == 4);
            Object objU5 = i0Var2.U();
            if (zI || objU5 == w0Var2) {
                lVar = lVarG2;
                h1Var = h1Var4;
                h1Var2 = h1Var3;
                fVar = fVarB;
                lVar2 = lVarG;
                quickItemRendererKt$QuickFavouriteIcon$1$1 = new QuickItemRendererKt$QuickFavouriteIcon$1$1(value, fVar, z, h1Var2, h1Var, null);
                i0Var2.t0(quickItemRendererKt$QuickFavouriteIcon$1$1);
            } else {
                h1Var = h1Var4;
                quickItemRendererKt$QuickFavouriteIcon$1$1 = objU5;
                lVar = lVarG2;
                lVar2 = lVarG;
                h1Var2 = h1Var3;
                fVar = fVarB;
            }
            androidx.compose.runtime.j.i(value, boolValueOf, (Function2) quickItemRendererKt$QuickFavouriteIcon$1$1, i0Var2);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            com.airbnb.lottie.j value2 = lVar2.getValue();
            com.airbnb.lottie.j value3 = lVar.getValue();
            Boolean bool = (Boolean) h1Var2.getValue();
            bool.booleanValue();
            Object[] objArr2 = {boolValueOf2, value2, value3, bool};
            boolean zG2 = i0Var2.g(lVar2) | (i4 == 4) | i0Var2.g(lVar) | i0Var2.g(fVar);
            Object objU6 = i0Var2.U();
            if (zG2) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU6 != w0Var) {
                    quickItemRendererKt$QuickFavouriteIcon$2$1 = objU6;
                    objArr = objArr2;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) quickItemRendererKt$QuickFavouriteIcon$2$1, i0Var2);
                com.airbnb.lottie.j jVarF = fVar.f();
                zG = i0Var2.g(fVar);
                objU = i0Var2.U();
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.android.compose.search.cart.b(fVar, 7);
                    i0Var2.t0(objU);
                }
                Function0 function1 = (Function0) objU;
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                i0Var = i0Var2;
                com.airbnb.lottie.compose.c.c(jVarF, function1, p.i(qVar, (androidx.compose.foundation.interaction.l) objU2, null, false, null, null, function0, 28), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
            }
            objArr = objArr2;
            com.airbnb.lottie.compose.f fVar2 = fVar;
            quickItemRendererKt$QuickFavouriteIcon$2$1 = new QuickItemRendererKt$QuickFavouriteIcon$2$1(z, h1Var2, h1Var, lVar2, lVar, fVar2, null);
            fVar = fVar2;
            i0Var2.t0(quickItemRendererKt$QuickFavouriteIcon$2$1);
            androidx.compose.runtime.j.j(objArr, (Function2) quickItemRendererKt$QuickFavouriteIcon$2$1, i0Var2);
            com.airbnb.lottie.j jVarF2 = fVar.f();
            zG = i0Var2.g(fVar);
            objU = i0Var2.U();
            if (zG) {
                objU = new in.swiggy.android.compose.search.cart.b(fVar, 7);
                i0Var2.t0(objU);
            } else {
                objU = new in.swiggy.android.compose.search.cart.b(fVar, 7);
                i0Var2.t0(objU);
            }
            Function0 function2 = (Function0) objU;
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(jVarF2, function2, p.i(qVar, (androidx.compose.foundation.interaction.l) objU2, null, false, null, null, function0, 28), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.selection.g(z, function0, qVar, i2, 3);
        }
    }

    public static final void f(String str, in.swiggy.android.widget.quick.item.compose.kit.l lVar, q qVar, Function0 function0, Function0 function1, Function0 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, m mVar, int i2) {
        i0 i0Var;
        Function1 function7;
        Function1 function8;
        Function1 function9;
        String str2;
        q qVar2;
        String str3;
        final int i3;
        boolean z;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        lVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1122405933);
        int i4 = i2 | 6 | (i0Var2.g(lVar) ? 32 : 16) | 384 | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function1) ? 16384 : 8192) | (i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function3) ? 1048576 : 524288) | (i0Var2.i(function4) ? 8388608 : 4194304) | (i0Var2.i(function5) ? 67108864 : 33554432) | (i0Var2.i(function6) ? 536870912 : 268435456);
        if (i0Var2.Z(i4 & 1, (306783379 & i4) != 306783378)) {
            n nVar = n.b;
            q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "item_collection_container"), 1.0f);
            float f2 = lVar.f76550a;
            f.p0(i0Var2).getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarE, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 16.0f, 2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function10 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            Function2 function11 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function12);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function13 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function13);
            Function1 function14 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function14);
            Function2 function15 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function15);
            q qVarF = p.f(p.d(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.b(16.0f)), f.b0(i0Var2).Q1(), androidx.compose.ui.graphics.i0.b), 1.0f, f.b0(i0Var2).X1(), androidx.compose.foundation.shape.g.b(16.0f));
            f.p0(i0Var2).getClass();
            q qVarO2 = androidx.compose.foundation.layout.k.o(qVarF, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function11);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function12);
            androidx.activity.a.u(iHashCode2, i0Var2, function13, i0Var2, function14);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function15);
            int i5 = (i4 >> 3) & 14;
            int i6 = i4 >> 6;
            i(lVar, function0, function1, i0Var2, (i6 & 896) | (i6 & 112) | i5);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "dish_layout");
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            q qVarO3 = androidx.compose.foundation.layout.k.o(qVarJ, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = j.d(i0Var2, qVarO3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function11);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function12);
            androidx.activity.a.u(iHashCode3, i0Var2, function13, i0Var2, function14);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function15);
            i0Var2.j0(2134550487);
            Iterator it = lVar.p.iterator();
            boolean z2 = false;
            while (true) {
                str3 = null;
                if (!it.hasNext()) {
                    break;
                }
                final in.swiggy.android.widget.quick.item.compose.kit.a aVar = (in.swiggy.android.widget.quick.item.compose.kit.a) it.next();
                if (aVar.f76529f || z2) {
                    i0Var2.j0(-192351825);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-185500236);
                    String str4 = lVar.q;
                    if (str4 != null && !StringsKt.T(str4)) {
                        str3 = str4;
                    }
                    if (str3 == null) {
                        i0Var2.j0(-185372858);
                        z = false;
                    } else {
                        z = false;
                        i0Var2.j0(-185372857);
                        k(str3, i0Var2, 0);
                    }
                    i0Var2.s(z);
                    i0Var2.s(z);
                    z2 = true;
                }
                boolean zG = ((i4 & 3670016) == 1048576) | i0Var2.g(aVar);
                Object objU = i0Var2.U();
                w0 w0Var = l.f6605a;
                if (zG || objU == w0Var) {
                    i3 = 1;
                    objU = new Function0() { // from class: in.swiggy.android.widget.quick.item.compose.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i7 = i3;
                            in.swiggy.android.widget.quick.item.compose.kit.a aVar2 = aVar;
                            Function1 function16 = function3;
                            switch (i7) {
                                case 0:
                                    function16.invoke(aVar2.f76525a);
                                    break;
                                case 1:
                                    function16.invoke(aVar2.f76525a);
                                    break;
                                case 2:
                                    function16.invoke(aVar2.f76525a);
                                    break;
                                default:
                                    function16.invoke(aVar2.f76525a);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU);
                } else {
                    i3 = 1;
                }
                Function0 function16 = (Function0) objU;
                int i7 = ((i4 & 29360128) == 8388608 ? i3 : 0) | (i0Var2.g(aVar) ? 1 : 0);
                Object objU2 = i0Var2.U();
                if (i7 != 0 || objU2 == w0Var) {
                    final int i8 = 2;
                    objU2 = new Function0() { // from class: in.swiggy.android.widget.quick.item.compose.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i8;
                            in.swiggy.android.widget.quick.item.compose.kit.a aVar2 = aVar;
                            Function1 function17 = function4;
                            switch (i9) {
                                case 0:
                                    function17.invoke(aVar2.f76525a);
                                    break;
                                case 1:
                                    function17.invoke(aVar2.f76525a);
                                    break;
                                case 2:
                                    function17.invoke(aVar2.f76525a);
                                    break;
                                default:
                                    function17.invoke(aVar2.f76525a);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU2);
                }
                Function0 function17 = (Function0) objU2;
                boolean zG2 = ((i4 & 234881024) == 67108864) | i0Var2.g(aVar);
                Object objU3 = i0Var2.U();
                if (zG2 || objU3 == w0Var) {
                    final int i9 = 3;
                    objU3 = new Function0() { // from class: in.swiggy.android.widget.quick.item.compose.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i10 = i9;
                            in.swiggy.android.widget.quick.item.compose.kit.a aVar2 = aVar;
                            Function1 function18 = function5;
                            switch (i10) {
                                case 0:
                                    function18.invoke(aVar2.f76525a);
                                    break;
                                case 1:
                                    function18.invoke(aVar2.f76525a);
                                    break;
                                case 2:
                                    function18.invoke(aVar2.f76525a);
                                    break;
                                default:
                                    function18.invoke(aVar2.f76525a);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU3);
                }
                Function0 function18 = (Function0) objU3;
                boolean zG3 = ((i4 & 1879048192) == 536870912) | i0Var2.g(aVar);
                Object objU4 = i0Var2.U();
                if (zG3 || objU4 == w0Var) {
                    final int i10 = 0;
                    objU4 = new Function0() { // from class: in.swiggy.android.widget.quick.item.compose.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i11 = i10;
                            in.swiggy.android.widget.quick.item.compose.kit.a aVar2 = aVar;
                            Function1 function19 = function6;
                            switch (i11) {
                                case 0:
                                    function19.invoke(aVar2.f76525a);
                                    break;
                                case 1:
                                    function19.invoke(aVar2.f76525a);
                                    break;
                                case 2:
                                    function19.invoke(aVar2.f76525a);
                                    break;
                                default:
                                    function19.invoke(aVar2.f76525a);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU4);
                }
                i0 i0Var3 = i0Var2;
                d(aVar, function16, function17, function18, (Function0) objU4, i0Var3, 0);
                i0Var2 = i0Var3;
                nVar = nVar;
            }
            function9 = function3;
            function7 = function5;
            function8 = function6;
            n nVar2 = nVar;
            i0Var = i0Var2;
            i0Var.s(false);
            String str5 = lVar.r;
            if (str5 != null && !StringsKt.T(str5)) {
                str3 = str5;
            }
            if (str3 == null) {
                i0Var.j0(1747348948);
                i0Var.s(false);
            } else {
                i0Var.j0(1747348949);
                i0Var.j0(1043118094);
                z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                d0 d0Var = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var.getClass();
                q qVarK = p.k(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "show_more"), false, lVar.y, null, null, function2, 13);
                i0Var.j0(1043118094);
                d0 d0Var2 = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var2.getClass();
                q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, qVarK);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD4 = j.d(i0Var, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function19 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function19);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                x.g(str3, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8660c, i0Var, 432, 384, 4088);
                i0Var = i0Var;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(true);
            j(lVar, i0Var, i5);
            i0Var.s(true);
            i0Var.s(true);
            str2 = "item_collection_container";
            qVar2 = nVar2;
        } else {
            i0Var = i0Var2;
            function7 = function5;
            function8 = function6;
            function9 = function3;
            i0Var.c0();
            str2 = str;
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.u(str2, lVar, qVar2, function0, function1, function2, function9, function4, function7, function8, i2, 3);
        }
    }

    public static final void g(in.swiggy.android.widget.quick.item.compose.kit.l lVar, m mVar, int i2) {
        int i3;
        int i4;
        float f2;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1184939666);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            QuickOneBadge quickOneBadge = lVar.n;
            String str = lVar.o;
            if (quickOneBadge == QuickOneBadge.NONE) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(lVar, i2, 2);
                    return;
                }
                return;
            }
            int[] iArr = d.b;
            int i5 = iArr[quickOneBadge.ordinal()];
            if (i5 == 1) {
                i4 = in.swiggy.dls.componentkit.f.ic_one_8dp;
            } else if (i5 == 2) {
                i4 = in.swiggy.dls.componentkit.f.ic_one_lite_8dp;
            } else {
                if (i5 != 3) {
                    if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    y1 y1VarW2 = i0Var.w();
                    if (y1VarW2 != null) {
                        y1VarW2.f6839d = new c(lVar, i2, 3);
                        return;
                    }
                    return;
                }
                i4 = i.dls_ck_one_blck_star;
            }
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0);
            n nVar = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "one_logo_iv");
            if (iArr[lVar.n.ordinal()] == 3) {
                f2 = lVar.f76559k ? 14.0f : 12.0f;
            } else {
                f2 = 8.0f;
            }
            p.a(cVarA0, null, n2.g(qVarJ, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            if (StringsKt.T(str)) {
                i0Var = i0Var;
                z = false;
                i0Var.j0(181355504);
            } else {
                i0Var.j0(202214877);
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                n1.a(i0Var, n2.s(nVar, 4.0f));
                i0Var = i0Var;
                z = false;
                x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "one_logo_text"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            y1VarW3.f6839d = new c(lVar, i2, 4);
        }
    }

    public static final void h(in.swiggy.android.widget.quick.item.compose.kit.l lVar, m mVar, int i2) {
        int i3;
        int i4;
        z2 z2Var;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1520245764);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (!i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i4 = 1;
            i0Var.c0();
        } else {
            if (StringsKt.T(lVar.f76554f) && lVar.n == QuickOneBadge.NONE) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(lVar, i2, 0);
                    return;
                }
                return;
            }
            n nVar = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "restaurant_comms_container");
            i0Var.j0(1043118094);
            z2 z2Var2 = in.swiggy.android.dls.compose.theme.e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var2);
            i0Var.s(false);
            d0Var.getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i5 = d.f76495a[lVar.f76555g.ordinal()];
            if (i5 == 1) {
                z2Var = z2Var2;
                i0Var.j0(57697990);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.dodineoutwidgets.di.a.f46551d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_info_16dp);
                    in.swiggy.android.dodineoutwidgets.di.a.f46551d = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "restaurant_comms_icon"), 12.0f), IconColor.COLOR_NEGATIVE, false, i0Var, 3120, 16);
                i0Var.s(false);
            } else if (i5 == 2) {
                z2Var = z2Var2;
                i0Var.j0(58050150);
                in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.feature.fingerprint.e.f48837a;
                if (bVar2 == null) {
                    bVar2 = new in.swiggy.android.dls.icon.compose.b(i.dls_offer_16dp);
                    in.swiggy.android.feature.fingerprint.e.f48837a = bVar2;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "restaurant_comms_icon"), 16.0f), IconColor.COLOR_PRIMARY, false, i0Var, 3120, 16);
                i0Var.s(false);
            } else if (i5 == 3) {
                i0Var.j0(-1522136571);
                z2Var = z2Var2;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_flash_deal, i0Var, 0), null, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "flash_deal_icon"), 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                if (i5 != 4) {
                    throw defpackage.w.y(-1522161373, i0Var, false);
                }
                i0Var.j0(-1522126260);
                i0Var.s(false);
                z2Var = z2Var2;
            }
            if (StringsKt.T(lVar.f76554f)) {
                z = false;
                i0Var.j0(39411834);
            } else {
                i0Var.j0(58805961);
                i0Var.j0(1043118094);
                d0 d0Var2 = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var2.getClass();
                n1.a(i0Var, n2.s(nVar, 2.0f));
                i0 i0Var2 = i0Var;
                z = false;
                x.g(lVar.f76554f, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 190.0f, 1, in.swiggy.android.widget.compose.kit.e.j(nVar, "restaurant_comms_text")), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
                i0Var = i0Var2;
            }
            i0Var.s(z);
            g(lVar, i0Var, i3 & 14);
            i4 = 1;
            i0Var.s(true);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new c(lVar, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:105:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:108:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x0167  */
    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0252  */
    /* JADX WARN: Code duplicated, block: B:62:0x028f  */
    /* JADX WARN: Code duplicated, block: B:65:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:66:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0326  */
    /* JADX WARN: Code duplicated, block: B:70:0x032a  */
    /* JADX WARN: Code duplicated, block: B:74:0x034f  */
    /* JADX WARN: Code duplicated, block: B:77:0x035d  */
    /* JADX WARN: Code duplicated, block: B:80:0x038d  */
    /* JADX WARN: Code duplicated, block: B:82:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x040f  */
    /* JADX WARN: Code duplicated, block: B:88:0x041d  */
    /* JADX WARN: Code duplicated, block: B:89:0x042d  */
    /* JADX WARN: Code duplicated, block: B:92:0x046f  */
    /* JADX WARN: Code duplicated, block: B:94:0x047b  */
    /* JADX WARN: Code duplicated, block: B:97:0x048f  */
    /* JADX WARN: Code duplicated, block: B:99:0x04c2  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(final in.swiggy.android.widget.quick.item.compose.kit.l lVar, Function0 function0, Function0 function1, m mVar, int i2) {
        int i3;
        w0 w0Var;
        boolean z;
        int i4;
        Function0 function2;
        n nVar;
        Function0 function3;
        n nVar2;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        boolean z2;
        Object objU;
        TextColor textColor2;
        TextColor textColor3;
        long jE;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1441955314);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(42.0f);
            boolean z3 = lVar.f76556h;
            String str = lVar.f76553e;
            boolean z4 = lVar.f76561m;
            boolean zH = i0Var.h(z3);
            Object objU2 = i0Var.U();
            w0 w0Var2 = l.f6605a;
            if (zH || objU2 == w0Var2) {
                if (lVar.f76556h) {
                    objU2 = null;
                } else {
                    float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG);
                    objU2 = new c0(fArrG);
                }
                i0Var.t0(objU2);
            }
            b0 b0Var = (b0) objU2;
            n nVar3 = n.b;
            q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar3, "restaurant_header_bg"), 1.0f);
            f.p0(i0Var).getClass();
            q qVarG = n2.g(qVarE, 68.0f);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            q qVarC = p.c(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(qVarG, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), androidx.compose.foundation.shape.g.d(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14)), com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(f.b0(i0Var).r0()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f.b0(i0Var).r0(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            int i5 = i3 & 14;
            boolean z5 = i5 == 4;
            Object objU3 = i0Var.U();
            if (z5) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU3 != w0Var) {
                    z = false;
                }
                q qVarF = in.swiggy.android.widget.compose.kit.e.f(r.b(qVarC, z, (Function1) objU3), null, "View full menu", function0);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                q qVarO = androidx.compose.foundation.layout.k.o(qVarF, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
                i4 = i3;
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function4 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
                Function2 function5 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function5);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function6 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
                Function1 function7 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function7);
                w0 w0Var3 = w0Var;
                Function2 function8 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function8);
                q qVarO2 = n2.o(nVar3, 42.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
                coil.compose.l.b(in.swiggy.android.widget.compose.kit.r.a(iS, iS, 232, null, lVar.f76552d, true, false, false, false), null, androidx.compose.ui.draw.n.a(n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar3, "restaurant_image"), 42.0f), androidx.compose.foundation.shape.g.b(8.0f)), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small, i0Var, 0), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small, i0Var, 0), null, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var, 36912, 6, 11232);
                if (lVar.f76557i) {
                    i0Var.j0(1593060159);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_small_light_ads_tag, i0Var, 0);
                    q qVarA = androidx.compose.foundation.layout.w.f3660a.a(in.swiggy.android.widget.compose.kit.e.j(nVar3, "ad_tag"), androidx.compose.ui.b.f6880c);
                    f.p0(i0Var).getClass();
                    nVar = nVar3;
                    p.a(cVarA0, null, androidx.compose.foundation.layout.k.k(qVarA, 4.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                } else {
                    nVar = nVar3;
                    i0Var.j0(1581153214);
                }
                i0Var.s(false);
                i0Var.s(true);
                q qVarA2 = j2.a(nVar, 1.0f);
                f.p0(i0Var).getClass();
                q qVarO3 = androidx.compose.foundation.layout.k.o(qVarA2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6890m, i0Var, 6);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = j.d(i0Var, qVarO3);
                i0Var.n0();
                if (i0Var.S) {
                    function3 = function2;
                    i0Var.l(function3);
                } else {
                    function3 = function2;
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
                f.p0(i0Var).getClass();
                nVar2 = nVar;
                q qVarO4 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD4 = j.d(i0Var, qVarO4);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function5);
                androidx.activity.a.u(iHashCode4, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
                String str2 = lVar.f76551c;
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar2, "restaurant_name");
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                x.g(str2, textStyleV2, textColor, qVarJ.then(new r1(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false)), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                if (StringsKt.T(str)) {
                    i0Var.j0(186972850);
                } else {
                    i0Var.j0(200323062);
                    f.p0(i0Var).getClass();
                    n1.a(i0Var, n2.s(nVar2, 4.0f));
                    x.g("•", textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar2, "dot_separator"), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
                    f.p0(i0Var).getClass();
                    n1.a(i0Var, n2.s(nVar2, 4.0f));
                    if (z4) {
                        textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                        textColor2 = textColor;
                    } else {
                        textColor2 = textColor;
                    }
                    textColor3 = textColor2;
                    x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar2, "restaurant_sla"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
                    i0Var = i0Var;
                    if (lVar.f76560l) {
                        i0Var.j0(201610523);
                        androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(i.dls_one_blck_express_14dp, i0Var, 0);
                        if (z4) {
                            i0Var.j0(201866366);
                            jE = k.e(TextColor.COLOR_SECONDARY_ONE_BLCK, i0Var);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(201987483);
                            jE = k.e(textColor3, i0Var);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(jE, 5);
                        q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar2, "sla_icon");
                        f.p0(i0Var).getClass();
                        p.a(cVarA1, null, n2.o(androidx.compose.foundation.layout.k.o(qVarJ2, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var, 56, 56);
                    } else {
                        i0Var.j0(186972850);
                    }
                    i0Var.s(false);
                }
                i0Var.s(false);
                i0Var.s(true);
                h(lVar, i0Var, i5);
                i0Var.s(true);
                if (lVar.f76559k) {
                    i0Var.j0(967664406);
                    boolean z6 = lVar.f76558j;
                    q qVarThen = in.swiggy.android.widget.compose.kit.e.j(nVar2, "favorite_icon").then(new v2(androidx.compose.ui.b.f6887j));
                    f.p0(i0Var).getClass();
                    q qVarP = n2.p(n1.h(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarThen), 36.0f, 42.0f);
                    if (i5 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU = i0Var.U();
                    if (z2 || objU == w0Var3) {
                        final int i6 = 1;
                        objU = new Function1() { // from class: in.swiggy.android.widget.quick.item.compose.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i7 = i6;
                                in.swiggy.android.widget.quick.item.compose.kit.l lVar2 = lVar;
                                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                                switch (i7) {
                                    case 0:
                                        b0Var2.getClass();
                                        y.h(b0Var2, lVar2.w);
                                        break;
                                    default:
                                        b0Var2.getClass();
                                        y.h(b0Var2, lVar2.x);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU);
                    }
                    e((i4 >> 3) & 112, i0Var, r.b(qVarP, false, (Function1) objU), function1, z6);
                    i0Var.s(false);
                } else {
                    i0Var.j0(968166916);
                    f.p0(i0Var).getClass();
                    n1.a(i0Var, n2.s(nVar2, 12.0f));
                    i0Var.s(false);
                }
                i0Var.s(true);
            }
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            objU3 = new Function1() { // from class: in.swiggy.android.widget.quick.item.compose.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i7 = objArr;
                    in.swiggy.android.widget.quick.item.compose.kit.l lVar2 = lVar;
                    androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                    switch (i7) {
                        case 0:
                            b0Var2.getClass();
                            y.h(b0Var2, lVar2.w);
                            break;
                        default:
                            b0Var2.getClass();
                            y.h(b0Var2, lVar2.x);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            i0Var.t0(objU3);
            q qVarF2 = in.swiggy.android.widget.compose.kit.e.f(r.b(qVarC, z, (Function1) objU3), null, "View full menu", function0);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarO5 = androidx.compose.foundation.layout.k.o(qVarF2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
            i4 = i3;
            i2 i2VarA3 = g2.a(fVar4, fVar3, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            q qVarD5 = j.d(i0Var, qVarO5);
            androidx.compose.ui.node.g.N0.getClass();
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA3, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM5, function10);
            Integer numValueOf2 = Integer.valueOf(iHashCode5);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function12);
            w0 w0Var4 = w0Var;
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD5, function13);
            q qVarO6 = n2.o(nVar3, 42.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode6 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
            q qVarD6 = j.d(i0Var, qVarO6);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function9);
            androidx.compose.runtime.j.r(i0Var, kVarM6, function10);
            androidx.activity.a.u(iHashCode6, i0Var, function11, i0Var, function12);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function13);
            coil.compose.l.b(in.swiggy.android.widget.compose.kit.r.a(iS, iS, 232, null, lVar.f76552d, true, false, false, false), null, androidx.compose.ui.draw.n.a(n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar3, "restaurant_image"), 42.0f), androidx.compose.foundation.shape.g.b(8.0f)), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small, i0Var, 0), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small, i0Var, 0), null, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var, 36912, 6, 11232);
            if (lVar.f76557i) {
                i0Var.j0(1593060159);
                androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_small_light_ads_tag, i0Var, 0);
                q qVarA3 = androidx.compose.foundation.layout.w.f3660a.a(in.swiggy.android.widget.compose.kit.e.j(nVar3, "ad_tag"), androidx.compose.ui.b.f6880c);
                f.p0(i0Var).getClass();
                nVar = nVar3;
                p.a(cVarA2, null, androidx.compose.foundation.layout.k.k(qVarA3, 4.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            } else {
                nVar = nVar3;
                i0Var.j0(1581153214);
            }
            i0Var.s(false);
            i0Var.s(true);
            q qVarA4 = j2.a(nVar, 1.0f);
            f.p0(i0Var).getClass();
            q qVarO7 = androidx.compose.foundation.layout.k.o(qVarA4, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode7 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
            q qVarD7 = j.d(i0Var, qVarO7);
            i0Var.n0();
            if (i0Var.S) {
                function3 = function2;
                i0Var.l(function3);
            } else {
                function3 = function2;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function9);
            androidx.compose.runtime.j.r(i0Var, kVarM7, function10);
            androidx.activity.a.u(iHashCode7, i0Var, function11, i0Var, function12);
            androidx.compose.runtime.j.r(i0Var, qVarD7, function13);
            f.p0(i0Var).getClass();
            nVar2 = nVar;
            q qVarO8 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            i2 i2VarA4 = g2.a(fVar4, fVar3, i0Var, 48);
            int iHashCode8 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
            q qVarD8 = j.d(i0Var, qVarO8);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA4, function9);
            androidx.compose.runtime.j.r(i0Var, kVarM8, function10);
            androidx.activity.a.u(iHashCode8, i0Var, function11, i0Var, function12);
            androidx.compose.runtime.j.r(i0Var, qVarD8, function13);
            String str3 = lVar.f76551c;
            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(nVar2, "restaurant_name");
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
            }
            x.g(str3, textStyleV2, textColor, qVarJ3.then(new r1(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false)), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            if (StringsKt.T(str)) {
                i0Var.j0(200323062);
                f.p0(i0Var).getClass();
                n1.a(i0Var, n2.s(nVar2, 4.0f));
                x.g("•", textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar2, "dot_separator"), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
                f.p0(i0Var).getClass();
                n1.a(i0Var, n2.s(nVar2, 4.0f));
                if (z4) {
                    textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                    textColor2 = textColor;
                } else {
                    textColor2 = textColor;
                }
                textColor3 = textColor2;
                x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar2, "restaurant_sla"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
                i0Var = i0Var;
                if (lVar.f76560l) {
                    i0Var.j0(201610523);
                    androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(i.dls_one_blck_express_14dp, i0Var, 0);
                    if (z4) {
                        i0Var.j0(201866366);
                        jE = k.e(TextColor.COLOR_SECONDARY_ONE_BLCK, i0Var);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(201987483);
                        jE = k.e(textColor3, i0Var);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(jE, 5);
                    q qVarJ4 = in.swiggy.android.widget.compose.kit.e.j(nVar2, "sla_icon");
                    f.p0(i0Var).getClass();
                    p.a(cVarA3, null, n2.o(androidx.compose.foundation.layout.k.o(qVarJ4, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var, 56, 56);
                } else {
                    i0Var.j0(186972850);
                }
                i0Var.s(false);
            } else {
                i0Var.j0(186972850);
            }
            i0Var.s(false);
            i0Var.s(true);
            h(lVar, i0Var, i5);
            i0Var.s(true);
            if (lVar.f76559k) {
                i0Var.j0(967664406);
                boolean z7 = lVar.f76558j;
                q qVarThen2 = in.swiggy.android.widget.compose.kit.e.j(nVar2, "favorite_icon").then(new v2(androidx.compose.ui.b.f6887j));
                f.p0(i0Var).getClass();
                q qVarP2 = n2.p(n1.h(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarThen2), 36.0f, 42.0f);
                if (i5 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                if (z2) {
                    final int i7 = 1;
                    objU = new Function1() { // from class: in.swiggy.android.widget.quick.item.compose.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i8 = i7;
                            in.swiggy.android.widget.quick.item.compose.kit.l lVar2 = lVar;
                            androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                            switch (i8) {
                                case 0:
                                    b0Var2.getClass();
                                    y.h(b0Var2, lVar2.w);
                                    break;
                                default:
                                    b0Var2.getClass();
                                    y.h(b0Var2, lVar2.x);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU);
                } else {
                    final int i8 = 1;
                    objU = new Function1() { // from class: in.swiggy.android.widget.quick.item.compose.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i9 = i8;
                            in.swiggy.android.widget.quick.item.compose.kit.l lVar2 = lVar;
                            androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                            switch (i9) {
                                case 0:
                                    b0Var2.getClass();
                                    y.h(b0Var2, lVar2.w);
                                    break;
                                default:
                                    b0Var2.getClass();
                                    y.h(b0Var2, lVar2.x);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU);
                }
                e((i4 >> 3) & 112, i0Var, r.b(qVarP2, false, (Function1) objU), function1, z7);
                i0Var.s(false);
            } else {
                i0Var.j0(968166916);
                f.p0(i0Var).getClass();
                n1.a(i0Var, n2.s(nVar2, 12.0f));
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(lVar, function0, function1, i2, 15);
        }
    }

    public static final void j(in.swiggy.android.widget.quick.item.compose.kit.l lVar, m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.quick.item.compose.kit.l lVar2;
        c cVar;
        y1 y1VarW;
        n nVar;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1632053324);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = lVar.s;
            if (str != null) {
                String str2 = !StringsKt.T(str) ? str : null;
                if (str2 != null) {
                    n nVar2 = n.b;
                    q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar2, "social_comms_divider");
                    com.swiggy.gandalf.widgets.v2.h.t(i0Var2, i0Var2, i0Var2);
                    a(androidx.compose.foundation.layout.k.o(qVarJ, 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), i0Var2, 0);
                    f.p0(i0Var2).getClass();
                    f.p0(i0Var2).getClass();
                    f.p0(i0Var2).getClass();
                    q qVarO = androidx.compose.foundation.layout.k.o(nVar2, 16.0f, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = j.d(i0Var2, qVarO);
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
                    String str3 = lVar.t;
                    String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
                    if (str4 == null) {
                        i0Var2.j0(-2012420403);
                        i0Var2.s(false);
                        i0Var = i0Var2;
                        nVar = nVar2;
                    } else {
                        i0Var2.j0(-2012420402);
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                        i0Var2.j0(-896198416);
                        f.p0(i0Var2).getClass();
                        int iS = dVar.S(16.0f);
                        i0Var2.s(false);
                        String strA = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 248, null, str4, false, false, false, false);
                        androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(k.e(lVar.v, i0Var2), 5);
                        q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar2, "social_comms_image");
                        f.p0(i0Var2).getClass();
                        nVar = nVar2;
                        i0Var = i0Var2;
                        coil.compose.l.a(strA, null, n2.o(qVarJ2, 16.0f), null, null, androidx.compose.ui.layout.o.b, qVar, i0Var, 1572912, 696);
                        f.p0(i0Var).getClass();
                        n1.a(i0Var, n2.s(nVar, 2.0f));
                        i0Var.s(false);
                    }
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                    TextColor textColor = lVar.u;
                    q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(nVar, "social_comms_text");
                    i0Var2 = i0Var;
                    x.g(str2, textStyleV2, textColor, qVarJ3, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597488, 0, 8096);
                    i0Var2.s(true);
                    lVar2 = lVar;
                }
                y1VarW.f6839d = cVar;
            }
            y1VarW = i0Var2.w();
            if (y1VarW != null) {
                cVar = new c(lVar, i2, 5);
                y1VarW.f6839d = cVar;
            }
            return;
        }
        lVar2 = lVar;
        i0Var2.c0();
        y1VarW = i0Var2.w();
        if (y1VarW != null) {
            cVar = new c(lVar2, i2, 6);
            y1VarW.f6839d = cVar;
        }
    }

    public static final void k(String str, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1964511472);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, in.swiggy.android.widget.compose.kit.e.j(nVar, EntityTileTextContainer.TITLE), 1, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 25008, 0, 8160);
            i3 = 1;
            q qVarThen = in.swiggy.android.widget.compose.kit.e.j(nVar, "divider_view").then(new r1(1.0f, true));
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            b(androidx.compose.foundation.layout.k.o(qVarThen, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), i0Var, 0);
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.f(str, i2, i3);
        }
    }
}
