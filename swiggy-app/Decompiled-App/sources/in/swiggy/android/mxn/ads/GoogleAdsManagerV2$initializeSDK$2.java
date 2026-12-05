package in.swiggy.android.mxn.ads;

import android.content.Context;
import com.google.android.gms.ads.MobileAds;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.ads.GoogleAdsManagerV2$initializeSDK$2", f = "GoogleAdsManagerV2.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GoogleAdsManagerV2$initializeSDK$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f58257a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleAdsManagerV2$initializeSDK$2(c cVar, Context context, d dVar) {
        super(2, dVar);
        this.f58257a = cVar;
        this.b = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GoogleAdsManagerV2$initializeSDK$2(this.f58257a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleAdsManagerV2$initializeSDK$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        c cVar = this.f58257a;
        if (!((Boolean) cVar.f58273j.getF87262a()).booleanValue()) {
            return Unit.f87273a;
        }
        if (cVar.f58268e || cVar.f58267d) {
            return Unit.f87273a;
        }
        try {
            cVar.f58268e = true;
            MobileAds.a(this.b, new a(cVar));
        } catch (Exception e2) {
            w.l("GoogleAdsManagerV2", e2);
            cVar.f58268e = false;
        }
        return Unit.f87273a;
    }
}
