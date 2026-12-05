package coil3;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.RealImageLoader$execute$result$1", f = "RealImageLoader.kt", l = {143}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil3/request/i;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil3/request/i;"}, k = 3, mv = {2, 2, 0})
final class RealImageLoader$execute$result$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super coil3.request.i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13446a;
    public final /* synthetic */ coil3.request.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f13447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ coil3.size.f f13448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f13449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f13450f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$result$1(coil3.request.f fVar, o oVar, coil3.size.f fVar2, f fVar3, j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f13447c = oVar;
        this.f13448d = fVar2;
        this.f13449e = fVar3;
        this.f13450f = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RealImageLoader$execute$result$1(this.b, this.f13447c, this.f13448d, this.f13449e, this.f13450f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealImageLoader$execute$result$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13446a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        List list = this.f13447c.f13768c.f13521a;
        boolean z = this.f13450f != null;
        coil3.request.f fVar = this.b;
        coil3.intercept.d dVar = new coil3.intercept.d(fVar, list, 0, fVar, this.f13448d, this.f13449e, z);
        this.f13446a = 1;
        Object objA = dVar.a(this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
