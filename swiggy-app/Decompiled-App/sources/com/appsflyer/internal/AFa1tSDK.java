package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.payu.threedsui.constants.UIConstant;
import defpackage.w;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import j$.util.DesugarTimeZone;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFa1tSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    static AppsFlyerInAppPurchaseValidatorListener AFAdRevenueData = null;
    private static int AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 1;
    private static int[] AFKeystoreWrapper;
    private static AFa1tSDK areAllFieldsValid;
    public static final String getMonetizationNetwork;
    public static final String getRevenue;
    Application component1;
    private Map<Long, String> copydefault;
    private AFf1mSDK equals;
    private SharedPreferences hashCode;
    private boolean toString;
    public volatile AppsFlyerConversionListener getCurrencyIso4217Code = null;
    private long component2 = -1;
    long getMediationNetwork = -1;
    private long component3 = 5000;
    boolean component4 = false;

    @NonNull
    private final AFc1eSDK copy = new AFc1eSDK();

    /* JADX INFO: renamed from: com.appsflyer.internal.AFa1tSDK$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] getRevenue;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            getRevenue = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                getRevenue[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public class AFa1ySDK implements Runnable {
        private final AFh1rSDK getCurrencyIso4217Code;

        public AFa1ySDK(AFh1rSDK aFh1rSDK) {
            this.getCurrencyIso4217Code = aFh1rSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFa1tSDK aFa1tSDK = AFa1tSDK.this;
            AFa1tSDK.getMonetizationNetwork(new Object[]{aFa1tSDK, this.getCurrencyIso4217Code}, 974724333, -974724320, System.identityHashCode(aFa1tSDK));
        }
    }

    static {
        areAllFieldsValid();
        getMonetizationNetwork = "348";
        getRevenue = "6.17";
        AFAdRevenueData = null;
        areAllFieldsValid = new AFa1tSDK();
        AFInAppEventType = (AFInAppEventParameterName + 83) % 128;
    }

    public AFa1tSDK() {
        AFAdRevenueData().v().AFAdRevenueData();
        AFAdRevenueData().v().getMonetizationNetwork();
        AFe1lSDK aFe1lSDKCopydefault = AFAdRevenueData().copydefault();
        aFe1lSDKCopydefault.AFAdRevenueData.add(new AFa1vSDK());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    private void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        int i2 = AFInAppEventParameterName + 3;
        AFInAppEventType = i2 % 128;
        boolean z = false;
        if (i2 % 2 == 0) {
            int i3 = 19 / 0;
            if (aFh1rSDK.areAllFieldsValid == null) {
                z = true;
            }
        } else if (aFh1rSDK.areAllFieldsValid == null) {
            z = true;
        }
        if (getMediationNetwork()) {
            AFInAppEventParameterName = (AFInAppEventType + 87) % 128;
            AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
            return;
        }
        if (z) {
            if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
            } else if (component1()) {
                int i4 = (AFInAppEventParameterName + 117) % 128;
                AFInAppEventType = i4;
                AppsFlyerRequestListener appsFlyerRequestListener = aFh1rSDK.getCurrencyIso4217Code;
                if (appsFlyerRequestListener != null) {
                    AFInAppEventParameterName = (i4 + 113) % 128;
                    appsFlyerRequestListener.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
                    return;
                }
                return;
            }
            this.component2 = System.currentTimeMillis();
            AFInAppEventType = (AFInAppEventParameterName + 101) % 128;
        }
        AFj1dSDK.getMediationNetwork(AFAdRevenueData().AFAdRevenueData(), new AFa1ySDK(aFh1rSDK), 0L, TimeUnit.MILLISECONDS);
    }

    private static /* synthetic */ Object AFLogger(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        String[] strArr = (String[]) objArr[1];
        int i2 = AFInAppEventParameterName + 69;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            aFa1tSDK.AFAdRevenueData().copy().getMediationNetwork("setUserEmails", strArr);
            aFa1tSDK.setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
            return null;
        }
        aFa1tSDK.AFAdRevenueData().copy().getMediationNetwork("setUserEmails", strArr);
        aFa1tSDK.setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        throw null;
    }

    private static void a(int[] iArr, int i2, Object[] objArr) {
        AFk1kSDK aFk1kSDK = new AFk1kSDK();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = AFKeystoreWrapper;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i3 = 0;
            while (i3 < length) {
                int i4 = ($11 + 113) % 128;
                $10 = i4;
                iArr3[i3] = (int) (((long) iArr2[i3]) ^ 3670241895213185600L);
                i3++;
                $11 = (i4 + 83) % 128;
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = AFKeystoreWrapper;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            for (int i5 = 0; i5 < length3; i5++) {
                iArr6[i5] = (int) (((long) iArr5[i5]) ^ 3670241895213185600L);
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        aFk1kSDK.getCurrencyIso4217Code = 0;
        $10 = ($11 + 21) % 128;
        while (true) {
            int i6 = aFk1kSDK.getCurrencyIso4217Code;
            if (i6 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i7 = iArr[i6];
            char c2 = (char) (i7 >> 16);
            cArr[0] = c2;
            char c3 = (char) i7;
            cArr[1] = c3;
            char c4 = (char) (iArr[i6 + 1] >> 16);
            cArr[2] = c4;
            char c5 = (char) iArr[i6 + 1];
            cArr[3] = c5;
            aFk1kSDK.AFAdRevenueData = (c2 << 16) + c3;
            aFk1kSDK.getMonetizationNetwork = (c4 << 16) + c5;
            AFk1kSDK.getMediationNetwork(iArr4);
            for (int i8 = 0; i8 < 16; i8++) {
                $11 = ($10 + 47) % 128;
                int i9 = aFk1kSDK.AFAdRevenueData ^ iArr4[i8];
                aFk1kSDK.AFAdRevenueData = i9;
                int iAFAdRevenueData = AFk1kSDK.AFAdRevenueData(i9) ^ aFk1kSDK.getMonetizationNetwork;
                int i10 = aFk1kSDK.AFAdRevenueData;
                aFk1kSDK.AFAdRevenueData = iAFAdRevenueData;
                aFk1kSDK.getMonetizationNetwork = i10;
            }
            int i11 = aFk1kSDK.AFAdRevenueData;
            int i12 = aFk1kSDK.getMonetizationNetwork;
            aFk1kSDK.AFAdRevenueData = i12;
            aFk1kSDK.getMonetizationNetwork = i11;
            int i13 = i11 ^ iArr4[16];
            aFk1kSDK.getMonetizationNetwork = i13;
            int i14 = i12 ^ iArr4[17];
            aFk1kSDK.AFAdRevenueData = i14;
            cArr[0] = (char) (i14 >>> 16);
            cArr[1] = (char) i14;
            cArr[2] = (char) (i13 >>> 16);
            cArr[3] = (char) i13;
            AFk1kSDK.getMediationNetwork(iArr4);
            int i15 = aFk1kSDK.getCurrencyIso4217Code;
            cArr2[i15 * 2] = cArr[0];
            cArr2[(i15 * 2) + 1] = cArr[1];
            cArr2[(i15 * 2) + 2] = cArr[2];
            cArr2[(i15 * 2) + 3] = cArr[3];
            aFk1kSDK.getCurrencyIso4217Code = i15 + 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003b  */
    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        boolean z = false;
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i2 = AFInAppEventParameterName + 29;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(zBooleanValue)));
            int i3 = 66 / 0;
            if (!zBooleanValue) {
                z = true;
            }
        } else {
            AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(zBooleanValue)));
            if (!zBooleanValue) {
                z = true;
            }
        }
        AFb1jSDK.getRevenue = Boolean.valueOf(z);
        AFc1dSDK aFc1dSDKAFAdRevenueData = aFa1tSDK.AFAdRevenueData();
        aFc1dSDKAFAdRevenueData.afInfoLog().areAllFieldsValid = zBooleanValue;
        if (zBooleanValue) {
            aFc1dSDKAFAdRevenueData.afInfoLog().component3 = null;
            return null;
        }
        AFe1lSDK aFe1lSDKCopydefault = aFc1dSDKAFAdRevenueData.copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(new AFe1eSDK(aFa1tSDK.AFAdRevenueData())));
        int i4 = AFInAppEventParameterName + 57;
        AFInAppEventType = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public static synchronized SharedPreferences c_(Context context) {
        SharedPreferences sharedPreferences;
        try {
            AFInAppEventParameterName = (AFInAppEventType + 63) % 128;
            if (((AFa1tSDK) getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).hashCode == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    ((AFa1tSDK) getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).hashCode = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    AFInAppEventParameterName = (AFInAppEventType + 35) % 128;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
            sharedPreferences = ((AFa1tSDK) getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).hashCode;
            AFInAppEventParameterName = (AFInAppEventType + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
        } catch (Throwable th2) {
            throw th2;
        }
        return sharedPreferences;
    }

    private static Object component1(Object[] objArr) {
        Context context = (Context) objArr[0];
        AFInAppEventParameterName = (AFInAppEventType + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
        try {
            if (com.google.android.gms.common.c.f20694d.c(context, com.google.android.gms.common.d.f20695a) == 0) {
                int i2 = AFInAppEventParameterName + 35;
                AFInAppEventType = i2 % 128;
                return i2 % 2 == 0 ? Boolean.FALSE : Boolean.TRUE;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
        try {
            context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            return Boolean.TRUE;
        } catch (PackageManager.NameNotFoundException e2) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "WARNING:  Google Play Services is unavailable. ", e2);
            return Boolean.FALSE;
        }
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        AppsFlyerProperties.EmailsCryptType emailsCryptType = (AppsFlyerProperties.EmailsCryptType) objArr[1];
        String[] strArr = (String[]) objArr[2];
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        aFa1tSDK.AFAdRevenueData().copy().getMediationNetwork("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        String str = null;
        for (String str2 : strArr) {
            AFInAppEventType = (AFInAppEventParameterName + 35) % 128;
            if (AnonymousClass3.getRevenue[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFj1cSDK.getMonetizationNetwork(str2));
                AFInAppEventParameterName = (AFInAppEventType + 111) % 128;
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                str = "plain_el_arr";
            }
        }
        map.put(str, arrayList2);
        AppsFlyerProperties.getInstance().setUserEmails(JSONObjectInstrumentation.toString(new JSONObject(map)));
        int i2 = AFInAppEventParameterName + 87;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        String str;
        final int i2 = 0;
        final AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        final int i3 = 1;
        String str2 = (String) objArr[1];
        AppsFlyerConversionListener appsFlyerConversionListener = (AppsFlyerConversionListener) objArr[2];
        Context context = (Context) objArr[3];
        int i4 = AFInAppEventType + 117;
        AFInAppEventParameterName = i4 % 128;
        if (i4 % 2 != 0) {
            boolean z = aFa1tSDK.toString;
            throw null;
        }
        if (!aFa1tSDK.toString) {
            aFa1tSDK.toString = true;
            aFa1tSDK.AFAdRevenueData().registerClient().AFAdRevenueData(str2);
            if (context != null) {
                AFInAppEventType = (AFInAppEventParameterName + 25) % 128;
                aFa1tSDK.getMediationNetwork(context);
                Application applicationO_ = AFj1iSDK.O_(context);
                if (applicationO_ != null) {
                    aFa1tSDK.component1 = applicationO_;
                    aFa1tSDK.AFAdRevenueData().getMonetizationNetwork().execute(new Runnable(aFa1tSDK) { // from class: com.appsflyer.internal.a
                        public final /* synthetic */ AFa1tSDK b;

                        {
                            this.b = aFa1tSDK;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i2;
                            AFa1tSDK aFa1tSDK2 = this.b;
                            switch (i5) {
                                case 0:
                                    aFa1tSDK2.equals();
                                    break;
                                default:
                                    aFa1tSDK2.copydefault();
                                    break;
                            }
                        }
                    });
                    aFa1tSDK.AFAdRevenueData().areAllFieldsValid().getMediationNetwork = System.currentTimeMillis();
                    AFe1lSDK aFe1lSDKCopydefault = aFa1tSDK.AFAdRevenueData().copydefault();
                    aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(new AFe1eSDK(aFa1tSDK.AFAdRevenueData())));
                    AFi1tSDK aFi1tSDKI = aFa1tSDK.AFAdRevenueData().i();
                    aFi1tSDKI.getMediationNetwork = Build.VERSION.SDK_INT >= 31 ? new AFi1sSDK(aFi1tSDKI.getCurrencyIso4217Code) : new AFi1qSDK(aFi1tSDKI.getCurrencyIso4217Code);
                    aFa1tSDK.AFAdRevenueData().afRDLog().AFAdRevenueData(new b(aFa1tSDK));
                    aFa1tSDK.AFAdRevenueData().component1().getCurrencyIso4217Code(aFa1tSDK.getMonetizationNetwork());
                    AFj1sSDK aFj1sSDKAFLogger = aFa1tSDK.AFAdRevenueData().AFLogger();
                    Runnable runnable = new Runnable(aFa1tSDK) { // from class: com.appsflyer.internal.a
                        public final /* synthetic */ AFa1tSDK b;

                        {
                            this.b = aFa1tSDK;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i3;
                            AFa1tSDK aFa1tSDK2 = this.b;
                            switch (i5) {
                                case 0:
                                    aFa1tSDK2.equals();
                                    break;
                                default:
                                    aFa1tSDK2.copydefault();
                                    break;
                            }
                        }
                    };
                    AFi1aSDK aFi1aSDKAFAdRevenueData = aFj1sSDKAFLogger.AFAdRevenueData(runnable);
                    Runnable runnableAFAdRevenueData = aFj1sSDKAFLogger.AFAdRevenueData(aFi1aSDKAFAdRevenueData, runnable);
                    aFj1sSDKAFLogger.getMediationNetwork(aFi1aSDKAFAdRevenueData);
                    aFj1sSDKAFLogger.getMediationNetwork(new AFj1oSDK(aFj1sSDKAFLogger.getMediationNetwork.getRevenue(), runnableAFAdRevenueData));
                    aFj1sSDKAFLogger.getMediationNetwork(new AFj1vSDK(runnableAFAdRevenueData, aFj1sSDKAFLogger.getMediationNetwork, new AFj1wSDK()));
                    aFj1sSDKAFLogger.getMediationNetwork(new AFj1tSDK(runnableAFAdRevenueData, aFj1sSDKAFLogger.getMediationNetwork));
                    aFj1sSDKAFLogger.getMediationNetwork(new AFj1uSDK(aFj1sSDKAFLogger.getMediationNetwork.getMonetizationNetwork(), aFj1sSDKAFLogger.getMediationNetwork.getRevenue(), runnableAFAdRevenueData));
                    aFj1sSDKAFLogger.getMediationNetwork(runnableAFAdRevenueData);
                    if (!aFj1sSDKAFLogger.getMonetizationNetwork()) {
                        Context context2 = aFj1sSDKAFLogger.getMediationNetwork.AFInAppEventType().getMonetizationNetwork;
                        AFc1dSDK aFc1dSDK = aFj1sSDKAFLogger.getMediationNetwork;
                        List<ResolveInfo> listQueryIntentContentProviders = context2.getPackageManager().queryIntentContentProviders(new Intent("com.appsflyer.referrer.INSTALL_PROVIDER"), 0);
                        if (listQueryIntentContentProviders != null && !listQueryIntentContentProviders.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<ResolveInfo> it = listQueryIntentContentProviders.iterator();
                            while (it.hasNext()) {
                                AFInAppEventParameterName = (AFInAppEventType + 59) % 128;
                                ProviderInfo providerInfo = it.next().providerInfo;
                                if (providerInfo != null) {
                                    arrayList.add(new AFj1rSDK(providerInfo, runnableAFAdRevenueData, aFc1dSDK));
                                } else {
                                    AFLogger.INSTANCE.w(AFg1cSDK.PREINSTALL, "com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                aFj1sSDKAFLogger.getCurrencyIso4217Code.addAll(arrayList);
                                AFLogger aFLogger = AFLogger.INSTANCE;
                                AFg1cSDK aFg1cSDK = AFg1cSDK.PREINSTALL;
                                StringBuilder sb = new StringBuilder("Detected ");
                                sb.append(arrayList.size());
                                sb.append(" valid preinstall provider(s)");
                                aFLogger.d(aFg1cSDK, sb.toString());
                            }
                        }
                    }
                    AFj1qSDK[] revenue = aFj1sSDKAFLogger.getRevenue();
                    int length = revenue.length;
                    while (i2 < length) {
                        AFInAppEventType = (AFInAppEventParameterName + 29) % 128;
                        revenue[i2].getRevenue(aFj1sSDKAFLogger.getMediationNetwork.AFInAppEventType().getMonetizationNetwork);
                        i2++;
                    }
                    aFa1tSDK.AFAdRevenueData().registerClient().AFAdRevenueData(aFa1tSDK.AFAdRevenueData().getRevenue());
                    if (aFa1tSDK.AFAdRevenueData().afWarnLog().getCurrencyIso4217Code()) {
                        aFa1tSDK.AFAdRevenueData().afWarnLog().getMediationNetwork();
                    }
                }
            } else {
                AFLogger.INSTANCE.w(AFg1cSDK.REFERRER, "context is null, Google Install Referrer will be not initialized");
            }
            AFd1pSDK aFd1pSDKCopy = aFa1tSDK.AFAdRevenueData().copy();
            if (appsFlyerConversionListener == null) {
                str = "null";
            } else {
                AFInAppEventParameterName = (AFInAppEventType + 101) % 128;
                str = "conversionDataListener";
            }
            aFd1pSDKCopy.getMediationNetwork("init", str2, str);
            AFLogger.INSTANCE.force(AFg1cSDK.GENERAL, "Initializing AppsFlyer SDK: (v6.17.0." + getMonetizationNetwork + ")");
            aFa1tSDK.getCurrencyIso4217Code = appsFlyerConversionListener;
            return aFa1tSDK;
        }
        return aFa1tSDK;
    }

    private static void component4(Context context) {
        List listAsList;
        int i2 = AFInAppEventParameterName + 5;
        AFInAppEventType = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                listAsList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 13800).requestedPermissions);
                if (!listAsList.contains("android.permission.INTERNET")) {
                    AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
                }
            } else {
                listAsList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
                if (!listAsList.contains("android.permission.INTERNET")) {
                    AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
                }
            }
            if (!listAsList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                int i3 = AFInAppEventType + 23;
                AFInAppEventParameterName = i3 % 128;
                if (i3 % 2 != 0) {
                    AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                    throw null;
                }
                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
            }
            if (Build.VERSION.SDK_INT > 32 && !listAsList.contains("com.google.android.gms.permission.AD_ID")) {
                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                AFInAppEventType = (AFInAppEventParameterName + 71) % 128;
            }
            AFInAppEventParameterName = (AFInAppEventType + 125) % 128;
        } catch (Exception e2) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception while validation permissions. ", e2);
        }
    }

    private static /* synthetic */ Object copy(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        Map<String, Object> map = (Map) objArr[3];
        AFh1fSDK aFh1fSDK = new AFh1fSDK();
        aFh1fSDK.areAllFieldsValid = str;
        aFh1fSDK.getMonetizationNetwork = map;
        aFa1tSDK.getMonetizationNetwork(aFh1fSDK, aFa1tSDK.component1(context));
        int i2 = AFInAppEventParameterName + 15;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object copydefault(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        int i2 = AFInAppEventParameterName + 1;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            aFa1tSDK.AFAdRevenueData().afDebugLog().AFAdRevenueData();
            throw null;
        }
        aFa1tSDK.AFAdRevenueData().afDebugLog().AFAdRevenueData();
        AFInAppEventParameterName = (AFInAppEventType + 17) % 128;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d_(Context context, Intent intent) {
        getMonetizationNetwork(new Object[]{this, context, intent}, 507699176, -507699170, System.identityHashCode(this));
    }

    private static /* synthetic */ Object equals(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        AFInAppEventParameterName = (AFInAppEventType + 115) % 128;
        boolean zAFAdRevenueData = aFa1tSDK.AFAdRevenueData().registerClient().AFAdRevenueData();
        int i2 = AFInAppEventType + 9;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(zAFAdRevenueData);
        }
        int i3 = 9 / 0;
        return Boolean.valueOf(zAFAdRevenueData);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    private void getCurrencyIso4217Code(Map<String, Object> map) {
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) || AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) || map.get("advertiserId") == null) {
            return;
        }
        AFInAppEventParameterName = (AFInAppEventType + 41) % 128;
        try {
            if (AFk1ySDK.getMediationNetwork(AFAdRevenueData().afInfoLog().AFAdRevenueData)) {
                int i2 = AFInAppEventType + 29;
                AFInAppEventParameterName = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 63 / 0;
                    if (map.remove("android_id") != null) {
                        AFInAppEventParameterName = (AFInAppEventType + 117) % 128;
                        AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
                    }
                } else if (map.remove("android_id") != null) {
                    AFInAppEventParameterName = (AFInAppEventType + 117) % 128;
                    AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
                }
            }
            if (!AFk1ySDK.getMediationNetwork(AFAdRevenueData().registerClient().getRevenue()) || map.remove("imei") == null) {
                return;
            }
            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
        } catch (Exception e2) {
            AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e2);
        }
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        final AppsFlyerRequestListener appsFlyerRequestListener = (AppsFlyerRequestListener) objArr[3];
        if (aFa1tSDK.AFAdRevenueData().afDebugLog().getCurrencyIso4217Code()) {
            return null;
        }
        if (!aFa1tSDK.toString) {
            AFInAppEventParameterName = (AFInAppEventType + 33) % 128;
            AFAdRevenueData("start");
            if (str == null) {
                int i2 = AFInAppEventType + 19;
                AFInAppEventParameterName = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                }
                return null;
            }
        }
        aFa1tSDK.getMediationNetwork(context);
        final AFh1vSDK aFh1vSDKAreAllFieldsValid = aFa1tSDK.AFAdRevenueData().areAllFieldsValid();
        aFh1vSDKAreAllFieldsValid.getMediationNetwork(AFh1tSDK.getRevenue(context));
        if (aFa1tSDK.component1 == null) {
            AFInAppEventType = (AFInAppEventParameterName + 23) % 128;
            Application applicationO_ = AFj1iSDK.O_(context);
            if (applicationO_ == null) {
                return null;
            }
            int i3 = AFInAppEventType + 119;
            AFInAppEventParameterName = i3 % 128;
            if (i3 % 2 != 0) {
                aFa1tSDK.component1 = applicationO_;
                throw null;
            }
            aFa1tSDK.component1 = applicationO_;
        }
        aFa1tSDK.AFAdRevenueData().copy().getMediationNetwork("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
        String str2 = getMonetizationNetwork;
        aFLogger.i(aFg1cSDK, "Starting AppsFlyer: (v6.17.0." + str2 + ")");
        StringBuilder sb = new StringBuilder("Build Number: ");
        sb.append(str2);
        aFLogger.i(aFg1cSDK, sb.toString());
        AppsFlyerProperties.getInstance().loadProperties(aFa1tSDK.AFAdRevenueData().component2());
        if (!TextUtils.isEmpty(str)) {
            AFInAppEventParameterName = (AFInAppEventType + 45) % 128;
            aFa1tSDK.AFAdRevenueData().registerClient().AFAdRevenueData(str);
            AFInAppEventParameterName = (AFInAppEventType + 109) % 128;
        } else if (TextUtils.isEmpty(aFa1tSDK.AFAdRevenueData().registerClient().getMediationNetwork())) {
            copy();
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
            }
            return null;
        }
        aFa1tSDK.AFAdRevenueData().component1().getCurrencyIso4217Code(aFa1tSDK.getMonetizationNetwork());
        aFa1tSDK.component4();
        getMonetizationNetwork(aFa1tSDK.component1.getBaseContext());
        aFa1tSDK.AFAdRevenueData().e().getRevenue();
        aFa1tSDK.copy.afDebugLog().AFAdRevenueData(context, new AFb1bSDK.AFa1zSDK() { // from class: com.appsflyer.internal.AFa1tSDK.1
            @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
            public final void getCurrencyIso4217Code() {
                Context context2 = AFa1tSDK.this.AFAdRevenueData().AFInAppEventType().getMonetizationNetwork;
                AFLogger.afInfoLog("onBecameBackground");
                AFh1vSDK aFh1vSDK = aFh1vSDKAreAllFieldsValid;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = aFh1vSDK.component3;
                if (j2 != 0) {
                    long j3 = jCurrentTimeMillis - j2;
                    if (j3 > 0 && j3 < 1000) {
                        j3 = 1000;
                    }
                    long j4 = j3 / 1000;
                    aFh1vSDK.toString = j4;
                    aFh1vSDK.getCurrencyIso4217Code.getMonetizationNetwork("prev_session_dur", j4);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFa1tSDK.this.AFAdRevenueData().afRDLog().AFAdRevenueData();
                AFd1pSDK aFd1pSDKCopy = AFa1tSDK.this.AFAdRevenueData().copy();
                if (aFd1pSDKCopy.component4()) {
                    aFd1pSDKCopy.getMediationNetwork();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        aFd1pSDKCopy.o_(context2.getPackageName(), context2.getPackageManager());
                    }
                    aFd1pSDKCopy.AFAdRevenueData();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFa1tSDK.this.AFAdRevenueData().equals().getRevenue();
                AFa1tSDK.this.AFAdRevenueData().afVerboseLog().getMonetizationNetwork();
                AFa1tSDK.this.AFAdRevenueData().getMediationNetwork().getRevenue();
                AFh1uSDK aFh1uSDKAfErrorLogForExcManagerOnly = AFa1tSDK.this.AFAdRevenueData().afErrorLogForExcManagerOnly();
                if (aFh1uSDKAfErrorLogForExcManagerOnly != null) {
                    aFh1uSDKAfErrorLogForExcManagerOnly.getMediationNetwork();
                }
            }

            @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
            public final void getRevenue(@NonNull AFh1qSDK aFh1qSDK) {
                Intent intent;
                aFh1vSDKAreAllFieldsValid.AFAdRevenueData();
                AFc1dSDK aFc1dSDKAFAdRevenueData = AFa1tSDK.this.AFAdRevenueData();
                aFc1dSDKAFAdRevenueData.component1().getCurrencyIso4217Code(AFa1tSDK.this.getMonetizationNetwork());
                AFa1tSDK.this.component4();
                int iAFAdRevenueData = aFc1dSDKAFAdRevenueData.getRevenue().getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (iAFAdRevenueData < 2) {
                    AFa1tSDK.this.AFAdRevenueData().equals().getCurrencyIso4217Code();
                }
                AFh1iSDK aFh1iSDK = new AFh1iSDK();
                if (aFh1qSDK != null) {
                    AFa1tSDK.this.AFAdRevenueData().d().e_(AFa1jSDK.AFAdRevenueData(aFh1iSDK), aFh1qSDK.getRevenue, aFc1dSDKAFAdRevenueData.AFInAppEventType().getMonetizationNetwork);
                    AFh1uSDK aFh1uSDKAfErrorLogForExcManagerOnly = aFc1dSDKAFAdRevenueData.afErrorLogForExcManagerOnly();
                    if (aFh1uSDKAfErrorLogForExcManagerOnly != null && (intent = aFh1qSDK.getRevenue) != null) {
                        aFh1uSDKAfErrorLogForExcManagerOnly.u_(intent, AFa1tSDK.this.AFAdRevenueData().d());
                    }
                }
                AFa1tSDK aFa1tSDK2 = AFa1tSDK.this;
                aFh1iSDK.getCurrencyIso4217Code = appsFlyerRequestListener;
                aFa1tSDK2.getMonetizationNetwork(aFh1iSDK, aFh1qSDK);
                AFa1tSDK.this.AFAdRevenueData().getMediationNetwork().getRevenue();
                AFa1tSDK.this.AFAdRevenueData().getMediationNetwork().AFAdRevenueData.getCurrencyIso4217Code("didSendRevenueTriggerOnLastBackground", false);
            }
        });
        int i4 = AFInAppEventParameterName + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
        AFInAppEventType = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:133:0x03e8  */
    public static /* synthetic */ Object getMonetizationNetwork(Object[] objArr, int i2, int i3, int i4) {
        Uri data;
        boolean z;
        String strConcat;
        int i5 = (i3 * (-929)) + (i2 * (-464));
        int i6 = ~i2;
        int i7 = i3 | i4;
        int i8 = ((i6 | i7) * 465) + ((i3 | (~(i4 | i6))) * 930) + (((~i7) | i6) * (-465)) + i5;
        int i9 = 0;
        switch (i8) {
            case 1:
                return getMonetizationNetwork(objArr);
            case 2:
                return AFAdRevenueData(objArr);
            case 3:
                return getRevenue(objArr);
            case 4:
                return getCurrencyIso4217Code(objArr);
            case 5:
                return getMediationNetwork(objArr);
            case 6:
                AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
                Context context = (Context) objArr[1];
                Intent intent = (Intent) objArr[2];
                aFa1tSDK.getMediationNetwork(context);
                AFa1oSDK aFa1oSDKD = aFa1tSDK.AFAdRevenueData().d();
                AFc1qSDK aFc1qSDKComponent2 = aFa1tSDK.AFAdRevenueData().component2();
                if (intent != null) {
                    AFInAppEventType = (AFInAppEventParameterName + 1) % 128;
                    if ("android.intent.action.VIEW".equals(intent.getAction())) {
                        data = intent.getData();
                    } else {
                        data = null;
                    }
                } else {
                    data = null;
                }
                if (data != null) {
                    AFInAppEventParameterName = (AFInAppEventType + 19) % 128;
                    z = data.toString().isEmpty() ? false : true;
                }
                if (aFc1qSDKComponent2.getMediationNetwork("ddl_sent", false)) {
                    AFInAppEventType = (AFInAppEventParameterName + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
                    if (!z) {
                        aFa1oSDKD.AFAdRevenueData("No direct deep link", null);
                        return null;
                    }
                }
                aFa1oSDKD.e_(AFa1jSDK.getCurrencyIso4217Code(aFa1oSDKD.areAllFieldsValid.afVerboseLog()), intent, context);
                return null;
            case 7:
                return component4(objArr);
            case 8:
                return component1(objArr);
            case 9:
                return areAllFieldsValid(objArr);
            case 10:
                return component2(objArr);
            case 11:
                AFa1tSDK aFa1tSDK2 = (AFa1tSDK) objArr[0];
                Context context2 = (Context) objArr[1];
                AFInAppEventType = (AFInAppEventParameterName + 95) % 128;
                aFa1tSDK2.getMediationNetwork(context2);
                String currencyIso4217Code = aFa1tSDK2.AFAdRevenueData().getRevenue().getCurrencyIso4217Code(context2);
                AFInAppEventType = (AFInAppEventParameterName + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
                return currencyIso4217Code;
            case 12:
                return component3(objArr);
            case 13:
                AFa1tSDK aFa1tSDK3 = (AFa1tSDK) objArr[0];
                AFh1rSDK aFh1rSDK = (AFh1rSDK) objArr[1];
                Context context3 = aFa1tSDK3.AFAdRevenueData().AFInAppEventType().getMonetizationNetwork;
                if (context3 == null) {
                    AFInAppEventType = (AFInAppEventParameterName + 125) % 128;
                    AFLogger.INSTANCE.d(AFg1cSDK.ATTRIBUTION, "sendWithEvent - got null context. skipping event/launch.", true);
                    AFInAppEventParameterName = (AFInAppEventType + 67) % 128;
                    return null;
                }
                String mediationNetwork = aFa1tSDK3.AFAdRevenueData().registerClient().getMediationNetwork();
                AppsFlyerRequestListener appsFlyerRequestListener = aFh1rSDK.getCurrencyIso4217Code;
                if (mediationNetwork != null) {
                    AFInAppEventType = (AFInAppEventParameterName + 49) % 128;
                    if (mediationNetwork.length() != 0) {
                        AFc1qSDK revenue = aFa1tSDK3.getRevenue(context3);
                        AppsFlyerProperties.getInstance().saveProperties(revenue);
                        if (!aFa1tSDK3.AFAdRevenueData().registerClient().AFAdRevenueData()) {
                            AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "sendWithEvent from activity: ".concat(context3.getClass().getName()), true);
                        }
                        boolean mediationNetwork2 = aFh1rSDK.getMediationNetwork();
                        Map<String, Object> mediationNetwork3 = aFa1tSDK3.getMediationNetwork(aFh1rSDK);
                        if (aFa1tSDK3.AFAdRevenueData().registerClient().AFAdRevenueData()) {
                            AFInAppEventType = (AFInAppEventParameterName + 7) % 128;
                            AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "AppsFlyerLib.sendWithEvent");
                        }
                        int iIntValue = ((Integer) getMonetizationNetwork(new Object[]{revenue, Boolean.FALSE}, -1175980247, 1175980268, (int) System.currentTimeMillis())).intValue();
                        aFa1tSDK3.getCurrencyIso4217Code(mediationNetwork3);
                        AFa1uSDK aFa1uSDK = new AFa1uSDK(aFa1tSDK3.AFAdRevenueData(), aFh1rSDK.getMediationNetwork(mediationNetwork3).AFAdRevenueData(iIntValue), aFa1tSDK3.AFAdRevenueData().e().getMonetizationNetwork());
                        if (mediationNetwork2) {
                            AFj1qSDK[] aFj1qSDKArrComponent3 = aFa1tSDK3.component3();
                            int length = aFj1qSDKArrComponent3.length;
                            int i10 = 0;
                            while (i9 < length) {
                                AFj1qSDK aFj1qSDK = aFj1qSDKArrComponent3[i9];
                                if (aFj1qSDK.component4 == AFj1qSDK.AFa1ySDK.STARTED) {
                                    AFLogger aFLogger = AFLogger.INSTANCE;
                                    AFg1cSDK aFg1cSDK = AFg1cSDK.REFERRER;
                                    StringBuilder sb = new StringBuilder("Failed to get ");
                                    sb.append(aFj1qSDK.component2);
                                    sb.append(" referrer, wait ...");
                                    aFLogger.d(aFg1cSDK, sb.toString());
                                    i10 = 1;
                                }
                                i9++;
                                AFInAppEventParameterName = (AFInAppEventType + 45) % 128;
                            }
                            if (aFa1tSDK3.AFAdRevenueData().e().getCurrencyIso4217Code()) {
                                AFLogger.INSTANCE.d(AFg1cSDK.REFERRER, "fetching Facebook deferred AppLink data, wait ...");
                                i9 = 1;
                            } else {
                                i9 = i10;
                            }
                            if (aFa1tSDK3.AFAdRevenueData().registerClient().getMonetizationNetwork()) {
                                i9 = 1;
                            }
                        }
                        AFj1dSDK.getMediationNetwork(aFa1tSDK3.AFAdRevenueData().AFAdRevenueData(), aFa1uSDK, i9 != 0 ? 500L : 0L, TimeUnit.MILLISECONDS);
                        return null;
                    }
                }
                AFLogger aFLogger2 = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK2 = AFg1cSDK.GENERAL;
                aFLogger2.i(aFg1cSDK2, "AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ", true);
                aFLogger2.i(aFg1cSDK2, "AppsFlyer will not track this event.", true);
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                }
                return null;
            case 14:
                return copydefault(objArr);
            case 15:
                return equals(objArr);
            case 16:
                return toString(objArr);
            case 17:
                return hashCode(objArr);
            case 18:
                return copy(objArr);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                AFa1tSDK aFa1tSDK4 = (AFa1tSDK) objArr[0];
                int i11 = AFInAppEventType + 85;
                AFInAppEventParameterName = i11 % 128;
                if (i11 % 2 != 0) {
                    aFa1tSDK4.AFAdRevenueData().afInfoLog().component1 = false;
                } else {
                    aFa1tSDK4.AFAdRevenueData().afInfoLog().component1 = true;
                }
                return null;
            case 20:
                AFa1tSDK aFa1tSDK5 = (AFa1tSDK) objArr[0];
                String str = (String) objArr[1];
                Map map = (Map) objArr[2];
                AFc1kSDK aFc1kSDKAfInfoLog = aFa1tSDK5.AFAdRevenueData().afInfoLog();
                if (aFc1kSDKAfInfoLog.getMonetizationNetwork == null) {
                    aFc1kSDKAfInfoLog.getMonetizationNetwork = new AFb1qSDK();
                }
                AFb1qSDK aFb1qSDK = aFc1kSDKAfInfoLog.getMonetizationNetwork;
                if (str != null) {
                    AFInAppEventType = (AFInAppEventParameterName + 7) % 128;
                    if (!str.isEmpty()) {
                        if (map == null || map.isEmpty()) {
                            if (aFb1qSDK.getCurrencyIso4217Code.remove(str) == null) {
                                strConcat = "Partner data is missing or `null`";
                            } else {
                                strConcat = "Cleared partner data for ".concat(str);
                                AFInAppEventType = (AFInAppEventParameterName + 101) % 128;
                            }
                            AFLogger.afWarnLog(strConcat);
                            return null;
                        }
                        StringBuilder sb2 = new StringBuilder("Setting partner data for ");
                        sb2.append(str);
                        sb2.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                        sb2.append(map);
                        AFLogger.afDebugLog(sb2.toString());
                        int length2 = JSONObjectInstrumentation.toString(new JSONObject(map)).length();
                        if (length2 <= 1000) {
                            aFb1qSDK.getCurrencyIso4217Code.put(str, map);
                            aFb1qSDK.AFAdRevenueData.remove(str);
                            return null;
                        }
                        AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
                        HashMap map2 = new HashMap();
                        map2.put("error", "limit exceeded: ".concat(String.valueOf(length2)));
                        aFb1qSDK.AFAdRevenueData.put(str, map2);
                        return null;
                    }
                }
                AFLogger.afWarnLog("Partner ID is missing or `null`");
                return null;
            case 21:
                AFc1qSDK aFc1qSDK = (AFc1qSDK) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                AFInAppEventParameterName = (AFInAppEventType + 71) % 128;
                int monetizationNetwork = getMonetizationNetwork(aFc1qSDK, "appsFlyerCount", zBooleanValue);
                AFInAppEventParameterName = (AFInAppEventType + 115) % 128;
                return Integer.valueOf(monetizationNetwork);
            case 22:
                return AFLogger(objArr);
            case 23:
                AFa1tSDK aFa1tSDK6 = (AFa1tSDK) objArr[0];
                int i12 = AFInAppEventParameterName + 47;
                AFInAppEventType = i12 % 128;
                if (i12 % 2 != 0 ? aFa1tSDK6.component2 > 0 : aFa1tSDK6.component2 > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - aFa1tSDK6.component2;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", Locale.US);
                    String revenue2 = getRevenue(simpleDateFormat, aFa1tSDK6.component2);
                    String revenue3 = getRevenue(simpleDateFormat, aFa1tSDK6.getMediationNetwork);
                    if (jCurrentTimeMillis < aFa1tSDK6.component3 && !aFa1tSDK6.isStopped()) {
                        long j2 = aFa1tSDK6.component3;
                        StringBuilder sbW = w.w("Last Launch attempt: ", revenue2, ";\nLast successful Launch event: ", revenue3, ";\nThis launch is blocked: ");
                        sbW.append(jCurrentTimeMillis);
                        sbW.append(" ms < ");
                        sbW.append(j2);
                        sbW.append(" ms");
                        AFLogger.afInfoLog(sbW.toString());
                        return Boolean.TRUE;
                    }
                    if (!aFa1tSDK6.isStopped()) {
                        StringBuilder sbW2 = w.w("Last Launch attempt: ", revenue2, ";\nLast successful Launch event: ", revenue3, ";\nSending launch (+");
                        sbW2.append(jCurrentTimeMillis);
                        sbW2.append(" ms)");
                        AFLogger.afInfoLog(sbW2.toString());
                    }
                } else if (!aFa1tSDK6.isStopped()) {
                    AFLogger.afInfoLog("Sending first launch for this session!");
                    AFInAppEventParameterName = (AFInAppEventType + 23) % 128;
                }
                return Boolean.FALSE;
            default:
                int i13 = (AFInAppEventParameterName + 69) % 128;
                AFInAppEventType = i13;
                AFa1tSDK aFa1tSDK7 = areAllFieldsValid;
                AFInAppEventParameterName = (i13 + 109) % 128;
                return aFa1tSDK7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cb  */
    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener;
        int i2;
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        String str2 = (String) objArr[3];
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        String str5 = (String) objArr[6];
        Map map = (Map) objArr[7];
        AFInAppEventParameterName = (AFInAppEventType + 117) % 128;
        aFa1tSDK.AFAdRevenueData().copy().getMediationNetwork("validateAndTrackInAppPurchase", str, str2, str3, str4, str5, map == null ? "" : map.toString());
        if (!aFa1tSDK.AFAdRevenueData().registerClient().AFAdRevenueData()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.PURCHASE_VALIDATION;
            StringBuilder sbW = w.w("Validate in app called with parameters: ", str3, " ", str4, " ");
            sbW.append(str5);
            aFLogger.i(aFg1cSDK, sbW.toString());
        }
        if (str == null || str4 == null) {
            appsFlyerInAppPurchaseValidatorListener = AFAdRevenueData;
            if (appsFlyerInAppPurchaseValidatorListener != null) {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                i2 = AFInAppEventType + 91;
                AFInAppEventParameterName = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 74 / 0;
                }
            }
        } else {
            int i4 = AFInAppEventParameterName;
            AFInAppEventType = (i4 + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
            if (str2 != null) {
                AFInAppEventType = (i4 + 39) % 128;
                if (str5 == null || str3 == null) {
                    appsFlyerInAppPurchaseValidatorListener = AFAdRevenueData;
                    if (appsFlyerInAppPurchaseValidatorListener != null) {
                        appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                        i2 = AFInAppEventType + 91;
                        AFInAppEventParameterName = i2 % 128;
                        if (i2 % 2 != 0) {
                            int i5 = 74 / 0;
                        }
                    }
                } else {
                    new Thread(new com.appsflyer.internal.AFa1ySDK(context.getApplicationContext(), aFa1tSDK.AFAdRevenueData().registerClient().getMediationNetwork(), str, str2, str3, str4, str5, map)).start();
                }
            } else {
                appsFlyerInAppPurchaseValidatorListener = AFAdRevenueData;
                if (appsFlyerInAppPurchaseValidatorListener != null) {
                    appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                    i2 = AFInAppEventType + 91;
                    AFInAppEventParameterName = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i6 = 74 / 0;
                    }
                }
            }
        }
        return null;
    }

    private static /* synthetic */ Object hashCode(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        AFh1iSDK aFh1iSDK = new AFh1iSDK();
        aFa1tSDK.getMediationNetwork(context);
        aFh1iSDK.areAllFieldsValid = null;
        aFh1iSDK.getMonetizationNetwork = null;
        aFh1iSDK.component3 = str;
        aFh1iSDK.getMediationNetwork = null;
        aFa1tSDK.AFAdRevenueData(aFh1iSDK);
        int i2 = AFInAppEventParameterName + 101;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 32 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object toString(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        AFInAppEventParameterName = (AFInAppEventType + 71) % 128;
        aFa1tSDK.start(context, str, null);
        int i2 = AFInAppEventParameterName + 65;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        AFInAppEventParameterName = (AFInAppEventType + 41) % 128;
        List<String> listAsList = Arrays.asList(strArr);
        List<List<String>> list = AFAdRevenueData().d().getMediationNetwork;
        if (!list.contains(listAsList)) {
            list.add(listAsList);
        }
        AFInAppEventType = (AFInAppEventParameterName + 33) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z) {
        int i2 = AFInAppEventType + 1;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFd1pSDKCopy.getMediationNetwork("anonymizeUser", strArr);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("anonymizeUser", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
        AFInAppEventParameterName = (AFInAppEventType + 69) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        getMonetizationNetwork(new Object[]{this, str, map}, 1307261109, -1307261102, System.identityHashCode(this));
    }

    public final void b_(Context context, Intent intent) {
        AFj1jSDK aFj1jSDK = new AFj1jSDK(intent);
        if (aFj1jSDK.getRevenue("appsflyer_preinstall") != null) {
            getMonetizationNetwork(new Object[]{aFj1jSDK.getRevenue("appsflyer_preinstall")}, 998031041, -998031039, (int) System.currentTimeMillis());
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String revenue = aFj1jSDK.getRevenue("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(revenue)));
        if (revenue != null) {
            int i2 = AFInAppEventParameterName + 41;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                getRevenue(context).getMediationNetwork("referrer", revenue);
                AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
                appsFlyerProperties.set("AF_REFERRER", revenue);
                appsFlyerProperties.getMediationNetwork = revenue;
                AppsFlyerProperties.getInstance().AFAdRevenueData();
                throw null;
            }
            getRevenue(context).getMediationNetwork("referrer", revenue);
            AppsFlyerProperties appsFlyerProperties2 = AppsFlyerProperties.getInstance();
            appsFlyerProperties2.set("AF_REFERRER", revenue);
            appsFlyerProperties2.getMediationNetwork = revenue;
            if (AppsFlyerProperties.getInstance().AFAdRevenueData()) {
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                getCurrencyIso4217Code(context, AFh1xSDK.onReceive);
                getMediationNetwork(revenue);
            }
        }
        int i3 = AFInAppEventType + 63;
        AFInAppEventParameterName = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void disableAppSetId() {
        getMonetizationNetwork(new Object[]{this}, -2040336732, 2040336751, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z) {
        int i2 = AFInAppEventParameterName + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AFAdRevenueData().e().getCurrencyIso4217Code(z);
            throw null;
        }
        AFAdRevenueData().e().getCurrencyIso4217Code(z);
        int i3 = AFInAppEventType + 1;
        AFInAppEventParameterName = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableTCFDataCollection(boolean z) {
        int i2 = AFInAppEventParameterName + 43;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            getMonetizationNetwork(new Object[]{AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
        } else {
            getMonetizationNetwork(new Object[]{AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
            int i3 = 36 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if ((r3 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        getMediationNetwork(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        return com.appsflyer.internal.AFb1iSDK.getRevenue(AFAdRevenueData().getRevenue().getMonetizationNetwork);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (r4 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r4 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        r3 = com.appsflyer.internal.AFa1tSDK.AFInAppEventType + 69;
        com.appsflyer.internal.AFa1tSDK.AFInAppEventParameterName = r3 % 128;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getAppsFlyerUID(@NonNull Context context) {
        int i2 = AFInAppEventParameterName + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AFAdRevenueData().copy().getMediationNetwork("getAppsFlyerUID", new String[0]);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("getAppsFlyerUID", new String[0]);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        return (String) getMonetizationNetwork(new Object[]{this, context}, -1689317276, 1689317287, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        AFInAppEventType = (AFInAppEventParameterName + 21) % 128;
        String mediationNetwork = AFAdRevenueData().AFKeystoreWrapper().getMediationNetwork();
        AFInAppEventType = (AFInAppEventParameterName + 71) % 128;
        return mediationNetwork;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        AFInAppEventParameterName = (AFInAppEventType + 3) % 128;
        String currencyIso4217Code = AFAdRevenueData().AFKeystoreWrapper().getCurrencyIso4217Code();
        int i2 = AFInAppEventParameterName + 67;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return currencyIso4217Code;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        AFInAppEventParameterName = (AFInAppEventType + 115) % 128;
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string != null) {
            AFInAppEventType = (AFInAppEventParameterName + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
            return string;
        }
        String revenue = getRevenue(context, "AF_STORE");
        if (revenue == null) {
            AFLogger.afInfoLog("No out-of-store value set");
            return null;
        }
        int i2 = AFInAppEventParameterName + 99;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return revenue;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        int i2 = AFInAppEventParameterName + 97;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AFAdRevenueData().copy().getMediationNetwork("getSdkVersion", new String[1]);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("getSdkVersion", new String[0]);
        }
        String strComponent1 = AFc1pSDK.component1();
        AFInAppEventParameterName = (AFInAppEventType + 87) % 128;
        return strComponent1;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(@NonNull String str, AppsFlyerConversionListener appsFlyerConversionListener, @NonNull Context context) {
        return (AppsFlyerLib) getMonetizationNetwork(new Object[]{this, str, appsFlyerConversionListener, context}, -235242605, 235242617, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context context) {
        int i2 = AFInAppEventParameterName + 77;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            getMediationNetwork(context);
            AFAdRevenueData().getRevenue();
            return AFc1pSDK.AFAdRevenueData(context);
        }
        getMediationNetwork(context);
        AFAdRevenueData().getRevenue();
        AFc1pSDK.AFAdRevenueData(context);
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        return ((Boolean) getMonetizationNetwork(new Object[]{this}, -1621727139, 1621727154, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logAdRevenue(@NonNull AFAdRevenueData aFAdRevenueData, Map<String, Object> map) {
        AFInAppEventType = (AFInAppEventParameterName + 95) % 128;
        if (!this.toString) {
            AFAdRevenueData("logAdRevenue");
            return;
        }
        if (!aFAdRevenueData.areAllFieldsValid()) {
            int i2 = AFInAppEventType + 81;
            AFInAppEventParameterName = i2 % 128;
            if (i2 % 2 != 0) {
                AFLogger.INSTANCE.w(AFg1cSDK.AD_REVENUE, "Invalid ad revenue parameters provided");
                throw null;
            }
            AFLogger.INSTANCE.w(AFg1cSDK.AD_REVENUE, "Invalid ad revenue parameters provided");
            AFInAppEventType = (AFInAppEventParameterName + 111) % 128;
            return;
        }
        if (AFAdRevenueData().registerClient().AFAdRevenueData()) {
            AFInAppEventParameterName = (AFInAppEventType + 93) % 128;
            AFLogger.INSTANCE.w(AFg1cSDK.AD_REVENUE, "SDK is stopped");
        } else {
            if (!AFk1ySDK.getMediationNetwork(AFAdRevenueData().registerClient().getMediationNetwork())) {
                AFAdRevenueData(new AFh1lSDK(aFAdRevenueData, map));
                return;
            }
            AFInAppEventParameterName = (AFInAppEventType + 41) % 128;
            copy();
            int i3 = AFInAppEventParameterName + 51;
            AFInAppEventType = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 27 / 0;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(@NonNull Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap map2 = map == null ? null : new HashMap(map);
        getMediationNetwork(context);
        AFh1fSDK aFh1fSDK = new AFh1fSDK();
        aFh1fSDK.areAllFieldsValid = str;
        aFh1fSDK.getCurrencyIso4217Code = appsFlyerRequestListener;
        if (map2 != null && map2.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap map3 = new HashMap();
            Object obj = map2.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap map4 = new HashMap();
                map4.put(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, Float.valueOf(motionEvent.getX()));
                map4.put("y", Float.valueOf(motionEvent.getY()));
                map3.put("loc", map4);
                map3.put("pf", Float.valueOf(motionEvent.getPressure()));
                map3.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                map3.put("error", "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.w(AFg1cSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> mapSingletonMap = Collections.singletonMap("tch_data", map3);
            map2.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1fSDK.getMediationNetwork(mapSingletonMap);
        }
        aFh1fSDK.getMonetizationNetwork = map2;
        AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
        Map map5 = aFh1fSDK.getMonetizationNetwork;
        if (map5 == null) {
            map5 = new HashMap();
        }
        aFd1pSDKCopy.getMediationNetwork("logEvent", str, JSONObjectInstrumentation.toString(new JSONObject(map5)));
        if (str == null) {
            getCurrencyIso4217Code(context, AFh1xSDK.logEvent);
        }
        getMonetizationNetwork(aFh1fSDK, component1(context));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d2, double d3) {
        AFAdRevenueData().copy().getMediationNetwork("logLocation", String.valueOf(d2), String.valueOf(d3));
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d3));
        map.put(AFInAppEventParameterName.LATITUDE, Double.toString(d2));
        getMonetizationNetwork(new Object[]{this, context, AFInAppEventType.LOCATION_COORDINATES, map}, 1732368696, -1732368678, System.identityHashCode(this));
        int i2 = AFInAppEventParameterName + 93;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        AFInAppEventParameterName = (AFInAppEventType + 67) % 128;
        AFAdRevenueData().copy().getMediationNetwork("logSession", new String[0]);
        AFAdRevenueData().copy().getCurrencyIso4217Code();
        getCurrencyIso4217Code(context, AFh1xSDK.logSession);
        getMonetizationNetwork(new Object[]{this, context, null, null}, 1732368696, -1732368678, System.identityHashCode(this));
        int i2 = AFInAppEventParameterName + 87;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 16 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        getMonetizationNetwork(new Object[]{this, context}, -1480636038, 1480636052, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(@NonNull Context context, @NonNull URI uri) {
        int i2 = AFInAppEventParameterName + 35;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 52 / 0;
            if (uri != null) {
                if (!uri.toString().isEmpty()) {
                    if (context == null) {
                        getMediationNetwork(context);
                        AFAdRevenueData().d().f_(AFa1jSDK.getCurrencyIso4217Code(AFAdRevenueData().afVerboseLog()), Uri.parse(uri.toString()));
                        AFInAppEventParameterName = (AFInAppEventType + 113) % 128;
                        return;
                    } else {
                        AFa1oSDK aFa1oSDKD = AFAdRevenueData().d();
                        StringBuilder sb = new StringBuilder("Context is \"");
                        sb.append(context);
                        sb.append("\"");
                        aFa1oSDKD.AFAdRevenueData(sb.toString(), DeepLinkResult.Error.NETWORK);
                        return;
                    }
                }
            }
        } else if (uri != null) {
            if (!uri.toString().isEmpty()) {
                if (context == null) {
                    getMediationNetwork(context);
                    AFAdRevenueData().d().f_(AFa1jSDK.getCurrencyIso4217Code(AFAdRevenueData().afVerboseLog()), Uri.parse(uri.toString()));
                    AFInAppEventParameterName = (AFInAppEventType + 113) % 128;
                    return;
                } else {
                    AFa1oSDK aFa1oSDKD2 = AFAdRevenueData().d();
                    StringBuilder sb2 = new StringBuilder("Context is \"");
                    sb2.append(context);
                    sb2.append("\"");
                    aFa1oSDKD2.AFAdRevenueData(sb2.toString(), DeepLinkResult.Error.NETWORK);
                    return;
                }
            }
        }
        AFa1oSDK aFa1oSDKD3 = AFAdRevenueData().d();
        StringBuilder sb3 = new StringBuilder("Link is \"");
        sb3.append(uri);
        sb3.append("\"");
        aFa1oSDKD3.AFAdRevenueData(sb3.toString(), DeepLinkResult.Error.NETWORK);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(@NonNull Intent intent, @NonNull Context context) {
        int i2 = AFInAppEventType;
        int i3 = i2 + 55;
        AFInAppEventParameterName = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (intent == null) {
            AFAdRevenueData().d().AFAdRevenueData("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            return;
        }
        if (context == null) {
            AFInAppEventParameterName = (i2 + 29) % 128;
            AFAdRevenueData().d().AFAdRevenueData("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        getMediationNetwork(applicationContext);
        AFAdRevenueData().getMonetizationNetwork().execute(new androidx.camera.camera2.internal.compat.g(14, this, applicationContext, intent));
        int i4 = AFInAppEventType + 59;
        AFInAppEventParameterName = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        int i2 = AFInAppEventType + 79;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            AFAdRevenueData().copy().getMediationNetwork("registerConversionListener", new String[0]);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("registerConversionListener", new String[0]);
        }
        getRevenue(appsFlyerConversionListener);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        AFAdRevenueData().copy().getMediationNetwork("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            AFAdRevenueData = appsFlyerInAppPurchaseValidatorListener;
            AFInAppEventParameterName = (AFInAppEventType + 11) % 128;
            return;
        }
        int i2 = AFInAppEventParameterName + 25;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            AFLogger.afDebugLog("registerValidatorListener null listener");
        } else {
            AFLogger.afDebugLog("registerValidatorListener null listener");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003b A[PHI: r2
  0x003b: PHI (r2v3 com.appsflyer.PurchaseHandler) = (r2v2 com.appsflyer.PurchaseHandler), (r2v10 com.appsflyer.PurchaseHandler) binds: [B:8:0x0039, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        PurchaseHandler purchaseHandlerComponent4;
        int i2 = AFInAppEventParameterName + 101;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            getMediationNetwork(context);
            purchaseHandlerComponent4 = AFAdRevenueData().component4();
            String[] strArr = new String[0];
            strArr[0] = "purchases";
            if (purchaseHandlerComponent4.AFAdRevenueData(map, purchaseValidationCallback, strArr)) {
                AFe1cSDK aFe1cSDK = new AFe1cSDK(map, purchaseValidationCallback, purchaseHandlerComponent4.getCurrencyIso4217Code);
                AFe1lSDK aFe1lSDK = purchaseHandlerComponent4.getRevenue;
                aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(aFe1cSDK));
            }
        } else {
            getMediationNetwork(context);
            purchaseHandlerComponent4 = AFAdRevenueData().component4();
            if (purchaseHandlerComponent4.AFAdRevenueData(map, purchaseValidationCallback, "purchases")) {
                AFe1cSDK aFe1cSDK2 = new AFe1cSDK(map, purchaseValidationCallback, purchaseHandlerComponent4.getCurrencyIso4217Code);
                AFe1lSDK aFe1lSDK2 = purchaseHandlerComponent4.getRevenue;
                aFe1lSDK2.getRevenue.execute(aFe1lSDK2.new AnonymousClass5(aFe1cSDK2));
            }
        }
        int i3 = AFInAppEventParameterName + 27;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003c A[PHI: r2
  0x003c: PHI (r2v3 com.appsflyer.PurchaseHandler) = (r2v2 com.appsflyer.PurchaseHandler), (r2v9 com.appsflyer.PurchaseHandler) binds: [B:8:0x003a, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        PurchaseHandler purchaseHandlerComponent4;
        int i2 = AFInAppEventParameterName + 43;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            getMediationNetwork(context);
            purchaseHandlerComponent4 = AFAdRevenueData().component4();
            String[] strArr = new String[0];
            strArr[1] = "subscriptions";
            if (purchaseHandlerComponent4.AFAdRevenueData(map, purchaseValidationCallback, strArr)) {
                AFe1hSDK aFe1hSDK = new AFe1hSDK(map, purchaseValidationCallback, purchaseHandlerComponent4.getCurrencyIso4217Code);
                AFe1lSDK aFe1lSDK = purchaseHandlerComponent4.getRevenue;
                aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(aFe1hSDK));
            }
        } else {
            getMediationNetwork(context);
            purchaseHandlerComponent4 = AFAdRevenueData().component4();
            if (purchaseHandlerComponent4.AFAdRevenueData(map, purchaseValidationCallback, "subscriptions")) {
                AFe1hSDK aFe1hSDK2 = new AFe1hSDK(map, purchaseValidationCallback, purchaseHandlerComponent4.getCurrencyIso4217Code);
                AFe1lSDK aFe1lSDK2 = purchaseHandlerComponent4.getRevenue;
                aFe1lSDK2.getRevenue.execute(aFe1lSDK2.new AnonymousClass5(aFe1hSDK2));
            }
        }
        AFInAppEventParameterName = (AFInAppEventType + 21) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0172  */
    /* JADX WARN: Code duplicated, block: B:7:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:8:0x0046  */
    /* JADX WARN: Code duplicated, block: B:9:0x0064  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPushNotificationData(Activity activity) {
        long j2;
        long jLongValue;
        if (activity != null) {
            AFInAppEventType = (AFInAppEventParameterName + 119) % 128;
            if (activity.getIntent() != null) {
                AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
                String localClassName = activity.getLocalClassName();
                StringBuilder sb = new StringBuilder("activity_intent_");
                sb.append(activity.getIntent().toString());
                aFd1pSDKCopy.getMediationNetwork("sendPushNotificationData", localClassName, sb.toString());
            } else if (activity != null) {
                AFInAppEventType = (AFInAppEventParameterName + 65) % 128;
                AFAdRevenueData().copy().getMediationNetwork("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
            } else {
                AFAdRevenueData().copy().getMediationNetwork("sendPushNotificationData", "activity_null");
            }
        } else if (activity != null) {
            AFInAppEventType = (AFInAppEventParameterName + 65) % 128;
            AFAdRevenueData().copy().getMediationNetwork("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
        } else {
            AFAdRevenueData().copy().getMediationNetwork("sendPushNotificationData", "activity_null");
        }
        AFc1kSDK aFc1kSDKAfInfoLog = AFAdRevenueData().afInfoLog();
        String mediationNetwork = getMediationNetwork(activity);
        aFc1kSDKAfInfoLog.getCurrencyIso4217Code = mediationNetwork;
        if (mediationNetwork != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.copydefault == null) {
                AFLogger.afInfoLog("pushes: initializing pushes history..");
                this.copydefault = new ConcurrentHashMap();
                jLongValue = jCurrentTimeMillis;
                j2 = jLongValue;
            } else {
                try {
                    long j3 = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                    jLongValue = jCurrentTimeMillis;
                    for (Long l2 : this.copydefault.keySet()) {
                        try {
                            JSONObject jSONObject = new JSONObject(aFc1kSDKAfInfoLog.getCurrencyIso4217Code);
                            JSONObject jSONObject2 = new JSONObject(this.copydefault.get(l2));
                            j2 = jCurrentTimeMillis;
                            try {
                                if (jSONObject.opt("pid").equals(jSONObject2.opt("pid")) && jSONObject.opt("c").equals(jSONObject2.opt("c"))) {
                                    StringBuilder sb2 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                    sb2.append(jSONObject2);
                                    sb2.append(", new: ");
                                    sb2.append(jSONObject);
                                    sb2.append(")");
                                    AFLogger.afInfoLog(sb2.toString());
                                    aFc1kSDKAfInfoLog.getCurrencyIso4217Code = null;
                                    return;
                                }
                                if (j2 - l2.longValue() > j3) {
                                    this.copydefault.remove(l2);
                                }
                                if (l2.longValue() <= jLongValue) {
                                    jLongValue = l2.longValue();
                                }
                                AFInAppEventType = (AFInAppEventParameterName + 83) % 128;
                                jCurrentTimeMillis = j2;
                            } catch (Throwable th) {
                                th = th;
                                AFLogger.afErrorLog("Error while handling push notification measurement: ".concat(th.getClass().getSimpleName()), th);
                                if (this.copydefault.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                                    StringBuilder sb3 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                                    sb3.append(jLongValue);
                                    sb3.append(")");
                                    AFLogger.afInfoLog(sb3.toString());
                                    this.copydefault.remove(Long.valueOf(jLongValue));
                                }
                                this.copydefault.put(Long.valueOf(j2), aFc1kSDKAfInfoLog.getCurrencyIso4217Code);
                                start(activity);
                                AFInAppEventParameterName = (AFInAppEventType + 11) % 128;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j2 = jCurrentTimeMillis;
                        }
                    }
                    j2 = jCurrentTimeMillis;
                } catch (Throwable th3) {
                    th = th3;
                    j2 = jCurrentTimeMillis;
                    jLongValue = j2;
                }
            }
            if (this.copydefault.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                StringBuilder sb4 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                sb4.append(jLongValue);
                sb4.append(")");
                AFLogger.afInfoLog(sb4.toString());
                this.copydefault.remove(Long.valueOf(jLongValue));
            }
            this.copydefault.put(Long.valueOf(j2), aFc1kSDKAfInfoLog.getCurrencyIso4217Code);
            start(activity);
            AFInAppEventParameterName = (AFInAppEventType + 11) % 128;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        getMonetizationNetwork(new Object[]{this, map}, -2145945282, 2145945283, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        AFInAppEventParameterName = (AFInAppEventType + 13) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setAndroidIdData", str);
        AFAdRevenueData().afInfoLog().AFAdRevenueData = str;
        int i2 = AFInAppEventType + 41;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        AFInAppEventParameterName = (AFInAppEventType + 53) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setAppId", str);
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.APP_ID, str}, -692563571, 692563575, (int) System.currentTimeMillis());
        AFInAppEventType = (AFInAppEventParameterName + 95) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x004f  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppInviteOneLink(String str) {
        int i2 = AFInAppEventType + 15;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 == 0) {
            AFAdRevenueData().copy().getMediationNetwork("setAppInviteOneLink", str);
            AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
            if (str != null) {
                if (!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
                }
            }
            getMonetizationNetwork(new Object[]{AppsFlyerProperties.ONELINK_ID, str}, -692563571, 692563575, (int) System.currentTimeMillis());
        }
        AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
        String[] strArr = new String[1];
        strArr[1] = str;
        aFd1pSDKCopy.getMediationNetwork("setAppInviteOneLink", strArr);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if (str != null) {
            if (!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
            }
        }
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.ONELINK_ID, str}, -692563571, 692563575, (int) System.currentTimeMillis());
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
        AFInAppEventParameterName = (AFInAppEventType + 29) % 128;
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.ONELINK_ID, str}, -692563571, 692563575, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z) {
        AFInAppEventParameterName = (AFInAppEventType + 99) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setCollectAndroidID", String.valueOf(z));
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
        int i2 = AFInAppEventType + 109;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z) {
        AFInAppEventType = (AFInAppEventParameterName + 45) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setCollectIMEI", String.valueOf(z));
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
        int i2 = AFInAppEventType + 117;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z) {
        AFInAppEventType = (AFInAppEventParameterName + 125) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setCollectOaid", String.valueOf(z));
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z)}, -692563571, 692563575, (int) System.currentTimeMillis());
        int i2 = AFInAppEventType + 85;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 31 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setConsentData(@NonNull AppsFlyerConsent appsFlyerConsent) {
        AFInAppEventParameterName = (AFInAppEventType + 77) % 128;
        Objects.requireNonNull(appsFlyerConsent);
        AFAdRevenueData().afInfoLog().component2 = appsFlyerConsent;
        AFInAppEventType = (AFInAppEventParameterName + 45) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        AFInAppEventParameterName = (AFInAppEventType + 73) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setCurrencyCode", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        AFInAppEventType = (AFInAppEventParameterName + 9) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, @NonNull Context context) {
        if (context != null) {
            if (!getMediationNetwork()) {
                setCustomerUserId(str);
                AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
                return;
            }
            setCustomerUserId(str);
            StringBuilder sb = new StringBuilder("CustomerUserId set: ");
            sb.append(str);
            sb.append(" - Initializing AppsFlyer Tacking");
            AFLogger.afInfoLog(sb.toString(), true);
            String referrer = AppsFlyerProperties.getInstance().getReferrer(AFAdRevenueData().component2());
            getCurrencyIso4217Code(context, AFh1xSDK.setCustomerIdAndLogSession);
            AFAdRevenueData().registerClient().getMediationNetwork();
            if (referrer == null) {
                AFInAppEventType = (AFInAppEventParameterName + 35) % 128;
                referrer = "";
            }
            if (context instanceof Activity) {
                ((Activity) context).getIntent();
                AFInAppEventType = (AFInAppEventParameterName + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
            }
            getMonetizationNetwork(new Object[]{this, context, referrer}, 1659672083, -1659672066, System.identityHashCode(this));
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        AFInAppEventParameterName = (AFInAppEventType + 65) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.APP_USER_ID, str}, -692563571, 692563575, (int) System.currentTimeMillis());
        getCurrencyIso4217Code(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        AFInAppEventParameterName = (AFInAppEventType + 33) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z) {
        AFLogger.LogLevel logLevel;
        AFInAppEventType = (AFInAppEventParameterName + 115) % 128;
        if (z) {
            logLevel = AFLogger.LogLevel.DEBUG;
            AFInAppEventParameterName = (AFInAppEventType + 101) % 128;
        } else {
            logLevel = AFLogger.LogLevel.NONE;
        }
        setLogLevel(logLevel);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z) {
        getMonetizationNetwork(new Object[]{this, Boolean.valueOf(z)}, 2015599714, -2015599705, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z) {
        AFInAppEventType = (AFInAppEventParameterName + 61) % 128;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
        getCurrencyIso4217Code(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
        AFInAppEventParameterName = (AFInAppEventType + 19) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i2 = AFInAppEventParameterName + 101;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
            String[] strArr = new String[0];
            strArr[0] = str;
            aFd1pSDKCopy.getMediationNetwork("setExtension", strArr);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("setExtension", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i3 = AFInAppEventParameterName + 1;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, @NonNull String str2) {
        AFInAppEventType = (AFInAppEventParameterName + 13) % 128;
        if (AFk1ySDK.getCurrencyIso4217Code(str2)) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        int i2 = AFInAppEventType + 27;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AFe1zSDK.getMediationNetwork(new AFe1vSDK(str != null ? str.trim() : "", str2.trim()));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        AFInAppEventParameterName = (AFInAppEventType + 37) % 128;
        AFAdRevenueData().copy().getMediationNetwork("setImeiData", str);
        AFAdRevenueData().registerClient().getMediationNetwork(str);
        AFInAppEventType = (AFInAppEventParameterName + 125) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setInstallId(@NonNull String str) {
        AFAdRevenueData().copy().getMediationNetwork("setInstallId", new String[0]);
        if (!this.toString) {
            AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "AppsFlyerLib.init() method should be called first");
            return;
        }
        if (!AFAdRevenueData().getRevenue().getMonetizationNetwork("APPSFLYER_ALLOW_CUSTOM_INSTALL_ID", false)) {
            AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "APPSFLYER_ALLOW_CUSTOM_INSTALL_ID Manifest flag should be set to true first");
            return;
        }
        if (str == null) {
            AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "AppsFlyer installId can't be null");
            AFInAppEventParameterName = (AFInAppEventType + 95) % 128;
            return;
        }
        AFb1iSDK.getCurrencyIso4217Code(str, AFAdRevenueData().component2());
        int i2 = AFInAppEventType + 25;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z) {
        int i2 = AFInAppEventParameterName + 31;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFd1pSDKCopy.getMediationNetwork("setIsUpdate", strArr);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("setIsUpdate", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
        AFInAppEventType = (AFInAppEventParameterName + 51) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(@NonNull AFLogger.LogLevel logLevel) {
        boolean z;
        if (logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel()) {
            z = true;
        } else {
            AFInAppEventType = (AFInAppEventParameterName + 51) % 128;
            z = false;
        }
        AFAdRevenueData().copy().getMediationNetwork("log", String.valueOf(z));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        if (z) {
            AFAdRevenueData().v().component4();
            return;
        }
        int i2 = AFInAppEventParameterName + 121;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            AFAdRevenueData().v().getMonetizationNetwork();
        } else {
            AFAdRevenueData().v().getMonetizationNetwork();
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i2) {
        int i3 = AFInAppEventParameterName + 5;
        AFInAppEventType = i3 % 128;
        int i4 = i3 % 2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (i4 != 0) {
            this.component3 = timeUnit.toMillis(i2);
        } else {
            this.component3 = timeUnit.toMillis(i2);
            int i5 = 15 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        int i2 = AFInAppEventType + 85;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            AFd1pSDK aFd1pSDKCopy = AFAdRevenueData().copy();
            String[] strArr = new String[1];
            strArr[1] = str;
            aFd1pSDKCopy.getMediationNetwork("setOaidData", strArr);
        } else {
            AFAdRevenueData().copy().getMediationNetwork("setOaidData", str);
        }
        AFb1jSDK.getMonetizationNetwork = str;
        AFInAppEventParameterName = (AFInAppEventType + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        String str;
        int i2 = AFInAppEventParameterName + 125;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = new Object[0];
            objArr[1] = Arrays.toString(strArr);
            str = String.format("setOneLinkCustomDomain %s", objArr);
        } else {
            str = "setOneLinkCustomDomain " + Arrays.toString(strArr);
        }
        AFLogger.afDebugLog(str);
        AFAdRevenueData().d().component4 = strArr;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        int i2 = AFInAppEventParameterName + 81;
        int i3 = i2 % 128;
        AFInAppEventType = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str == null) {
            AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
            return;
        }
        int i4 = i3 + 25;
        AFInAppEventParameterName = i4 % 128;
        if (i4 % 2 != 0) {
            String lowerCase = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), false);
        } else {
            String lowerCase2 = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase2);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase2)), true);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(@NonNull String str, Map<String, Object> map) {
        getMonetizationNetwork(new Object[]{this, str, map}, 841587779, -841587759, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i2 = AFInAppEventParameterName + 113;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            AFAdRevenueData().afInfoLog().getMediationNetwork = AFj1cSDK.getMonetizationNetwork(str);
        } else {
            AFAdRevenueData().afInfoLog().getMediationNetwork = AFj1cSDK.getMonetizationNetwork(str);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(@NonNull PluginInfo pluginInfo) {
        int i2 = AFInAppEventType + 71;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            Objects.requireNonNull(pluginInfo);
            AFAdRevenueData().unregisterClient().AFAdRevenueData(pluginInfo);
            int i3 = 39 / 0;
        } else {
            Objects.requireNonNull(pluginInfo);
            AFAdRevenueData().unregisterClient().AFAdRevenueData(pluginInfo);
        }
        int i4 = AFInAppEventParameterName + 95;
        AFInAppEventType = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        try {
            if (str != null) {
                int i2 = AFInAppEventType + 3;
                AFInAppEventParameterName = i2 % 128;
                if (i2 % 2 != 0) {
                    jSONObject.put("pid", str);
                    int i3 = 70 / 0;
                } else {
                    jSONObject.put("pid", str);
                }
            }
            if (str2 != null) {
                jSONObject.put("c", str2);
            }
            if (str3 != null) {
                jSONObject.put("af_siteid", str3);
            }
        } catch (JSONException e2) {
            AFLogger.afErrorLog(e2.getMessage(), e2);
        }
        if (jSONObject.has("pid")) {
            AFInAppEventType = (AFInAppEventParameterName + 85) % 128;
            getMonetizationNetwork(new Object[]{"preInstallName", JSONObjectInstrumentation.toString(jSONObject)}, -692563571, 692563575, (int) System.currentTimeMillis());
            return;
        }
        AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
        int i4 = AFInAppEventType + 5;
        AFInAppEventParameterName = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        AFInAppEventType = (AFInAppEventParameterName + 9) % 128;
        AFLogger.afDebugLog("setResolveDeepLinkURLs " + Arrays.toString(strArr));
        AFa1oSDK aFa1oSDKD = AFAdRevenueData().d();
        aFa1oSDKD.component2.clear();
        aFa1oSDKD.component2.addAll(Arrays.asList(strArr));
        AFInAppEventParameterName = (AFInAppEventType + 41) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(@NonNull String... strArr) {
        AFInAppEventType = (AFInAppEventParameterName + 9) % 128;
        setSharingFilterForPartners(strArr);
        int i2 = AFInAppEventParameterName + 9;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i2 = AFInAppEventType + 87;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            setSharingFilterForPartners("all");
        } else {
            setSharingFilterForPartners("all");
        }
        int i3 = AFInAppEventParameterName + 27;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        AFAdRevenueData().afInfoLog().getRevenue = new AFb1uSDK(strArr);
        AFInAppEventParameterName = (AFInAppEventType + 77) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        getMonetizationNetwork(new Object[]{this, emailsCryptType, strArr}, -363126917, 363126927, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context) {
        AFInAppEventType = (AFInAppEventParameterName + 15) % 128;
        start(context, null);
        AFInAppEventType = (AFInAppEventParameterName + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z, Context context) {
        AFc1qSDK aFc1qSDKComponent2;
        boolean z2;
        getMediationNetwork(context);
        AFc1dSDK aFc1dSDKAFAdRevenueData = AFAdRevenueData();
        aFc1dSDKAFAdRevenueData.registerClient().getMediationNetwork(z);
        aFc1dSDKAFAdRevenueData.getMonetizationNetwork().submit(new androidx.activity.o(aFc1dSDKAFAdRevenueData, 28));
        if (z) {
            int i2 = AFInAppEventParameterName + 15;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                aFc1qSDKComponent2 = aFc1dSDKAFAdRevenueData.component2();
                z2 = false;
            } else {
                aFc1qSDKComponent2 = aFc1dSDKAFAdRevenueData.component2();
                z2 = true;
            }
            aFc1qSDKComponent2.getCurrencyIso4217Code("is_stop_tracking_used", z2);
        }
        AFInAppEventParameterName = (AFInAppEventType + 51) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener, long j2) {
        AFInAppEventType = (AFInAppEventParameterName + 7) % 128;
        AFAdRevenueData().d().getMonetizationNetwork = deepLinkListener;
        AFAdRevenueData().d().component3 = j2;
        AFInAppEventParameterName = (AFInAppEventType + 7) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        AFInAppEventParameterName = (AFInAppEventType + 79) % 128;
        AFAdRevenueData().copy().getMediationNetwork("unregisterConversionListener", new String[0]);
        this.getCurrencyIso4217Code = null;
        int i2 = AFInAppEventType + 75;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        getMediationNetwork(context);
        AFg1ySDK aFg1ySDK = new AFg1ySDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.INSTANCE.w(AFg1cSDK.UNINSTALL, "Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.INSTANCE.i(AFg1cSDK.UNINSTALL, "Firebase Refreshed Token = ".concat(str));
        AFf1aSDK revenue = aFg1ySDK.getRevenue();
        if (revenue == null || !str.equals(revenue.getRevenue)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = revenue == null || jCurrentTimeMillis - revenue.AFAdRevenueData > UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
            AFf1aSDK aFf1aSDK = new AFf1aSDK(str, jCurrentTimeMillis, !z);
            aFg1ySDK.AFAdRevenueData.getMediationNetwork("afUninstallToken", aFf1aSDK.getRevenue);
            aFg1ySDK.AFAdRevenueData.getMonetizationNetwork("afUninstallToken_received_time", aFf1aSDK.AFAdRevenueData);
            aFg1ySDK.AFAdRevenueData.getCurrencyIso4217Code("afUninstallToken_queued", aFf1aSDK.getMediationNetwork);
            if (z) {
                AFc1dSDK aFc1dSDKAFAdRevenueData = ((AFa1tSDK) getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).AFAdRevenueData();
                AFf1tSDK aFf1tSDK = new AFf1tSDK(str, aFc1dSDKAFAdRevenueData);
                AFe1lSDK aFe1lSDKCopydefault = aFc1dSDKAFAdRevenueData.copydefault();
                aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(aFf1tSDK));
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(@NonNull AFPurchaseDetails aFPurchaseDetails, Map<String, String> map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback) {
        AFe1lSDK aFe1lSDKCopydefault = this.copy.copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(new AFe1fSDK(this.copy, AppsFlyerProperties.getInstance(), aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback)));
        AFInAppEventType = (AFInAppEventParameterName + 65) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z) {
        AFInAppEventParameterName = (AFInAppEventType + 1) % 128;
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(z)), true);
        getCurrencyIso4217Code(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z);
        AFInAppEventParameterName = (AFInAppEventType + 39) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        getMonetizationNetwork(new Object[]{this, strArr}, 1505056603, -1505056581, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context, String str, AppsFlyerRequestListener appsFlyerRequestListener) {
        getMonetizationNetwork(new Object[]{this, context, str, appsFlyerRequestListener}, -1542206359, 1542206364, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context, String str) {
        getMonetizationNetwork(new Object[]{this, context, str}, -1758296594, 1758296610, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener) {
        AFInAppEventParameterName = (AFInAppEventType + 47) % 128;
        subscribeForDeepLink(deepLinkListener, 3000L);
        AFInAppEventParameterName = (AFInAppEventType + 3) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        getMonetizationNetwork(new Object[]{this, context, str, str2, str3, str4, str5, map}, 203099708, -203099705, System.identityHashCode(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void equals() {
        AFInAppEventType = (AFInAppEventParameterName + 27) % 128;
        AFAdRevenueData().AFInAppEventParameterName().AFAdRevenueData();
        component2();
        int i2 = AFInAppEventType + 17;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void copy() {
        int i2 = AFInAppEventType + 55;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 == 0) {
            AFLogger.INSTANCE.w(AFg1cSDK.SDK_LIFECYCLE, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
        } else {
            AFLogger.INSTANCE.w(AFg1cSDK.SDK_LIFECYCLE, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void copydefault() {
        getMonetizationNetwork(new Object[]{this, new AFh1kSDK()}, 974724333, -974724320, System.identityHashCode(this));
        int i2 = AFInAppEventType + 71;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if ((r3 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if ((r4 instanceof android.app.Activity) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if ((r4 instanceof android.app.Activity) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r0 = new com.appsflyer.internal.AFh1qSDK((android.app.Activity) r4, AFAdRevenueData().w());
        r3 = com.appsflyer.internal.AFa1tSDK.AFInAppEventType + com.payu.threedsbase.constants.PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
        com.appsflyer.internal.AFa1tSDK.AFInAppEventParameterName = r3 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AFh1qSDK component1(Context context) {
        int i2 = AFInAppEventType + 9;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
    }

    private boolean component1() {
        return ((Boolean) getMonetizationNetwork(new Object[]{this}, -1610644480, 1610644503, System.identityHashCode(this))).booleanValue();
    }

    public static void areAllFieldsValid() {
        AFKeystoreWrapper = new int[]{1173848566, -581264425, 1049631762, -184971919, -1510845523, 293648529, -317712227, 1299495101, -345507000, 2098071530, -62356939, -1430410937, 823748430, 809610160, -1818352164, -849605125, 1727658104, 1621127117};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFAdRevenueData(AFi1fSDK aFi1fSDK) {
        AFf1wSDK aFf1wSDK = new AFf1wSDK(aFi1fSDK, AFAdRevenueData().getRevenue(), AFAdRevenueData());
        AFe1lSDK aFe1lSDKCopydefault = AFAdRevenueData().copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(aFf1wSDK));
        int i2 = AFInAppEventType + 111;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
    }

    public final AFc1dSDK AFAdRevenueData() {
        int i2 = AFInAppEventParameterName;
        AFc1eSDK aFc1eSDK = this.copy;
        int i3 = i2 + 85;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 84 / 0;
        }
        return aFc1eSDK;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        String str = (String) objArr[0];
        try {
            if (new JSONObject(str).has("pid")) {
                AFInAppEventType = (AFInAppEventParameterName + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
                getMonetizationNetwork(new Object[]{"preInstallName", str}, -692563571, 692563575, (int) System.currentTimeMillis());
                return null;
            }
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            int i2 = AFInAppEventType + 125;
            AFInAppEventParameterName = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (JSONException e2) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e2);
            return null;
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        int i2 = AFInAppEventParameterName + 1;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            AppsFlyerProperties.getInstance().set(str, str2);
            int i3 = 44 / 0;
        } else {
            AppsFlyerProperties.getInstance().set(str, str2);
        }
        AFInAppEventType = (AFInAppEventParameterName + 81) % 128;
        return null;
    }

    private static void AFAdRevenueData(String str) {
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.SDK_LIFECYCLE;
        StringBuilder sb = new StringBuilder("ERROR: AppsFlyer SDK is not initialized! The API call '");
        sb.append(str);
        sb.append("()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
        aFLogger.w(aFg1cSDK, sb.toString());
        int i2 = AFInAppEventType + 115;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void getCurrencyIso4217Code(String str, boolean z) {
        int i2 = AFInAppEventParameterName + 19;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            AppsFlyerProperties.getInstance().set(str, z);
        } else {
            AppsFlyerProperties.getInstance().set(str, z);
            throw null;
        }
    }

    private static boolean getCurrencyIso4217Code(String str) {
        int i2 = AFInAppEventParameterName + 35;
        AFInAppEventType = i2 % 128;
        int i3 = i2 % 2;
        boolean z = AppsFlyerProperties.getInstance().getBoolean(str, false);
        AFInAppEventType = (AFInAppEventParameterName + 5) % 128;
        return z;
    }

    private void getCurrencyIso4217Code(Context context, AFh1xSDK aFh1xSDK) {
        getMediationNetwork(context);
        AFh1vSDK aFh1vSDKAreAllFieldsValid = AFAdRevenueData().areAllFieldsValid();
        AFh1tSDK revenue = AFh1tSDK.getRevenue(context);
        if (aFh1vSDKAreAllFieldsValid.getCurrencyIso4217Code()) {
            int i2 = AFInAppEventType + 5;
            AFInAppEventParameterName = i2 % 128;
            int i3 = i2 % 2;
            Map<String, Object> map = aFh1vSDKAreAllFieldsValid.AFAdRevenueData;
            if (i3 == 0) {
                map.put("api_name", aFh1xSDK.toString());
                aFh1vSDKAreAllFieldsValid.getMediationNetwork(revenue);
            } else {
                map.put("api_name", aFh1xSDK.toString());
                aFh1vSDKAreAllFieldsValid.getMediationNetwork(revenue);
                throw null;
            }
        }
        aFh1vSDKAreAllFieldsValid.AFAdRevenueData();
        AFInAppEventParameterName = (AFInAppEventType + 19) % 128;
    }

    private static void getCurrencyIso4217Code(@NonNull AFh1rSDK aFh1rSDK, AFh1qSDK aFh1qSDK) {
        int i2 = (AFInAppEventType + 73) % 128;
        AFInAppEventParameterName = i2;
        if (aFh1qSDK != null) {
            int i3 = i2 + 79;
            AFInAppEventType = i3 % 128;
            if (i3 % 2 != 0) {
                aFh1rSDK.getMediationNetwork = aFh1qSDK.getCurrencyIso4217Code;
                aFh1rSDK.component4 = aFh1qSDK.getMediationNetwork;
            } else {
                aFh1rSDK.getMediationNetwork = aFh1qSDK.getCurrencyIso4217Code;
                aFh1rSDK.component4 = aFh1qSDK.getMediationNetwork;
                throw null;
            }
        }
    }

    private void component2() {
        int i2 = AFInAppEventType + 37;
        AFInAppEventParameterName = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                final AFi1fSDK aFi1fSDKForce = AFAdRevenueData().force();
                if (aFi1fSDKForce != null) {
                    AFInAppEventParameterName = (AFInAppEventType + 77) % 128;
                    if (aFi1fSDKForce.getMediationNetwork()) {
                        aFi1fSDKForce.AFAdRevenueData(new AFi1cSDK() { // from class: com.appsflyer.internal.c
                            @Override // com.appsflyer.internal.AFi1cSDK
                            public final void onRequestFinished() {
                                this.f14955a.AFAdRevenueData(aFi1fSDKForce);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            AFAdRevenueData().force();
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("Error at attempt to request PIA token", th);
            AFLogger.afRDLog("Get PIA token failed with exception:".concat(String.valueOf(th)));
        }
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        String str = (String) objArr[1];
        Map<String, String> map = (Map) objArr[2];
        AFInAppEventType = (AFInAppEventParameterName + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
        AFa1oSDK aFa1oSDKD = aFa1tSDK.AFAdRevenueData().d();
        aFa1oSDKD.getCurrencyIso4217Code = str;
        aFa1oSDKD.getRevenue = map;
        int i2 = AFInAppEventParameterName + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void component4() {
        AFInAppEventType = (AFInAppEventParameterName + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
        if (AFe1bSDK.component3()) {
            int i2 = AFInAppEventType + 93;
            AFInAppEventParameterName = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 25 / 0;
                return;
            }
            return;
        }
        AFc1dSDK aFc1dSDKAFAdRevenueData = AFAdRevenueData();
        AFe1lSDK aFe1lSDKCopydefault = aFc1dSDKAFAdRevenueData.copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(new AFe1bSDK(aFc1dSDKAFAdRevenueData)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getCurrencyIso4217Code(AFf1nSDK aFf1nSDK) {
        AFInAppEventParameterName = (AFInAppEventType + 1) % 128;
        AFc1dSDK aFc1dSDKAFAdRevenueData = AFAdRevenueData();
        if (aFf1nSDK == AFf1nSDK.SUCCESS) {
            int i2 = AFInAppEventParameterName + 75;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 != 0) {
                aFc1dSDKAFAdRevenueData.afRDLog().getCurrencyIso4217Code();
            } else {
                aFc1dSDKAFAdRevenueData.afRDLog().getCurrencyIso4217Code();
                throw null;
            }
        }
        if (!aFc1dSDKAFAdRevenueData.copy().getMonetizationNetwork()) {
            AFInAppEventParameterName = (AFInAppEventType + 69) % 128;
            aFc1dSDKAFAdRevenueData.v().getMediationNetwork();
        } else {
            aFc1dSDKAFAdRevenueData.v().AFAdRevenueData();
        }
    }

    private static int getCurrencyIso4217Code(AFc1qSDK aFc1qSDK, boolean z) {
        AFInAppEventType = (AFInAppEventParameterName + 125) % 128;
        int monetizationNetwork = getMonetizationNetwork(aFc1qSDK, "appsFlyerInAppEventCount", z);
        int i2 = AFInAppEventParameterName + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    public static boolean getCurrencyIso4217Code(Context context) {
        return ((Boolean) getMonetizationNetwork(new Object[]{context}, -1675611583, 1675611591, (int) System.currentTimeMillis())).booleanValue();
    }

    private void getCurrencyIso4217Code(Context context, String str) {
        getMonetizationNetwork(new Object[]{this, context, str}, 1659672083, -1659672066, System.identityHashCode(this));
    }

    private void getCurrencyIso4217Code(Context context, String str, Map<String, Object> map) {
        getMonetizationNetwork(new Object[]{this, context, str, map}, 1732368696, -1732368678, System.identityHashCode(this));
    }

    private static void getCurrencyIso4217Code(String str, String str2) {
        getMonetizationNetwork(new Object[]{str, str2}, -692563571, 692563575, (int) System.currentTimeMillis());
    }

    public static AFa1tSDK getCurrencyIso4217Code() {
        return (AFa1tSDK) getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        AFInAppEventParameterName = (AFInAppEventType + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
        logEvent(context, str, map, null);
        int i2 = AFInAppEventType + 57;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
    }

    public static String getRevenue() {
        AFInAppEventType = (AFInAppEventParameterName + 61) % 128;
        String monetizationNetwork = getMonetizationNetwork(AppsFlyerProperties.APP_USER_ID);
        AFInAppEventType = (AFInAppEventParameterName + 11) % 128;
        return monetizationNetwork;
    }

    private void getRevenue(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i2 = AFInAppEventParameterName + 113;
        int i3 = i2 % 128;
        AFInAppEventType = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (appsFlyerConversionListener == null) {
            AFInAppEventParameterName = (i3 + 125) % 128;
        } else {
            this.getCurrencyIso4217Code = appsFlyerConversionListener;
        }
    }

    public static String getRevenue(SimpleDateFormat simpleDateFormat, long j2) {
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date(j2));
        int i2 = AFInAppEventParameterName + 61;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static Map<String, Object> getRevenue(Map<String, Object> map) {
        Map<String, Object> map2;
        if (map.containsKey("meta")) {
            int i2 = AFInAppEventType + 117;
            AFInAppEventParameterName = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            map2 = (Map) map.get("meta");
        } else {
            HashMap map3 = new HashMap();
            map.put("meta", map3);
            map2 = map3;
        }
        int i3 = AFInAppEventParameterName + 45;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 != 0) {
            return map2;
        }
        throw null;
    }

    private String getRevenue(Context context, String str) {
        int i2 = (AFInAppEventType + 15) % 128;
        AFInAppEventParameterName = i2;
        if (context == null) {
            AFInAppEventType = (i2 + 7) % 128;
            return null;
        }
        getMediationNetwork(context);
        String currencyIso4217Code = AFAdRevenueData().getRevenue().getCurrencyIso4217Code(str);
        int i3 = AFInAppEventType + 65;
        AFInAppEventParameterName = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 41 / 0;
        }
        return currencyIso4217Code;
    }

    public final AFc1qSDK getRevenue(Context context) {
        int i2 = AFInAppEventParameterName + 11;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            getMediationNetwork(context);
            AFc1qSDK aFc1qSDKComponent2 = AFAdRevenueData().component2();
            int i3 = AFInAppEventParameterName + 121;
            AFInAppEventType = i3 % 128;
            if (i3 % 2 != 0) {
                return aFc1qSDKComponent2;
            }
            throw null;
        }
        getMediationNetwork(context);
        AFAdRevenueData().component2();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getRevenue(AFc1dSDK aFc1dSDK) {
        int i2 = AFInAppEventParameterName + 95;
        AFInAppEventType = i2 % 128;
        int i3 = i2 % 2;
        aFc1dSDK.AFInAppEventParameterName().getMediationNetwork();
        if (i3 == 0) {
            throw null;
        }
    }

    private static void getRevenue(String str) {
        getMonetizationNetwork(new Object[]{str}, 998031041, -998031039, (int) System.currentTimeMillis());
    }

    public final void getRevenue(AFh1rSDK aFh1rSDK) {
        getMonetizationNetwork(new Object[]{this, aFh1rSDK}, 974724333, -974724320, System.identityHashCode(this));
    }

    public class AFa1vSDK implements AFe1qSDK {
        public AFa1vSDK() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit getRevenue() {
            AFa1tSDK aFa1tSDK = AFa1tSDK.this;
            AFa1tSDK.getMonetizationNetwork(new Object[]{aFa1tSDK, new AFh1kSDK()}, 974724333, -974724320, System.identityHashCode(aFa1tSDK));
            return Unit.f87273a;
        }

        @Override // com.appsflyer.internal.AFe1qSDK
        public final void getCurrencyIso4217Code(AFe1sSDK<?> aFe1sSDK, AFe1rSDK aFe1rSDK) {
            JSONObject revenue;
            AFf1aSDK revenue2;
            if (!(aFe1sSDK instanceof AFf1rSDK)) {
                if (!(aFe1sSDK instanceof AFg1rSDK) || aFe1rSDK == AFe1rSDK.SUCCESS) {
                    return;
                }
                AFg1pSDK aFg1pSDK = new AFg1pSDK(AFa1tSDK.this.AFAdRevenueData());
                AFe1lSDK aFe1lSDKCopydefault = AFa1tSDK.this.AFAdRevenueData().copydefault();
                aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(aFg1pSDK));
                return;
            }
            AFf1rSDK aFf1rSDK = (AFf1rSDK) aFe1sSDK;
            boolean z = aFe1sSDK instanceof AFf1uSDK;
            if (z && getCurrencyIso4217Code()) {
                AFf1uSDK aFf1uSDK = (AFf1uSDK) aFe1sSDK;
                if (aFf1uSDK.getMediationNetwork == AFe1rSDK.SUCCESS || aFf1uSDK.getRevenue == 1) {
                    AFg1rSDK aFg1rSDK = new AFg1rSDK(aFf1uSDK, AFa1tSDK.this.AFAdRevenueData().component2());
                    AFe1lSDK aFe1lSDKCopydefault2 = AFa1tSDK.this.AFAdRevenueData().copydefault();
                    aFe1lSDKCopydefault2.getRevenue.execute(aFe1lSDKCopydefault2.new AnonymousClass5(aFg1rSDK));
                }
            }
            AFh1uSDK aFh1uSDKAfErrorLogForExcManagerOnly = AFa1tSDK.this.AFAdRevenueData().afErrorLogForExcManagerOnly();
            int i2 = 0;
            if (aFh1uSDKAfErrorLogForExcManagerOnly != null && z) {
                aFh1uSDKAfErrorLogForExcManagerOnly.getRevenue((AFf1uSDK) aFe1sSDK, new d(this, i2));
            }
            if (aFe1rSDK == AFe1rSDK.SUCCESS) {
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                aFa1tSDK.getRevenue(aFa1tSDK.component1).getMediationNetwork("sentSuccessfully", "true");
                if (!(aFe1sSDK instanceof AFf1tSDK) && (revenue2 = new AFg1ySDK(AFa1tSDK.this.component1).getRevenue()) != null && revenue2.getMediationNetwork) {
                    String str = revenue2.getRevenue;
                    AFLogger.INSTANCE.d(AFg1cSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                    AFc1dSDK aFc1dSDKAFAdRevenueData = ((AFa1tSDK) AFa1tSDK.getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).AFAdRevenueData();
                    AFf1tSDK aFf1tSDK = new AFf1tSDK(str, aFc1dSDKAFAdRevenueData);
                    AFe1lSDK aFe1lSDKCopydefault3 = aFc1dSDKAFAdRevenueData.copydefault();
                    aFe1lSDKCopydefault3.getRevenue.execute(aFe1lSDKCopydefault3.new AnonymousClass5(aFf1tSDK));
                }
                ResponseNetwork responseNetwork = ((AFe1dSDK) aFf1rSDK).component1;
                if (responseNetwork != null && (revenue = AFa1qSDK.getRevenue((String) responseNetwork.getBody())) != null) {
                    AFa1tSDK.this.component4 = revenue.optBoolean("send_background", false);
                }
                if (z) {
                    AFa1tSDK.this.getMediationNetwork = System.currentTimeMillis();
                }
            }
        }

        @Override // com.appsflyer.internal.AFe1qSDK
        public final void getMediationNetwork(AFe1sSDK<?> aFe1sSDK) {
        }

        @Override // com.appsflyer.internal.AFe1qSDK
        public final void getMonetizationNetwork(AFe1sSDK<?> aFe1sSDK) {
            if (aFe1sSDK instanceof AFf1uSDK) {
                AFa1tSDK.this.AFAdRevenueData().areAllFieldsValid().getCurrencyIso4217Code(((AFf1rSDK) aFe1sSDK).component2.component2);
            }
        }

        private boolean getCurrencyIso4217Code() {
            return AFa1tSDK.this.getCurrencyIso4217Code != null;
        }
    }

    private static void getMediationNetwork(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (true) {
            if (!itKeys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(itKeys.next()));
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(Long.valueOf(jSONArray.getLong(i2)));
                }
            } catch (JSONException e2) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e2);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> itKeys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (true) {
                if (!itKeys2.hasNext()) {
                    break loop2;
                }
                AFInAppEventParameterName = (AFInAppEventType + 45) % 128;
                if (str != null) {
                    break loop2;
                }
                String next = itKeys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    int i3 = 0;
                    while (i3 < jSONArray2.length()) {
                        if (jSONArray2.getLong(i3) == ((Long) arrayList.get(0)).longValue() || jSONArray2.getLong(i3) == ((Long) arrayList.get(1)).longValue()) {
                            break;
                        }
                        AFInAppEventParameterName = (AFInAppEventType + 53) % 128;
                        if (jSONArray2.getLong(i3) == ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                            break;
                        }
                        i3++;
                        AFInAppEventType = (AFInAppEventParameterName + 15) % 128;
                        str = next;
                    }
                } catch (JSONException e3) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e3);
                }
            }
        }
        if (str != null) {
            int i4 = AFInAppEventType + 115;
            AFInAppEventParameterName = i4 % 128;
            if (i4 % 2 != 0) {
                jSONObject.remove(str);
                int i5 = 31 / 0;
            } else {
                jSONObject.remove(str);
            }
        }
    }

    public final void getMediationNetwork(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        AFInAppEventType = (AFInAppEventParameterName + 43) % 128;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strAFAdRevenueData = getRevenue(context).AFAdRevenueData("extraReferrers", (String) null);
            if (strAFAdRevenueData == null) {
                jSONObject = new JSONObject();
                jSONArray2 = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(strAFAdRevenueData);
                if (jSONObject2.has(str)) {
                    jSONArray = new JSONArray((String) jSONObject2.get(str));
                } else {
                    jSONArray = new JSONArray();
                }
                jSONArray2 = jSONArray;
                jSONObject = jSONObject2;
            }
            if (jSONArray2.length() < 5) {
                int i2 = AFInAppEventType + 25;
                AFInAppEventParameterName = i2 % 128;
                if (i2 % 2 != 0) {
                    jSONArray2.put(jCurrentTimeMillis);
                    int i3 = 87 / 0;
                } else {
                    jSONArray2.put(jCurrentTimeMillis);
                }
            }
            if (jSONObject.length() >= 4) {
                getMediationNetwork(jSONObject);
            }
            jSONObject.put(str, JSONArrayInstrumentation.toString(jSONArray2));
            getRevenue(context).getMediationNetwork("extraReferrers", JSONObjectInstrumentation.toString(jSONObject));
            AFInAppEventType = (AFInAppEventParameterName + 121) % 128;
        } catch (JSONException e2) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e2);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Couldn't save referrer - ");
            sb.append(str);
            sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }

    public final boolean getMediationNetwork() {
        AFInAppEventType = (AFInAppEventParameterName + 47) % 128;
        if (!getCurrencyIso4217Code(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID)) {
            return false;
        }
        int i2 = AFInAppEventType + 69;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 == 0) {
            return getRevenue() == null;
        }
        getRevenue();
        throw null;
    }

    public final void getMediationNetwork(@NonNull Context context) {
        int i2 = AFInAppEventType;
        AFInAppEventParameterName = (i2 + 121) % 128;
        AFc1eSDK aFc1eSDK = this.copy;
        if (context != null) {
            int i3 = (i2 + 113) % 128;
            AFInAppEventParameterName = i3;
            AFc1iSDK aFc1iSDK = aFc1eSDK.AFAdRevenueData;
            if (context != null) {
                AFInAppEventType = (i3 + 117) % 128;
                aFc1iSDK.getMonetizationNetwork = context.getApplicationContext();
                AFInAppEventType = (AFInAppEventParameterName + 19) % 128;
            }
        }
    }

    private void getMediationNetwork(String str) {
        AFh1rSDK aFh1rSDKAFAdRevenueData = new AFh1jSDK().AFAdRevenueData(AFAdRevenueData().getRevenue().getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0));
        aFh1rSDKAFAdRevenueData.component3 = str;
        if (str != null) {
            AFInAppEventType = (AFInAppEventParameterName + 31) % 128;
            if (str.length() > 5) {
                AFInAppEventParameterName = (AFInAppEventType + 59) % 128;
                if (AFAdRevenueData().AFLogger().getCurrencyIso4217Code(aFh1rSDKAFAdRevenueData)) {
                    AFj1dSDK.getMediationNetwork(AFAdRevenueData().AFAdRevenueData(), new AFa1ySDK(aFh1rSDKAFAdRevenueData), 5L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    @NonNull
    public final Map<String, Object> getMediationNetwork(AFh1rSDK aFh1rSDK) {
        String str;
        Context context = AFAdRevenueData().AFInAppEventType().getMonetizationNetwork;
        AFc1qSDK revenue = getRevenue(context);
        AFg1qSDK aFg1qSDKComponent3 = AFAdRevenueData().component3();
        boolean zAFAdRevenueData = AFAdRevenueData().registerClient().AFAdRevenueData();
        boolean mediationNetwork = aFh1rSDK.getMediationNetwork();
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        long time = new Date().getTime();
        Object[] objArr = new Object[1];
        a(new int[]{1293966833, -1332243105, 2001922811, -600378744, 548813369, -684723692}, 13 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (zAFAdRevenueData) {
                AFInAppEventParameterName = (AFInAppEventType + 83) % 128;
                AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "AppsFlyer SDK Reporting has been stopped", true);
            } else {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
                StringBuilder sb = new StringBuilder("******* sendTrackingWithEvent: ");
                if (mediationNetwork) {
                    str = "Launch";
                    AFInAppEventType = (AFInAppEventParameterName + 7) % 128;
                } else {
                    str = aFh1rSDK.areAllFieldsValid;
                }
                sb.append(str);
                aFLogger.i(aFg1cSDK, sb.toString(), true);
            }
            component4(context);
            int iIntValue = ((Integer) getMonetizationNetwork(new Object[]{revenue, Boolean.valueOf(mediationNetwork)}, -1175980247, 1175980268, (int) System.currentTimeMillis())).intValue();
            int currencyIso4217Code = getCurrencyIso4217Code(revenue, aFh1rSDK.areAllFieldsValid != null);
            if (mediationNetwork) {
                int i2 = AFInAppEventType;
                AFInAppEventParameterName = (i2 + 69) % 128;
                if (iIntValue == 1) {
                    AFInAppEventParameterName = (i2 + 61) % 128;
                    AppsFlyerProperties.getInstance().getCurrencyIso4217Code = true;
                }
            }
            aFg1qSDKComponent3.getRevenue(map, iIntValue, currencyIso4217Code);
            return map;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Error while preparing to send event", th, true, true, true);
            return map;
        }
    }

    private static String getMediationNetwork(Activity activity) {
        Intent intent;
        int i2 = AFInAppEventType + 37;
        AFInAppEventParameterName = i2 % 128;
        String string = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (activity != null && (intent = activity.getIntent()) != null) {
            AFInAppEventType = (AFInAppEventParameterName + 99) % 128;
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i3 = AFInAppEventType + 39;
                    AFInAppEventParameterName = i3 % 128;
                    if (i3 % 2 == 0) {
                        string = extras.getString("af");
                        if (string != null) {
                            AFLogger.INSTANCE.w(AFg1cSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(string));
                            extras.remove("af");
                            activity.setIntent(intent.putExtras(extras));
                            AFInAppEventType = (AFInAppEventParameterName + 29) % 128;
                        }
                    } else {
                        String string2 = extras.getString("af");
                        try {
                            throw null;
                        } catch (Throwable th) {
                            string = string2;
                            th = th;
                            AFLogger.INSTANCE.e(AFg1cSDK.ENGAGEMENT, th.getMessage(), th);
                            return string;
                        }
                    }
                }
                return string;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return string;
    }

    @NonNull
    private AFj1qSDK[] component3() {
        int i2 = AFInAppEventType + 121;
        AFInAppEventParameterName = i2 % 128;
        int i3 = i2 % 2;
        AFj1sSDK aFj1sSDKAFLogger = AFAdRevenueData().AFLogger();
        if (i3 != 0) {
            aFj1sSDKAFLogger.getRevenue();
            throw null;
        }
        AFj1qSDK[] revenue = aFj1sSDKAFLogger.getRevenue();
        int i4 = AFInAppEventParameterName + 65;
        AFInAppEventType = i4 % 128;
        if (i4 % 2 != 0) {
            return revenue;
        }
        throw null;
    }

    private static String getMonetizationNetwork(String str) {
        AFInAppEventParameterName = (AFInAppEventType + 111) % 128;
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i2 = AFInAppEventType + 1;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = AFInAppEventParameterName + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (map != null) {
            aFa1tSDK.AFAdRevenueData().copy().getMediationNetwork("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(JSONObjectInstrumentation.toString(new JSONObject(map)));
            AFInAppEventParameterName = (AFInAppEventType + 45) % 128;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        AFAdRevenueData().v().getCurrencyIso4217Code();
        com.appsflyer.internal.AFa1tSDK.AFInAppEventParameterName = (com.appsflyer.internal.AFa1tSDK.AFInAppEventType + 43) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r3 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r3 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        AFAdRevenueData().v().getRevenue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void getMonetizationNetwork(boolean z) {
        int i2 = AFInAppEventParameterName + 95;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
    }

    @SuppressLint({"DiscouragedApi"})
    private static void getMonetizationNetwork(Context context) {
        try {
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & MessageValidator.MAX_MESSAGE_LEN) != 0) {
                if (Build.VERSION.SDK_INT < 31) {
                    if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                        AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                        return;
                    } else {
                        AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "'allowBackup' is set to true; appsflyer_backup_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules.\nIf Appsflyer's Purchase Connector is in use then you also must add the following to your rules: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                        return;
                    }
                }
                AFInAppEventType = (AFInAppEventParameterName + 61) % 128;
                if (context.getResources().getIdentifier("appsflyer_data_extraction_rules", "xml", context.getPackageName()) != 0) {
                    int i2 = AFInAppEventType + 119;
                    AFInAppEventParameterName = i2 % 128;
                    if (i2 % 2 != 0) {
                        AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "appsflyer_data_extraction_rules.xml detected, using AppsFlyer data extraction rules for AppsFlyer SDK data", false);
                        return;
                    } else {
                        AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "appsflyer_data_extraction_rules.xml detected, using AppsFlyer data extraction rules for AppsFlyer SDK data", true);
                        return;
                    }
                }
                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "'allowBackup' is set to true; appsflyer_data_extraction_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <data-extraction-rules> both in <device-transfer> and <cloud-backup>.\nIf Appsflyer's Purchase Connector is in use then you also must add to <device-transfer> and <cloud-backup> the following excludes: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                AFInAppEventParameterName = (AFInAppEventType + 79) % 128;
            }
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception while checking BackupRules: ", th);
        }
    }

    public final void getMonetizationNetwork(@NonNull AFh1rSDK aFh1rSDK, AFh1qSDK aFh1qSDK) {
        getCurrencyIso4217Code(aFh1rSDK, aFh1qSDK);
        if (AFAdRevenueData().registerClient().getMediationNetwork() == null) {
            AFInAppEventParameterName = (AFInAppEventType + 45) % 128;
            AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
            AppsFlyerRequestListener appsFlyerRequestListener = aFh1rSDK.getCurrencyIso4217Code;
            if (appsFlyerRequestListener != null) {
                int i2 = AFInAppEventType + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
                AFInAppEventParameterName = i2 % 128;
                appsFlyerRequestListener.onError(i2 % 2 != 0 ? PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE : 41, "No dev key");
            }
            AFInAppEventParameterName = (AFInAppEventType + 11) % 128;
            return;
        }
        String referrer = AppsFlyerProperties.getInstance().getReferrer(AFAdRevenueData().component2());
        if (referrer == null) {
            referrer = "";
        } else {
            AFInAppEventType = (AFInAppEventParameterName + 9) % 128;
        }
        aFh1rSDK.component3 = referrer;
        AFAdRevenueData(aFh1rSDK);
    }

    public static String getMonetizationNetwork(AFc1qSDK aFc1qSDK, String str) {
        int i2 = AFInAppEventType + 99;
        AFInAppEventParameterName = i2 % 128;
        if (i2 % 2 == 0) {
            String strAFAdRevenueData = aFc1qSDK.AFAdRevenueData("CACHED_CHANNEL", (String) null);
            if (strAFAdRevenueData != null) {
                return strAFAdRevenueData;
            }
            aFc1qSDK.getMediationNetwork("CACHED_CHANNEL", str);
            AFInAppEventType = (AFInAppEventParameterName + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
            return str;
        }
        aFc1qSDK.AFAdRevenueData("CACHED_CHANNEL", (String) null);
        throw null;
    }

    private static int getMonetizationNetwork(AFc1qSDK aFc1qSDK, String str, boolean z) {
        AFInAppEventType = (AFInAppEventParameterName + 35) % 128;
        int iAFAdRevenueData = aFc1qSDK.AFAdRevenueData(str, 0);
        if (z) {
            iAFAdRevenueData++;
            aFc1qSDK.getMediationNetwork(str, iAFAdRevenueData);
        }
        int i2 = AFInAppEventParameterName + 61;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            return iAFAdRevenueData;
        }
        throw null;
    }

    public final synchronized AFf1mSDK getMonetizationNetwork() {
        try {
            int i2 = AFInAppEventType;
            int i3 = i2 + 17;
            AFInAppEventParameterName = i3 % 128;
            int i4 = i3 % 2;
            AFf1mSDK aFf1mSDK = this.equals;
            if (i4 != 0) {
                throw null;
            }
            if (aFf1mSDK == null) {
                this.equals = new b(this);
                AFInAppEventParameterName = (i2 + 119) % 128;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.equals;
    }

    public static int getMonetizationNetwork(AFc1qSDK aFc1qSDK, boolean z) {
        return ((Integer) getMonetizationNetwork(new Object[]{aFc1qSDK, Boolean.valueOf(z)}, -1175980247, 1175980268, (int) System.currentTimeMillis())).intValue();
    }
}
