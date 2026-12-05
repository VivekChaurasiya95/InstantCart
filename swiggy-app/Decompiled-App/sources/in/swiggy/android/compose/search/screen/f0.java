package in.swiggy.android.compose.search.screen;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.i0;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37330a = 0;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37331c;

    public f0(g gVar, Function0 function0) {
        this.f37331c = gVar;
        this.b = function0;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f37330a;
        Object obj = this.f37331c;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                Object objA1 = ((i0) vVar).a1(new SearchTopBarKt$observeHeaderOutsideRelease$2$1((g) obj, function0, null), dVar);
                return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
            default:
                Object objE = k1.e(vVar, null, new in.swiggy.android.accounts.components.ui.screen.h(function0, (Function0) obj, 1), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
        }
    }

    public f0(Function0 function0, Function0 function1) {
        this.b = function0;
        this.f37331c = function1;
    }
}
