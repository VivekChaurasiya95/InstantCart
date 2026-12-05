package in.swiggy.android.search.navigation.tabs.compose;

import androidx.compose.foundation.gestures.d0;
import androidx.compose.foundation.gestures.k1;
import androidx.compose.material.b2;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63431a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f63431a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f63431a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Object objF = d0.f(vVar, new SimpleSearchNavigationTabsKt$SimpleSearchNavigationTabsContent$2$1$2$1$1((h1) obj, null), dVar);
                return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
            default:
                Object objE = k1.e(vVar, null, new b2(17, (Function0) obj), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
        }
    }
}
