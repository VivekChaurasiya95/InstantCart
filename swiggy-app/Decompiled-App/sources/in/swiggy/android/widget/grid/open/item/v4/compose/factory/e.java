package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements kotlinx.coroutines.flow.h, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72516a;
    public final /* synthetic */ i b;

    public /* synthetic */ e(i iVar, int i2) {
        this.f72516a = i2;
        this.b = iVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f72516a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                i.i(iVar, (in.swiggy.android.imCart.e0) obj);
                Unit unit = Unit.f87273a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            default:
                i.o(iVar, ((Boolean) obj).booleanValue());
                Unit unit2 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit2;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f72516a) {
            case 0:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        switch (this.f72516a) {
            case 0:
                return new AdaptedFunctionReference(2, this.b, i.class, "updateCartState", "updateCartState(Lin/swiggy/android/imCart/InstamartCartState;)V", 4);
            default:
                return new AdaptedFunctionReference(2, this.b, i.class, "updateMaxSaverState", "updateMaxSaverState(Z)V", 4);
        }
    }

    public final int hashCode() {
        switch (this.f72516a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
