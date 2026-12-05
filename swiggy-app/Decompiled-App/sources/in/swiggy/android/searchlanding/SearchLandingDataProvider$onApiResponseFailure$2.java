package in.swiggy.android.searchlanding;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$onApiResponseFailure$2", f = "SearchLandingDataProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$onApiResponseFailure$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f63653a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$onApiResponseFailure$2(u uVar, in.swiggy.android.mvvm.base.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63653a = uVar;
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$onApiResponseFailure$2(this.f63653a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$onApiResponseFailure$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.f63653a;
        ((SearchLandingViewModel$init$1) uVar.b).invoke(z.c(this.b), Boolean.TRUE);
        Function1 function1 = uVar.f63765k;
        if (function1 == null) {
            return null;
        }
        function1.invoke(new Integer(8));
        return Unit.f87273a;
    }
}
