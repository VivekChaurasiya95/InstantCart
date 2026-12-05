package in.swiggy.android.widget.rig.compose;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77871a;
    public final /* synthetic */ androidx.compose.ui.focus.j b;

    public /* synthetic */ m(androidx.compose.ui.focus.j jVar, int i2) {
        this.f77871a = i2;
        this.b = jVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f77871a;
        androidx.compose.ui.focus.j jVar = this.b;
        switch (i2) {
            case 0:
                Object objE = k1.e(vVar, new RigBaseRendererKt$DishRail$2$1$1(jVar, null), null, dVar, 11);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            case 1:
                Object objE2 = k1.e(vVar, new RigOptimisedRendererKt$OptimisedDishRail$4$1$1(jVar, null), null, dVar, 11);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
            case 2:
                Object objE3 = k1.e(vVar, new RigThumbnailRendererKt$ThumbnailDishRail$4$1$1(jVar, null), null, dVar, 11);
                return objE3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE3 : Unit.f87273a;
            default:
                Object objA1 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new RigToingRendererKt$RigToingDishRail$3$1$1(jVar, null), dVar);
                return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
        }
    }
}
