package androidx.compose.animation.core;

import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f2508a = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
    public static final x0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x0 f2509c;

    static {
        androidx.compose.ui.geometry.c cVar = k2.f2589a;
        b = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(0.4f), 3);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        f2509c = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 3);
    }

    public static final y2 a(float f2, i iVar, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            iVar = b;
        }
        i iVar2 = iVar;
        if ((i3 & 4) != 0) {
            str = "DpAnimation";
        }
        return d(new androidx.compose.ui.unit.g(f2), c.f2490k, iVar2, null, str, null, mVar, ((i2 << 3) & 896) | ((i2 << 6) & 57344), 8);
    }

    public static final y2 b(float f2, i iVar, String str, Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        i iVar2;
        int i4 = i3 & 2;
        x0 x0Var = f2508a;
        if (i4 != 0) {
            iVar = x0Var;
        }
        if ((i3 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        Function1 function2 = (i3 & 16) != 0 ? null : function1;
        if (iVar == x0Var) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(1144115775);
            boolean z = (((i2 & 896) ^ 384) > 256 && i0Var.d(0.01f)) || (i2 & 384) == 256;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.valueOf(0.01f), 3);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            iVar2 = (x0) objU;
        } else {
            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
            i0Var2.j0(1144225701);
            i0Var2.s(false);
            iVar2 = iVar;
        }
        int i5 = i2 << 3;
        return d(Float.valueOf(f2), c.f2488i, iVar2, null, str2, function2, mVar, (i2 & 14) | (57344 & i5) | (i5 & 458752), 0);
    }

    public static final y2 c(int i2, w1 w1Var, String str, androidx.compose.runtime.m mVar, int i3, int i4) {
        i iVar = w1Var;
        if ((i4 & 2) != 0) {
            iVar = f2509c;
        }
        i iVar2 = iVar;
        if ((i4 & 4) != 0) {
            str = "IntAnimation";
        }
        return d(Integer.valueOf(i2), c.f2489j, iVar2, null, str, null, mVar, ((i3 << 3) & 896) | ((i3 << 6) & 57344), 8);
    }

    public static final y2 d(Object obj, x1 x1Var, i iVar, Float f2, String str, Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        kotlinx.coroutines.channels.e eVar;
        b bVar;
        Float f3 = (i3 & 8) != 0 ? null : f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = androidx.compose.runtime.t.p(null);
            i0Var.t0(objU);
        }
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new b(obj, x1Var, f3);
            i0Var.t0(objU2);
        }
        b bVar2 = (b) objU2;
        androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var);
        if (f3 != null && (iVar instanceof x0)) {
            x0 x0Var = (x0) iVar;
            if (!Intrinsics.e(x0Var.f2694c, f3)) {
                iVar = new x0(x0Var.f2693a, x0Var.b, f3);
            }
        }
        androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w(iVar, i0Var);
        Object objU3 = i0Var.U();
        if (objU3 == w0Var) {
            objU3 = kotlinx.coroutines.channels.l.a(-1, 6, null);
            i0Var.t0(objU3);
        }
        kotlinx.coroutines.channels.e eVar2 = (kotlinx.coroutines.channels.e) objU3;
        int i4 = 0;
        boolean zI = i0Var.i(eVar2) | ((((i2 & 14) ^ 6) > 4 && i0Var.i(obj)) || (i2 & 6) == 4);
        Object objU4 = i0Var.U();
        if (zI || objU4 == w0Var) {
            objU4 = new d(i4, eVar2, obj);
            i0Var.t0(objU4);
        }
        androidx.compose.runtime.j.k((Function0) objU4, i0Var);
        boolean zI2 = i0Var.i(eVar2) | i0Var.i(bVar2) | i0Var.g(h1VarW2) | i0Var.g(h1VarW);
        Object objU5 = i0Var.U();
        if (zI2 || objU5 == w0Var) {
            eVar = eVar2;
            bVar = bVar2;
            AnimateAsStateKt$animateValueAsState$3$1 animateAsStateKt$animateValueAsState$3$1 = new AnimateAsStateKt$animateValueAsState$3$1(eVar, bVar, h1VarW2, h1VarW, null);
            i0Var.t0(animateAsStateKt$animateValueAsState$3$1);
            objU5 = animateAsStateKt$animateValueAsState$3$1;
        } else {
            eVar = eVar2;
            bVar = bVar2;
        }
        androidx.compose.runtime.j.g(i0Var, eVar, (Function2) objU5);
        y2 y2Var = (y2) h1Var.getValue();
        return y2Var == null ? bVar.f2472c : y2Var;
    }
}
