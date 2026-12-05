package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.f0;
import androidx.compose.runtime.i0;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f3892a;

    static {
        f0 f0Var = new f0(1);
        EmptyList emptyList = EmptyList.f87280a;
        Orientation orientation = Orientation.Vertical;
        f3892a = new p(null, 0, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, kotlinx.coroutines.n.a(EmptyCoroutineContext.f87364a), com.bumptech.glide.d.a(), 0, new o(2), new o(3), emptyList, 0, 0, 0, orientation, 0, 0);
    }

    public static final y a(androidx.compose.runtime.m mVar) {
        Object[] objArr = new Object[0];
        androidx.work.impl.model.e eVar = y.w;
        boolean zE = ((i0) mVar).e(0) | ((i0) mVar).e(0);
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        if (zE || objU == androidx.compose.runtime.l.f6605a) {
            objU = new androidx.activity.compose.b(10);
            i0Var.t0(objU);
        }
        return (y) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU, i0Var, 0);
    }
}
