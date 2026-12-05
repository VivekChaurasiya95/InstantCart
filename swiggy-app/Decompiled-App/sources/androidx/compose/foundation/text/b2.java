package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class b2 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f4573a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f4574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f4575d;

    public b2(kotlinx.coroutines.d0 d0Var, androidx.compose.runtime.h1 h1Var, androidx.compose.foundation.interaction.l lVar, androidx.compose.runtime.h1 h1Var2) {
        this.f4573a = d0Var;
        this.b = h1Var;
        this.f4574c = lVar;
        this.f4575d = h1Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objD = androidx.compose.foundation.gestures.k1.d(vVar, new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1(this.f4573a, this.b, this.f4574c, null), new n(2, this.f4575d), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
