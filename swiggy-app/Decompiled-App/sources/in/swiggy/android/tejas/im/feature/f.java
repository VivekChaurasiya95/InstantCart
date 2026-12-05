package in.swiggy.android.tejas.im.feature;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements kotlinx.coroutines.flow.g {
    final /* synthetic */ kotlinx.coroutines.flow.g $this_unsafeTransform$inlined;

    public f(kotlinx.coroutines.flow.g gVar) {
        this.$this_unsafeTransform$inlined = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        Object objCollect = this.$this_unsafeTransform$inlined.collect(new e(hVar), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }
}
