package in.swiggy.android.header_widget.ui;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f51858a = new androidx.compose.animation.core.s(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);

    public static final void a(in.swiggy.android.header_widget.data.b bVar, Function1 function1, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Object objB;
        w0 w0Var;
        boolean z;
        String str = bVar.f51807a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2072844190);
        int i3 = (i2 & 6) == 0 ? (i0Var.i(bVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            str.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            List<DynamicInfoV2> list = bVar.f51808c;
            list.getClass();
            boolean zG = i0Var.g(list);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var2) {
                if (list.isEmpty()) {
                    objB = p0.c();
                } else {
                    MapBuilder mapBuilder = new MapBuilder();
                    for (DynamicInfoV2 dynamicInfoV2 : list) {
                        DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
                        if (dynamicValue instanceof DynamicValue.Value) {
                            mapBuilder.put(dynamicInfoV2.getKey(), ((DynamicValue.Value) dynamicValue).getValue());
                        }
                    }
                    objB = mapBuilder.b();
                }
                objU = objB;
                i0Var.t0(objU);
            }
            Map map = (Map) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Unit unit = Unit.f87273a;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var2) {
                objU3 = new GlobalPMMStoryViewKt$GlobalPMMStoryView$3$1(h1Var, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU3);
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) h1Var.getValue()).booleanValue() ? 1.0f : 0.88f, androidx.compose.animation.core.c.i(320, 0, f51858a, 2), "lottieScaleIn", null, i0Var, 3120, 20);
            int i4 = i3 & 112;
            boolean zI = i0Var.i(bVar) | (i4 == 32) | i0Var.g(lVarG);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var2) {
                objU4 = new GlobalPMMStoryViewKt$GlobalPMMStoryView$4$1(bVar, function1, lVarG, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU4);
            boolean z2 = (i3 & 896) == 256;
            Object objU5 = i0Var.U();
            if (z2 || objU5 == w0Var2) {
                objU5 = new o(function0, 1);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.p.k(qVar, false, null, null, null, (Function0) objU5, 15), 1.0f), 40.0f);
            boolean zG2 = i0Var.g(y2VarB);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var2) {
                objU6 = new m(y2VarB, 5);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarG, (Function1) objU6);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarH);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (StringsKt.T(bVar.b)) {
                w0Var = w0Var2;
                z = false;
                i0Var.j0(-1317519042);
            } else {
                i0Var.j0(-1313912316);
                w0Var = w0Var2;
                z = false;
                coil.compose.l.a(bVar.b, null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1573296, 952);
                i0Var = i0Var;
            }
            i0Var.s(z);
            com.airbnb.lottie.j value = lVarG.getValue();
            boolean z3 = i4 == 32 ? true : z;
            Object objU7 = i0Var.U();
            if (z3 || objU7 == w0Var) {
                objU7 = new o(function1, 2);
                i0Var.t0(objU7);
            }
            in.swiggy.android.nux.loginlimit.h.b(value, map, (Function0) objU7, n2.f3607c, i0Var, 3072);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 25, bVar, function1, function0, qVar);
        }
    }
}
