package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements PointerInputEventHandler {
    public static final o b = new o(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f44153c = new o(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44154a;

    public /* synthetic */ o(int i2) {
        this.f44154a = i2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) {
        switch (this.f44154a) {
            case 0:
                Object objF = androidx.compose.foundation.gestures.d0.f(vVar, new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$1$1$1(2, null), dVar);
                return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
            default:
                Object objF2 = androidx.compose.foundation.gestures.d0.f(vVar, new AddItemButtonV2Kt$AddItemButtonV2Impl$1$1$1(2, null), dVar);
                return objF2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objF2 : Unit.f87273a;
        }
    }
}
