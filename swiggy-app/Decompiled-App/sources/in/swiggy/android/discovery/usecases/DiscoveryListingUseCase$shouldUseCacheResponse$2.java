package in.swiggy.android.discovery.usecases;

import in.swiggy.android.instamart.utils.InstamartCacheMissReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$shouldUseCacheResponse$2", f = "DiscoveryListingUseCase.kt", l = {2167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$shouldUseCacheResponse$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42699a;
    public final /* synthetic */ o0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$shouldUseCacheResponse$2(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryListingUseCase$shouldUseCacheResponse$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$shouldUseCacheResponse$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42699a;
        o0 o0Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = o0Var.V1;
            if (aVar == null) {
                Intrinsics.l("instamartNavigationCacheHandler");
                throw null;
            }
            in.swiggy.android.instamart.utils.f fVar = (in.swiggy.android.instamart.utils.f) aVar.get();
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) o0Var.r4().get())).f85010f.getValue()).f84864a;
            String str = o0Var.p4.f61615l;
            this.f42699a = 1;
            obj = fVar.d(eVar, str, this);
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
        in.swiggy.android.instamart.utils.c cVar = (in.swiggy.android.instamart.utils.c) obj;
        o0Var.v2 = cVar.b;
        if (!cVar.f54187a) {
            return Boolean.FALSE;
        }
        if (in.swiggy.android.feature.egregiouscart.d.f48648a) {
            o0Var.v2 = InstamartCacheMissReason.DUMMY_CALL_ALREADY_MADE;
            return Boolean.FALSE;
        }
        if (o0Var.s3.b) {
            o0Var.v2 = InstamartCacheMissReason.SCREEN_REFRESHING;
            return Boolean.FALSE;
        }
        o0Var.v2 = InstamartCacheMissReason.NONE;
        return Boolean.TRUE;
    }
}
