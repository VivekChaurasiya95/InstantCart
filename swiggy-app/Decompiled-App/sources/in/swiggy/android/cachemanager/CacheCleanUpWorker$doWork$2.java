package in.swiggy.android.cachemanager;

import in.swiggy.android.cachemanager.datacleaner.a;
import in.swiggy.android.commons.utils.w;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.cachemanager.CacheCleanUpWorker$doWork$2", f = "CacheCleanUpWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CacheCleanUpWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CacheCleanUpWorker f30828a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheCleanUpWorker$doWork$2(CacheCleanUpWorker cacheCleanUpWorker, d dVar) {
        super(2, dVar);
        this.f30828a = cacheCleanUpWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new CacheCleanUpWorker$doWork$2(this.f30828a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CacheCleanUpWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            Iterator it = this.f30828a.f30825g.iterator();
            while (it.hasNext()) {
                ((a) it.next()).clean();
            }
        } catch (Exception e2) {
            w.i("CacheCleanUpWorker", "Error while cleaning", e2);
        }
        return Unit.f87273a;
    }
}
