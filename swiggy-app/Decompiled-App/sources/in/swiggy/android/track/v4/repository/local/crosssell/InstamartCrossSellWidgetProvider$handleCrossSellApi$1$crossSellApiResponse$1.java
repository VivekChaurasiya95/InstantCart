package in.swiggy.android.track.v4.repository.local.crosssell;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.repository.local.crosssell.InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1", f = "InstamartCrossSellWidgetProvider.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/track/v4/repository/local/crosssell/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66990a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.trackv4.a f66991c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1(e eVar, in.swiggy.android.tejas.feature.trackv4.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f66991c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1(this.b, this.f66991c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66990a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        e eVar = this.b;
        in.swiggy.android.instamart.api.b bVar = eVar.b;
        in.swiggy.android.tejas.feature.trackv4.a aVar = this.f66991c;
        n nVarD = r.d(r.INSTANCE, bVar.g("FOOD_POS_CROSS_SELL_WIDGET", String.valueOf(aVar.b()), String.valueOf(aVar.c()), null, null, null, null, null, "track_v4", null, null, null, null, null, p0.c()), eVar.f66997c, eVar.f66999e, eVar.f66998d, new c(), null, 66);
        this.f66990a = 1;
        Object objT = i.t(nVarD, this);
        return objT == coroutineSingletons ? coroutineSingletons : objT;
    }
}
