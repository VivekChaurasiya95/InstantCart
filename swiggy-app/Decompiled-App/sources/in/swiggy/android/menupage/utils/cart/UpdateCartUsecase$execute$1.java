package in.swiggy.android.menupage.utils.cart;

import android.content.Context;
import android.content.SharedPreferences;
import com.appsflyer.AppsFlyerLib;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.CredEligibilityCache;
import in.swiggy.android.tejas.apiinterface.ICheckoutClientCartApi;
import in.swiggy.android.tejas.oldapi.models.cart.a1;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.io.Closeable;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.UpdateCartUsecase$execute$1", f = "UpdateCartUsecase.kt", l = {45}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class UpdateCartUsecase$execute$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56739a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ICartService f56740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f56741d;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.utils.cart.UpdateCartUsecase$execute$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.UpdateCartUsecase$execute$1$1", f = "UpdateCartUsecase.kt", l = {77, 78}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56742a;
        public final /* synthetic */ ICartService b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ m f56743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.flow.h f56744d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ICartService iCartService, m mVar, kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = iCartService;
            this.f56743c = mVar;
            this.f56744d = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f56743c, this.f56744d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0104, code lost:
        
            if (r17.f56744d.emit(r1, r17) == r5) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objUpdateCart;
            Closeable closeable;
            m mVar = this.f56743c;
            Context context = mVar.f56790c;
            IFeatureFlags iFeatureFlags = mVar.f56795h;
            SharedPreferences sharedPreferences = mVar.f56793f;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f56742a;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        kotlin.l.b(obj);
                        objUpdateCart = obj;
                    } else {
                        if (i2 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                    return Unit.f87273a;
                }
                kotlin.l.b(obj);
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.b.getCart();
                cart.getClass();
                in.swiggy.android.tejas.oldapi.models.cart.d dVarR = androidx.camera.core.c.r(sharedPreferences, mVar.f56794g, (in.swiggy.android.repositories.cart.impl.a) cart, iFeatureFlags, null);
                dVarR.savedPaymentInstruments = o.F(iFeatureFlags) ? new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(context.getPackageManager()), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences)) : null;
                Object obj2 = mVar.b.get();
                obj2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(in.swiggy.android.swiggylynx.headers.b.a((in.swiggy.android.swiggylynx.headers.b) obj2, AppsFlyerLib.getInstance().getAppsFlyerUID(context), null, null, 6));
                String str = ((in.swiggy.android.feature.payment.services.a) mVar.f56791d).e().f61728d;
                if (str == null) {
                    str = "";
                }
                linkedHashMap.putAll(p0.i(new Pair("cartAddressId", str), new Pair("marketplaceId", "1"), new Pair("marketplaceCategory", "FOOD"), new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_BL, "Regular"), new Pair("x-web-checkout-flow", "payment"), new Pair("accessibility-enabled", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) mVar.f56792e).H()))));
                linkedHashMap.put("m_id", "CHECKOUT");
                linkedHashMap.put("source", "menu");
                ICheckoutClientCartApi iCheckoutClientCartApi = mVar.f56789a;
                this.f56742a = 1;
                objUpdateCart = iCheckoutClientCartApi.updateCart(linkedHashMap, dVarR, this);
                if (objUpdateCart != coroutineSingletons) {
                }
                return coroutineSingletons;
                String strString = ((ResponseBody) closeable).string();
                com.facebook.appevents.c.j(closeable, null);
                in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, strString, null, 6);
                this.f56742a = 2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(closeable, th);
                    throw th2;
                }
            }
            closeable = (Closeable) objUpdateCart;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateCartUsecase$execute$1(ICartService iCartService, m mVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56740c = iCartService;
        this.f56741d = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        UpdateCartUsecase$execute$1 updateCartUsecase$execute$1 = new UpdateCartUsecase$execute$1(this.f56740c, this.f56741d, dVar);
        updateCartUsecase$execute$1.b = obj;
        return updateCartUsecase$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UpdateCartUsecase$execute$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56739a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f56740c, this.f56741d, hVar, null);
            this.b = null;
            this.f56739a = 1;
            if (n.k(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
