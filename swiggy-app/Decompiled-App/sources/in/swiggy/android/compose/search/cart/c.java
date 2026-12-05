package in.swiggy.android.compose.search.cart;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.i0;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f36023a = new c();

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) {
        Object objA1 = ((i0) vVar).a1(new SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1(2, null), dVar);
        return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
    }
}
