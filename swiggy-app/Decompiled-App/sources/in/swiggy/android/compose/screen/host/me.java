package in.swiggy.android.compose.screen.host;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class me implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35270a;
    public final /* synthetic */ Object b;

    public /* synthetic */ me(Object obj, int i2) {
        this.f35270a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) {
        int i2 = this.f35270a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Object objA1 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new MenuPreSearchContentKt$MenuPreSearchBody$1$1$1((androidx.compose.ui.platform.f2) obj, null), dVar);
                return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
            case 1:
                Object objA2 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new MenuSearchUiKt$MenuSearchLoadingContent$2$1$1((androidx.compose.ui.platform.f2) obj, null), dVar);
                return objA2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA2 : Unit.f87273a;
            case 2:
                Object objA3 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new MenuSearchUiKt$MenuSearchResultList$4$1$1$1$1((androidx.compose.ui.platform.f2) obj, null), dVar);
                return objA3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA3 : Unit.f87273a;
            default:
                Object objA4 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new MenuComposeScreenKt$MenuComposeScreen$7$13$1$1((Function0) obj, null), dVar);
                return objA4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA4 : Unit.f87273a;
        }
    }
}
