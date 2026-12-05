package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.IconAlignment;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.s;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.u;
import in.swiggy.android.widget.dish.compose.v;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static final void a(int i2, androidx.compose.runtime.m mVar, q qVar, Function0 function0, boolean z) {
        int i3;
        i0 i0Var;
        Object gridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1;
        com.airbnb.lottie.j jVar;
        View view;
        int i4;
        com.airbnb.lottie.compose.f fVar;
        h1 h1Var;
        h1 h1Var2;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1895789411);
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
        int i5 = i3;
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            View view2 = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_like_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_unlike_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
            com.airbnb.lottie.j value = z ? lVarG.getValue() : lVarG2.getValue();
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            h1 h1Var3 = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            }
            h1 h1Var4 = (h1) objU2;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, z ? in.swiggy.dls.componentkit.l.dls_ck_added_as_favourite_description : in.swiggy.dls.componentkit.l.dls_ck_favorite_button_description);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, z ? in.swiggy.dls.componentkit.l.dls_ck_remove_from_favorites_action : in.swiggy.dls.componentkit.l.dls_ck_add_as_favourite_action);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = i0Var2.i(value) | i0Var2.g(fVarB);
            int i6 = i5 & 14;
            boolean z2 = zI | (i6 == 4);
            Object objU3 = i0Var2.U();
            if (z2 || objU3 == w0Var) {
                jVar = value;
                view = view2;
                i4 = i6;
                gridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1 = new GridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1(jVar, fVarB, z, h1Var3, h1Var4, null);
                fVar = fVarB;
                h1Var = h1Var3;
                h1Var2 = h1Var4;
                i0Var2.t0(gridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1);
            } else {
                view = view2;
                gridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1 = objU3;
                h1Var2 = h1Var4;
                i4 = i6;
                fVar = fVarB;
                h1Var = h1Var3;
                jVar = value;
            }
            androidx.compose.runtime.j.i(jVar, boolValueOf, (Function2) gridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1, i0Var2);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            com.airbnb.lottie.j value2 = lVarG.getValue();
            com.airbnb.lottie.j value3 = lVarG2.getValue();
            Boolean bool = (Boolean) h1Var.getValue();
            bool.booleanValue();
            Object[] objArr = {boolValueOf2, value2, value3, bool};
            boolean zG = (i4 == 4) | i0Var2.g(lVarG) | i0Var2.g(lVarG2) | i0Var2.g(fVar);
            Object objU4 = i0Var2.U();
            if (zG || objU4 == w0Var) {
                objU4 = new GridRestaurantCollectionItemRendererKt$FavoriteIcon$2$1(z, h1Var, h1Var2, lVarG, lVarG2, fVar, null);
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU4, i0Var2);
            com.airbnb.lottie.j jVarF = fVar.f();
            boolean zG2 = i0Var2.g(fVar);
            Object objU5 = i0Var2.U();
            if (zG2 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.compose.search.cart.b(fVar, 6);
                i0Var2.t0(objU5);
            }
            Function0 function1 = (Function0) objU5;
            boolean zG3 = i0Var2.g(strA);
            Object objU6 = i0Var2.U();
            if (zG3 || objU6 == w0Var) {
                objU6 = new in.swiggy.android.header_widget.c(strA, 19);
                i0Var2.t0(objU6);
            }
            q qVarB = r.b(qVar, false, (Function1) objU6);
            View view3 = view;
            boolean zI2 = i0Var2.i(view3) | ((i5 & 112) == 32);
            Object objU7 = i0Var2.U();
            if (zI2 || objU7 == w0Var) {
                objU7 = new in.swiggy.address.formV2.ui.buildingPhoto.f(16, view3, function0);
                i0Var2.t0(objU7);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(jVarF, function1, in.swiggy.android.widget.compose.kit.e.f(qVarB, null, strA2, (Function0) objU7), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.selection.g(z, function0, qVar, i2, 2);
        }
    }

    public static final void b(f fVar, q qVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        fVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(395031034);
        int i3 = i2 | (i0Var.i(fVar) ? 4 : 2) | 48 | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "restaurant-collection-item-press", null, i0Var, 3120, 20);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarS = n2.s(nVar, 152.0f);
            boolean zG = i0Var.g(y2VarB);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new defpackage.r(y2VarB, 24);
                i0Var.t0(objU2);
            }
            q qVarI = androidx.compose.foundation.p.i(androidx.compose.ui.graphics.i0.h(qVarS, (Function1) objU2), lVar, null, false, null, null, function0, 28);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            q qVarO = androidx.compose.foundation.layout.k.o(qVarI, 8.0f, 8.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            c(fVar, function1, null, i0Var, ((i3 >> 6) & 112) | (i3 & 14) | 8);
            e eVar = fVar.f72870g;
            d0 d0Var = fVar.f72868e;
            e0 e0Var = fVar.f72866c;
            String str = e0Var.f81862a;
            in.swiggy.android.dls.onelabel.f fVar2 = eVar.f72863a;
            if (fVar2 == null) {
                i0Var.j0(1015751644);
            } else {
                i0Var.j0(1015751645);
                com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(1752614414, new j0(fVar2, 4), i0Var), i0Var, 54);
            }
            i0Var.s(false);
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 8.0f));
            x.g(fVar.f72865a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0 i0Var2 = i0Var;
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar3, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
            in.swiggy.android.nux.fragments.b.i(new p(str == null ? "" : str, e0Var.f81863c, e0Var.f81864d, 24), null, i0Var2, 0);
            String str2 = (str == null || str.length() == 0) ? null : str;
            if (str2 == null) {
                i0Var2.j0(-2033297305);
            } else {
                i0Var2.j0(-2033297304);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                TextColor textColor = e0Var.b;
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                x.g(str2, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var2, 48, 0, 8176);
                x.g(" • ", textStyleV2, e0Var.b, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 54, 0, 8184);
                i0Var2 = i0Var2;
            }
            i0Var2.s(false);
            d(fVar.f72867d, d0Var.f81860c, null, i0Var2, 0);
            Icon icon = d0Var.f81859a;
            if (icon == null) {
                i0Var2.j0(-2032620110);
            } else {
                i0Var2.j0(-2032620109);
                IconColor iconColor = d0Var.b;
                if (iconColor == null) {
                    i0Var2.j0(-808129098);
                } else {
                    i0Var2.j0(-808129097);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(icon.getResId(), i0Var2, 0);
                    long jT = com.facebook.appevents.ml.g.T(iconColor, i0Var2);
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
                    k1.b(cVarA0, null, androidx.compose.foundation.layout.k.o(nVar, 2.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), jT, i0Var2, 56, 0);
                }
                i0Var2.s(false);
            }
            i0Var2.s(false);
            i0Var2.s(true);
            String str3 = fVar.b;
            String str4 = str3 == null ? "" : str3;
            TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            i0 i0Var3 = i0Var2;
            x.g(str4, textStyleV3, textColor2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
            i0Var = i0Var3;
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(fVar, qVar2, function0, function1, i2, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public static final void c(f fVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q qVar2;
        ?? r12;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1873042683);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? i0Var.g(fVar) : i0Var.i(fVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, 136.0f), 164.0f), androidx.compose.foundation.shape.g.b(16.0f));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            String str = fVar.f72869f;
            e eVar = fVar.f72870g;
            in.swiggy.android.dls.imageloading.a aVar = fVar.f72871h;
            String str2 = fVar.f72865a;
            k0 k0Var = n2.f3607c;
            i0Var.j0(1866375751);
            b0 b0Var = (b0) i0Var.k(c0.f44682a);
            i0Var.s(false);
            in.swiggy.android.dls.compose.imagecard.g.b(str, aVar, k0Var, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0), str2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 4480, 16352);
            boolean z = fVar.f72872i;
            w wVar = w.f3660a;
            if (z) {
                i0Var.j0(-1434309677);
                r12 = 0;
                q qVarC = androidx.compose.ui.draw.n.c(n2.o(nVar, 80.0f), com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_fav_overlay, i0Var, 0), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6880c;
                androidx.compose.foundation.layout.r.a(wVar.a(qVarC, gVar), i0Var, 0);
                a(i4 & 112, i0Var, n1.g(n2.o(wVar.a(nVar, gVar), 48.0f), 4.0f, -4.0f), function0, fVar.f72873j);
            } else {
                r12 = 0;
                i0Var.j0(-1444891465);
            }
            i0Var.s(r12);
            androidx.camera.core.c.c(eVar.b, eVar.f72864c.booleanValue(), wVar.a(nVar, androidx.compose.ui.b.f6884g), i0Var, r12);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(fVar, function0, qVar2, i2, 25);
        }
    }

    public static final void d(u uVar, TextColor textColor, q qVar, androidx.compose.runtime.m mVar, int i2) {
        Object obj;
        float f2;
        i0 i0Var;
        byte b;
        androidx.compose.ui.n nVar;
        boolean z;
        textColor.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1713570908);
        int i3 = i2 | (i0Var2.g(uVar) ? 4 : 2) | (i0Var2.e(textColor.ordinal()) ? 32 : 16) | 384;
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = uVar instanceof in.swiggy.android.dls.t;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z2) {
                i0Var2.j0(-990203507);
                x.g(((in.swiggy.android.dls.t) uVar).f45197a, TextStyleV2.BODY2_NEUTRAL_BOLD, textColor, nVar2, 1, null, 2, false, null, false, null, null, null, i0Var2, ((i3 << 3) & 896) | 1600560, 0, 8096);
                nVar = nVar2;
                i0Var2.s(false);
            } else {
                if (!(uVar instanceof s)) {
                    throw defpackage.w.y(1769172712, i0Var2, false);
                }
                i0Var2.j0(1769183308);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, nVar2);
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
                s sVar = (s) uVar;
                Drawable drawable = sVar.b;
                IconAlignment iconAlignment = sVar.f45188c;
                if (iconAlignment == IconAlignment.Start) {
                    i0Var2.j0(-732487613);
                    androidx.compose.ui.graphics.i iVar = new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7));
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    f2 = 4.0f;
                    i0Var = i0Var2;
                    b = -741444319;
                    k1.a(iVar, null, wVar.B(), i0Var, 48, 4);
                    com.swiggy.gandalf.widgets.v2.h.v(nVar2, 4.0f, i0Var, false);
                } else {
                    f2 = 4.0f;
                    i0Var = i0Var2;
                    b = -741444319;
                    i0Var.j0(-741444319);
                    i0Var.s(false);
                }
                i0Var2 = i0Var;
                float f3 = f2;
                x.g(sVar.f45187a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, nVar2, 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                nVar = nVar2;
                if (iconAlignment == IconAlignment.End) {
                    x0.t(i0Var2, -731824957, nVar, f3, i0Var2);
                    z = false;
                    androidx.compose.ui.graphics.i iVar2 = new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7));
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    k1.a(iVar2, null, wVar2.B(), i0Var2, 48, 4);
                } else {
                    z = false;
                    i0Var2.j0(-741444319);
                }
                i0Var2.s(z);
                i0Var2.s(true);
                i0Var2.s(z);
            }
            obj = nVar;
        } else {
            i0Var2.c0();
            obj = qVar;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(uVar, textColor, obj, i2, 19);
        }
    }
}
