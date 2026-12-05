package in.swiggy.android.composer.feature.shoppingList.ui;

import androidx.compose.foundation.gestures.w;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.q2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f38946a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q2 f38947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f38948d;

    public j(Function1 function1, int i2, q2 q2Var, h1 h1Var) {
        this.f38946a = function1;
        this.b = i2;
        this.f38947c = q2Var;
        this.f38948d = h1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) {
        Function1 function1 = this.f38946a;
        int i2 = this.b;
        q2 q2Var = this.f38947c;
        Object objF = w.f(vVar, new com.moengage.richnotification.internal.b(function1, i2, q2Var, this.f38948d, 3), new i(q2Var, 0), dVar, 5);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }
}
