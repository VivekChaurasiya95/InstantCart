package in.swiggy.android.compose.instamart.print.composable;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements kotlinx.coroutines.flow.h, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33578a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i2) {
        this.f33578a = i2;
        this.b = obj;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f33578a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj2).invoke(new Integer(((Number) obj).intValue()));
                Unit unit = Unit.f87273a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            case 1:
                ((Function1) obj2).invoke((com.swiggy.android.dw.renderer.compose.g) obj);
                Unit unit2 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit2;
            default:
                Function1 function1 = coil.compose.j.u;
                ((coil.compose.j) obj2).l((coil.compose.g) obj);
                Unit unit3 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit3;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f33578a) {
            case 0:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return getFunctionDelegate().equals(((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f33578a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new FunctionReferenceImpl(2, (Function1) obj, kotlin.jvm.internal.m.class, "suspendConversion0", "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            case 1:
                return new FunctionReferenceImpl(2, (Function1) obj, kotlin.jvm.internal.m.class, "suspendConversion0", "invokeSuspend$lambda$0$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/swiggy/android/dw/renderer/compose/DynamicWidgetEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            default:
                return new AdaptedFunctionReference(2, (coil.compose.j) obj, coil.compose.j.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
        }
    }

    public final int hashCode() {
        switch (this.f33578a) {
            case 0:
                return getFunctionDelegate().hashCode();
            case 1:
                return getFunctionDelegate().hashCode();
            default:
                return getFunctionDelegate().hashCode();
        }
    }
}
