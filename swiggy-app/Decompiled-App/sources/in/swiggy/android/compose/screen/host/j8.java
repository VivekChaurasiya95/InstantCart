package in.swiggy.android.compose.screen.host;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class j8 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f35106a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f35107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f35108d;

    public j8(Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        this.f35106a = function0;
        this.b = function1;
        this.f35107c = function2;
        this.f35108d = function3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objE = androidx.compose.foundation.gestures.k1.e(vVar, new MenuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1(this.f35106a, this.b, null), new g(7, vVar, this.f35107c, this.f35108d), dVar, 3);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }
}
