package in.swiggy.android.compose.search.result.overlays;

import android.view.View;
import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f37020a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f37021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f37022d;

    public d(h1 h1Var, h1 h1Var2, View view, h1 h1Var3) {
        this.f37020a = h1Var;
        this.b = h1Var2;
        this.f37021c = view;
        this.f37022d = h1Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        View view = this.f37021c;
        h1 h1Var = this.f37020a;
        h1 h1Var2 = this.b;
        Object objE = k1.e(vVar, new SearchBackToTopKt$SearchBackToTop$3$1$2$1$1(h1Var, h1Var2, view, null), new androidx.compose.foundation.i(17, h1Var, h1Var2, this.f37022d), dVar, 3);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }
}
