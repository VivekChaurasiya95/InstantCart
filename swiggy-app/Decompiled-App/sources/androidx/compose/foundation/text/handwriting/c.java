package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.gestures.d0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class c implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4741a;

    public c(d dVar) {
        this.f4741a = dVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) {
        Object objF = d0.f(vVar, new StylusHandwritingNode$suspendingPointerInputModifierNode$1$1(this.f4741a, null), dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }
}
