package androidx.compose.animation;

import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.x0 f2822a = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);

    public static final y2 a(long j2, androidx.compose.animation.core.w1 w1Var, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.animation.core.i iVar = w1Var;
        if ((i3 & 2) != 0) {
            iVar = f2822a;
        }
        androidx.compose.animation.core.i iVar2 = iVar;
        if ((i3 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        boolean zG = i0Var.g(androidx.compose.ui.graphics.a0.g(j2));
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            Function1 function1 = u.f2840a;
            objU = (androidx.compose.animation.core.x1) ColorVectorConverterKt$ColorToVector$1.b.invoke(androidx.compose.ui.graphics.a0.g(j2));
            i0Var.t0(objU);
        }
        return androidx.compose.animation.core.e.d(new androidx.compose.ui.graphics.a0(j2), (androidx.compose.animation.core.x1) objU, iVar2, null, str2, null, i0Var, ((i2 << 3) & 896) | ((i2 << 6) & 57344), 8);
    }
}
