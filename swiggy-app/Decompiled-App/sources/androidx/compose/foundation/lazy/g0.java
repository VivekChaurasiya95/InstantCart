package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f3775a = new u(null, 0, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new f0(0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, kotlinx.coroutines.n.a(EmptyCoroutineContext.f87364a), com.bumptech.glide.d.a(), androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15), EmptyList.f87280a, 0, 0, 0, Orientation.Vertical, 0, 0);

    public static final d0 a(int i2, int i3, androidx.compose.runtime.m mVar, int i4) {
        int i5 = 0;
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        Object[] objArr = new Object[0];
        androidx.work.impl.model.e eVar = d0.y;
        boolean zE = ((androidx.compose.runtime.i0) mVar).e(i2) | ((androidx.compose.runtime.i0) mVar).e(i3);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (zE || objU == androidx.compose.runtime.l.f6605a) {
            objU = new e0(i2, i3, i5);
            i0Var.t0(objU);
        }
        return (d0) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU, i0Var, 0);
    }
}
