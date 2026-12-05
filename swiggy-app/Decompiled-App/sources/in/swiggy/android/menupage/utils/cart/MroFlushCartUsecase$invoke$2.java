package in.swiggy.android.menupage.utils.cart;

import in.swiggy.android.dagger.a9;
import in.swiggy.android.dagger.b9;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.flowable.o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.MroFlushCartUsecase$invoke$2", f = "MroFlushCartUsecase.kt", l = {31}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
final class MroFlushCartUsecase$invoke$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Result<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f56721a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f56723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.moengage.core.internal.utils.f f56724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f56725f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroFlushCartUsecase$invoke$2(com.moengage.core.internal.utils.f fVar, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56724e = fVar;
        this.f56725f = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MroFlushCartUsecase$invoke$2 mroFlushCartUsecase$invoke$2 = new MroFlushCartUsecase$invoke$2(this.f56724e, this.f56725f, dVar);
        mroFlushCartUsecase$invoke$2.f56723d = obj;
        return mroFlushCartUsecase$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroFlushCartUsecase$invoke$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56722c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                com.moengage.core.internal.utils.f fVar = this.f56724e;
                Map<String, String> map = this.f56725f;
                kotlin.k kVar = Result.b;
                this.f56723d = null;
                this.f56721a = map;
                this.f56722c = 1;
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(this));
                mVar.t();
                io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = ((in.swiggy.android.tejas.apiServices.a) fVar.f24608a).c(map);
                dVarC.getClass();
                ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new j(new b9(mVar, 6)), new j(new b9(mVar, 7)));
                try {
                    dVarC.n(new o(consumerSingleObserver));
                    mVar.v(new a9(consumerSingleObserver, 3));
                    if (mVar.s() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (NullPointerException e2) {
                    throw e2;
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Map map2 = this.f56721a;
                kotlin.l.b(obj);
            }
            failure = Unit.f87273a;
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th2);
        }
        return new Result(failure);
    }
}
