package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.foundation.text.q1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5213a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s0(Object obj, int i2) {
        this.f5213a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        switch (this.f5213a) {
            case 0:
                Object objB = androidx.compose.foundation.text.d1.b(vVar, (q1) this.b, dVar);
                return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
            case 1:
                Object objE = k1.e(vVar, null, new coil3.disk.a((ObservableInt) this.b, 17), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            default:
                Object objE2 = k1.e(vVar, null, new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.a((androidx.compose.ui.focus.j) this.b, 5), dVar, 7);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
        }
    }
}
