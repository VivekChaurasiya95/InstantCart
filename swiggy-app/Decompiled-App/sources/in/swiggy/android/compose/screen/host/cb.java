package in.swiggy.android.compose.screen.host;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class cb implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f34749a = new cb();

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) {
        Object objA1 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new MenuComposeScreenKt$MenuComposeScreen$7$14$10$1$1(2, null), dVar);
        return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
    }
}
