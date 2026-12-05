package in.swiggy.android.mxn.ads;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.ads.GoogleAdsManagerV2$loadNativeAdForUnit$2$adLoader$2$onAdClicked$1", f = "GoogleAdsManagerV2.kt", l = {153}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GoogleAdsManagerV2$loadNativeAdForUnit$2$adLoader$2$onAdClicked$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58260a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58261c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleAdsManagerV2$loadNativeAdForUnit$2$adLoader$2$onAdClicked$1(c cVar, String str, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f58261c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GoogleAdsManagerV2$loadNativeAdForUnit$2$adLoader$2$onAdClicked$1(this.b, this.f58261c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleAdsManagerV2$loadNativeAdForUnit$2$adLoader$2$onAdClicked$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58260a;
        if (i2 == 0) {
            l.b(obj);
            j0 j0Var = this.b.f58271h;
            this.f58260a = 1;
            if (j0Var.emit(this.f58261c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
