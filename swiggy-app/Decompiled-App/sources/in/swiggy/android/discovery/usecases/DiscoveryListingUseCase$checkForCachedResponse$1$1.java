package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import android.util.Base64;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import in.swiggy.android.tejas.im.cache.CacheEvaluatePageConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$checkForCachedResponse$1$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$checkForCachedResponse$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f42651a;
    public final /* synthetic */ CacheEvaluateResponseInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f42652c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$checkForCachedResponse$1$1(o0 o0Var, CacheEvaluateResponseInfo cacheEvaluateResponseInfo, Long l2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42651a = o0Var;
        this.b = cacheEvaluateResponseInfo;
        this.f42652c = l2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryListingUseCase$checkForCachedResponse$1$1(this.f42651a, this.b, this.f42652c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$checkForCachedResponse$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0 o0Var = this.f42651a;
        String strF = o0Var.I4().f(StoreType.PRIMARY);
        String strF2 = o0Var.I4().f(StoreType.SECONDARY);
        if (strF2 == null) {
            strF2 = "";
        }
        String strD = defpackage.w.D("im_category_caching", strF, strF2);
        String string = o0Var.C4().getString("im_category_caching", "");
        String strEncodeToString = Base64.encodeToString(this.b.getByteArray(), 0);
        Long l2 = this.f42652c;
        long jLongValue = l2 != null ? l2.longValue() : System.currentTimeMillis();
        strEncodeToString.getClass();
        CacheEvaluatePageConfig cacheEvaluatePageConfig = new CacheEvaluatePageConfig(jLongValue, strEncodeToString);
        SharedPreferences.Editor editorEdit = o0Var.C4().edit();
        editorEdit.remove(string);
        editorEdit.putString("im_category_caching", strD);
        editorEdit.putString(strD, in.swiggy.android.tejas.commons.utils.a.a().c(cacheEvaluatePageConfig));
        editorEdit.apply();
        return Unit.f87273a;
    }
}
