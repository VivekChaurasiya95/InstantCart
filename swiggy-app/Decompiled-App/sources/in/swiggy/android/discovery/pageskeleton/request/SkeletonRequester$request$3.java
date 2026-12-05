package in.swiggy.android.discovery.pageskeleton.request;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageskeleton.request.SkeletonRequester$request$3", f = "SkeletonRequester.kt", l = {58}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/discovery/pageskeleton/request/i;", "", "throwable", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class SkeletonRequester$request$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42033a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Throwable f42034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f42035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f42036e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonRequester$request$3(f fVar, c cVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f42035d = fVar;
        this.f42036e = cVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SkeletonRequester$request$3 skeletonRequester$request$3 = new SkeletonRequester$request$3(this.f42035d, this.f42036e, (kotlin.coroutines.d) obj3);
        skeletonRequester$request$3.b = (kotlinx.coroutines.flow.h) obj;
        skeletonRequester$request$3.f42034c = (Throwable) obj2;
        return skeletonRequester$request$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = this.b;
        Throwable th = this.f42034c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42033a;
        if (i2 == 0) {
            l.b(obj);
            g gVar = new g(th.getMessage(), 1);
            f.b(this.f42035d, gVar, this.f42036e.f42052a);
            this.b = null;
            this.f42034c = null;
            this.f42033a = 1;
            if (hVar.emit(gVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
