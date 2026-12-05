package coil3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.RealImageLoader$execute$2", f = "RealImageLoader.kt", l = {88}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil3/request/i;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil3/request/i;"}, k = 3, mv = {2, 2, 0})
final class RealImageLoader$execute$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super coil3.request.i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13434a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f13435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ coil3.request.f f13436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$2(o oVar, coil3.request.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f13435c = oVar;
        this.f13436d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RealImageLoader$execute$2 realImageLoader$execute$2 = new RealImageLoader$execute$2(this.f13435c, this.f13436d, dVar);
        realImageLoader$execute$2.b = obj;
        return realImageLoader$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealImageLoader$execute$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13434a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        o oVar = this.f13435c;
        CoroutineContext coroutineContext = (CoroutineContext) oVar.f13767a.f13692c.getF87262a();
        coil3.request.f fVar = this.f13436d;
        j0 j0VarE = kotlinx.coroutines.n.e(d0Var, coroutineContext, null, new RealImageLoader$execute$2$job$1(oVar, fVar, null), 2);
        coil3.target.a aVar = fVar.f13808c;
        this.b = null;
        this.f13434a = 1;
        Object objW = j0VarE.w(this);
        return objW == coroutineSingletons ? coroutineSingletons : objW;
    }
}
