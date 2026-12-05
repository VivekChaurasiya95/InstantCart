package in.swiggy.android.rive;

import app.rive.runtime.kotlin.core.ViewModelInstance;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.RiveBackgroundEventHandler$startVmiPropertyListeners$1", f = "RiveBackgroundEventHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RiveBackgroundEventHandler$startVmiPropertyListeners$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62895a;
    public final /* synthetic */ Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewModelInstance f62896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f62897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiveBackgroundEventHandler$startVmiPropertyListeners$1(Set set, ViewModelInstance viewModelInstance, j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = set;
        this.f62896c = viewModelInstance;
        this.f62897d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RiveBackgroundEventHandler$startVmiPropertyListeners$1 riveBackgroundEventHandler$startVmiPropertyListeners$1 = new RiveBackgroundEventHandler$startVmiPropertyListeners$1(this.b, this.f62896c, this.f62897d, dVar);
        riveBackgroundEventHandler$startVmiPropertyListeners$1.f62895a = obj;
        return riveBackgroundEventHandler$startVmiPropertyListeners$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RiveBackgroundEventHandler$startVmiPropertyListeners$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f62895a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.n.w(d0Var, null, null, new RiveBackgroundEventHandler$startVmiPropertyListeners$1$1$1(this.f62896c, (String) it.next(), this.f62897d, null), 3);
        }
        return Unit.f87273a;
    }
}
