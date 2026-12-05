package androidx.compose.material;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5488a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ c2(int i2, Function0 function0) {
        this.f5488a = i2;
        this.b = function0;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        switch (this.f5488a) {
            case 0:
                Object objE = androidx.compose.foundation.gestures.k1.e(vVar, null, new b2(0, this.b), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            case 1:
                Object objE2 = androidx.compose.foundation.gestures.k1.e(vVar, null, new b2(19, this.b), dVar, 7);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
            default:
                Object objE3 = androidx.compose.foundation.gestures.k1.e(vVar, null, new b2(23, this.b), dVar, 7);
                return objE3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE3 : Unit.f87273a;
        }
    }
}
