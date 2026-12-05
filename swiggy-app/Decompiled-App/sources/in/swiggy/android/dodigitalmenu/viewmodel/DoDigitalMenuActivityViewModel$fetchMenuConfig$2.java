package in.swiggy.android.dodigitalmenu.viewmodel;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuActivityViewModel$fetchMenuConfig$2", f = "DoDigitalMenuActivityViewModel.kt", l = {PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lkotlin/Result;", "", "", LogLevel.EXCEPTION, "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuActivityViewModel$fetchMenuConfig$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f46292a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Throwable f46293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f46294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f46295e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuActivityViewModel$fetchMenuConfig$2(l lVar, String str, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f46294d = lVar;
        this.f46295e = str;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DoDigitalMenuActivityViewModel$fetchMenuConfig$2 doDigitalMenuActivityViewModel$fetchMenuConfig$2 = new DoDigitalMenuActivityViewModel$fetchMenuConfig$2(this.f46294d, this.f46295e, (kotlin.coroutines.d) obj3);
        doDigitalMenuActivityViewModel$fetchMenuConfig$2.f46293c = (Throwable) obj2;
        return doDigitalMenuActivityViewModel$fetchMenuConfig$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar;
        Throwable th = this.f46293c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        l lVar2 = this.f46294d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar = lVar2.f46437e;
            this.f46293c = th;
            this.f46292a = lVar2;
            this.b = 1;
            obj = iVar.a();
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            lVar = lVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lVar = this.f46292a;
            kotlin.l.b(obj);
        }
        lVar.f46443k = (RestaurantMenuConfig) obj;
        RestaurantMenuConfig restaurantMenuConfig = lVar2.f46443k;
        String str = this.f46295e;
        l.R3(lVar2, str, restaurantMenuConfig);
        in.swiggy.android.analytics.newrelic.b bVar = lVar2.f46439g;
        if (bVar == null) {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        bVar.a("dm_menu_config_load_failure", kotlin.collections.p0.i(pair, new Pair("error_message", message)));
        return Unit.f87273a;
    }
}
