package in.swiggy.android.search.query.compose;

import androidx.compose.foundation.gestures.d0;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f63469a;

    public o(h1 h1Var) {
        this.f63469a = h1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) {
        Object objF = d0.f(vVar, new SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1(this.f63469a, null), dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }
}
