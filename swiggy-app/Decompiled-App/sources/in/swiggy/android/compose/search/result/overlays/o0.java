package in.swiggy.android.compose.search.result.overlays;

import android.view.View;
import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f37098a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37099c;

    public o0(View view, h1 h1Var, h1 h1Var2) {
        this.f37098a = view;
        this.b = h1Var;
        this.f37099c = h1Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        View view = this.f37098a;
        h1 h1Var = this.b;
        Object objE = k1.e(vVar, new SearchNextQueryPredictionKt$PredictionPill$1$1$1(view, h1Var, null), new com.swiggy.android.dw.renderer.compose.view.e(this.f37099c, h1Var, 6), dVar, 3);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }
}
