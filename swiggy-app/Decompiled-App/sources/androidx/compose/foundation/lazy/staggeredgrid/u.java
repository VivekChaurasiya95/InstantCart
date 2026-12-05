package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.g1;
import androidx.compose.runtime.s2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f4240a;

    public u(w wVar) {
        this.f4240a = wVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float g() {
        w wVar = this.f4240a;
        return (((s2) ((androidx.compose.runtime.g1) wVar.f4245c.f4236e)).i() * 500) + ((s2) ((androidx.compose.runtime.g1) wVar.f4245c.f4237f)).i();
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int h() {
        w wVar = this.f4240a;
        return wVar.g().q + wVar.g().r;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float i() {
        w wVar = this.f4240a;
        int i2 = ((s2) ((androidx.compose.runtime.g1) wVar.f4245c.f4236e)).i();
        int i3 = ((s2) ((androidx.compose.runtime.g1) wVar.f4245c.f4237f)).i();
        return wVar.d() ? (i2 * 500) + i3 + 100.0f : (i2 * 500) + i3;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final Object j(int i2, kotlin.coroutines.d dVar) {
        androidx.work.impl.model.e eVar = w.x;
        w wVar = this.f4240a;
        wVar.getClass();
        Object objC = wVar.c(MutatePriority.Default, new LazyStaggeredGridState$scrollToItem$2(wVar, i2, null), dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objC != coroutineSingletons) {
            objC = Unit.f87273a;
        }
        return objC == coroutineSingletons ? objC : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final androidx.compose.ui.semantics.d k() {
        return new androidx.compose.ui.semantics.d(-1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int l() {
        w wVar = this.f4240a;
        return (int) (wVar.g().u == Orientation.Vertical ? wVar.g().n & 4294967295L : wVar.g().n >> 32);
    }
}
