package in.swiggy.android.tejas.feature.user;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements kotlinx.coroutines.flow.g {
    final /* synthetic */ kotlinx.coroutines.flow.g $this_unsafeTransform$inlined;

    public q(kotlinx.coroutines.flow.g gVar) {
        this.$this_unsafeTransform$inlined = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        Object objCollect = this.$this_unsafeTransform$inlined.collect(new p(hVar), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }
}
