package in.swiggy.android.compose.search.screen;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.material.b2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.i0;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37288a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ b0(int i2, Function0 function0) {
        this.f37288a = i2;
        this.b = function0;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f37288a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                Object objA1 = ((i0) vVar).a1(new SearchScreenKt$observePointerRelease$1$1(function0, null), dVar);
                return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
            default:
                Object objE = k1.e(vVar, null, new b2(5, function0), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
        }
    }
}
