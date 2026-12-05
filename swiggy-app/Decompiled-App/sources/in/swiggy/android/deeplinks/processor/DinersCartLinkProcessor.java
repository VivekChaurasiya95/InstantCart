package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IDinersCartLinkResolver;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.PayBillCartData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001PB=\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u00172\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170$H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170$*\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010/R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010/R.\u00101\u001a\b\u0012\u0004\u0012\u0002000\b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b1\u0010/\u0012\u0004\b6\u00107\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010/\u001a\u0004\bA\u00103\"\u0004\bB\u00105R\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001b\u0010N\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DinersCartLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDinersCartLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "dinersCartLinkResolver", "Landroid/content/SharedPreferences;", "sharedPreferences", "Ldagger/a;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/g;", "dinersCartStorage", "Lin/swiggy/android/analytics/newrelic/b;", "newrelicPerformanceUtils", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDinersCartLinkResolver;Landroid/content/SharedPreferences;Ldagger/a;Ldagger/a;)V", "Landroid/net/Uri;", "uri", "Landroid/content/Intent;", "navigateToRdpScreen", "(Landroid/net/Uri;)Landroid/content/Intent;", "", "isDinersSuccessScreen", "(Landroid/net/Uri;)Z", "", "isDarkTheme", "withDineoutTheme", "(Ljava/lang/String;Z)Ljava/lang/String;", "cartState", "webCartUrl", "buildDineoutWebviewUrl", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "baseUrl", "appendHtmlCacheEligible", "(Ljava/lang/String;)Ljava/lang/String;", "buildLegacyDineoutCartUrl", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "map", "", "saveDineoutLocalCart", "(Ljava/lang/String;Ljava/util/Map;)V", "buildCartParamMap", "(Landroid/net/Uri;)Ljava/util/Map;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroid/content/SharedPreferences;", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "getFeatureFlags", "()Ldagger/a;", "setFeatureFlags", "(Ldagger/a;)V", "getFeatureFlags$annotations", "()V", "Lin/swiggy/android/repositories/interfaces/a;", "mUser", "Lin/swiggy/android/repositories/interfaces/a;", "getMUser", "()Lin/swiggy/android/repositories/interfaces/a;", "setMUser", "(Lin/swiggy/android/repositories/interfaces/a;)V", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "getAppBuildDetails", "setAppBuildDetails", "Lin/swiggy/android/apputils/d0;", "themeManager", "Lin/swiggy/android/apputils/d0;", "getThemeManager", "()Lin/swiggy/android/apputils/d0;", "setThemeManager", "(Lin/swiggy/android/apputils/d0;)V", "corePluginSharedPreferences$delegate", "Lkotlin/Lazy;", "getCorePluginSharedPreferences", "()Landroid/content/SharedPreferences;", "corePluginSharedPreferences", "Companion", "in/swiggy/android/deeplinks/processor/l", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersCartLinkProcessor extends BaseLinkProcessor<IDinersCartLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private static final String CART = "CART";

    @NotNull
    private static final String DINEOUT_GET_LOCAL_CART_BILL_ISSUE = "DINEOUT_GET_LOCAL_CART_BILL_ISSUE";

    @NotNull
    private static final String TAG = "DinersCartLinkProcessor";
    public dagger.a appBuildDetails;

    /* JADX INFO: renamed from: corePluginSharedPreferences$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy corePluginSharedPreferences;

    @NotNull
    private final dagger.a dinersCartStorage;
    public dagger.a featureFlags;
    public in.swiggy.android.repositories.interfaces.a mUser;

    @NotNull
    private final dagger.a newrelicPerformanceUtils;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public in.swiggy.android.apputils.d0 themeManager;

    @NotNull
    public static final l Companion = new l();

    @NotNull
    private static final Set<String> HOSTS_WITH_DINEOUT_V2_LOADER_BG = kotlin.collections.x.U(new String[]{"cart", "buydealreview", "deal-detail"});

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersCartLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IDinersCartLinkResolver iDinersCartLinkResolver, @NotNull SharedPreferences sharedPreferences, @NotNull dagger.a aVar, @NotNull dagger.a aVar2) {
        super(swiggyApplication, iDinersCartLinkResolver);
        swiggyApplication.getClass();
        iDinersCartLinkResolver.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.sharedPreferences = sharedPreferences;
        this.dinersCartStorage = aVar;
        this.newrelicPerformanceUtils = aVar2;
        this.corePluginSharedPreferences = LazyKt.lazy(new com.moengage.core.internal.data.reports.l(swiggyApplication, 25));
    }

    private final String appendHtmlCacheEligible(String baseUrl) {
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        Object obj = getFeatureFlags().get();
        obj.getClass();
        String string = builderBuildUpon.appendQueryParameter("isHtmlCacheEligible", in.swiggy.android.commons.utils.c.y((IFeatureFlags) obj)).appendQueryParameter(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, in.swiggy.android.mndutils.litemode.a.a().a()).build().toString();
        string.getClass();
        return string;
    }

    private final Map<String, String> buildCartParamMap(Uri uri) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (Intrinsics.e(str, "posCtx")) {
                queryParameter = kotlin.text.x.t(queryParameter, "\\\"", "\"", false);
            }
            linkedHashMap.put(str, queryParameter);
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            if (StringsKt.T(lastPathSegment)) {
                lastPathSegment = null;
            }
            if (lastPathSegment != null) {
                linkedHashMap.put("restaurantID", lastPathSegment);
            }
        }
        if (!linkedHashMap.containsKey("state")) {
            if (Intrinsics.e(uri.getHost(), "steal-deal-cart")) {
                linkedHashMap.put("state", "STEAL_DEAL_CART");
            } else {
                linkedHashMap.put("state", "BILL_PAYMENT_CART");
            }
        }
        if (!linkedHashMap.containsKey("cartType")) {
            linkedHashMap.put("cartType", VoucherItemKt.DINEOUT);
        }
        String queryParameter2 = uri.getQueryParameter("lockedTotalBillAmount");
        if (queryParameter2 != null) {
            linkedHashMap.put("lockedTotalBillAmount", queryParameter2);
            if (!linkedHashMap.containsKey("totalBillAmount")) {
                linkedHashMap.put("totalBillAmount", queryParameter2);
            }
        }
        return linkedHashMap;
    }

    private final String buildDineoutWebviewUrl(Uri uri, String cartState, String webCartUrl) {
        Object obj = getFeatureFlags().get();
        obj.getClass();
        in.swiggy.android.doutils.d dVarI = com.payu.otpparser.d.I((IFeatureFlags) obj);
        if (!isDinersSuccessScreen(uri)) {
            if (Intrinsics.e(cartState, "TABLE_RESERVATION_CART")) {
                return appendHtmlCacheEligible(dVarI.getTableReservationCart());
            }
            return Intrinsics.e(cartState, "BILL_PAYMENT_CART") ? appendHtmlCacheEligible(dVarI.getBillPaymentCart()) : buildLegacyDineoutCartUrl(webCartUrl, cartState);
        }
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        String str = (String) CollectionsKt.d0(pathSegments);
        if (str == null) {
            str = "";
        }
        String string = Uri.parse(dVarI.getSuccessPage()).buildUpon().appendQueryParameter("orderId", str).build().toString();
        string.getClass();
        return string;
    }

    private final String buildLegacyDineoutCartUrl(String webCartUrl, String cartState) {
        Uri.Builder builderClearQuery = Uri.parse(webCartUrl).buildUpon().clearQuery();
        builderClearQuery.appendQueryParameter("flow", "dineoutcart");
        builderClearQuery.appendQueryParameter("state", cartState);
        Object obj = getFeatureFlags().get();
        obj.getClass();
        builderClearQuery.appendQueryParameter("isHtmlCacheEligible", in.swiggy.android.commons.utils.c.y((IFeatureFlags) obj));
        builderClearQuery.appendQueryParameter(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, in.swiggy.android.mndutils.litemode.a.a().a());
        String string = builderClearQuery.build().toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences corePluginSharedPreferences_delegate$lambda$0(SwiggyApplication swiggyApplication) {
        return swiggyApplication.getApplicationContext().getSharedPreferences("core.plugin.data.storage", 0);
    }

    private final SharedPreferences getCorePluginSharedPreferences() {
        Object f87262a = this.corePluginSharedPreferences.getF87262a();
        f87262a.getClass();
        return (SharedPreferences) f87262a;
    }

    public static /* synthetic */ void getFeatureFlags$annotations() {
    }

    private final boolean isDinersSuccessScreen(Uri uri) {
        return Intrinsics.e(uri != null ? uri.getHost() : null, "deal-detail");
    }

    private final Intent navigateToRdpScreen(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null || StringsKt.T(lastPathSegment)) {
            lastPathSegment = null;
        }
        if (lastPathSegment == null) {
            return null;
        }
        String strConcat = "swiggydiners://details/".concat(lastPathSegment);
        Intent intent = new Intent(getMApp(), (Class<?>) DineoutRestaurantDetailActivity.class);
        intent.putExtra("deeplink", strConcat);
        intent.putExtra("landingActivity", "details");
        intent.addFlags(268435456);
        return intent;
    }

    private final void saveDineoutLocalCart(String cartState, Map<String, String> map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        try {
            if (Intrinsics.e(cartState, "BILL_PAYMENT_CART")) {
                String str9 = map.get("restaurantID");
                String str10 = str9 == null ? "" : str9;
                String str11 = map.get("restaurantID");
                String str12 = str11 == null ? "" : str11;
                String str13 = map.get("partnerUserId");
                String str14 = str13 == null ? "" : str13;
                String str15 = map.get("dealCategory");
                String str16 = null;
                if (str15 != null) {
                    if (StringsKt.T(str15)) {
                        str15 = null;
                    }
                    str = str15;
                } else {
                    str = null;
                }
                String str17 = map.get("cartType");
                if (str17 != null) {
                    if (StringsKt.T(str17)) {
                        str17 = VoucherItemKt.DINEOUT;
                    }
                    str2 = str17;
                } else {
                    str2 = VoucherItemKt.DINEOUT;
                }
                String str18 = map.get("totalBillAmount");
                String str19 = str18 == null ? "" : str18;
                String str20 = map.get("distanceFromRx");
                String str21 = str20 == null ? "" : str20;
                String str22 = map.get("state");
                if (str22 != null) {
                    if (StringsKt.T(str22)) {
                        str22 = "BILL_PAYMENT_CART";
                    }
                    str3 = str22;
                } else {
                    str3 = "BILL_PAYMENT_CART";
                }
                String str23 = map.get("ticketCtx");
                if (str23 != null) {
                    if (StringsKt.T(str23)) {
                        str23 = null;
                    }
                    str4 = str23;
                } else {
                    str4 = null;
                }
                String str24 = map.get("posCtx");
                if (str24 != null) {
                    if (StringsKt.T(str24)) {
                        str24 = null;
                    }
                    str5 = str24;
                } else {
                    str5 = null;
                }
                String str25 = map.get("couponCode");
                if (str25 != null) {
                    if (StringsKt.T(str25)) {
                        str25 = null;
                    }
                    str6 = str25;
                } else {
                    str6 = null;
                }
                String str26 = map.get(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID);
                if (str26 != null) {
                    if (StringsKt.T(str26)) {
                        str26 = null;
                    }
                    str7 = str26;
                } else {
                    str7 = null;
                }
                String str27 = map.get("restaurantTip");
                Integer intOrNull = str27 != null ? StringsKt.toIntOrNull(str27) : null;
                String str28 = map.get("parentOrderId");
                if (str28 != null) {
                    if (StringsKt.T(str28)) {
                        str28 = null;
                    }
                    str8 = str28;
                } else {
                    str8 = null;
                }
                String str29 = map.get("subscriptionPlanId");
                if (str29 != null && !StringsKt.T(str29)) {
                    str16 = str29;
                }
                PayBillCartData payBillCartData = new PayBillCartData(str10, str12, str14, str7, str8, str, (String) null, str2, str19, str21, str3, str4, str5, str6, intOrNull, str16, in.swiggy.android.mndutils.litemode.a.e(), 64, (DefaultConstructorMarker) null);
                if (StringsKt.T(payBillCartData.getTotalBillAmount()) || kotlin.text.w.f(payBillCartData.getTotalBillAmount()) == null) {
                    ((in.swiggy.android.analytics.newrelic.b) this.newrelicPerformanceUtils.get()).a(DINEOUT_GET_LOCAL_CART_BILL_ISSUE, o0.b(new Pair(CART, payBillCartData.toString())));
                }
                in.swiggy.android.docart.persistance.a aVar = (in.swiggy.android.docart.persistance.a) ((in.swiggy.android.swiggylynx.plugin.dinersCart.g) this.dinersCartStorage.get());
                aVar.getClass();
                aVar.d("BILL_PAYMENT_CART", payBillCartData);
            }
        } catch (Exception e2) {
            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) this.newrelicPerformanceUtils.get();
            Pair pair = new Pair("cart_state", cartState);
            String str30 = map.get("restaurantID");
            Pair pair2 = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str30 != null ? str30 : "");
            String message = e2.getMessage();
            if (message == null) {
                message = e2.toString();
            }
            bVar.a("dineout_cart_save_failed", p0.g(pair, pair2, new Pair(LogLevel.EXCEPTION, message)));
            try {
                kotlin.k kVar = Result.b;
                ((in.swiggy.android.docart.persistance.a) ((in.swiggy.android.swiggylynx.plugin.dinersCart.g) this.dinersCartStorage.get())).a("BILL_PAYMENT_CART");
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
            in.swiggy.android.commons.utils.w.l(TAG, e2);
        }
    }

    private final String withDineoutTheme(String str, boolean z) {
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            String str2 = (String) obj;
            if (!Intrinsics.e(str2, "darkTheme") && !Intrinsics.e(str2, CollectionLinkProcessor.THEME)) {
                arrayList.add(obj);
            }
        }
        for (String str3 : arrayList) {
            List<String> queryParameters = uri.getQueryParameters(str3);
            queryParameters.getClass();
            Iterator<T> it = queryParameters.iterator();
            while (it.hasNext()) {
                builderClearQuery.appendQueryParameter(str3, (String) it.next());
            }
        }
        String string = builderClearQuery.appendQueryParameter("darkTheme", String.valueOf(z)).appendQueryParameter(CollectionLinkProcessor.THEME, "dineout").build().toString();
        string.getClass();
        return string;
    }

    @NotNull
    public final dagger.a getAppBuildDetails() {
        dagger.a aVar = this.appBuildDetails;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        dagger.a aVar = this.featureFlags;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.a getMUser() {
        in.swiggy.android.repositories.interfaces.a aVar = this.mUser;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    @NotNull
    public final in.swiggy.android.apputils.d0 getThemeManager() {
        in.swiggy.android.apputils.d0 d0Var = this.themeManager;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        String string3;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        if (!((in.swiggy.android.repositories.saveablecontexts.f) getMUser()).T()) {
            uri.getClass();
            Intent intentNavigateToRdpScreen = navigateToRdpScreen(uri);
            if (intentNavigateToRdpScreen != null) {
                return intentNavigateToRdpScreen;
            }
        }
        boolean zE = Intrinsics.e(uri.getHost(), "digital-menu");
        boolean zE2 = Intrinsics.e(uri.getHost(), "steal-deal-cart");
        Map<String, String> mapBuildCartParamMap = buildCartParamMap(uri);
        in.swiggy.android.tejas.feature.common.a aVarA = in.swiggy.android.mndutils.litemode.a.a();
        mapBuildCartParamMap.put(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, aVarA.a());
        String str = mapBuildCartParamMap.get("state");
        if (str == null) {
            str = "";
        }
        boolean z3 = false;
        if (str.equalsIgnoreCase("EVENT_BOOKING_CART")) {
            z = true;
        } else {
            String str2 = mapBuildCartParamMap.get("dealCategory");
            if (kotlin.text.x.q(str2 != null ? StringsKt.m0(str2, "?", str2) : null, "EVENTS", true)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z4 = (zE || z) ? false : true;
        if (z4 && getThemeManager().i()) {
            z3 = true;
        }
        if (z4) {
            mapBuildCartParamMap.put("darkTheme", String.valueOf(z3));
        }
        boolean z5 = Boolean.parseBoolean(mapBuildCartParamMap.get("darkTheme"));
        getCorePluginSharedPreferences().edit().putString("dineoutCartInfo", in.swiggy.android.tejas.commons.utils.a.a().c(mapBuildCartParamMap)).apply();
        saveDineoutLocalCart(str, mapBuildCartParamMap);
        HashMap mapS = com.airbnb.lottie.compose.a.s(SubscriptionPurchaseResolver.QUERY_PARAM_BL, "dineout", "marketplaceCategory", "dining");
        mapS.put("showsuccessscreen", "true");
        mapS.put("service-line", VoucherItemKt.DINEOUT);
        if (!zE) {
            mapS.put("dark-theme", String.valueOf(z5));
        }
        mapS.put("x-web-checkout-flow", "dineoutcart");
        mapS.put(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, aVarA.a());
        if (CollectionsKt.N(HOSTS_WITH_DINEOUT_V2_LOADER_BG, uri.getHost()) && !z) {
            mapS.put("applyDineoutV2LoaderBg", "true");
        }
        if (zE) {
            String str3 = "https://swiggy.com/dineout/qr/cart-orders/";
            if (((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) getAppBuildDetails().get())).f() && (string3 = this.sharedPreferences.getString("digital_menu_cart_url", "")) != null && string3.length() != 0) {
                str3 = string3;
            }
            String queryParameter = uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("table_id");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            String queryParameter3 = uri.getQueryParameter("parent_order_id");
            z2 = zE2;
            string = Uri.parse(str3).buildUpon().appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID, queryParameter).appendQueryParameter("table_id", queryParameter2).appendQueryParameter("parent_order_id", queryParameter3 == null ? "" : queryParameter3).build().toString();
            string.getClass();
        } else {
            z2 = zE2;
            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) getAppBuildDetails().get())).f() || (string = this.sharedPreferences.getString("web_cart_url", "")) == null || string.length() == 0) {
                string = "https://payments.swiggy.com/?flow=cart";
            } else {
                mapS.put("payment-secret-key", "22ZsWnFBjrQc2vu6eqQE");
            }
        }
        if (!zE) {
            if (z2) {
                string = "https://payments.swiggy.com/static-html/static-steal-deal-dineout-cart/?state=STEAL_DEAL_CART";
                if (((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) getAppBuildDetails().get())).f() && (string2 = this.sharedPreferences.getString("steal_deal_cart_url", "")) != null && string2.length() != 0) {
                    string = string2;
                }
            } else {
                string = buildDineoutWebviewUrl(uri, str, string);
            }
        }
        if (z4) {
            string = withDineoutTheme(string, z3);
        }
        Set setB = x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData(null));
        Application mApp = getMApp();
        LynxData lynxData = new LynxData(string, false, -9, mapS, setB, null, false, null, 226, null);
        Intent intent2 = new Intent(mApp, (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION).b());
        if (!zE) {
            intent2.putExtra("darkTheme", z5);
        }
        return intent2;
    }

    public final void setAppBuildDetails(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.appBuildDetails = aVar;
    }

    public final void setFeatureFlags(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.featureFlags = aVar;
    }

    public final void setMUser(@NotNull in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        this.mUser = aVar;
    }

    public final void setThemeManager(@NotNull in.swiggy.android.apputils.d0 d0Var) {
        d0Var.getClass();
        this.themeManager = d0Var;
    }
}
