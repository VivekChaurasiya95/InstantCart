package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class x implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text.i0 f5233a;

    public x(androidx.compose.foundation.text.i0 i0Var) {
        this.f5233a = i0Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) {
        Object objA1 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new SelectionGesturesKt$updateSelectionTouchMode$1$1(this.f5233a, null), dVar);
        return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
    }
}
