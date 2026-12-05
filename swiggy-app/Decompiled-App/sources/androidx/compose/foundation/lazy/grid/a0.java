package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.g1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f3788a;

    public a0(y yVar) {
        this.f3788a = yVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float g() {
        y yVar = this.f3788a;
        return (yVar.f3882d.a() * 500) + yVar.f3882d.b();
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int h() {
        y yVar = this.f3788a;
        return (-yVar.h().n) + yVar.h().r;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float i() {
        y yVar = this.f3788a;
        int iA = yVar.f3882d.a();
        int iB = yVar.f3882d.b();
        return yVar.d() ? (iA * 500) + iB + 100.0f : (iA * 500) + iB;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final Object j(int i2, kotlin.coroutines.d dVar) {
        androidx.work.impl.model.e eVar = y.w;
        Object objJ = this.f3788a.j(i2, 0, (ContinuationImpl) dVar);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final androidx.compose.ui.semantics.d k() {
        return new androidx.compose.ui.semantics.d(-1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int l() {
        y yVar = this.f3788a;
        return (int) (yVar.h().q == Orientation.Vertical ? yVar.h().e() & 4294967295L : yVar.h().e() >> 32);
    }
}
