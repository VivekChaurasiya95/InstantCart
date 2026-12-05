package in.swiggy.android.mxn.ads;

import com.google.android.gms.ads.nativead.NativeAd;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.ads.GoogleAdsManagerV2$loadAdOnDemand$2", f = "GoogleAdsManagerV2.kt", l = {101}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcom/google/android/gms/ads/nativead/NativeAd;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcom/google/android/gms/ads/nativead/NativeAd;"}, k = 3, mv = {2, 2, 0})
final class GoogleAdsManagerV2$loadAdOnDemand$2 extends SuspendLambda implements Function2<d0, d<? super NativeAd>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58258a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58259c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleAdsManagerV2$loadAdOnDemand$2(c cVar, String str, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f58259c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GoogleAdsManagerV2$loadAdOnDemand$2(this.b, this.f58259c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleAdsManagerV2$loadAdOnDemand$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58258a;
        try {
            if (i2 == 0) {
                l.b(obj);
                c cVar = this.b;
                String str = this.f58259c;
                this.f58258a = 1;
                obj = c.a(cVar, str, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return (NativeAd) obj;
        } catch (Exception e2) {
            w.l("GoogleAdsManagerV2", e2);
            return null;
        }
    }
}
