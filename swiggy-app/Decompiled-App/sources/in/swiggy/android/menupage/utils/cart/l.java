package in.swiggy.android.menupage.utils.cart;

import android.content.Context;
import android.content.SharedPreferences;
import com.appsflyer.AppsFlyerLib;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroUpdateCartInput;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.CredEligibilityCache;
import in.swiggy.android.tejas.apiinterface.ICheckoutClientCartApi;
import in.swiggy.android.tejas.oldapi.models.cart.a1;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import in.swiggy.android.utils.w;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.io.Closeable;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICheckoutClientCartApi f56779a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f56780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f56782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f56783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f56784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f56785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f56786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.irctc.a f56787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFoodCartMetadataService f56788k;

    public l(ICheckoutClientCartApi iCheckoutClientCartApi, dagger.a aVar, Context context, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2, IFeatureFlags iFeatureFlags, w wVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.tejas.feature.irctc.a aVar3, IFoodCartMetadataService iFoodCartMetadataService) {
        aVar.getClass();
        context.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        wVar.getClass();
        bVar.getClass();
        aVar3.getClass();
        iFoodCartMetadataService.getClass();
        this.f56779a = iCheckoutClientCartApi;
        this.b = aVar;
        this.f56780c = context;
        this.f56781d = cVar;
        this.f56782e = sharedPreferences;
        this.f56783f = aVar2;
        this.f56784g = iFeatureFlags;
        this.f56785h = wVar;
        this.f56786i = bVar;
        this.f56787j = aVar3;
        this.f56788k = iFoodCartMetadataService;
    }

    public static final LinkedHashMap a(l lVar, String str, String str2, String str3, in.swiggy.koordinates.compass.core.b bVar) {
        Object obj = lVar.b.get();
        obj.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(in.swiggy.android.swiggylynx.headers.b.a((in.swiggy.android.swiggylynx.headers.b) obj, AppsFlyerLib.getInstance().getAppsFlyerUID(lVar.f56780c), null, str2, 2));
        String strL = androidx.camera.core.c.l(str3, bVar);
        if (strL == null) {
            strL = "";
        }
        linkedHashMap.putAll(p0.i(new Pair("cartAddressId", strL), new Pair("marketplaceId", "1"), new Pair("marketplaceCategory", "FOOD"), new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_BL, "Regular"), new Pair("x-web-checkout-flow", "payment"), new Pair("accessibility-enabled", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) lVar.f56781d).H()))));
        linkedHashMap.put("m_id", "CHECKOUT");
        if (str == null) {
            str = "menu";
        }
        linkedHashMap.put("source", str);
        linkedHashMap.put("x-cart-type", str2);
        return linkedHashMap;
    }

    public static final b0 b(l lVar, MroUpdateCartInput mroUpdateCartInput) {
        if (mroUpdateCartInput.getEntries().isEmpty()) {
            return null;
        }
        return b0.a(androidx.camera.core.c.g(mroUpdateCartInput.getEntries(), lVar.f56782e, lVar.f56783f, lVar.f56784g, lVar.f56786i, lVar.f56785h, lVar.f56787j, mroUpdateCartInput.getMroParentCartMetadata(), lVar.f56788k.getSubscriptionPlanId(mroUpdateCartInput.getScope())), o.F(lVar.f56784g) ? new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(lVar.f56780c.getPackageManager()), CredEligibilityCache.INSTANCE.isEligible(lVar.f56782e)) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        if (r9 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(l lVar, LinkedHashMap linkedHashMap, b0 b0Var, ContinuationImpl continuationImpl) {
        MroUpdateCartUsecase$executeMroCartUpdate$1 mroUpdateCartUsecase$executeMroCartUpdate$1;
        if (continuationImpl instanceof MroUpdateCartUsecase$executeMroCartUpdate$1) {
            mroUpdateCartUsecase$executeMroCartUpdate$1 = (MroUpdateCartUsecase$executeMroCartUpdate$1) continuationImpl;
            int i2 = mroUpdateCartUsecase$executeMroCartUpdate$1.f56736c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mroUpdateCartUsecase$executeMroCartUpdate$1.f56736c = i2 - Integer.MIN_VALUE;
            } else {
                mroUpdateCartUsecase$executeMroCartUpdate$1 = new MroUpdateCartUsecase$executeMroCartUpdate$1(lVar, continuationImpl);
            }
        } else {
            mroUpdateCartUsecase$executeMroCartUpdate$1 = new MroUpdateCartUsecase$executeMroCartUpdate$1(lVar, continuationImpl);
        }
        Object objUpdateGuestCartMro = mroUpdateCartUsecase$executeMroCartUpdate$1.f56735a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = mroUpdateCartUsecase$executeMroCartUpdate$1.f56736c;
        if (i3 == 0) {
            kotlin.l.b(objUpdateGuestCartMro);
            boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) lVar.f56783f).T();
            ICheckoutClientCartApi iCheckoutClientCartApi = lVar.f56779a;
            if (zT) {
                mroUpdateCartUsecase$executeMroCartUpdate$1.f56736c = 1;
                objUpdateGuestCartMro = iCheckoutClientCartApi.updateCartMro(linkedHashMap, b0Var, mroUpdateCartUsecase$executeMroCartUpdate$1);
            } else {
                mroUpdateCartUsecase$executeMroCartUpdate$1.f56736c = 2;
                objUpdateGuestCartMro = iCheckoutClientCartApi.updateGuestCartMro(linkedHashMap, b0Var, mroUpdateCartUsecase$executeMroCartUpdate$1);
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(objUpdateGuestCartMro);
            Closeable closeable = (Closeable) objUpdateGuestCartMro;
            try {
                String strString = ((ResponseBody) closeable).string();
                com.facebook.appevents.c.j(closeable, null);
                return strString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(closeable, th);
                    throw th2;
                }
            }
        }
        if (i3 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objUpdateGuestCartMro);
        Closeable closeable2 = (Closeable) objUpdateGuestCartMro;
        try {
            String strString2 = ((ResponseBody) closeable2).string();
            com.facebook.appevents.c.j(closeable2, null);
            return strString2;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(closeable2, th3);
                throw th4;
            }
        }
    }
}
