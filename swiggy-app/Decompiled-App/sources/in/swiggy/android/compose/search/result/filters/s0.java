package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f36825a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36826c;

    public s0(h1 h1Var, h1 h1Var2, h1 h1Var3) {
        this.f36825a = h1Var;
        this.b = h1Var2;
        this.f36826c = h1Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) {
        Object objA1 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1(new Ref$BooleanRef(), this.f36825a, this.b, this.f36826c, null), dVar);
        return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
    }
}
