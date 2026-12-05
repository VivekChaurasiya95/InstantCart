package in.swiggy.android.tejas.feature.crosspollination.usecase;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements g {
    final /* synthetic */ g $this_unsafeTransform$inlined;

    public b(f0 f0Var) {
        this.$this_unsafeTransform$inlined = f0Var;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, d dVar) {
        Object objCollect = this.$this_unsafeTransform$inlined.collect(new a(hVar), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }
}
