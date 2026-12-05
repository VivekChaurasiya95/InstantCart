package in.swiggy.android.compose.search.cart;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.airbnb.lottie.compose.l;
import com.airbnb.lottie.compose.r;
import in.swiggy.android.compose.screen.host.le;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final void a(String str, Function0 function0, m mVar, int i2) {
        int i3;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-889090764);
        int i4 = i2 & 6;
        w wVar = w.f3660a;
        if (i4 == 0) {
            i3 = (i0Var.g(wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            h1 h1VarW = t.w(function0, i0Var);
            l lVarG = com.airbnb.lottie.compose.c.g(new r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 958);
            Boolean boolValueOf = Boolean.valueOf(lVarG.d());
            Boolean boolValueOf2 = Boolean.valueOf(fVarA.k());
            Boolean bool = (Boolean) ((w2) fVarA.f14238a).getValue();
            bool.booleanValue();
            boolean zG = i0Var.g(lVarG) | i0Var.g(fVarA) | i0Var.g(h1VarW);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$1$1(lVarG, fVarA, h1VarW, null);
                i0Var.t0(objU);
            }
            j.h(boolValueOf, boolValueOf2, bool, (Function2) objU, i0Var);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.f3607c, "search_cart_animation_overlay");
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = c.f36023a;
                i0Var.t0(objU2);
            }
            androidx.compose.foundation.layout.r.a(f0.a(qVarJ, str, (PointerInputEventHandler) objU2), i0Var, 0);
            com.airbnb.lottie.j value = lVarG.getValue();
            if (value == null) {
                i0Var.j0(161251980);
                i0Var.s(false);
            } else {
                i0Var.j0(161251981);
                q qVarI = n2.i(94.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(z2.k(wVar.a(n.b, androidx.compose.ui.b.f6885h)), 1.0f));
                float fWidth = value.f14299k.width();
                int iHeight = value.f14299k.height();
                if (iHeight < 1) {
                    iHeight = 1;
                }
                q qVarA = androidx.compose.foundation.layout.c.a(fWidth / iHeight, qVarI, false);
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new le(9);
                    i0Var.t0(objU3);
                }
                q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU3), "search_cart_background_animation");
                boolean zG2 = i0Var.g(fVarA);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    objU4 = new b(fVarA, 0);
                    i0Var.t0(objU4);
                }
                com.airbnb.lottie.compose.c.c(value, (Function0) objU4, qVarJ2, false, false, false, false, null, false, null, null, o.f7684g, false, false, null, null, false, i0Var, 0, 48, 129016);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.h(str, function0, i2, 1);
        }
    }
}
