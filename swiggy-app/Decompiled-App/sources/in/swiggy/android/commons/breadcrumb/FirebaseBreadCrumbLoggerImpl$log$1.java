package in.swiggy.android.commons.breadcrumb;

import in.swiggy.android.commons.breadcrumb.model.b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.commons.breadcrumb.FirebaseBreadCrumbLoggerImpl$log$1", f = "FirebaseBreadCrumbLoggerImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FirebaseBreadCrumbLoggerImpl$log$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f31853a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseBreadCrumbLoggerImpl$log$1(a aVar, b bVar, d dVar) {
        super(2, dVar);
        this.f31853a = aVar;
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FirebaseBreadCrumbLoggerImpl$log$1(this.f31853a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirebaseBreadCrumbLoggerImpl$log$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.f31853a;
        Lazy lazy = aVar.f31857c;
        if (((Boolean) aVar.f31858d.getF87262a()).booleanValue()) {
            aVar.f31859e.offer(this.b.toString());
            if (aVar.f31860f.incrementAndGet() >= 20) {
                n.w((d0) lazy.getF87262a(), null, null, new FirebaseBreadCrumbLoggerImpl$addToQueue$1(aVar, null), 3);
            } else {
                u1 u1Var = aVar.f31861g;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                aVar.f31861g = n.w((d0) lazy.getF87262a(), null, null, new FirebaseBreadCrumbLoggerImpl$scheduleFlush$1(aVar, null), 3);
            }
        }
        return Unit.f87273a;
    }
}
