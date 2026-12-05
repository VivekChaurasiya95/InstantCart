package in.swiggy.android.activities;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$initAdsSdk$1$1", f = "HomeActivity.kt", l = {740, 741}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivity$initAdsSdk$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f29772a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f29773c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initAdsSdk$1$1(HomeActivity homeActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29773c = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivity$initAdsSdk$1$1(this.f29773c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$initAdsSdk$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        if (r9.c(r1, r8) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jU;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        HomeActivity homeActivity = this.f29773c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            jU = com.facebook.appevents.j.U(com.facebook.appevents.j.U(1000L, "1000"), ((IFeatureFlags) homeActivity.N0().get()).getValue("google_ads_sdk_init_delay"));
            this.f29772a = jU;
            this.b = 1;
            if (kotlinx.coroutines.n.l(jU, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            jU = this.f29772a;
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        dagger.a aVar = homeActivity.p1;
        if (aVar == null) {
            Intrinsics.l("googleAdsManager");
            throw null;
        }
        in.swiggy.android.mxn.ads.c cVar = (in.swiggy.android.mxn.ads.c) aVar.get();
        Context applicationContext = homeActivity.getApplicationContext();
        applicationContext.getClass();
        this.f29772a = jU;
        this.b = 2;
    }
}
