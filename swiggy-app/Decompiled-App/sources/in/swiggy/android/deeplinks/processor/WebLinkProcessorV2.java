package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IWebLinkResolverV2;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001_B\u008b\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\b\u0001\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020/2\u0006\u00106\u001a\u00020/H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u0002032\u0006\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020/2\u0006\u0010;\u001a\u00020,2\u0006\u00106\u001a\u00020/H\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010>R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010KR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010OR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010PR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010QR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010RR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010SR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010TR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010UR(\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lin/swiggy/android/deeplinks/processor/WebLinkProcessorV2;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IWebLinkResolverV2;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "webLinkResolver", "Lin/swiggy/android/apputils/swiggymoneywallet/d;", "swiggyMoneyWalletUtil", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/feature/payment/services/interfaces/a;", "paymentCartObjectService", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/repositories/interfaces/b;", "xpExperimentContext", "Lin/swiggy/android/repositories/cart/services/IFoodCartMetadataService;", "foodCartMetadataService", "Lin/swiggy/grouporder/m;", "groupOrderingSessionHandler", "Lin/swiggy/android/analytics/interfaces/a;", "swiggyEventHandler", "Lin/swiggy/android/analytics/newrelic/b;", "newrelicPerformanceUtils", "Lin/swiggy/android/apputils/bottombar/c;", "dashWebLinkProcessorUtils", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "Lin/swiggy/android/repositories/cart/interfaces/c;", "cartPrefetchService", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IWebLinkResolverV2;Lin/swiggy/android/apputils/swiggymoneywallet/d;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/feature/payment/services/interfaces/a;Landroid/content/SharedPreferences;Lin/swiggy/android/repositories/interfaces/b;Lin/swiggy/android/repositories/cart/services/IFoodCartMetadataService;Lin/swiggy/grouporder/m;Lin/swiggy/android/analytics/interfaces/a;Lin/swiggy/android/analytics/newrelic/b;Lin/swiggy/android/apputils/bottombar/c;Lin/swiggy/android/commoninterfaces/a;Lin/swiggy/android/commoninterfaces/d;Lin/swiggy/android/repositories/cart/interfaces/c;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;)V", "Landroid/net/Uri;", "data", "getLinkUri", "(Landroid/net/Uri;)Landroid/net/Uri;", "", "isFullScreen", "(Landroid/net/Uri;)Z", "", "getFlowId", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", WebLinkProcessorV2.OBJECT_VALUE, "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "startActivity", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/Intent;)V", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/apputils/swiggymoneywallet/d;", "Lin/swiggy/android/repositories/interfaces/a;", "getUser", "()Lin/swiggy/android/repositories/interfaces/a;", "Lin/swiggy/android/feature/payment/services/interfaces/a;", "getPaymentCartObjectService", "()Lin/swiggy/android/feature/payment/services/interfaces/a;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "Lin/swiggy/android/repositories/interfaces/b;", "getXpExperimentContext", "()Lin/swiggy/android/repositories/interfaces/b;", "Lin/swiggy/android/repositories/cart/services/IFoodCartMetadataService;", "Lin/swiggy/grouporder/m;", "getGroupOrderingSessionHandler", "()Lin/swiggy/grouporder/m;", "Lin/swiggy/android/analytics/interfaces/a;", "Lin/swiggy/android/analytics/newrelic/b;", "Lin/swiggy/android/apputils/bottombar/c;", "Lin/swiggy/android/commoninterfaces/a;", "Lin/swiggy/android/commoninterfaces/d;", "Lin/swiggy/android/repositories/cart/interfaces/c;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Ldagger/a;", "Lin/swiggy/android/apputils/d0;", "themeManager", "Ldagger/a;", "getThemeManager", "()Ldagger/a;", "setThemeManager", "(Ldagger/a;)V", "Companion", "in/swiggy/android/deeplinks/processor/n0", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class WebLinkProcessorV2 extends BaseLinkProcessor<IWebLinkResolverV2> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    public static final n0 Companion = new n0();

    @NotNull
    private static final String EVENT_NAME = "swiggy_external_deeplink_webview";

    @NotNull
    private static final String KEY_URL = "url";

    @NotNull
    private static final String OBJECT_VALUE = "renderTarget";
    private static final String TAG = "WebLinkProcessorV2";

    @NotNull
    private static final String UNENCODED_URL = "unencoded_url";

    @NotNull
    private final in.swiggy.android.commoninterfaces.d buildConfigDataProvider;

    @NotNull
    private final in.swiggy.android.repositories.cart.interfaces.c cartPrefetchService;

    @NotNull
    private final in.swiggy.android.apputils.bottombar.c dashWebLinkProcessorUtils;

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final IFoodCartMetadataService foodCartMetadataService;

    @NotNull
    private final in.swiggy.grouporder.m groupOrderingSessionHandler;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    @NotNull
    private final in.swiggy.android.analytics.newrelic.b newrelicPerformanceUtils;

    @NotNull
    private final in.swiggy.android.feature.payment.services.interfaces.a paymentCartObjectService;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final in.swiggy.android.analytics.interfaces.a swiggyEventHandler;

    @NotNull
    private final in.swiggy.android.apputils.swiggymoneywallet.d swiggyMoneyWalletUtil;
    public dagger.a themeManager;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a user;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.b xpExperimentContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLinkProcessorV2(@NotNull CommonAppApplication commonAppApplication, @NotNull IWebLinkResolverV2 iWebLinkResolverV2, @NotNull in.swiggy.android.apputils.swiggymoneywallet.d dVar, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull in.swiggy.android.feature.payment.services.interfaces.a aVar2, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.repositories.interfaces.b bVar, @NotNull IFoodCartMetadataService iFoodCartMetadataService, @NotNull in.swiggy.grouporder.m mVar, @NotNull in.swiggy.android.analytics.interfaces.a aVar3, @NotNull in.swiggy.android.analytics.newrelic.b bVar2, @NotNull in.swiggy.android.apputils.bottombar.c cVar, @NotNull in.swiggy.android.commoninterfaces.a aVar4, @NotNull in.swiggy.android.commoninterfaces.d dVar2, @NotNull in.swiggy.android.repositories.cart.interfaces.c cVar2, @NotNull IFeatureFlags iFeatureFlags) {
        super(commonAppApplication, iWebLinkResolverV2);
        commonAppApplication.getClass();
        iWebLinkResolverV2.getClass();
        dVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        iFoodCartMetadataService.getClass();
        mVar.getClass();
        aVar3.getClass();
        bVar2.getClass();
        cVar.getClass();
        aVar4.getClass();
        dVar2.getClass();
        cVar2.getClass();
        iFeatureFlags.getClass();
        this.swiggyMoneyWalletUtil = dVar;
        this.user = aVar;
        this.paymentCartObjectService = aVar2;
        this.sharedPreferences = sharedPreferences;
        this.xpExperimentContext = bVar;
        this.foodCartMetadataService = iFoodCartMetadataService;
        this.groupOrderingSessionHandler = mVar;
        this.swiggyEventHandler = aVar3;
        this.newrelicPerformanceUtils = bVar2;
        this.dashWebLinkProcessorUtils = cVar;
        this.kClassProvider = aVar4;
        this.buildConfigDataProvider = dVar2;
        this.cartPrefetchService = cVar2;
        this.featureFlags = iFeatureFlags;
    }

    private final String getFlowId(Uri data) {
        return data.getQueryParameter("flow_id");
    }

    private final Uri getLinkUri(Uri data) {
        String queryParameter = data.getQueryParameter("webview_url");
        if (queryParameter != null) {
            return Uri.parse(queryParameter);
        }
        return null;
    }

    private final boolean isFullScreen(Uri data) {
        return data.getBooleanQueryParameter("is_fullscreen", false);
    }

    @NotNull
    public final in.swiggy.grouporder.m getGroupOrderingSessionHandler() {
        return this.groupOrderingSessionHandler;
    }

    @NotNull
    public final in.swiggy.android.feature.payment.services.interfaces.a getPaymentCartObjectService() {
        return this.paymentCartObjectService;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final dagger.a getThemeManager() {
        dagger.a aVar = this.themeManager;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.a getUser() {
        return this.user;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.b getXpExperimentContext() {
        return this.xpExperimentContext;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x022b  */
    /* JADX WARN: Code duplicated, block: B:123:0x022e  */
    /* JADX WARN: Code duplicated, block: B:126:0x023e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0264 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0266  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0306  */
    /* JADX WARN: Code duplicated, block: B:146:0x030d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0319  */
    /* JADX WARN: Code duplicated, block: B:153:0x0330 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:166:0x03de  */
    /* JADX WARN: Code duplicated, block: B:167:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:170:0x045e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0460  */
    /* JADX WARN: Code duplicated, block: B:173:0x0464  */
    /* JADX WARN: Code duplicated, block: B:174:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:177:0x0506  */
    /* JADX WARN: Code duplicated, block: B:179:0x050f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0512  */
    /* JADX WARN: Code duplicated, block: B:183:0x051f  */
    /* JADX WARN: Code duplicated, block: B:184:0x052a  */
    /* JADX WARN: Code duplicated, block: B:187:0x054d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String queryParameter;
        boolean z;
        JSONObject jSONObject;
        boolean z2;
        boolean z3;
        boolean booleanQueryParameter;
        boolean z4;
        Set set;
        boolean z5;
        String str;
        String str2;
        String str3;
        boolean z6;
        String str4;
        boolean z7;
        boolean z8;
        boolean z9;
        int i2;
        boolean z10;
        boolean z11;
        String str5;
        String str6;
        Set set2;
        LynxData lynxData;
        LynxData lynxData2;
        Uri data;
        String flowId;
        Bundle extras;
        String string;
        Bundle extras2;
        String str7;
        boolean z12;
        boolean z13;
        Class cls;
        Intent intent2;
        SwiggyLynxPluginData.IrctcPluginData irctcPluginData;
        String str8;
        String str9;
        String str10;
        Class cls2;
        String str11;
        LynxData lynxData3;
        String str12;
        String cartSource$default;
        String str13;
        String string2;
        Uri linkUri;
        String queryParameter2;
        String queryParameter3;
        String query;
        String queryParameter4;
        intent.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setJ = EmptySet.f87282a;
        Uri data2 = intent.getData();
        boolean z14 = (data2 == null || (queryParameter4 = data2.getQueryParameter("payment_plugin")) == null) ? false : Boolean.parseBoolean(queryParameter4);
        Uri data3 = intent.getData();
        boolean zK = (data3 == null || (query = data3.getQuery()) == null) ? false : StringsKt.K(query, "file-upload", false);
        Uri data4 = intent.getData();
        boolean z15 = (data4 == null || (queryParameter3 = data4.getQueryParameter("cart_plugin")) == null) ? false : Boolean.parseBoolean(queryParameter3);
        Uri data5 = intent.getData();
        boolean z16 = (data5 == null || (queryParameter2 = data5.getQueryParameter("isQuiz")) == null) ? false : Boolean.parseBoolean(queryParameter2);
        Uri data6 = intent.getData();
        if (data6 != null) {
            String query2 = data6.getQuery();
            queryParameter = (query2 == null || !StringsKt.K(query2, "group_cart_id", false) || (linkUri = getLinkUri(data6)) == null) ? null : linkUri.getQueryParameter("group_cart_id");
        } else {
            queryParameter = null;
        }
        Uri data7 = intent.getData();
        boolean zO = com.facebook.appevents.j.O(data7 != null ? data7.getQueryParameter("isFromBottomBar") : null, false);
        Bundle extras3 = intent.getExtras();
        boolean z17 = extras3 != null ? extras3.getBoolean("overrideJSBridgeHeadersWithPassedValues") : false;
        Uri data8 = intent.getData();
        String queryParameter5 = data8 != null ? data8.getQueryParameter("httpHeaders") : null;
        Bundle extras4 = intent.getExtras();
        String string3 = extras4 != null ? extras4.getString("httpHeaders") : null;
        JSONObject jSONObject2 = new JSONObject();
        if (queryParameter5 != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(queryParameter5);
                Iterator<String> itKeys = jSONObject3.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Iterator<String> it = itKeys;
                    jSONObject2.put(next, jSONObject3.getString(next));
                    itKeys = it;
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l(TAG, e2);
            }
        }
        if (string3 != null) {
            try {
                JSONObject jSONObject4 = new JSONObject(string3);
                Iterator<String> itKeys2 = jSONObject4.keys();
                itKeys2.getClass();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject2.put(next2, jSONObject4.getString(next2));
                }
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.l(TAG, e3);
            }
        }
        Uri data9 = intent.getData();
        String strE = in.swiggy.android.discovery.services.b0.E(in.swiggy.android.discovery.services.b0.s(data9 != null ? String.valueOf(getLinkUri(data9)) : LynxData.DEFAULT_URL, ((in.swiggy.android.apputils.d0) getThemeManager().get()).i()));
        try {
            String strValueOf = String.valueOf(intent.getData());
            String strDecode = URLDecoder.decode(StringsKt.j0(strValueOf, "webview_url=", strValueOf), StandardCharsets.UTF_8.toString());
            strDecode.getClass();
            if (strE.equals(StringsKt.m0(strDecode, "&is_promoted=", strDecode))) {
                z = zK;
                jSONObject = jSONObject2;
            } else {
                z = zK;
                jSONObject = jSONObject2;
                try {
                    this.newrelicPerformanceUtils.h(UNENCODED_URL, p0.i(new Pair("complete_url", strValueOf), new Pair("webview_url", strE)));
                } catch (Exception e4) {
                    e = e4;
                    in.swiggy.android.commons.utils.w.l(TAG, e);
                }
            }
        } catch (Exception e5) {
            e = e5;
            z = zK;
            jSONObject = jSONObject2;
        }
        boolean zK2 = StringsKt.K(strE, "state=GIFTING_CART", false);
        this.dashWebLinkProcessorUtils.getClass();
        boolean zB = in.swiggy.android.apputils.bottombar.c.b(strE);
        Uri data10 = intent.getData();
        boolean zIsFullScreen = data10 != null ? isFullScreen(data10) : false;
        Uri data11 = intent.getData();
        boolean zE = Intrinsics.e(data11 != null ? data11.getQueryParameter(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME) : null, "transparent");
        Uri uri = Uri.parse(strE);
        boolean z18 = z16;
        boolean zQ = kotlin.text.x.q(uri.getQueryParameter(CollectionLinkProcessor.THEME), "dineout", true);
        boolean z19 = (zQ && uri.getQueryParameter("darkTheme") == null) ? false : true;
        if (!zQ) {
            z2 = false;
            Uri data12 = intent.getData();
            if (data12 != null) {
                booleanQueryParameter = data12.getBooleanQueryParameter("darkTheme", false);
            } else {
                z3 = false;
            }
            if (!StringsKt.K(strE, "/my-account/refunds", z2) || StringsKt.K(strE, "/my-account/payment-history", z2)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z) {
                setJ = z0.j(setJ, SwiggyLynxPluginData.FileUploadPluginData.f64927a);
            }
            set = setJ;
            if (this.swiggyMoneyWalletUtil.b(strE)) {
                z5 = z14;
                str = "isQuiz";
                lynxData = this.swiggyMoneyWalletUtil.c(strE);
                str2 = "darkTheme";
                str3 = "overrideJSBridgeHeadersWithPassedValues";
                z6 = z17;
                str4 = "httpHeaders";
                z7 = zB;
                z8 = z15;
                z9 = z18;
                i2 = 1;
                z10 = zK2;
                z11 = z3;
                str5 = strE;
                str6 = queryParameter;
            } else {
                if (z14) {
                    z5 = z14;
                    str = "isQuiz";
                    str2 = "darkTheme";
                    str3 = "overrideJSBridgeHeadersWithPassedValues";
                    z6 = z17;
                    str4 = "httpHeaders";
                    z7 = zB;
                    z8 = z15;
                    z9 = z18;
                    i2 = 1;
                    z10 = zK2;
                    z11 = z3;
                    str5 = strE;
                    str6 = queryParameter;
                    if (z4) {
                        lynxData2 = new LynxData(str5, false, 1123, linkedHashMap, null, null, false, null, 242, null);
                    } else {
                        set2 = set;
                        lynxData = new LynxData(str5, false, 0, linkedHashMap, set2, null, false, null, 230, null);
                    }
                    data = intent.getData();
                    if (data != null) {
                        flowId = getFlowId(data);
                    } else {
                        flowId = null;
                    }
                    extras = intent.getExtras();
                    if (extras != null || (string = extras.getString("cartSource")) == null) {
                        string = "";
                    }
                    extras2 = intent.getExtras();
                    if (extras2 != null || (string2 = extras2.getString("cartEntry")) == null) {
                        str7 = "";
                    } else {
                        str7 = string2;
                    }
                    if (this.groupOrderingSessionHandler.i() && str6 != null && str6.length() != 0) {
                        String strM = defpackage.w.m(str5, "&group_cart_id=", str6);
                        IFoodCartMetadataService.retainCartSource$default(this.foodCartMetadataService, null, string, i2, null);
                        SharedPreferences sharedPreferences = this.sharedPreferences;
                        in.swiggy.android.repositories.interfaces.b bVar = this.xpExperimentContext;
                        IFeatureFlags iFeatureFlags = this.featureFlags;
                        String strF = ((in.swiggy.android.feature.payment.services.a) this.paymentCartObjectService).f();
                        String cartSource$default2 = IFoodCartMetadataService.getCartSource$default(this.foodCartMetadataService, null, i2, null);
                        in.swiggy.android.foodcart.f fVar = new in.swiggy.android.foodcart.f(zO, strF, cartSource$default2 == null ? "" : cartSource$default2, str7, null, null, 960);
                        this.buildConfigDataProvider.getClass();
                        LynxData lynxDataA = in.swiggy.android.foodcart.e.a(sharedPreferences, bVar, iFeatureFlags, fVar, "https://payments.swiggy.com/?flow=cart", false, this.cartPrefetchService, null, null, null, 928);
                        LynxData lynxData4 = new LynxData(strM, false, 0, lynxDataA.getHeaders(), lynxDataA.getPluginSet(), null, false, null, 230, null);
                        Application mApp = getMApp();
                        this.kClassProvider.getClass();
                        Intent intent3 = new Intent(mApp, (Class<?>) ViewCartLynxActivity.class);
                        intent3.putExtra("landingActivity", "webviewV2");
                        intent3.putExtra("flow_id", flowId);
                        intent3.putExtra("lynxData", lynxData4);
                        return intent3;
                    }
                    if (z10) {
                        IFoodCartMetadataService.retainCartSource$default(this.foodCartMetadataService, null, string, i2, null);
                        SharedPreferences sharedPreferences2 = this.sharedPreferences;
                        in.swiggy.android.repositories.interfaces.b bVar2 = this.xpExperimentContext;
                        IFeatureFlags iFeatureFlags2 = this.featureFlags;
                        String strF2 = ((in.swiggy.android.feature.payment.services.a) this.paymentCartObjectService).f();
                        cartSource$default = IFoodCartMetadataService.getCartSource$default(this.foodCartMetadataService, null, i2, null);
                        if (cartSource$default == null) {
                            str13 = "";
                        } else {
                            str13 = cartSource$default;
                        }
                        in.swiggy.android.foodcart.f fVar2 = new in.swiggy.android.foodcart.f(zO, strF2, str13, str7, null, null, 960);
                        this.buildConfigDataProvider.getClass();
                        Map<String, String> headers = in.swiggy.android.foodcart.e.a(sharedPreferences2, bVar2, iFeatureFlags2, fVar2, "https://payments.swiggy.com/?flow=cart", true, this.cartPrefetchService, null, null, null, 896).getHeaders();
                        SwiggyLynxPluginData.CartLynxPluginData cartLynxPluginData = new SwiggyLynxPluginData.CartLynxPluginData();
                        SwiggyLynxPluginData.PaymentLynxPluginData paymentLynxPluginData = new SwiggyLynxPluginData.PaymentLynxPluginData();
                        SwiggyLynxPluginData[] swiggyLynxPluginDataArr = new SwiggyLynxPluginData[2];
                        swiggyLynxPluginDataArr[0] = cartLynxPluginData;
                        swiggyLynxPluginDataArr[i2] = paymentLynxPluginData;
                        LynxData lynxData5 = new LynxData(str5, false, 0, headers, z0.i(kotlin.collections.x.U(swiggyLynxPluginDataArr), set2), null, false, null, 230, null);
                        Application mApp2 = getMApp();
                        this.kClassProvider.getClass();
                        Intent intent4 = new Intent(mApp2, (Class<?>) ViewCartLynxActivity.class);
                        intent4.putExtra("landingActivity", "webviewV2");
                        intent4.putExtra("flow_id", flowId);
                        intent4.putExtra("lynxData", lynxData5);
                        return intent4;
                    }
                    if (z8) {
                        z12 = i2;
                        String str14 = flowId;
                        z13 = z11;
                        if (zE) {
                            cls = LynxActivityTransparent.class;
                        } else {
                            cls = LynxActivity.class;
                        }
                        intent2 = new Intent(getMApp(), (Class<?>) cls);
                        if (z7) {
                            intent2.putExtra("isInstamart", z12);
                            intent2.putExtra("landingActivity", "instamart");
                        } else {
                            intent2.putExtra("landingActivity", "webviewV2");
                        }
                        intent2.putExtra("flow_id", str14);
                        boolean z20 = z9;
                        intent2.putExtra(str, z20);
                        intent2.putExtra("show_dash_loaders", z20);
                        intent2.putExtra(str4, JSONObjectInstrumentation.toString(jSONObject));
                        intent2.putExtra(str3, z6);
                        if (z19) {
                            intent2.putExtra(str2, z13);
                        }
                        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, zIsFullScreen, null, null, null, null, null, 124).b());
                        return intent2;
                    }
                    irctcPluginData = SwiggyLynxPluginData.IrctcPluginData.f64928a;
                    if (z5) {
                        LinkedHashSet linkedHashSetI = z0.i(z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData())), x0.b(irctcPluginData)), set2);
                        str9 = "landingActivity";
                        str8 = flowId;
                        str10 = "lynxData";
                        str11 = "webviewV2";
                        cls2 = ViewCartLynxActivity.class;
                        lynxData3 = new LynxData(str5, false, 0, linkedHashMap, linkedHashSetI, null, false, null, 230, null);
                        str12 = "flow_id";
                    } else {
                        str8 = flowId;
                        str9 = "landingActivity";
                        str10 = "lynxData";
                        cls2 = ViewCartLynxActivity.class;
                        str11 = "webviewV2";
                        str12 = "flow_id";
                        lynxData3 = new LynxData(str5, false, 0, linkedHashMap, z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(irctcPluginData)), set2), null, false, null, 230, null);
                    }
                    Application mApp3 = getMApp();
                    this.kClassProvider.getClass();
                    Intent intent5 = new Intent(mApp3, (Class<?>) cls2);
                    intent5.putExtra(str9, str11);
                    intent5.putExtra(str12, str8);
                    intent5.putExtra(str10, lynxData3);
                    return intent5;
                }
                z6 = z17;
                str4 = "httpHeaders";
                str3 = "overrideJSBridgeHeadersWithPassedValues";
                z5 = z14;
                str = "isQuiz";
                z7 = zB;
                z8 = z15;
                z9 = z18;
                str2 = "darkTheme";
                str6 = queryParameter;
                i2 = 1;
                z10 = zK2;
                z11 = z3;
                str5 = strE;
                lynxData2 = new LynxData(str5, false, 0, linkedHashMap, z0.i(x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData()), set), null, false, null, 230, null);
                lynxData = lynxData2;
            }
            set2 = set;
            data = intent.getData();
            if (data != null) {
                flowId = getFlowId(data);
            } else {
                flowId = null;
            }
            extras = intent.getExtras();
            if (extras != null) {
                string = "";
            } else {
                string = "";
            }
            extras2 = intent.getExtras();
            if (extras2 != null) {
                str7 = "";
            } else {
                str7 = "";
            }
            if (this.groupOrderingSessionHandler.i()) {
            }
            if (z10) {
                IFoodCartMetadataService.retainCartSource$default(this.foodCartMetadataService, null, string, i2, null);
                SharedPreferences sharedPreferences3 = this.sharedPreferences;
                in.swiggy.android.repositories.interfaces.b bVar3 = this.xpExperimentContext;
                IFeatureFlags iFeatureFlags3 = this.featureFlags;
                String strF3 = ((in.swiggy.android.feature.payment.services.a) this.paymentCartObjectService).f();
                cartSource$default = IFoodCartMetadataService.getCartSource$default(this.foodCartMetadataService, null, i2, null);
                if (cartSource$default == null) {
                    str13 = "";
                } else {
                    str13 = cartSource$default;
                }
                in.swiggy.android.foodcart.f fVar3 = new in.swiggy.android.foodcart.f(zO, strF3, str13, str7, null, null, 960);
                this.buildConfigDataProvider.getClass();
                Map<String, String> headers2 = in.swiggy.android.foodcart.e.a(sharedPreferences3, bVar3, iFeatureFlags3, fVar3, "https://payments.swiggy.com/?flow=cart", true, this.cartPrefetchService, null, null, null, 896).getHeaders();
                SwiggyLynxPluginData.CartLynxPluginData cartLynxPluginData2 = new SwiggyLynxPluginData.CartLynxPluginData();
                SwiggyLynxPluginData.PaymentLynxPluginData paymentLynxPluginData2 = new SwiggyLynxPluginData.PaymentLynxPluginData();
                SwiggyLynxPluginData[] swiggyLynxPluginDataArr2 = new SwiggyLynxPluginData[2];
                swiggyLynxPluginDataArr2[0] = cartLynxPluginData2;
                swiggyLynxPluginDataArr2[i2] = paymentLynxPluginData2;
                LynxData lynxData6 = new LynxData(str5, false, 0, headers2, z0.i(kotlin.collections.x.U(swiggyLynxPluginDataArr2), set2), null, false, null, 230, null);
                Application mApp4 = getMApp();
                this.kClassProvider.getClass();
                Intent intent6 = new Intent(mApp4, (Class<?>) ViewCartLynxActivity.class);
                intent6.putExtra("landingActivity", "webviewV2");
                intent6.putExtra("flow_id", flowId);
                intent6.putExtra("lynxData", lynxData6);
                return intent6;
            }
            if (z8) {
                z12 = i2;
                String str15 = flowId;
                z13 = z11;
                if (zE) {
                    cls = LynxActivityTransparent.class;
                } else {
                    cls = LynxActivity.class;
                }
                intent2 = new Intent(getMApp(), (Class<?>) cls);
                if (z7) {
                    intent2.putExtra("isInstamart", z12);
                    intent2.putExtra("landingActivity", "instamart");
                } else {
                    intent2.putExtra("landingActivity", "webviewV2");
                }
                intent2.putExtra("flow_id", str15);
                boolean z21 = z9;
                intent2.putExtra(str, z21);
                intent2.putExtra("show_dash_loaders", z21);
                intent2.putExtra(str4, JSONObjectInstrumentation.toString(jSONObject));
                intent2.putExtra(str3, z6);
                if (z19) {
                    intent2.putExtra(str2, z13);
                }
                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, zIsFullScreen, null, null, null, null, null, 124).b());
                return intent2;
            }
            irctcPluginData = SwiggyLynxPluginData.IrctcPluginData.f64928a;
            if (z5) {
                LinkedHashSet linkedHashSetI2 = z0.i(z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData())), x0.b(irctcPluginData)), set2);
                str9 = "landingActivity";
                str8 = flowId;
                str10 = "lynxData";
                str11 = "webviewV2";
                cls2 = ViewCartLynxActivity.class;
                lynxData3 = new LynxData(str5, false, 0, linkedHashMap, linkedHashSetI2, null, false, null, 230, null);
                str12 = "flow_id";
            } else {
                str8 = flowId;
                str9 = "landingActivity";
                str10 = "lynxData";
                cls2 = ViewCartLynxActivity.class;
                str11 = "webviewV2";
                str12 = "flow_id";
                lynxData3 = new LynxData(str5, false, 0, linkedHashMap, z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(irctcPluginData)), set2), null, false, null, 230, null);
            }
            Application mApp5 = getMApp();
            this.kClassProvider.getClass();
            Intent intent7 = new Intent(mApp5, (Class<?>) cls2);
            intent7.putExtra(str9, str11);
            intent7.putExtra(str12, str8);
            intent7.putExtra(str10, lynxData3);
            return intent7;
        }
        z2 = false;
        booleanQueryParameter = uri.getBooleanQueryParameter("darkTheme", false);
        z3 = booleanQueryParameter;
        if (StringsKt.K(strE, "/my-account/refunds", z2)) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (z) {
            setJ = z0.j(setJ, SwiggyLynxPluginData.FileUploadPluginData.f64927a);
        }
        set = setJ;
        if (this.swiggyMoneyWalletUtil.b(strE)) {
            z5 = z14;
            str = "isQuiz";
            lynxData = this.swiggyMoneyWalletUtil.c(strE);
            str2 = "darkTheme";
            str3 = "overrideJSBridgeHeadersWithPassedValues";
            z6 = z17;
            str4 = "httpHeaders";
            z7 = zB;
            z8 = z15;
            z9 = z18;
            i2 = 1;
            z10 = zK2;
            z11 = z3;
            str5 = strE;
            str6 = queryParameter;
        } else {
            if (z14) {
                z5 = z14;
                str = "isQuiz";
                str2 = "darkTheme";
                str3 = "overrideJSBridgeHeadersWithPassedValues";
                z6 = z17;
                str4 = "httpHeaders";
                z7 = zB;
                z8 = z15;
                z9 = z18;
                i2 = 1;
                z10 = zK2;
                z11 = z3;
                str5 = strE;
                str6 = queryParameter;
                if (z4) {
                    lynxData2 = new LynxData(str5, false, 1123, linkedHashMap, null, null, false, null, 242, null);
                } else {
                    set2 = set;
                    lynxData = new LynxData(str5, false, 0, linkedHashMap, set2, null, false, null, 230, null);
                }
                data = intent.getData();
                if (data != null) {
                    flowId = getFlowId(data);
                } else {
                    flowId = null;
                }
                extras = intent.getExtras();
                if (extras != null) {
                    string = "";
                } else {
                    string = "";
                }
                extras2 = intent.getExtras();
                if (extras2 != null) {
                    str7 = "";
                } else {
                    str7 = "";
                }
                if (this.groupOrderingSessionHandler.i()) {
                }
                if (z10) {
                    IFoodCartMetadataService.retainCartSource$default(this.foodCartMetadataService, null, string, i2, null);
                    SharedPreferences sharedPreferences4 = this.sharedPreferences;
                    in.swiggy.android.repositories.interfaces.b bVar4 = this.xpExperimentContext;
                    IFeatureFlags iFeatureFlags4 = this.featureFlags;
                    String strF4 = ((in.swiggy.android.feature.payment.services.a) this.paymentCartObjectService).f();
                    cartSource$default = IFoodCartMetadataService.getCartSource$default(this.foodCartMetadataService, null, i2, null);
                    if (cartSource$default == null) {
                        str13 = "";
                    } else {
                        str13 = cartSource$default;
                    }
                    in.swiggy.android.foodcart.f fVar4 = new in.swiggy.android.foodcart.f(zO, strF4, str13, str7, null, null, 960);
                    this.buildConfigDataProvider.getClass();
                    Map<String, String> headers3 = in.swiggy.android.foodcart.e.a(sharedPreferences4, bVar4, iFeatureFlags4, fVar4, "https://payments.swiggy.com/?flow=cart", true, this.cartPrefetchService, null, null, null, 896).getHeaders();
                    SwiggyLynxPluginData.CartLynxPluginData cartLynxPluginData3 = new SwiggyLynxPluginData.CartLynxPluginData();
                    SwiggyLynxPluginData.PaymentLynxPluginData paymentLynxPluginData3 = new SwiggyLynxPluginData.PaymentLynxPluginData();
                    SwiggyLynxPluginData[] swiggyLynxPluginDataArr3 = new SwiggyLynxPluginData[2];
                    swiggyLynxPluginDataArr3[0] = cartLynxPluginData3;
                    swiggyLynxPluginDataArr3[i2] = paymentLynxPluginData3;
                    LynxData lynxData7 = new LynxData(str5, false, 0, headers3, z0.i(kotlin.collections.x.U(swiggyLynxPluginDataArr3), set2), null, false, null, 230, null);
                    Application mApp6 = getMApp();
                    this.kClassProvider.getClass();
                    Intent intent8 = new Intent(mApp6, (Class<?>) ViewCartLynxActivity.class);
                    intent8.putExtra("landingActivity", "webviewV2");
                    intent8.putExtra("flow_id", flowId);
                    intent8.putExtra("lynxData", lynxData7);
                    return intent8;
                }
                if (z8) {
                    z12 = i2;
                    String str16 = flowId;
                    z13 = z11;
                    if (zE) {
                        cls = LynxActivityTransparent.class;
                    } else {
                        cls = LynxActivity.class;
                    }
                    intent2 = new Intent(getMApp(), (Class<?>) cls);
                    if (z7) {
                        intent2.putExtra("isInstamart", z12);
                        intent2.putExtra("landingActivity", "instamart");
                    } else {
                        intent2.putExtra("landingActivity", "webviewV2");
                    }
                    intent2.putExtra("flow_id", str16);
                    boolean z22 = z9;
                    intent2.putExtra(str, z22);
                    intent2.putExtra("show_dash_loaders", z22);
                    intent2.putExtra(str4, JSONObjectInstrumentation.toString(jSONObject));
                    intent2.putExtra(str3, z6);
                    if (z19) {
                        intent2.putExtra(str2, z13);
                    }
                    intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, zIsFullScreen, null, null, null, null, null, 124).b());
                    return intent2;
                }
                irctcPluginData = SwiggyLynxPluginData.IrctcPluginData.f64928a;
                if (z5) {
                    LinkedHashSet linkedHashSetI3 = z0.i(z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData())), x0.b(irctcPluginData)), set2);
                    str9 = "landingActivity";
                    str8 = flowId;
                    str10 = "lynxData";
                    str11 = "webviewV2";
                    cls2 = ViewCartLynxActivity.class;
                    lynxData3 = new LynxData(str5, false, 0, linkedHashMap, linkedHashSetI3, null, false, null, 230, null);
                    str12 = "flow_id";
                } else {
                    str8 = flowId;
                    str9 = "landingActivity";
                    str10 = "lynxData";
                    cls2 = ViewCartLynxActivity.class;
                    str11 = "webviewV2";
                    str12 = "flow_id";
                    lynxData3 = new LynxData(str5, false, 0, linkedHashMap, z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(irctcPluginData)), set2), null, false, null, 230, null);
                }
                Application mApp7 = getMApp();
                this.kClassProvider.getClass();
                Intent intent9 = new Intent(mApp7, (Class<?>) cls2);
                intent9.putExtra(str9, str11);
                intent9.putExtra(str12, str8);
                intent9.putExtra(str10, lynxData3);
                return intent9;
            }
            z6 = z17;
            str4 = "httpHeaders";
            str3 = "overrideJSBridgeHeadersWithPassedValues";
            z5 = z14;
            str = "isQuiz";
            z7 = zB;
            z8 = z15;
            z9 = z18;
            str2 = "darkTheme";
            str6 = queryParameter;
            i2 = 1;
            z10 = zK2;
            z11 = z3;
            str5 = strE;
            lynxData2 = new LynxData(str5, false, 0, linkedHashMap, z0.i(x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData()), set), null, false, null, 230, null);
            lynxData = lynxData2;
        }
        set2 = set;
        data = intent.getData();
        if (data != null) {
            flowId = getFlowId(data);
        } else {
            flowId = null;
        }
        extras = intent.getExtras();
        if (extras != null) {
            string = "";
        } else {
            string = "";
        }
        extras2 = intent.getExtras();
        if (extras2 != null) {
            str7 = "";
        } else {
            str7 = "";
        }
        if (this.groupOrderingSessionHandler.i()) {
        }
        if (z10) {
            IFoodCartMetadataService.retainCartSource$default(this.foodCartMetadataService, null, string, i2, null);
            SharedPreferences sharedPreferences5 = this.sharedPreferences;
            in.swiggy.android.repositories.interfaces.b bVar5 = this.xpExperimentContext;
            IFeatureFlags iFeatureFlags5 = this.featureFlags;
            String strF5 = ((in.swiggy.android.feature.payment.services.a) this.paymentCartObjectService).f();
            cartSource$default = IFoodCartMetadataService.getCartSource$default(this.foodCartMetadataService, null, i2, null);
            if (cartSource$default == null) {
                str13 = "";
            } else {
                str13 = cartSource$default;
            }
            in.swiggy.android.foodcart.f fVar5 = new in.swiggy.android.foodcart.f(zO, strF5, str13, str7, null, null, 960);
            this.buildConfigDataProvider.getClass();
            Map<String, String> headers4 = in.swiggy.android.foodcart.e.a(sharedPreferences5, bVar5, iFeatureFlags5, fVar5, "https://payments.swiggy.com/?flow=cart", true, this.cartPrefetchService, null, null, null, 896).getHeaders();
            SwiggyLynxPluginData.CartLynxPluginData cartLynxPluginData4 = new SwiggyLynxPluginData.CartLynxPluginData();
            SwiggyLynxPluginData.PaymentLynxPluginData paymentLynxPluginData4 = new SwiggyLynxPluginData.PaymentLynxPluginData();
            SwiggyLynxPluginData[] swiggyLynxPluginDataArr4 = new SwiggyLynxPluginData[2];
            swiggyLynxPluginDataArr4[0] = cartLynxPluginData4;
            swiggyLynxPluginDataArr4[i2] = paymentLynxPluginData4;
            LynxData lynxData8 = new LynxData(str5, false, 0, headers4, z0.i(kotlin.collections.x.U(swiggyLynxPluginDataArr4), set2), null, false, null, 230, null);
            Application mApp8 = getMApp();
            this.kClassProvider.getClass();
            Intent intent10 = new Intent(mApp8, (Class<?>) ViewCartLynxActivity.class);
            intent10.putExtra("landingActivity", "webviewV2");
            intent10.putExtra("flow_id", flowId);
            intent10.putExtra("lynxData", lynxData8);
            return intent10;
        }
        if (z8) {
            z12 = i2;
            String str17 = flowId;
            z13 = z11;
            if (zE) {
                cls = LynxActivityTransparent.class;
            } else {
                cls = LynxActivity.class;
            }
            intent2 = new Intent(getMApp(), (Class<?>) cls);
            if (z7) {
                intent2.putExtra("isInstamart", z12);
                intent2.putExtra("landingActivity", "instamart");
            } else {
                intent2.putExtra("landingActivity", "webviewV2");
            }
            intent2.putExtra("flow_id", str17);
            boolean z23 = z9;
            intent2.putExtra(str, z23);
            intent2.putExtra("show_dash_loaders", z23);
            intent2.putExtra(str4, JSONObjectInstrumentation.toString(jSONObject));
            intent2.putExtra(str3, z6);
            if (z19) {
                intent2.putExtra(str2, z13);
            }
            intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, zIsFullScreen, null, null, null, null, null, 124).b());
            return intent2;
        }
        irctcPluginData = SwiggyLynxPluginData.IrctcPluginData.f64928a;
        if (z5) {
            LinkedHashSet linkedHashSetI4 = z0.i(z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData())), x0.b(irctcPluginData)), set2);
            str9 = "landingActivity";
            str8 = flowId;
            str10 = "lynxData";
            str11 = "webviewV2";
            cls2 = ViewCartLynxActivity.class;
            lynxData3 = new LynxData(str5, false, 0, linkedHashMap, linkedHashSetI4, null, false, null, 230, null);
            str12 = "flow_id";
        } else {
            str8 = flowId;
            str9 = "landingActivity";
            str10 = "lynxData";
            cls2 = ViewCartLynxActivity.class;
            str11 = "webviewV2";
            str12 = "flow_id";
            lynxData3 = new LynxData(str5, false, 0, linkedHashMap, z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData()), x0.b(irctcPluginData)), set2), null, false, null, 230, null);
        }
        Application mApp9 = getMApp();
        this.kClassProvider.getClass();
        Intent intent11 = new Intent(mApp9, (Class<?>) cls2);
        intent11.putExtra(str9, str11);
        intent11.putExtra(str12, str8);
        intent11.putExtra(str10, lynxData3);
        return intent11;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcess = process(intent);
        intentProcess.putExtra("source_screen", source);
        return intentProcess;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        setGiftingFow(childIntent);
        if (activity instanceof DeepLinkActivity) {
            LynxData lynxData = (LynxData) childIntent.getParcelableExtra("lynxData");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (lynxData != null) {
                linkedHashMap.put("url", lynxData.getUrl());
            }
            in.swiggy.android.analytics.interfaces.a aVar = this.swiggyEventHandler;
            aVar.p(aVar.v(9999, "DeepLinkActivity", EVENT_NAME, OBJECT_VALUE, linkedHashMap));
            this.newrelicPerformanceUtils.a(EVENT_NAME, linkedHashMap);
        }
        super.renderTarget(childIntent, activity);
    }

    public final void setThemeManager(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.themeManager = aVar;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor
    public void startActivity(@NotNull AppCompatActivity activity, @NotNull Intent childIntent) {
        activity.getClass();
        childIntent.getClass();
        activity.startActivityForResult(childIntent, 987);
    }
}
