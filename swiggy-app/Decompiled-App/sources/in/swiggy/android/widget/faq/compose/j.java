package in.swiggy.android.widget.faq.compose;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.h f71437a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f71438c;

    public j(androidx.compose.ui.text.h hVar, Function0 function0, h1 h1Var) {
        this.f71437a = hVar;
        this.b = function0;
        this.f71438c = h1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objE = k1.e(vVar, null, new in.swiggy.android.widget.dish.compose.factory.j(2, this.f71437a, this.b, this.f71438c), dVar, 7);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }
}
