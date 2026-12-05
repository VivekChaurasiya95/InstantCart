package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.q2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4805a;
    public final AtomicReference b = new AtomicReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q2 f4806c = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public j(boolean z) {
        this.f4805a = z;
    }

    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        Object objK = kotlinx.coroutines.n.k(new CursorAnimationState$snapToVisibleAndAnimate$2(this, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }
}
