package in.swiggy.android.overlays.utils;

import android.animation.ValueAnimator;
import androidx.appcompat.widget.c;
import in.swiggy.android.mndutils.litemode.d;
import in.swiggy.android.overlays.network.g;
import in.swiggy.android.overlays.network.h;
import in.swiggy.android.overlays.network.i;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final Object a(ValueAnimator valueAnimator, ContinuationImpl continuationImpl) {
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(continuationImpl));
        mVar.t();
        mVar.v(new d(valueAnimator, 1));
        valueAnimator.addListener(new c(mVar, 18));
        Object objS = mVar.s();
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f87273a;
    }

    public static CroutonSource b(h hVar) {
        i iVar;
        hVar.getClass();
        if (!(hVar instanceof g) || (iVar = ((g) hVar).b) == null) {
            return null;
        }
        return iVar.f61433a;
    }

    public static Object c(h hVar, ContinuationImpl continuationImpl) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new OverlayCroutonUtil$getTrackingCroutons$2(hVar, null), continuationImpl);
    }
}
