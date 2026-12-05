package coil;

import coil.request.k;
import coil.request.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", l = {111}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil/request/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil/request/l;"}, k = 3, mv = {1, 6, 0})
final class RealImageLoader$enqueue$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12962a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f12963c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$enqueue$job$1(g gVar, k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f12963c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RealImageLoader$enqueue$job$1(this.b, this.f12963c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealImageLoader$enqueue$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12962a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f12962a = 1;
            obj = g.a(this.b, this.f12963c, 0, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return obj;
    }
}
