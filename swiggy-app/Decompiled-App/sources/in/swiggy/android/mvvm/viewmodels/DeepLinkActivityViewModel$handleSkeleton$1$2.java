package in.swiggy.android.mvvm.viewmodels;

import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.DeepLinkActivityViewModel$handleSkeleton$1$2", f = "DeepLinkActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/discovery/pageskeleton/request/i;", APIConstants.PAYMENT_API_RESULT, "", "<anonymous>", "(Lin/swiggy/android/discovery/pageskeleton/request/i;)V"}, k = 3, mv = {2, 2, 0})
final class DeepLinkActivityViewModel$handleSkeleton$1$2 extends SuspendLambda implements Function2<in.swiggy.android.discovery.pageskeleton.request.i, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57981a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f57982c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivityViewModel$handleSkeleton$1$2(o oVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
        this.f57982c = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeepLinkActivityViewModel$handleSkeleton$1$2 deepLinkActivityViewModel$handleSkeleton$1$2 = new DeepLinkActivityViewModel$handleSkeleton$1$2(this.b, this.f57982c, dVar);
        deepLinkActivityViewModel$handleSkeleton$1$2.f57981a = obj;
        return deepLinkActivityViewModel$handleSkeleton$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivityViewModel$handleSkeleton$1$2) create((in.swiggy.android.discovery.pageskeleton.request.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        in.swiggy.android.discovery.pageskeleton.request.i iVar = (in.swiggy.android.discovery.pageskeleton.request.i) this.f57981a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = iVar instanceof in.swiggy.android.discovery.pageskeleton.request.h;
        o oVar = this.b;
        if (z && (str = ((in.swiggy.android.discovery.pageskeleton.request.h) iVar).f42071d) != null) {
            in.swiggy.android.discovery.utils.cache.f fVar = oVar.f58183h;
            if (fVar == null) {
                Intrinsics.l("foodDiscoveryCacheUtils");
                throw null;
            }
            fVar.f43142e = str;
        }
        in.swiggy.android.eventMigration.b bVar = oVar.t;
        if (bVar == null) {
            Intrinsics.l("eventPauseResumeUseCase");
            throw null;
        }
        bVar.a(true);
        this.f57982c.invoke();
        return Unit.f87273a;
    }
}
