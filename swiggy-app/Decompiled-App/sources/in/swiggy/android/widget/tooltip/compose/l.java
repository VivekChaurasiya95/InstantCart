package in.swiggy.android.widget.tooltip.compose;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.material.b2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78929a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78930c;

    public /* synthetic */ l(boolean z, Function0 function0, int i2) {
        this.f78929a = i2;
        this.b = z;
        this.f78930c = function0;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) throws Throwable {
        switch (this.f78929a) {
            case 0:
                if (!this.b) {
                    return Unit.f87273a;
                }
                Object objE = k1.e(vVar, null, new b2(29, this.f78930c), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            case 1:
                if (!this.b) {
                    return Unit.f87273a;
                }
                final int i2 = 0;
                final Function0 function0 = this.f78930c;
                Object objE2 = k1.e(vVar, null, new Function1() { // from class: in.swiggy.android.widget.tooltip.compose.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i2) {
                            case 0:
                                function0.invoke();
                                break;
                            default:
                                function0.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, dVar, 7);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
            default:
                if (!this.b) {
                    return Unit.f87273a;
                }
                final int i3 = 1;
                final Function0 function1 = this.f78930c;
                Object objE3 = k1.e(vVar, null, new Function1() { // from class: in.swiggy.android.widget.tooltip.compose.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i3) {
                            case 0:
                                function1.invoke();
                                break;
                            default:
                                function1.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, dVar, 7);
                return objE3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE3 : Unit.f87273a;
        }
    }
}
