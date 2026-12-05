package coil3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", l = {84}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil3/request/i;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil3/request/i;"}, k = 3, mv = {2, 2, 0})
final class RealImageLoader$execute$2$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super coil3.request.i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13437a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ coil3.request.f f13438c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$2$job$1(o oVar, coil3.request.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
        this.f13438c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RealImageLoader$execute$2$job$1(this.b, this.f13438c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealImageLoader$execute$2$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13437a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        this.f13437a = 1;
        int i3 = o.f13766e;
        Object objA = this.b.a(this.f13438c, 1, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
