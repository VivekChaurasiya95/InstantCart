package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends y {
    public androidx.compose.material.p J;
    public Orientation K;
    public boolean L;
    public kotlin.jvm.functions.c M;
    public kotlin.jvm.functions.c N;
    public boolean O;

    @Override // androidx.compose.foundation.gestures.y
    public final Object h1(Function2 function2, kotlin.coroutines.d dVar) {
        Object objA = this.J.a(MutatePriority.UserInput, new DraggableNode$drag$2(function2, this, null), dVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.gestures.y
    public final void m1(long j2) {
        if (!this.n || Intrinsics.e(this.M, a0.f3338a)) {
            return;
        }
        kotlinx.coroutines.n.w(O0(), null, CoroutineStart.UNDISPATCHED, new DraggableNode$onDragStarted$1(this, j2, null), 1);
    }

    @Override // androidx.compose.foundation.gestures.y
    public final void n1(t tVar) {
        if (!this.n || Intrinsics.e(this.N, a0.b)) {
            return;
        }
        kotlinx.coroutines.n.w(O0(), null, CoroutineStart.UNDISPATCHED, new DraggableNode$onDragStopped$1(this, tVar, null), 1);
    }

    @Override // androidx.compose.foundation.gestures.y
    public final boolean s1() {
        return this.L;
    }
}
