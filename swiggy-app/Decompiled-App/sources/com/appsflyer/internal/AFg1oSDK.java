package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.widget.ExpandableListView;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.appsflyer.AFLogger;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import j$.util.DesugarTimeZone;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFg1oSDK implements AFg1qSDK {
    private static int $10 = 0;
    private static int $11 = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f14949d = 1;
    private static int w;

    @NotNull
    private final AFj1lSDK AFAdRevenueData;

    @NotNull
    private final Lazy AFLogger;

    @NotNull
    private final AFh1vSDK areAllFieldsValid;

    @NotNull
    private final AFi1tSDK component1;

    @NotNull
    private final AFg1vSDK component2;

    @NotNull
    private final AFc1pSDK component3;

    @NotNull
    private final AFc1qSDK component4;

    @NotNull
    private final AFc1kSDK copy;

    @NotNull
    private final Lazy copydefault;

    @NotNull
    private final AFf1gSDK equals;

    @NotNull
    private final String getCurrencyIso4217Code;

    @NotNull
    private final AFg1uSDK getMediationNetwork;

    @NotNull
    private final Context getMonetizationNetwork;

    @NotNull
    private final AFi1lSDK getRevenue;

    @NotNull
    private final AFg1xSDK hashCode;

    @NotNull
    private final AFc1iSDK toString;
    private static char[] registerClient = {8582, 8581, 8594, 8595, 8592, 8312, 8589, 8593, 8606, 8579, 8580, 8288, 8577, 8578, 8576};
    private static int AFKeystoreWrapper = -771284948;
    private static boolean AFInAppEventParameterName = true;
    private static boolean AFInAppEventType = true;

    public AFg1oSDK(@NotNull String str, @NotNull Context context, @NotNull AFi1lSDK aFi1lSDK, @NotNull AFg1uSDK aFg1uSDK, @NotNull AFj1lSDK aFj1lSDK, @NotNull AFg1vSDK aFg1vSDK, @NotNull AFh1vSDK aFh1vSDK, @NotNull AFc1qSDK aFc1qSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFi1tSDK aFi1tSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFg1xSDK aFg1xSDK, @NotNull AFc1kSDK aFc1kSDK) {
        str.getClass();
        context.getClass();
        aFi1lSDK.getClass();
        aFg1uSDK.getClass();
        aFj1lSDK.getClass();
        aFg1vSDK.getClass();
        aFh1vSDK.getClass();
        aFc1qSDK.getClass();
        aFc1pSDK.getClass();
        aFi1tSDK.getClass();
        aFf1gSDK.getClass();
        aFc1iSDK.getClass();
        aFg1xSDK.getClass();
        aFc1kSDK.getClass();
        this.getCurrencyIso4217Code = str;
        this.getMonetizationNetwork = context;
        this.getRevenue = aFi1lSDK;
        this.getMediationNetwork = aFg1uSDK;
        this.AFAdRevenueData = aFj1lSDK;
        this.component2 = aFg1vSDK;
        this.areAllFieldsValid = aFh1vSDK;
        this.component4 = aFc1qSDK;
        this.component3 = aFc1pSDK;
        this.component1 = aFi1tSDK;
        this.equals = aFf1gSDK;
        this.toString = aFc1iSDK;
        this.hashCode = aFg1xSDK;
        this.copy = aFc1kSDK;
        this.copydefault = LazyKt.lazy(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1oSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.AFLogger = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1oSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        boolean zE = false;
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        AFh1rSDK aFh1rSDK = (AFh1rSDK) objArr[1];
        aFh1rSDK.getClass();
        if (aFg1oSDK.component3.component4()) {
            AFh1oSDK aFh1oSDK = aFg1oSDK.component3.getCurrencyIso4217Code.component3;
            if (aFh1oSDK == null) {
                return null;
            }
            String str = aFh1oSDK.getMediationNetwork;
            if (str != null) {
                f14949d = (w + 109) % 128;
                if (str.length() != 0) {
                    aFh1rSDK.getMediationNetwork("gaidError", aFh1oSDK.getMediationNetwork);
                    w = (f14949d + 31) % 128;
                }
            }
            String str2 = aFh1oSDK.getRevenue;
            if (str2 != null && aFh1oSDK.getMonetizationNetwork != null) {
                aFh1rSDK.getMediationNetwork("advertiserId", str2);
                aFh1rSDK.getMediationNetwork("advertiserIdEnabled", String.valueOf(aFh1oSDK.getMonetizationNetwork));
                aFh1rSDK.getMediationNetwork("isGaidWithGps", String.valueOf(aFh1oSDK.getCurrencyIso4217Code));
            }
        } else {
            Map<String, Object> revenue = AFa1tSDK.getRevenue(aFh1rSDK.AFAdRevenueData);
            revenue.getClass();
            revenue.put("ad_ids_disabled", Boolean.TRUE);
        }
        AFh1oSDK aFh1oSDK2 = aFg1oSDK.component3.getCurrencyIso4217Code.component3;
        if (aFh1oSDK2 != null) {
            int i2 = f14949d + 23;
            w = i2 % 128;
            int i3 = i2 % 2;
            Boolean bool = aFh1oSDK2.component4;
            if (i3 != 0) {
                Intrinsics.e(bool, Boolean.TRUE);
                throw null;
            }
            zE = Intrinsics.e(bool, Boolean.TRUE);
        }
        aFh1rSDK.getMediationNetwork("GAID_retry", String.valueOf(zE));
        if (a0.j(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH).contains(aFh1rSDK.getCurrencyIso4217Code())) {
            f14949d = (w + 97) % 128;
            AFd1hSDK aFd1hSDK = aFg1oSDK.copy.component4;
            if (aFd1hSDK != null) {
                Map<String, Object> revenue2 = AFa1tSDK.getRevenue(aFh1rSDK.AFAdRevenueData);
                revenue2.getClass();
                revenue2.put("fetchAdIdLatency", Long.valueOf(aFd1hSDK.getRevenue));
                return null;
            }
        }
        int i4 = w + 35;
        f14949d = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    private void AFInAppEventParameterName(@NotNull Map<String, Object> map) {
        map.getClass();
        String strComponent2 = this.component3.component2();
        String str = (String) getMediationNetwork(new Object[]{this.component4, strComponent2}, 381318279, -381318268, (int) System.currentTimeMillis());
        boolean z = false;
        boolean z2 = (str == null || str.equals(strComponent2)) ? false : true;
        if (str == null) {
            f14949d = (w + 67) % 128;
            if (strComponent2 != null) {
                z = true;
            }
        }
        if (z2) {
            map.put("af_latestchannel", strComponent2);
        } else {
            f14949d = (w + 9) % 128;
            if (z) {
                map.put("af_latestchannel", strComponent2);
            }
        }
        String strAreAllFieldsValid = areAllFieldsValid();
        if (strAreAllFieldsValid != null) {
            int i2 = w + 101;
            f14949d = i2 % 128;
            if (i2 % 2 == 0) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strAreAllFieldsValid.toLowerCase(locale);
                lowerCase.getClass();
                map.put("af_installstore", lowerCase);
                throw null;
            }
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String lowerCase2 = strAreAllFieldsValid.toLowerCase(locale2);
            lowerCase2.getClass();
            map.put("af_installstore", lowerCase2);
        }
        String strCopy = copy();
        if (strCopy != null) {
            Locale locale3 = Locale.getDefault();
            locale3.getClass();
            String lowerCase3 = strCopy.toLowerCase(locale3);
            lowerCase3.getClass();
            map.put("af_preinstall_name", lowerCase3);
        }
        String strComponent3 = component2();
        if (strComponent3 != null) {
            Locale locale4 = Locale.getDefault();
            locale4.getClass();
            String lowerCase4 = strComponent3.toLowerCase(locale4);
            lowerCase4.getClass();
            map.put("af_currentstore", lowerCase4);
        }
    }

    private static void AFInAppEventType(@NotNull Map<String, Object> map) {
        int i2 = f14949d + 109;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            AFa1zSDK.getCurrencyIso4217Code();
            AFa1zSDK.getRevenue();
            throw null;
        }
        map.getClass();
        Object currencyIso4217Code = AFa1zSDK.getCurrencyIso4217Code();
        String revenue = AFa1zSDK.getRevenue();
        if (currencyIso4217Code == null || revenue == null || Integer.parseInt(revenue) <= 0) {
            return;
        }
        int i3 = w + 27;
        f14949d = i3 % 128;
        if (i3 % 2 != 0) {
            map.put("reinstallCounter", revenue);
            map.put("originalAppsflyerId", currencyIso4217Code);
        } else {
            map.put("reinstallCounter", revenue);
            map.put("originalAppsflyerId", currencyIso4217Code);
            throw null;
        }
    }

    private final boolean AFKeystoreWrapper() {
        if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i2 = w + 23;
            f14949d = i2 % 128;
            if (i2 % 2 != 0 ? !((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) : !((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                return !AFa1tSDK.getCurrencyIso4217Code(this.getMonetizationNetwork);
            }
        }
        w = (f14949d + 115) % 128;
        return true;
    }

    private void AFLogger(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -140518465, 140518471, System.identityHashCode(this));
    }

    private static void a(String str, int[] iArr, String str2, int i2, Object[] objArr) throws UnsupportedEncodingException {
        int i3;
        Object charArray = str2;
        if (str2 != null) {
            $11 = ($10 + 17) % 128;
            charArray = str2.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        AFk1nSDK aFk1nSDK = new AFk1nSDK();
        char[] cArr2 = registerClient;
        if (cArr2 != null) {
            $11 = ($10 + 113) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i4 = 0; i4 < length; i4++) {
                cArr3[i4] = (char) (((long) cArr2[i4]) ^ (-5879130172463570806L));
            }
            cArr2 = cArr3;
        }
        int i5 = (int) ((-5879130172463570806L) ^ ((long) AFKeystoreWrapper));
        if (AFInAppEventType) {
            int length2 = bArr.length;
            aFk1nSDK.getMonetizationNetwork = length2;
            char[] cArr4 = new char[length2];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i6 = aFk1nSDK.AFAdRevenueData;
                int i7 = aFk1nSDK.getMonetizationNetwork;
                if (i6 >= i7) {
                    objArr[0] = new String(cArr4);
                    return;
                } else {
                    cArr4[i6] = (char) (cArr2[bArr[(i7 - 1) - i6] + i2] - i5);
                    aFk1nSDK.AFAdRevenueData = i6 + 1;
                }
            }
        } else if (AFInAppEventParameterName) {
            $10 = ($11 + 81) % 128;
            int length3 = cArr.length;
            aFk1nSDK.getMonetizationNetwork = length3;
            char[] cArr5 = new char[length3];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i8 = aFk1nSDK.AFAdRevenueData;
                int i9 = aFk1nSDK.getMonetizationNetwork;
                if (i8 >= i9) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i10 = $10 + 13;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    cArr5[i8] = (char) (cArr2[cArr[i9 * i8] - i2] / i5);
                    i3 = i8 % 0;
                } else {
                    cArr5[i8] = (char) (cArr2[cArr[(i9 - 1) - i8] - i2] - i5);
                    i3 = i8 + 1;
                }
                aFk1nSDK.AFAdRevenueData = i3;
            }
        } else {
            int length4 = iArr.length;
            aFk1nSDK.getMonetizationNetwork = length4;
            char[] cArr6 = new char[length4];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i11 = aFk1nSDK.AFAdRevenueData;
                int i12 = aFk1nSDK.getMonetizationNetwork;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i11] = (char) (cArr2[iArr[(i12 - 1) - i11] - i2] - i5);
                    aFk1nSDK.AFAdRevenueData = i11 + 1;
                }
            }
        }
    }

    private void afDebugLog(@NotNull Map<String, Object> map) {
        String currencyIso4217Code;
        int i2 = w + 111;
        f14949d = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
                return;
            }
        } else {
            map.getClass();
            if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
                return;
            }
        }
        try {
            this.getMonetizationNetwork.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
            currencyIso4217Code = this.component3.getCurrencyIso4217Code(this.getMonetizationNetwork);
        } catch (Throwable unused) {
            currencyIso4217Code = null;
        }
        if (currencyIso4217Code != null) {
            int i3 = f14949d + 113;
            w = i3 % 128;
            if (i3 % 2 == 0) {
                map.put("fb", currencyIso4217Code);
            } else {
                map.put("fb", currencyIso4217Code);
                throw null;
            }
        }
    }

    private void afErrorLog(@NotNull Map<String, Object> map) {
        int i2 = f14949d + 89;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            this.copy.AFAdRevenueData();
            throw null;
        }
        map.getClass();
        if (!this.copy.AFAdRevenueData()) {
            AFb1gSDK aFb1gSDK = this.copy.toString;
            if (aFb1gSDK != null) {
                w = (f14949d + 89) % 128;
                map.put("app_set_id", p0.g(new Pair(AuthorizationResponseParser.SCOPE, Integer.valueOf(aFb1gSDK.AFAdRevenueData)), new Pair("id", aFb1gSDK.getMonetizationNetwork)));
                return;
            }
            return;
        }
        map.put("app_set_id", o0.b(new Pair("app_set_id_disabled", Boolean.TRUE)));
        if (this.copy.toString == null) {
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set ID collection is disabled. Skipping inclusion in the event payload.", false, 4, null);
            return;
        }
        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK.", false, 4, null);
        int i3 = f14949d + 109;
        w = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private void afInfoLog(@NotNull Map<String, Object> map) {
        f14949d = (w + 11) % 128;
        map.getClass();
        if (this.component4.getMediationNetwork("is_stop_tracking_used")) {
            map.put("istu", String.valueOf(this.component4.getMediationNetwork("is_stop_tracking_used", false)));
        }
        f14949d = (w + 87) % 128;
    }

    private String areAllFieldsValid() {
        String strComponent2 = null;
        if (this.component4.getMediationNetwork("INSTALL_STORE")) {
            return this.component4.AFAdRevenueData("INSTALL_STORE", (String) null);
        }
        if (copydefault()) {
            int i2 = f14949d + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                component2();
                throw null;
            }
            strComponent2 = component2();
        } else {
            f14949d = (w + 67) % 128;
        }
        this.component4.getMediationNetwork("INSTALL_STORE", strComponent2);
        return strComponent2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    private static /* synthetic */ Object component1(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        map.getClass();
        if (str != null) {
            int i2 = w + 53;
            f14949d = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 87 / 0;
                if (str.length() != 0) {
                    map.put("referrer", str);
                    f14949d = (w + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
                }
            } else if (str.length() != 0) {
                map.put("referrer", str);
                f14949d = (w + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
            }
        }
        String strAFAdRevenueData = aFg1oSDK.component4.AFAdRevenueData("extraReferrers", (String) null);
        if (strAFAdRevenueData != null) {
            map.put("extraReferrers", strAFAdRevenueData);
        }
        String referrer = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getReferrer(aFg1oSDK.component4);
        if (referrer != null && referrer.length() != 0 && map.get("referrer") == null) {
            f14949d = (w + 33) % 128;
            map.put("referrer", referrer);
        }
        int i4 = f14949d + 15;
        w = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static void component2(@NotNull Map<String, Object> map) throws UnsupportedEncodingException {
        f14949d = (w + 37) % 128;
        map.getClass();
        Object[] objArr = new Object[1];
        a("\u008f\u0089\u0087\u0083\u008e", null, null, 127 - ExpandableListView.getPackedPositionType(0L), objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put(LogSubCategory.Context.DEVICE, Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i2 = w + 95;
        f14949d = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x006f A[PHI: r0 r6
  0x006f: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v12 java.lang.String) binds: [B:8:0x006d, B:5:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x006f: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v10 java.lang.String) binds: [B:8:0x006d, B:5:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    private void component3(@NotNull Map<String, Object> map) {
        String string;
        String string2;
        int i2 = w + 63;
        f14949d = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_ID);
            string2 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_VERSION);
            int i3 = 69 / 0;
            if (string != null) {
                f14949d = (w + 121) % 128;
                map.put("onelink_id", string);
            }
        } else {
            map.getClass();
            string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_ID);
            string2 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_VERSION);
            if (string != null) {
                f14949d = (w + 121) % 128;
                map.put("onelink_id", string);
            }
        }
        if (string2 != null) {
            map.put("onelink_ver", string2);
        }
    }

    private String component4() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        w = (f14949d + 65) % 128;
        String strN_ = AFj1iSDK.N_(this.getMonetizationNetwork.getApplicationContext().getPackageManager(), this.getMonetizationNetwork.getApplicationContext().getPackageName());
        int i2 = w + 19;
        f14949d = i2 % 128;
        if (i2 % 2 != 0) {
            return strN_;
        }
        throw null;
    }

    private String copy() {
        w = (f14949d + 21) % 128;
        String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString("preInstallName");
        if (string != null) {
            int i2 = w + 77;
            f14949d = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }
        if (this.component4.getMediationNetwork("preInstallName")) {
            f14949d = (w + 91) % 128;
            string = this.component4.AFAdRevenueData("preInstallName", (String) null);
        } else {
            if (copydefault() && (string = (String) getMediationNetwork(new Object[]{this}, -1713193940, 1713193943, System.identityHashCode(this))) == null) {
                int i3 = w + 119;
                f14949d = i3 % 128;
                if (i3 % 2 == 0) {
                    AFAdRevenueData("AF_PRE_INSTALL_NAME");
                    throw null;
                }
                string = AFAdRevenueData("AF_PRE_INSTALL_NAME");
            }
            if (string != null) {
                this.component4.getMediationNetwork("preInstallName", string);
            }
        }
        if (string != null) {
            ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).set("preInstallName", string);
        }
        return string;
    }

    private final void copydefault(Map<String, Object> map) {
        int i2 = (f14949d + 33) % 128;
        w = i2;
        int i3 = i2 + 97;
        f14949d = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.getMonetizationNetwork;
        if (i4 == 0) {
            throw null;
        }
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class);
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return;
        }
        map.put("tv", Boolean.TRUE);
    }

    private void d(@NotNull Map<String, Object> map) {
        f14949d = (w + 13) % 128;
        map.getClass();
        String revenue = AFb1iSDK.getRevenue(this.component3.getMonetizationNetwork);
        if (revenue != null) {
            int i2 = f14949d + 13;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                map.put("uid", revenue);
                if (!this.component3.getMonetizationNetwork.getMediationNetwork("CUSTOM_INSTALL_ID_APPLIED", true)) {
                    return;
                }
            } else {
                map.put("uid", revenue);
                if (!this.component3.getMonetizationNetwork.getMediationNetwork("CUSTOM_INSTALL_ID_APPLIED", false)) {
                    return;
                }
            }
            int i3 = w + 117;
            f14949d = i3 % 128;
            if (i3 % 2 != 0) {
                map.put("custom_install_id", Boolean.TRUE);
            } else {
                map.put("custom_install_id", Boolean.TRUE);
                throw null;
            }
        }
    }

    private void e(@NotNull Map<String, Object> map) {
        map.getClass();
        boolean monetizationNetwork = AFg1ySDK.getMonetizationNetwork(this.getMonetizationNetwork);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=" + monetizationNetwork);
        if (!monetizationNetwork) {
            f14949d = (w + 55) % 128;
            map.put("tokenRefreshConfigured", Boolean.FALSE);
            w = (f14949d + 125) % 128;
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1ySDK.getMonetizationNetwork(this.component4)));
    }

    private void equals(@NotNull Map<String, Object> map) {
        int i2 = w + 101;
        f14949d = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            map.put("is_pc", Boolean.valueOf(this.getMonetizationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
            throw null;
        }
        map.getClass();
        map.put("is_pc", Boolean.valueOf(this.getMonetizationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        int i3 = w + 99;
        f14949d = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private void force(@NotNull Map<String, Object> map) {
        f14949d = (w + 113) % 128;
        map.getClass();
        String mediationNetwork = this.equals.getMediationNetwork();
        if (mediationNetwork != null) {
            int i2 = w + 109;
            f14949d = i2 % 128;
            if (i2 % 2 == 0) {
                mediationNetwork.length();
                throw null;
            }
            if (mediationNetwork.length() == 0) {
                return;
            }
            int i3 = f14949d + 41;
            w = i3 % 128;
            if (i3 % 2 == 0) {
                map.put("appsflyerKey", mediationNetwork);
            } else {
                map.put("appsflyerKey", mediationNetwork);
                throw null;
            }
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        String[] strArr;
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = f14949d + 51;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.APP_ID);
            throw null;
        }
        map.getClass();
        String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            w = (f14949d + 31) % 128;
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb.append(string2);
                sb.append("' is not a legal value.");
                AFLogger.afWarnLog(sb.toString());
            }
            map.put(FirebaseAnalytics.Param.CURRENCY, string2);
        }
        String string3 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.IS_UPDATE);
        if (string3 != null) {
            map.put("isUpdate", string3);
        }
        String string4 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string4 != null) {
            int i3 = w + 5;
            f14949d = i3 % 128;
            if (i3 % 2 == 0) {
                map.put("customData", string4);
                throw null;
            }
            map.put("customData", string4);
        }
        String string5 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.APP_USER_ID);
        if (string5 != null) {
            int i4 = w + 69;
            f14949d = i4 % 128;
            if (i4 % 2 == 0) {
                map.put("appUserId", string5);
                throw null;
            }
            map.put("appUserId", string5);
        }
        String string6 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.USER_EMAILS);
        if (string6 != null) {
            map.put("user_emails", string6);
        }
        AFb1uSDK aFb1uSDK = aFg1oSDK.copy.getRevenue;
        if (aFb1uSDK != null && (strArr = aFb1uSDK.getMediationNetwork) != null) {
            w = (f14949d + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
            map.put("sharing_filter", strArr);
        }
        return null;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i2, int i3, int i4) throws PackageManager.NameNotFoundException {
        int i5 = ~i4;
        int i6 = ((i3 | i4) * 521) + (((~(i5 | i3)) | i2) * (-1042)) + (i3 * (-520)) + (i2 * 522);
        int i7 = ~i2;
        switch ((((~(i2 | i5 | i3)) | (~(i4 | i7)) | (~((~i3) | i7))) * 521) + i6) {
            case 1:
                File file = (File) objArr[0];
                int i8 = f14949d;
                w = (i8 + 43) % 128;
                if (file != null) {
                    w = (i8 + 95) % 128;
                    if (file.exists()) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            case 2:
                PackageManager packageManager = (PackageManager) objArr[0];
                String str = (String) objArr[1];
                f14949d = (w + 91) % 128;
                if (Build.VERSION.SDK_INT < 33) {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                    packageInfo.getClass();
                    return packageInfo;
                }
                PackageInfo packageInfo2 = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                packageInfo2.getClass();
                w = (f14949d + 21) % 128;
                return packageInfo2;
            case 3:
                AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
                File currencyIso4217Code = getCurrencyIso4217Code(getMediationNetwork("ro.appsflyer.preinstall.path"));
                if (getMediationNetwork(currencyIso4217Code)) {
                    currencyIso4217Code = getCurrencyIso4217Code(aFg1oSDK.AFAdRevenueData("AF_PRE_INSTALL_PATH"));
                }
                if (getMediationNetwork(currencyIso4217Code)) {
                    f14949d = (w + 1) % 128;
                    currencyIso4217Code = getCurrencyIso4217Code("/data/local/tmp/pre_install.appsflyer");
                    f14949d = (w + 79) % 128;
                }
                if (getMediationNetwork(currencyIso4217Code)) {
                    currencyIso4217Code = getCurrencyIso4217Code("/etc/pre_install.appsflyer");
                }
                if (getMediationNetwork(currencyIso4217Code)) {
                    return null;
                }
                String packageName = aFg1oSDK.getMonetizationNetwork.getPackageName();
                packageName.getClass();
                String str2 = (String) getMediationNetwork(new Object[]{currencyIso4217Code, packageName}, -2094417185, 2094417192, (int) System.currentTimeMillis());
                f14949d = (w + 89) % 128;
                return str2;
            case 4:
                return AFAdRevenueData(objArr);
            case 5:
                return getCurrencyIso4217Code(objArr);
            case 6:
                return getMonetizationNetwork(objArr);
            case 7:
                return getRevenue(objArr);
            case 8:
                AFg1oSDK aFg1oSDK2 = (AFg1oSDK) objArr[0];
                Map map = (Map) objArr[1];
                w = (f14949d + 115) % 128;
                map.getClass();
                AFb1mSDK aFb1mSDKK_ = AFb1jSDK.k_(aFg1oSDK2.getMonetizationNetwork.getContentResolver());
                if (aFb1mSDKK_ != null) {
                    w = (f14949d + 15) % 128;
                    map.put("amazon_aid", aFb1mSDKK_.getMonetizationNetwork);
                    map.put("amazon_aid_limit", String.valueOf(aFb1mSDKK_.getMediationNetwork));
                }
                return null;
            case 9:
                return component1(objArr);
            case 10:
                f14949d = (w + 13) % 128;
                long jCurrentTimeMillis = System.currentTimeMillis();
                w = (f14949d + 7) % 128;
                return Long.valueOf(jCurrentTimeMillis);
            case 11:
                return areAllFieldsValid(objArr);
            case 12:
                AFg1oSDK aFg1oSDK3 = (AFg1oSDK) objArr[0];
                w = (f14949d + 59) % 128;
                AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) aFg1oSDK3.copydefault.getF87262a();
                f14949d = (w + 23) % 128;
                return appsFlyerProperties;
            default:
                return getMediationNetwork(objArr);
        }
    }

    private final void getMonetizationNetwork(Map<String, Object> map) {
        PackageInfo packageInfo;
        int i2 = w + 41;
        f14949d = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.getMonetizationNetwork;
        try {
            if (i3 == 0) {
                packageInfo = context.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 1);
                if (packageInfo.versionCode > this.component4.AFAdRevenueData("versionCode", 1)) {
                    this.component4.getMediationNetwork("versionCode", packageInfo.versionCode);
                }
            } else {
                packageInfo = context.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 0);
                if (packageInfo.versionCode > this.component4.AFAdRevenueData("versionCode", 0)) {
                    this.component4.getMediationNetwork("versionCode", packageInfo.versionCode);
                }
            }
            map.put("app_version_code", String.valueOf(packageInfo.versionCode));
            Context context2 = this.component3.getRevenue.getMonetizationNetwork;
            map.put("app_version_name", AFj1iSDK.getMediationNetwork(context2, context2.getPackageName()));
            map.put("targetSDKver", Integer.valueOf(this.component3.getRevenue.getMonetizationNetwork.getApplicationInfo().targetSdkVersion));
            long j2 = packageInfo.firstInstallTime;
            long j3 = packageInfo.lastUpdateTime;
            map.put("date1", getMonetizationNetwork().format(new Date(j2)));
            map.put("date2", getMonetizationNetwork().format(new Date(j3)));
            Object[] objArr = new Object[1];
            a("\u008d\u0085\u0087\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, null, 127 - TextUtils.getTrimmedLength(""), objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat monetizationNetwork = getMonetizationNetwork();
            monetizationNetwork.getClass();
            map.put(strIntern, getMediationNetwork(monetizationNetwork));
            w = (f14949d + 47) % 128;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
        }
    }

    private final void hashCode(Map<String, Object> map) {
        int i2 = f14949d + 49;
        w = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.getMonetizationNetwork;
        if (i3 != 0) {
            int i4 = 74 / 0;
            if (!AFg1kSDK.getMediationNetwork(context)) {
                return;
            }
        } else if (!AFg1kSDK.getMediationNetwork(context)) {
            return;
        }
        map.put("inst_app", Boolean.TRUE);
        w = (f14949d + 85) % 128;
    }

    private void i(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -1753918152, 1753918160, System.identityHashCode(this));
    }

    private void registerClient(@NotNull Map<String, Object> map) {
        map.getClass();
        long j2 = this.areAllFieldsValid.toString;
        if (j2 != 0) {
            int i2 = w + 97;
            f14949d = i2 % 128;
            if (i2 % 2 == 0) {
                map.put("prev_session_dur", Long.valueOf(j2));
                throw null;
            }
            map.put("prev_session_dur", Long.valueOf(j2));
        }
        w = (f14949d + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
    }

    private static PackageInfo s_(PackageManager packageManager, String str) {
        return (PackageInfo) getMediationNetwork(new Object[]{packageManager, str}, 1014234820, -1014234818, (int) System.currentTimeMillis());
    }

    private final void toString(Map<String, Object> map) {
        f14949d = (w + 33) % 128;
        if (((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).isOtherSdkStringDisabled()) {
            return;
        }
        f14949d = (w + 69) % 128;
        map.put("batteryLevel", String.valueOf(this.getMediationNetwork.getRevenue(this.getMonetizationNetwork).getRevenue));
        w = (f14949d + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
    }

    private void unregisterClient(@NotNull Map<String, Object> map) {
        int i2 = f14949d + 27;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            map.put("af_preinstalled", String.valueOf(AFc1pSDK.AFAdRevenueData(this.getMonetizationNetwork)));
        } else {
            map.getClass();
            map.put("af_preinstalled", String.valueOf(AFc1pSDK.AFAdRevenueData(this.getMonetizationNetwork)));
            throw null;
        }
    }

    private static void w(@NotNull Map<String, Object> map) {
        map.getClass();
        try {
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            f14949d = (w + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
        } catch (Exception e2) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e2);
        }
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
            w = (f14949d + 119) % 128;
        } catch (Exception e3) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e3);
        }
        try {
            map.put(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
            f14949d = (w + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
        } catch (Exception e4) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e4);
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull AFh1rSDK aFh1rSDK) throws PackageManager.NameNotFoundException, UnsupportedEncodingException {
        w = (f14949d + 35) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        map.getClass();
        getCurrencyIso4217Code(map, aFh1rSDK.getMediationNetwork());
        component2(map);
        w(map);
        getMediationNetwork(new Object[]{this, map}, -1412383531, 1412383531, System.identityHashCode(this));
        getCurrencyIso4217Code(map, this.copy.AFAdRevenueData);
        getMediationNetwork(new Object[]{this, map}, -1753918152, 1753918160, System.identityHashCode(this));
        map.put("cell", p0.g(new Pair(PaymentConstants.MCC, Integer.valueOf(this.getMonetizationNetwork.getResources().getConfiguration().mcc)), new Pair("mnc", Integer.valueOf(this.getMonetizationNetwork.getResources().getConfiguration().mnc))));
        map.put("sig", component4());
        map.put("last_boot_time", Long.valueOf(component1()));
        map.put("disk", component3());
        int i2 = w + 25;
        f14949d = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void component4(Map<String, Object> map) {
        AFg1uSDK.AFa1uSDK revenue = this.getMediationNetwork.getRevenue(this.getMonetizationNetwork);
        float f2 = revenue.getRevenue;
        String str = revenue.getMediationNetwork;
        map.put("btl", String.valueOf(f2));
        if (str != null) {
            w = (f14949d + 67) % 128;
            map.put("btch", str);
            w = (f14949d + 109) % 128;
        }
    }

    private boolean copydefault() {
        int i2 = w + 93;
        f14949d = i2 % 128;
        int i3 = i2 % 2;
        AFc1pSDK aFc1pSDK = this.component3;
        if (i3 != 0 ? aFc1pSDK.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) > 1 : aFc1pSDK.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 1) > 1) {
            return false;
        }
        f14949d = (w + 91) % 128;
        return true;
    }

    private void areAllFieldsValid(@NotNull Map<String, Object> map) {
        w = (f14949d + 59) % 128;
        map.getClass();
        AFf1gSDK.getRevenue(map, this.component3);
        int i2 = f14949d + 85;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFc1qSDK aFc1qSDK = (AFc1qSDK) objArr[0];
        String str = (String) objArr[1];
        w = (f14949d + 1) % 128;
        String strAFAdRevenueData = aFc1qSDK.AFAdRevenueData("CACHED_CHANNEL", (String) null);
        if (strAFAdRevenueData != null) {
            int i2 = f14949d + 27;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                return strAFAdRevenueData;
            }
            throw null;
        }
        aFc1qSDK.getMediationNetwork("CACHED_CHANNEL", str);
        f14949d = (w + 19) % 128;
        return str;
    }

    private final String AFInAppEventType() {
        return (String) getMediationNetwork(new Object[]{this}, -1713193940, 1713193943, System.identityHashCode(this));
    }

    private boolean equals() {
        f14949d = (w + 89) % 128;
        boolean z = Boolean.parseBoolean(this.component4.AFAdRevenueData("sentSuccessfully", (String) null));
        int i2 = f14949d + 49;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    private String component2() {
        int i2 = f14949d + 119;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if (string == null) {
                string = AFAdRevenueData("AF_STORE");
            }
            int i3 = f14949d + 11;
            w = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            throw null;
        }
        ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
        throw null;
    }

    private void AFKeystoreWrapper(@NotNull Map<String, Object> map) {
        int i2 = w + 111;
        f14949d = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.EXTENSION);
            if (string != null) {
                w = (f14949d + 125) % 128;
                if (string.length() == 0) {
                    return;
                }
                map.put(AppsFlyerProperties.EXTENSION, string);
                return;
            }
            return;
        }
        map.getClass();
        ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.EXTENSION);
        throw null;
    }

    @NotNull
    private static String component3() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + RemoteSettings.FORWARD_SLASH_STRING + ((long) (blockCountLong / dPow));
        w = (f14949d + 67) % 128;
        return str;
    }

    private static long component1() {
        w = (f14949d + 11) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        int i2 = w + 67;
        f14949d = i2 % 128;
        if (i2 % 2 != 0) {
            return jCurrentTimeMillis;
        }
        throw null;
    }

    private void component1(@NotNull Map<String, ? extends Object> map) {
        map.getClass();
        AFh1vSDK aFh1vSDK = this.areAllFieldsValid;
        HashMap map2 = new HashMap(aFh1vSDK.getRevenue);
        aFh1vSDK.getRevenue.clear();
        this.areAllFieldsValid.getCurrencyIso4217Code.getMonetizationNetwork("gcd");
        if (!map2.isEmpty()) {
            w = (f14949d + 71) % 128;
            Map<String, Object> revenue = AFa1tSDK.getRevenue(map);
            revenue.getClass();
            revenue.put("gcd", map2);
            return;
        }
        f14949d = (w + 113) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:9:0x003f A[PHI: r4 r6
  0x003f: PHI (r4v1 long) = (r4v0 long), (r4v2 long) binds: [B:8:0x003d, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x003f: PHI (r6v1 long) = (r6v0 long), (r6v6 long) binds: [B:8:0x003d, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    private void copy(@NotNull Map<String, Object> map) {
        long currencyIso4217Code;
        long jCurrentTimeMillis;
        long j2;
        int i2 = f14949d + 97;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            currencyIso4217Code = this.component4.getCurrencyIso4217Code("AppsFlyerTimePassedSincePrevLaunch", 1L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.component4.getMonetizationNetwork("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if (currencyIso4217Code > 1) {
                j2 = (jCurrentTimeMillis - currencyIso4217Code) / 1000;
                w = (f14949d + 81) % 128;
            } else {
                j2 = -1;
            }
        } else {
            map.getClass();
            currencyIso4217Code = this.component4.getCurrencyIso4217Code("AppsFlyerTimePassedSincePrevLaunch", 0L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.component4.getMonetizationNetwork("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if (currencyIso4217Code > 0) {
                j2 = (jCurrentTimeMillis - currencyIso4217Code) / 1000;
                w = (f14949d + 81) % 128;
            } else {
                j2 = -1;
            }
        }
        map.put("timepassedsincelastlaunch", String.valueOf(j2));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull Map<String, Object> map, int i2, int i3) {
        map.getClass();
        map.put("counter", String.valueOf(i2));
        map.put("iaecounter", String.valueOf(i3));
        boolean z = false;
        if (!equals()) {
            int i4 = f14949d + 19;
            w = i4 % 128;
            if (i4 % 2 == 0) {
                z = true;
            }
        }
        map.put("isFirstCall", String.valueOf(z));
        w = (f14949d + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"HardwareIds"})
    private final String AFInAppEventParameterName() {
        String str;
        int i2 = w + 67;
        f14949d = i2 % 128;
        int i3 = i2 % 2;
        AFc1qSDK aFc1qSDK = this.component4;
        try {
            if (i3 != 0) {
                String strAFAdRevenueData = aFc1qSDK.AFAdRevenueData("androidIdCached", (String) null);
                String string = Settings.Secure.getString(this.getMonetizationNetwork.getContentResolver(), "android_id");
                str = strAFAdRevenueData;
                if (string != null) {
                    return string;
                }
                if (str == 0) {
                    return null;
                }
                f14949d = (w + 73) % 128;
                AFLogger.afDebugLog("use cached AndroidId: ".concat(str));
                int i4 = f14949d + 125;
                w = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 82 / 0;
                }
                return str;
            }
            aFc1qSDK.AFAdRevenueData("androidIdCached", (String) null);
            Settings.Secure.getString(this.getMonetizationNetwork.getContentResolver(), "android_id");
            throw null;
        } catch (Exception e2) {
            AFLogger.afErrorLog(e2.getMessage(), e2);
            str = i3;
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        InputStreamReader inputStreamReader;
        File file = (File) objArr[0];
        String str = (String) objArr[1];
        try {
            try {
                if (file == null) {
                    f14949d = (w + 43) % 128;
                    return null;
                }
                try {
                    Properties properties = new Properties();
                    inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                    try {
                        properties.load(inputStreamReader);
                        AFLogger.afInfoLog("Found PreInstall property!");
                        String property = properties.getProperty(str);
                        try {
                            inputStreamReader.close();
                            return property;
                        } catch (Throwable th) {
                            AFLogger.afErrorLog(th.getMessage(), th);
                            return property;
                        }
                    } catch (FileNotFoundException unused) {
                        AFLogger.afDebugLog("PreInstall file wasn't found: " + file.getAbsolutePath());
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                            f14949d = (w + 31) % 128;
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        AFLogger.afErrorLog(th.getMessage(), th);
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        return null;
                    }
                } catch (FileNotFoundException unused2) {
                    inputStreamReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamReader = null;
                }
            } catch (Throwable th4) {
                AFLogger.afErrorLog(th4.getMessage(), th4);
            }
        } catch (Throwable th5) {
            if (inputStreamReader != null) {
                try {
                    inputStreamReader.close();
                    w = (f14949d + 91) % 128;
                } catch (Throwable th6) {
                    AFLogger.afErrorLog(th6.getMessage(), th6);
                }
            }
            throw th5;
        }
        return null;
    }

    private static void getRevenue(@NotNull Map<String, Object> map, @NotNull AFh1rSDK aFh1rSDK) {
        map.getClass();
        aFh1rSDK.getClass();
        String str = aFh1rSDK.areAllFieldsValid;
        if (str != null) {
            map.put(EntityTileTextContainer.EVENT_NAME, str);
            Map map2 = aFh1rSDK.getMonetizationNetwork;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", JSONObjectInstrumentation.toString(new JSONObject(map2)));
        }
    }

    private void getRevenue(@NotNull Map<String, Object> map, String str) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map, str}, 1763970144, -1763970135, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -1435534785, 1435534790, System.identityHashCode(this));
    }

    private final AppsFlyerProperties getRevenue() {
        return (AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK) throws PackageManager.NameNotFoundException {
        w = (f14949d + 53) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        if (aFh1rSDK.getMediationNetwork()) {
            String str = aFh1rSDK.component3;
            AFc1kSDK aFc1kSDK = this.copy;
            getMonetizationNetwork(aFh1rSDK, str, aFc1kSDK.getMediationNetwork, aFc1kSDK.getMonetizationNetwork);
            w = (f14949d + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
        } else if (!(aFh1rSDK instanceof AFh1hSDK)) {
            int i2 = f14949d + 7;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                map.getClass();
                String str2 = aFh1rSDK.areAllFieldsValid;
                str2.getClass();
                getMediationNetwork(map, str2);
                int i3 = 48 / 0;
            } else {
                map.getClass();
                String str3 = aFh1rSDK.areAllFieldsValid;
                str3.getClass();
                getMediationNetwork(map, str3);
            }
        }
        if (a0.j(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP).contains(aFh1rSDK.getCurrencyIso4217Code())) {
            f14949d = (w + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
            map.getClass();
            equals(map);
        }
        if (aFh1rSDK.getRevenue()) {
            f14949d = (w + 15) % 128;
            map.getClass();
            areAllFieldsValid(map);
        }
        map.getClass();
        force(map);
        AFInAppEventType(map);
        getMediationNetwork(new Object[]{this, map}, -140518465, 140518471, System.identityHashCode(this));
        AFKeystoreWrapper(map);
        d(map);
        getMediationNetwork(map, aFh1rSDK.getMediationNetwork());
        e(map);
        afInfoLog(map);
        getRevenue(map, aFh1rSDK);
        map.put("af_events_api", "1");
    }

    private final String AFAdRevenueData(String str) {
        int i2 = f14949d + 5;
        w = i2 % 128;
        int i3 = i2 % 2;
        String currencyIso4217Code = this.component3.getCurrencyIso4217Code(str);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFAdRevenueData(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -1412383531, 1412383531, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final long AFAdRevenueData() {
        return ((Long) getMediationNetwork(new Object[]{this}, 1094427935, -1094427925, System.identityHashCode(this))).longValue();
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFAdRevenueData(@NotNull AFh1rSDK aFh1rSDK) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, aFh1rSDK}, 840096269, -840096265, System.identityHashCode(this));
    }

    private final SimpleDateFormat getMonetizationNetwork() {
        f14949d = (w + 93) % 128;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.AFLogger.getF87262a();
        int i2 = f14949d + 91;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x002c, code lost:
    
        if (r5.length() == 0) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getMonetizationNetwork(String str) {
        if (((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false)) {
            if (str != null) {
                f14949d = (w + 119) % 128;
            }
            if (!AFKeystoreWrapper()) {
                return null;
            }
            w = (f14949d + 35) % 128;
            String strAFInAppEventParameterName = AFInAppEventParameterName();
            w = (f14949d + 81) % 128;
            return strAFInAppEventParameterName;
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    private void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK, String str, String str2, AFb1qSDK aFb1qSDK) throws PackageManager.NameNotFoundException {
        w = (f14949d + 121) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        if (aFh1rSDK.getCurrencyIso4217Code() == AFe1mSDK.CONVERSION) {
            int i2 = f14949d + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                map.getClass();
                toString(map);
                copydefault(map);
                hashCode(map);
                AFa1zSDK.AFAdRevenueData(this.toString, this.component3);
                int i3 = 38 / 0;
            } else {
                map.getClass();
                toString(map);
                copydefault(map);
                hashCode(map);
                AFa1zSDK.AFAdRevenueData(this.toString, this.component3);
            }
        }
        map.getClass();
        copy(map);
        component3(map);
        component1((Map<String, ? extends Object>) map);
        getMonetizationNetwork(map, str2);
        getMediationNetwork(new Object[]{this, map, str}, 1763970144, -1763970135, System.identityHashCode(this));
        registerClient(map);
        if (aFb1qSDK != null) {
            aFb1qSDK.getRevenue(map);
        }
    }

    private static void getMonetizationNetwork(@NotNull Map<String, Object> map, String str) {
        int i2 = f14949d + 117;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            if (str != null) {
                f14949d = (w + 99) % 128;
                map.put(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, str);
            }
            w = (f14949d + 15) % 128;
            return;
        }
        map.getClass();
        throw null;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = f14949d + 65;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            map.putAll(aFg1oSDK.hashCode.getCurrencyIso4217Code());
            int i3 = 13 / 0;
        } else {
            map.getClass();
            map.putAll(aFg1oSDK.hashCode.getCurrencyIso4217Code());
        }
        f14949d = (w + 87) % 128;
        return null;
    }

    private static String getMonetizationNetwork(AFc1qSDK aFc1qSDK, String str) {
        return (String) getMediationNetwork(new Object[]{aFc1qSDK, str}, 381318279, -381318268, (int) System.currentTimeMillis());
    }

    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, String str) {
        map.getClass();
        if (((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i2 = f14949d + 89;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                return;
            } else {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                int i3 = 33 / 0;
                return;
            }
        }
        AFf1gSDK aFf1gSDK = this.equals;
        String str2 = (String) AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK, this.component4}, -1198101809, 1198101809, System.identityHashCode(aFf1gSDK));
        if (str2 != null && str2.length() != 0) {
            map.put("imei", str2);
        }
        String monetizationNetwork = getMonetizationNetwork(str);
        if (monetizationNetwork != null) {
            this.component4.getMediationNetwork("androidIdCached", monetizationNetwork);
            map.put("android_id", monetizationNetwork);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
            f14949d = (w + 39) % 128;
        }
        AFb1mSDK mediationNetwork = AFb1jSDK.getMediationNetwork(this.getMonetizationNetwork);
        if (mediationNetwork != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = mediationNetwork.AFAdRevenueData;
            bool.getClass();
            linkedHashMap.put("isManual", bool);
            String str3 = mediationNetwork.getMonetizationNetwork;
            str3.getClass();
            linkedHashMap.put("val", str3);
            Boolean bool2 = mediationNetwork.getMediationNetwork;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
    }

    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, boolean z) {
        map.getClass();
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", getMediationNetwork("ro.product.cpu.abi"));
        map2.put("cpu_abi2", getMediationNetwork("ro.product.cpu.abi2"));
        map2.put("arch", getMediationNetwork("os.arch"));
        map2.put("build_display_id", getMediationNetwork("ro.build.display.id"));
        if (z) {
            w = (f14949d + 13) % 128;
            component4(map2);
            if (this.component3.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) <= 2) {
                map2.putAll(this.AFAdRevenueData.AFAdRevenueData());
            }
        }
        map2.put("dim", this.component2.AFAdRevenueData(this.getMonetizationNetwork));
        map.put("deviceData", map2);
        f14949d = (w + 1) % 128;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        map.getClass();
        map.put("open_referrer", aFh1rSDK.getMediationNetwork);
        String str = aFh1rSDK.component4;
        if (str != null) {
            int i2 = w + 43;
            f14949d = i2 % 128;
            if (i2 % 2 != 0) {
                if (StringsKt.T(str)) {
                    return;
                }
                int i3 = w + 119;
                f14949d = i3 % 128;
                int i4 = i3 % 2;
                String str2 = aFh1rSDK.component4;
                if (i4 == 0) {
                    map.put("af_web_referrer", str2);
                    int i5 = 26 / 0;
                    return;
                } else {
                    map.put("af_web_referrer", str2);
                    return;
                }
            }
            StringsKt.T(str);
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final Long getCurrencyIso4217Code() {
        int i2 = w + 43;
        int i3 = i2 % 128;
        f14949d = i3;
        int i4 = i2 % 2;
        AFc1iSDK aFc1iSDK = this.toString;
        if (i4 != 0) {
            Context context = aFc1iSDK.getMonetizationNetwork;
            if (context == null) {
                return null;
            }
            int i5 = i3 + 49;
            w = i5 % 128;
            if (i5 % 2 == 0) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    String packageName = context.getPackageName();
                    packageName.getClass();
                    PackageInfo packageInfo = (PackageInfo) getMediationNetwork(new Object[]{packageManager, packageName}, 1014234820, -1014234818, (int) System.currentTimeMillis());
                    if (packageInfo != null) {
                        Long lValueOf = Long.valueOf(packageInfo.firstInstallTime);
                        f14949d = (w + 47) % 128;
                        return lValueOf;
                    }
                }
                int i6 = f14949d + 51;
                w = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 27 / 0;
                }
                return null;
            }
            context.getPackageManager();
            throw null;
        }
        Context context2 = aFc1iSDK.getMonetizationNetwork;
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getCurrencyIso4217Code(@NotNull Map<String, Object> map) {
        Object failure;
        int i2 = w + 115;
        f14949d = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            String str = this.copy.getCurrencyIso4217Code;
            if (str != null) {
                f14949d = (w + 39) % 128;
                if (map.get("af_deeplink") != null) {
                    int i3 = w + 97;
                    f14949d = i3 % 128;
                    if (i3 % 2 == 0) {
                        AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                        throw null;
                    }
                    AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                } else {
                    try {
                        kotlin.k kVar = Result.b;
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("isPush", "true");
                        map.put("af_deeplink", JSONObjectInstrumentation.toString(jSONObject));
                        failure = Unit.f87273a;
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Throwable thA = Result.a(failure);
                    if (thA != null) {
                        AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "Exception while trying to create JSONObject from pushPayload", thA, false, false, false, false, 120, null);
                    } else {
                        w = (f14949d + 119) % 128;
                    }
                }
            }
            this.copy.getCurrencyIso4217Code = null;
            return;
        }
        map.getClass();
        String str2 = this.copy.getCurrencyIso4217Code;
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        f14949d = (w + 11) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        map.getClass();
        getMediationNetwork(map);
        Map<String, Object> map2 = aFh1rSDK.AFAdRevenueData;
        map2.getClass();
        getMonetizationNetwork(map2);
        Map<String, Object> map3 = aFh1rSDK.AFAdRevenueData;
        map3.getClass();
        AFInAppEventParameterName(map3);
        Map<String, Object> map4 = aFh1rSDK.AFAdRevenueData;
        map4.getClass();
        unregisterClient(map4);
        Map<String, Object> map5 = aFh1rSDK.AFAdRevenueData;
        map5.getClass();
        afDebugLog(map5);
        if (getMediationNetwork().contains(aFh1rSDK.getCurrencyIso4217Code())) {
            f14949d = (w + 125) % 128;
            Map<String, Object> map6 = aFh1rSDK.AFAdRevenueData;
            map6.getClass();
            afErrorLog(map6);
            f14949d = (w + 17) % 128;
        }
    }

    private static File getCurrencyIso4217Code(String str) {
        int i2 = (w + 97) % 128;
        f14949d = i2;
        if (str != null) {
            int i3 = i2 + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
            w = i3 % 128;
            try {
                if (i3 % 2 == 0) {
                    if (StringsKt.u0(str).toString().length() > 0) {
                        f14949d = (w + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
                        return new File(StringsKt.u0(str).toString());
                    }
                } else {
                    StringsKt.u0(str).toString().length();
                    throw null;
                }
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getMessage(), th);
            }
        }
        return null;
    }

    private static List<AFe1mSDK> getMediationNetwork() {
        w = (f14949d + 109) % 128;
        List<AFe1mSDK> listJ = a0.j(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP, AFe1mSDK.MANUAL_PURCHASE_VALIDATION, AFe1mSDK.ARS_VALIDATE, AFe1mSDK.PURCHASE_VALIDATE, AFe1mSDK.ADREVENUE);
        int i2 = w + 75;
        f14949d = i2 % 128;
        if (i2 % 2 != 0) {
            return listJ;
        }
        throw null;
    }

    private final void getMediationNetwork(Map<String, Object> map) {
        try {
            long j2 = this.getMonetizationNetwork.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j2)));
            int i2 = f14949d + 111;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 79 / 0;
            }
        } catch (Exception e2) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e2);
        }
    }

    private void getMediationNetwork(@NotNull Map<String, Object> map, boolean z) {
        f14949d = (w + 29) % 128;
        map.getClass();
        map.put("platformextension", this.getCurrencyIso4217Code);
        if (z) {
            w = (f14949d + 83) % 128;
            map.put("platform_extension_v2", this.getRevenue.getMediationNetwork());
        }
        f14949d = (w + 5) % 128;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        map.getClass();
        AFi1pSDK aFi1pSDK = aFg1oSDK.component1.getMediationNetwork;
        AFi1rSDK mediationNetwork = aFi1pSDK != null ? aFi1pSDK.getMediationNetwork() : null;
        if (mediationNetwork != null) {
            map.put("network", mediationNetwork.getCurrencyIso4217Code);
            map.put("ivc", Boolean.valueOf(mediationNetwork.getMediationNetwork()));
            if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                int i2 = (w + 109) % 128;
                f14949d = i2;
                String str = mediationNetwork.AFAdRevenueData;
                if (str != null) {
                    int i3 = i2 + 115;
                    w = i3 % 128;
                    if (i3 % 2 != 0) {
                        map.put("operator", str);
                        int i4 = 74 / 0;
                    } else {
                        map.put("operator", str);
                    }
                }
                String str2 = mediationNetwork.getRevenue;
                if (str2 != null) {
                    int i5 = w + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
                    f14949d = i5 % 128;
                    if (i5 % 2 != 0) {
                        map.put(AnalyticsAttribute.CARRIER_ATTRIBUTE, str2);
                        return null;
                    }
                    map.put(AnalyticsAttribute.CARRIER_ATTRIBUTE, str2);
                    throw null;
                }
            }
        }
        return null;
    }

    private void getMediationNetwork(@NotNull Map<String, Object> map, @NotNull String str) {
        int i2 = f14949d + 7;
        w = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                map.getClass();
                str.getClass();
                String strAFAdRevenueData = this.component4.AFAdRevenueData("prev_event_name", (String) null);
                if (strAFAdRevenueData != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("prev_event_timestamp", this.component4.getCurrencyIso4217Code("prev_event_timestamp", -1L));
                    jSONObject.put("prev_event_name", strAFAdRevenueData);
                    map.put("prev_event", jSONObject);
                    w = (f14949d + 27) % 128;
                }
                this.component4.getMediationNetwork("prev_event_name", str);
                this.component4.getMonetizationNetwork("prev_event_timestamp", System.currentTimeMillis());
                return;
            }
            map.getClass();
            str.getClass();
            this.component4.AFAdRevenueData("prev_event_name", (String) null);
            throw null;
        } catch (Exception e2) {
            AFLogger.afErrorLog("Error while processing previous event.", e2);
        }
    }

    @NotNull
    private String getMediationNetwork(@NotNull SimpleDateFormat simpleDateFormat) {
        String str;
        int i2 = f14949d + 113;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            simpleDateFormat.getClass();
            String strAFAdRevenueData = this.component4.AFAdRevenueData("appsFlyerFirstInstall", (String) null);
            if (strAFAdRevenueData == null) {
                if (copydefault()) {
                    AFLogger.afDebugLog("AppsFlyer: first launch detected");
                    str = simpleDateFormat.format(new Date());
                } else {
                    w = (f14949d + 11) % 128;
                    str = "";
                }
                strAFAdRevenueData = str;
                this.component4.getMediationNetwork("appsFlyerFirstInstall", strAFAdRevenueData);
            }
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, w.k("AppsFlyer: first launch date: ", strAFAdRevenueData), false, 4, null);
            strAFAdRevenueData.getClass();
            return strAFAdRevenueData;
        }
        simpleDateFormat.getClass();
        this.component4.AFAdRevenueData("appsFlyerFirstInstall", (String) null);
        throw null;
    }

    @SuppressLint({"PrivateApi"})
    private static String getMediationNetwork(String str) {
        w = (f14949d + 91) % 128;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            objInvoke.getClass();
            String str2 = (String) objInvoke;
            w = (f14949d + 43) % 128;
            return str2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    private static String getMediationNetwork(File file, String str) {
        return (String) getMediationNetwork(new Object[]{file, str}, -2094417185, 2094417192, (int) System.currentTimeMillis());
    }

    private static boolean getMediationNetwork(File file) {
        return ((Boolean) getMediationNetwork(new Object[]{file}, 1334456290, -1334456289, (int) System.currentTimeMillis())).booleanValue();
    }
}
