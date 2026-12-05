package in.swiggy.android.widget.grid.dinersone.restaurant.compose;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.airbnb.lottie.compose.c;
import com.airbnb.lottie.compose.f;
import com.airbnb.lottie.compose.l;
import com.airbnb.lottie.j;
import in.swiggy.android.dls.o;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final void a(boolean z, q qVar, m mVar, int i2) {
        i0 i0Var;
        int i3;
        Object dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1;
        int i4;
        f fVar;
        j jVar;
        Object dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1;
        boolean z2 = z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(617129003);
        int i5 = (i0Var2.h(z2) ? 4 : 2) | i2;
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            l lVarG = c.g(new com.airbnb.lottie.compose.q(o.imagecard_like_animation), null, i0Var2, 0, 62);
            l lVarG2 = c.g(new com.airbnb.lottie.compose.q(o.imagecard_unlike_animation), null, i0Var2, 0, 62);
            f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
            j value = z2 ? lVarG.getValue() : lVarG2.getValue();
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            Boolean boolValueOf = Boolean.valueOf(z2);
            int i6 = i5 & 14;
            boolean zI = i0Var2.i(value) | i0Var2.g(fVarB) | (i6 == 4);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                i4 = i6;
                fVar = fVarB;
                jVar = value;
                dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1 = new DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1(jVar, fVar, z2, h1Var, h1Var2, null);
                i0Var2.t0(dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1);
            } else {
                i4 = i6;
                dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1 = objU3;
                jVar = value;
                fVar = fVarB;
            }
            androidx.compose.runtime.j.i(jVar, boolValueOf, (Function2) dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1, i0Var2);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            j value2 = lVarG.getValue();
            j value3 = lVarG2.getValue();
            Boolean bool = (Boolean) h1Var.getValue();
            bool.booleanValue();
            Object[] objArr = {boolValueOf2, value2, value3, bool};
            boolean zG = i0Var2.g(lVarG) | (i4 == 4) | i0Var2.g(lVarG2) | i0Var2.g(fVar);
            Object objU4 = i0Var2.U();
            if (zG || objU4 == w0Var) {
                z2 = z;
                f fVar2 = fVar;
                dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1 = new DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1(z2, h1Var, h1Var2, lVarG, lVarG2, fVar2, null);
                fVar = fVar2;
                i0Var2.t0(dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1);
            } else {
                dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1 = objU4;
                z2 = z;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) dinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1, i0Var2);
            j jVarF = fVar.f();
            boolean zG2 = i0Var2.g(fVar);
            Object objU5 = i0Var2.U();
            if (zG2 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.compose.search.cart.b(fVar, 3);
                i0Var2.t0(objU5);
            }
            Function0 function0 = (Function0) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU6;
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var) {
                objU7 = new in.swiggy.android.widget.dish.compose.kit.q(7);
                i0Var2.t0(objU7);
            }
            i0Var = i0Var2;
            i3 = 1;
            c.c(jVarF, function0, p.i(qVar, lVar, null, false, null, null, (Function0) objU7, 28), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
        } else {
            i0Var = i0Var2;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.loading.c(z2, qVar, i2, i3);
        }
    }

    public static final void b(RatingAssetBracket ratingAssetBracket, q qVar, float f2, m mVar, int i2) {
        ratingAssetBracket.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-586812902);
        int i3 = (i0Var.e(ratingAssetBracket.ordinal()) ? 4 : 2) | i2 | 432;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            qVar = n.b;
            f2 = 12.0f;
            q qVarD = p.d(androidx.compose.ui.draw.n.a(n2.o(qVar, 12.0f), g.f4514a), in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracket, i0Var), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.instamart_widgets.di.b.H(ratingAssetBracket), i0Var, 0), null, androidx.compose.foundation.layout.k.j(qVar, in.swiggy.android.instamart_widgets.di.b.J(ratingAssetBracket)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        float f3 = f2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(ratingAssetBracket, qVar2, f3, i2, 8);
        }
    }
}
