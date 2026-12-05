package in.swiggy.android.discovery.pageskeleton.request;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageskeleton.request.SkeletonRequester$request$1", f = "SkeletonRequester.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/discovery/pageskeleton/request/i;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class SkeletonRequester$request$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f42031a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f42032c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonRequester$request$1(f fVar, c cVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42031a = fVar;
        this.b = cVar;
        this.f42032c = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SkeletonRequester$request$1(this.f42031a, this.b, this.f42032c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SkeletonRequester$request$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.f42031a;
        c cVar = this.b;
        Function0 function0 = this.f42032c;
        Set set = f.f42062f;
        String str = cVar.f42053c;
        if (str != null) {
            in.swiggy.android.discovery.datamanager.c cVar2 = (in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) fVar.b.get());
            cVar2.getClass();
            cVar2.w = str;
        }
        function0.invoke();
        in.swiggy.android.discovery.datamanager.c cVar3 = (in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) fVar.b.get());
        synchronized (cVar3.s) {
            cVar3.z = true;
            q0 q0Var = cVar3.A;
            Boolean bool = Boolean.TRUE;
            q0Var.getClass();
            q0Var.l(null, bool);
        }
        cVar3.D.t(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
        fVar.f42065c.f("page-skeleton-proto");
        return Unit.f87273a;
    }
}
