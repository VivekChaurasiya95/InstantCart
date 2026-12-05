package in.swiggy.android.mvvm.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1", f = "DeepLinkActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57975a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f57976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SkeletonTrigger f57977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f57978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1(kotlin.coroutines.d dVar, o oVar, in.swiggy.koordinates.core.e eVar, SkeletonTrigger skeletonTrigger, Function0 function0) {
        super(2, dVar);
        this.b = oVar;
        this.f57976c = eVar;
        this.f57977d = skeletonTrigger;
        this.f57978e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1 deepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1 = new DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1(dVar, this.b, this.f57976c, this.f57977d, this.f57978e);
        deepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1.f57975a = obj;
        return deepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o oVar = this.b;
        in.swiggy.android.discovery.pageskeleton.request.b bVar = (in.swiggy.android.discovery.pageskeleton.request.b) oVar.f58179d.get();
        in.swiggy.koordinates.core.e eVar = this.f57976c;
        kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(((in.swiggy.android.discovery.pageskeleton.request.f) bVar).c(new in.swiggy.android.discovery.pageskeleton.request.c(eVar, this.f57977d, "deeplink", null), new in.swiggy.address.requestAddress.ui.g(7, oVar, eVar)), new DeepLinkActivityViewModel$handleSkeleton$1$2(oVar, this.f57978e, null), 3), ViewModelKt.getViewModelScope(oVar));
        return Unit.f87273a;
    }
}
