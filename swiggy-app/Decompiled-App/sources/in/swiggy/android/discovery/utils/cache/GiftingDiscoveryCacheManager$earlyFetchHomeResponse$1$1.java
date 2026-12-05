package in.swiggy.android.discovery.utils.cache;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.GiftingDiscoveryCacheManager$earlyFetchHomeResponse$1$1", f = "GiftingDiscoveryCacheManager.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class GiftingDiscoveryCacheManager$earlyFetchHomeResponse$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43080a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.restaurant.model.d f43082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingDiscoveryCacheManager$earlyFetchHomeResponse$1$1(h hVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.restaurant.model.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = hVar;
        this.f43081c = eVar;
        this.f43082d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftingDiscoveryCacheManager$earlyFetchHomeResponse$1$1(this.b, this.f43081c, this.f43082d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingDiscoveryCacheManager$earlyFetchHomeResponse$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43080a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.discovery.gifting.a aVar = this.b.f43147e;
        in.swiggy.koordinates.core.e eVar = this.f43081c;
        String strValueOf = String.valueOf(eVar.f85061a);
        String strValueOf2 = String.valueOf(eVar.b);
        this.f43080a = 1;
        Object objA = aVar.a(strValueOf, strValueOf2, "GIFTING", this.f43082d, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
