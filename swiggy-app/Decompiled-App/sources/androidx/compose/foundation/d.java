package androidx.compose.foundation;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f3014a;

    public d(e eVar) {
        this.f3014a = eVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) {
        Object objF = androidx.compose.foundation.gestures.d0.f(vVar, new AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1(this.f3014a, null), dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }
}
