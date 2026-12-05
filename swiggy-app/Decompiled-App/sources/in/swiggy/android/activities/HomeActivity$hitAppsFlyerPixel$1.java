package in.swiggy.android.activities;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$hitAppsFlyerPixel$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivity$hitAppsFlyerPixel$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f29771a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$hitAppsFlyerPixel$1(HomeActivity homeActivity, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29771a = homeActivity;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivity$hitAppsFlyerPixel$1(this.f29771a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$hitAppsFlyerPixel$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            dagger.a aVar = this.f29771a.C0;
            if (aVar == null) {
                Intrinsics.l("networkWrapper");
                throw null;
            }
            dagger.a aVar2 = ((in.swiggy.android.tejas.network.a) ((in.swiggy.android.networkutils.c) aVar.get()).f60318f).downloaderApiService;
            if (aVar2 != null) {
                ((in.swiggy.android.tejas.apiServices.d) aVar2.get()).a(this.b);
                return Unit.f87273a;
            }
            Intrinsics.l("downloaderApiService");
            throw null;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("HomeActivity", e2);
        }
    }
}
