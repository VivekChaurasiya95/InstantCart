package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37070a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ k(int i2, h1 h1Var) {
        this.f37070a = i2;
        this.b = h1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f37070a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Object objE = k1.e(vVar, null, new androidx.compose.foundation.text.n(15, h1Var), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            default:
                Object objE2 = k1.e(vVar, null, new androidx.compose.foundation.text.n(16, h1Var), dVar, 7);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
        }
    }
}
