package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57766a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a f57767c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1(kotlin.coroutines.d dVar, w wVar, in.swiggy.android.tejas.commons.api.models.a aVar) {
        super(2, dVar);
        this.b = wVar;
        this.f57767c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1 homeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1 = new HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1(dVar, this.b, this.f57767c);
        homeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1.f57766a = obj;
        return homeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            in.swiggy.android.feature.featureFlags.v2.validation.a aVar = (in.swiggy.android.feature.featureFlags.v2.validation.a) this.b.m2.getF87262a();
            in.swiggy.android.tejas.oldapi.network.responses.r rVar = (in.swiggy.android.tejas.oldapi.network.responses.r) this.f57767c.getData();
            aVar.a("LAUNCH_API", rVar != null ? rVar.a() : null);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
        }
        return Unit.f87273a;
    }
}
