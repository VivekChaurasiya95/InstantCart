package in.swiggy.android.rating.compose.common;

import androidx.compose.foundation.gestures.d0;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f62360a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f62361c;

    public c(h1 h1Var, h1 h1Var2, h1 h1Var3) {
        this.f62360a = h1Var;
        this.b = h1Var2;
        this.f62361c = h1Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, d dVar) {
        Object objF = d0.f(vVar, new StarRatingBarKt$StarRatingBar$1$1$1(this.f62360a, this.b, this.f62361c, null), dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }
}
