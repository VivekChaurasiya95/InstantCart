package com.appsflyer.internal;

import android.content.Intent;
import android.graphics.ImageFormat;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.appsflyer.migration.internal.MigrationDataProvider;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1pSDK implements AFh1uSDK {

    @NotNull
    private final AFj1sSDK AFAdRevenueData;
    private boolean component1;
    private boolean component2;

    @NotNull
    private final AFc1pSDK getCurrencyIso4217Code;
    private Long getMediationNetwork;
    private JSONObject getMonetizationNetwork;
    private Long getRevenue;

    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] getMediationNetwork;

        static {
            int[] iArr = new int[AFe1mSDK.values().length];
            try {
                iArr[AFe1mSDK.LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1mSDK.ATTR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            getMediationNetwork = iArr;
        }
    }

    public AFh1pSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFj1sSDK aFj1sSDK) {
        aFc1pSDK.getClass();
        aFj1sSDK.getClass();
        this.getCurrencyIso4217Code = aFc1pSDK;
        this.AFAdRevenueData = aFj1sSDK;
    }

    private final JSONObject getCurrencyIso4217Code() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectWaitForAttributionData = MigrationDataProvider.waitForAttributionData(3000L);
        if (jSONObjectWaitForAttributionData != null) {
            this.getMediationNetwork = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return jSONObjectWaitForAttributionData;
    }

    private final void getMonetizationNetwork(Map<String, Object> map, AFe1mSDK aFe1mSDK) {
        Long l2;
        int i2 = AFa1tSDK.getMediationNetwork[aFe1mSDK.ordinal()];
        if (i2 != 1) {
            l2 = i2 != 2 ? null : this.getMediationNetwork;
        } else {
            l2 = this.getRevenue;
        }
        if (l2 != null) {
            long jLongValue = l2.longValue();
            Map<String, Object> revenue = com.appsflyer.internal.AFa1tSDK.getRevenue(map);
            revenue.getClass();
            revenue.put("migration", o0.b(new Pair("delay", Long.valueOf(jLongValue))));
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        JSONObject jSONObject = this.getMonetizationNetwork;
        if (jSONObject != null) {
            jSONObject.getClass();
            getMonetizationNetwork("attr", aFh1rSDK, jSONObject);
        } else {
            JSONObject currencyIso4217Code = getCurrencyIso4217Code();
            if (currencyIso4217Code != null) {
                getMonetizationNetwork("attr", aFh1rSDK, currencyIso4217Code);
            }
        }
        MigrationDataProvider.clear();
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getRevenue(@NotNull AFf1uSDK aFf1uSDK, @NotNull Function0<Unit> function0) {
        JSONObject currencyIso4217Code;
        aFf1uSDK.getClass();
        function0.getClass();
        if (this.getCurrencyIso4217Code.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) == 1 && aFf1uSDK.getMonetizationNetwork == AFe1mSDK.CONVERSION && this.AFAdRevenueData.AFAdRevenueData() && !getMonetizationNetwork() && (currencyIso4217Code = getCurrencyIso4217Code()) != null) {
            this.getMonetizationNetwork = currencyIso4217Code;
            function0.invoke();
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void u_(@NotNull Intent intent, @NotNull AFa1oSDK aFa1oSDK) throws Throwable {
        intent.getClass();
        aFa1oSDK.getClass();
        if (MigrationDataProvider.waitForDeepLinkingData(0L) != null) {
            this.component1 = true;
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        try {
            Object[] objArr = {data, aFa1oSDK};
            Map map = AFa1kSDK.f14941i;
            Object declaredConstructor = map.get(-1523018365);
            if (declaredConstructor == null) {
                declaredConstructor = ((Class) AFa1kSDK.getCurrencyIso4217Code(KeyEvent.getDeadChar(0, 0), (char) ((-1) - ImageFormat.getBitsPerPixel(0)), 38 - (ViewConfiguration.getScrollFriction() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (ViewConfiguration.getScrollFriction() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)))).getDeclaredConstructor(Uri.class, AFa1oSDK.class);
                map.put(-1523018365, declaredConstructor);
            }
            Object objNewInstance = ((Constructor) declaredConstructor).newInstance(objArr);
            Object method = map.get(1191605722);
            if (method == null) {
                method = ((Class) AFa1kSDK.getCurrencyIso4217Code((-1) - MotionEvent.axisFromString(""), (char) TextUtils.indexOf("", ""), 37 - TextUtils.indexOf("", ""))).getMethod("getRevenue", null);
                map.put(1191605722, method);
            }
            Object objInvoke = ((Method) method).invoke(objNewInstance, null);
            Object method2 = map.get(1984406162);
            if (method2 == null) {
                method2 = ((Class) AFa1kSDK.getCurrencyIso4217Code((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 37, (char) (TextUtils.indexOf("", "") + 44102), (TypedValue.complexToFraction(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 50)).getMethod("getRevenue", null);
                map.put(1984406162, method2);
            }
            this.component1 = !((Boolean) ((Method) method2).invoke(objInvoke, null)).booleanValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        JSONObject attributionData = MigrationDataProvider.getAttributionData();
        if (attributionData != null) {
            getMonetizationNetwork("attr", aFh1rSDK, attributionData);
            this.component2 = true;
        }
        MigrationDataProvider.clear();
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getMediationNetwork() {
        this.component1 = false;
        MigrationDataProvider.clear();
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final boolean getRevenue() {
        return this.component1;
    }

    private final void getMonetizationNetwork(String str, AFh1rSDK aFh1rSDK, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put(str, jSONObject);
        HashMap map2 = new HashMap();
        map2.put("branch", map);
        HashMap map3 = new HashMap();
        map3.put("external", map2);
        aFh1rSDK.getMediationNetwork(map3);
        Map<String, Object> map4 = aFh1rSDK.AFAdRevenueData;
        map4.getClass();
        AFe1mSDK currencyIso4217Code = aFh1rSDK.getCurrencyIso4217Code();
        currencyIso4217Code.getClass();
        getMonetizationNetwork(map4, currencyIso4217Code);
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final boolean getMonetizationNetwork() {
        return this.component2;
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectWaitForDeepLinkingData = MigrationDataProvider.waitForDeepLinkingData(3000L);
        if (jSONObjectWaitForDeepLinkingData != null) {
            this.getRevenue = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            getMonetizationNetwork("dl", aFh1rSDK, jSONObjectWaitForDeepLinkingData);
        }
        MigrationDataProvider.clear();
    }
}
