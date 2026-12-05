package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.juspay.hyperutil.constants.LogLevel;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFd1kSDK implements AFd1pSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long areAllFieldsValid = 0;
    private static char copy = 0;
    private static int equals = 1;
    private static final int getRevenue;
    private static int hashCode;
    private static int toString;
    private final AFc1dSDK component1;
    private List<String> getCurrencyIso4217Code = new ArrayList();
    private boolean getMonetizationNetwork = true;

    @NonNull
    private final Map<String, Object> AFAdRevenueData = new HashMap();
    private SecureRandom component3 = new SecureRandom();
    private boolean component2 = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int getMediationNetwork = 0;
    private boolean component4 = false;

    static {
        component3();
        getRevenue = 98166;
        int i2 = equals + 117;
        toString = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
    }

    public AFd1kSDK(AFc1dSDK aFc1dSDK) {
        this.component1 = aFc1dSDK;
    }

    private synchronized boolean AFAdRevenueData(AFi1xSDK aFi1xSDK, AFi1xSDK aFi1xSDK2) {
        try {
            if (aFi1xSDK == null) {
                AFInAppEventParameterName();
                return false;
            }
            if (!aFi1xSDK.getCurrencyIso4217Code()) {
                int i2 = toString + 77;
                equals = i2 % 128;
                if (i2 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            if (this.component1.getRevenue().getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) > aFi1xSDK.getMonetizationNetwork) {
                toString = (equals + 3) % 128;
                return false;
            }
            if (!getRevenue(aFi1xSDK, aFi1xSDK2)) {
                return false;
            }
            if (AFAdRevenueData(aFi1xSDK.getRevenue)) {
                if (getCurrencyIso4217Code(aFi1xSDK.AFAdRevenueData)) {
                    return true;
                }
                int i3 = toString + 113;
                equals = i3 % 128;
                return i3 % 2 == 0;
            }
            int i4 = equals;
            int i5 = i4 + 113;
            toString = i5 % 128;
            boolean z = i5 % 2 != 0;
            toString = (i4 + 21) % 128;
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void AFInAppEventParameterName() {
        toString = (equals + 89) % 128;
        this.component1.component2().getMonetizationNetwork("participantInProxy");
        equals = (toString + 121) % 128;
    }

    private static void a(int i2, char c2, String str, String str2, String str3, Object[] objArr) {
        char[] charArray;
        char[] charArray2;
        if (str3 != null) {
            int i3 = $11 + 31;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str3.toCharArray();
                throw null;
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
            $10 = ($11 + 29) % 128;
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        AFk1jSDK aFk1jSDK = new AFk1jSDK();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i2));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        aFk1jSDK.getMediationNetwork = 0;
        while (true) {
            int i4 = aFk1jSDK.getMediationNetwork;
            if (i4 >= length3) {
                objArr[0] = new String(cArr5);
                return;
            }
            int i5 = (i4 + 3) % 4;
            int i6 = cArr3[i4 % 4] * 32718;
            char c3 = cArr4[(i4 + 2) % 4];
            char c4 = (char) ((i6 + c3) % Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
            aFk1jSDK.AFAdRevenueData = c4;
            cArr4[i5] = (char) (((cArr3[i5] * 32718) + c3) / Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
            cArr3[i5] = c4;
            cArr5[i4] = (char) (((((long) (cArr2[i4] ^ c4)) ^ (areAllFieldsValid ^ (-866183138771165766L))) ^ ((long) ((int) (((long) hashCode) ^ (-866183138771165766L))))) ^ ((long) ((char) (((long) copy) ^ (-866183138771165766L)))));
            aFk1jSDK.getMediationNetwork = i4 + 1;
        }
    }

    private synchronized void areAllFieldsValid() {
        int i2 = toString + 63;
        equals = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.component4;
        if (i3 == 0) {
            throw null;
        }
        if (z) {
            return;
        }
        this.component4 = true;
        try {
            getCurrencyIso4217Code("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            equals = (toString + 3) % 128;
            return;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PROXY, "Error while starting remote debugger", th, true, true, true);
            return;
        }
        throw th;
    }

    private static String component1() {
        int i2 = toString;
        int i3 = i2 + 77;
        equals = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        equals = (i2 + 33) % 128;
        return "6.17.0";
    }

    private float component2() {
        equals = (toString + 65) % 128;
        float fNextFloat = this.component3.nextFloat();
        int i2 = equals + 119;
        toString = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return fNextFloat;
    }

    public static void component3() {
        areAllFieldsValid = -866183138771165766L;
        hashCode = 1193057722;
        copy = (char) 29794;
    }

    @NonNull
    private synchronized Map<String, Object> copy() {
        Map<String, Object> map;
        equals = (toString + 47) % 128;
        this.AFAdRevenueData.put("data", this.getCurrencyIso4217Code);
        equals();
        map = this.AFAdRevenueData;
        toString = (equals + 111) % 128;
        return map;
    }

    private boolean copydefault() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -1999031441, 1999031443, System.identityHashCode(this))).booleanValue();
    }

    private synchronized void equals() {
        this.getCurrencyIso4217Code = new ArrayList();
        this.getMediationNetwork = 0;
        toString = (equals + 115) % 128;
    }

    private synchronized void getCurrencyIso4217Code(String str, String str2, String... strArr) {
        String string;
        if (copydefault()) {
            equals = (toString + 75) % 128;
            if (this.getMediationNetwork < 98304) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strJoin = TextUtils.join(", ", strArr);
                    if (str != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(jCurrentTimeMillis);
                        sb.append(" ");
                        sb.append(Thread.currentThread().getId());
                        sb.append(" _/AppsFlyer_6.17.0 [");
                        sb.append(str);
                        sb.append("] ");
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(strJoin);
                        string = sb.toString();
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(jCurrentTimeMillis);
                        sb2.append(" ");
                        sb2.append(Thread.currentThread().getId());
                        sb2.append(" ");
                        sb2.append(str2);
                        sb2.append("/AppsFlyer_6.17.0 ");
                        sb2.append(strJoin);
                        string = sb2.toString();
                        toString = (equals + 73) % 128;
                    }
                    int length = this.getMediationNetwork + (string.length() << 1);
                    int i2 = getRevenue;
                    boolean z = false;
                    if (length > i2) {
                        string = string.substring(0, (i2 - this.getMediationNetwork) / 2);
                        z = true;
                    }
                    this.getCurrencyIso4217Code.add(string);
                    this.getMediationNetwork += string.length() << 1;
                    if (z) {
                        int i3 = toString + 47;
                        equals = i3 % 128;
                        int i4 = i3 % 2;
                        List<String> list = this.getCurrencyIso4217Code;
                        if (i4 == 0) {
                            list.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                            this.getMediationNetwork += 7164;
                        } else {
                            list.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                            this.getMediationNetwork += 138;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i2, int i3, int i4) {
        int i5 = ~i2;
        int i6 = ~i3;
        int i7 = ~(i5 | i6);
        int i8 = ~i4;
        int i9 = (~(i5 | i8)) | i7 | (~(i6 | i8));
        int i10 = i2 | i3;
        int i11 = ((i9 | (~(i10 | i4))) * (-84)) + (i3 * 85) + (i2 * 85);
        int i12 = i2 | (~(i4 | i6));
        int i13 = ~(i3 | i8);
        int i14 = ((i13 | (~i10)) * 84) + ((i12 | i13) * (-84)) + i11;
        if (i14 == 1) {
            AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
            String str = (String) objArr[1];
            String[] strArr = (String[]) objArr[2];
            equals = (toString + 69) % 128;
            aFd1kSDK.getCurrencyIso4217Code("public_api_call", str, strArr);
            toString = (equals + 1) % 128;
            return null;
        }
        if (i14 == 2) {
            return getCurrencyIso4217Code(objArr);
        }
        if (i14 == 3) {
            return getMonetizationNetwork(objArr);
        }
        AFd1kSDK aFd1kSDK2 = (AFd1kSDK) objArr[0];
        boolean zAFAdRevenueData = aFd1kSDK2.AFAdRevenueData(getCurrencyIso4217Code(aFd1kSDK2.component1.component1().getMediationNetwork.getCurrencyIso4217Code), getCurrencyIso4217Code(aFd1kSDK2.component1.component1().getMediationNetwork.AFAdRevenueData));
        if (zAFAdRevenueData) {
            equals = (toString + 57) % 128;
            aFd1kSDK2.areAllFieldsValid();
        } else {
            aFd1kSDK2.getRevenue();
            aFd1kSDK2.getMediationNetwork();
        }
        equals = (toString + 31) % 128;
        return Boolean.valueOf(zAFAdRevenueData);
    }

    private synchronized void getMonetizationNetwork(String str, String str2, String str3, String str4) {
        try {
            int i2 = toString;
            int i3 = i2 + 71;
            equals = i3 % 128;
            try {
                if (i3 % 2 == 0) {
                    throw null;
                }
                if (str != null) {
                    equals = (i2 + 35) % 128;
                    if (str.length() > 0) {
                        int i4 = toString + 109;
                        equals = i4 % 128;
                        int i5 = i4 % 2;
                        Map<String, Object> map = this.AFAdRevenueData;
                        if (i5 == 0) {
                            map.put("app_id", str);
                            int i6 = 52 / 0;
                        } else {
                            map.put("app_id", str);
                        }
                    }
                }
                if (str2 != null && str2.length() > 0) {
                    this.AFAdRevenueData.put("app_version", str2);
                }
                if (str3 != null && str3.length() > 0) {
                    this.AFAdRevenueData.put(AppsFlyerProperties.CHANNEL, str3);
                    toString = (equals + 55) % 128;
                }
                if (str4 != null && str4.length() > 0) {
                    this.AFAdRevenueData.put("preInstall", str4);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean getRevenue(@NonNull AFi1xSDK aFi1xSDK, AFi1xSDK aFi1xSDK2) {
        equals = (toString + 87) % 128;
        if (aFi1xSDK.equals(aFi1xSDK2)) {
            equals = (toString + 63) % 128;
            return registerClient();
        }
        boolean monetizationNetwork = getMonetizationNetwork(aFi1xSDK.getMediationNetwork);
        getMediationNetwork(new Object[]{this, Boolean.valueOf(monetizationNetwork)}, 124011145, -124011142, System.identityHashCode(this));
        return monetizationNetwork;
    }

    private Map<String, Object> p_(String str, PackageManager packageManager) {
        int i2 = equals + 95;
        toString = i2 % 128;
        int i3 = i2 % 2;
        AFc1dSDK aFc1dSDK = this.component1;
        if (i3 != 0) {
            q_(str, packageManager, aFc1dSDK.registerClient(), this.component1.afInfoLog());
            copy();
            throw null;
        }
        q_(str, packageManager, aFc1dSDK.registerClient(), this.component1.afInfoLog());
        Map<String, Object> mapCopy = copy();
        int i4 = equals + 29;
        toString = i4 % 128;
        if (i4 % 2 == 0) {
            return mapCopy;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d A[Catch: all -> 0x0029, PHI: r1
  0x004d: PHI (r1v4 com.appsflyer.AppsFlyerProperties) = (r1v3 com.appsflyer.AppsFlyerProperties), (r1v5 com.appsflyer.AppsFlyerProperties) binds: [B:16:0x003c, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0029, blocks: (B:4:0x0004, B:6:0x0011, B:19:0x004d, B:21:0x00a9, B:22:0x00bf, B:12:0x0028, B:15:0x002c, B:8:0x0023), top: B:33:0x0004, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x003e A[EXC_TOP_SPLITTER, PHI: r3
  0x003e: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v9 java.lang.String) binds: [B:16:0x003c, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private synchronized void q_(String str, PackageManager packageManager, AFf1gSDK aFf1gSDK, AFc1kSDK aFc1kSDK) {
        AppsFlyerProperties appsFlyerProperties;
        String string;
        try {
            int i2 = toString + 43;
            equals = i2 % 128;
            if (i2 % 2 == 0) {
                appsFlyerProperties = AppsFlyerProperties.getInstance();
                string = appsFlyerProperties.getString("remote_debug_static_data");
                this.AFAdRevenueData.clear();
                int i3 = 38 / 0;
                if (string != null) {
                    try {
                        this.AFAdRevenueData.putAll(AFg1lSDK.getMonetizationNetwork(new JSONObject(string)));
                    } catch (Throwable unused) {
                    }
                } else {
                    getMediationNetwork(this.component1.getRevenue().AFAdRevenueData(), aFf1gSDK.getRevenue(), aFc1kSDK.AFAdRevenueData);
                    StringBuilder sb = new StringBuilder("6.17.0.");
                    sb.append(AFa1tSDK.getMonetizationNetwork);
                    getCurrencyIso4217Code(sb.toString(), this.component1.registerClient().getMediationNetwork(), appsFlyerProperties.getString("KSAppsFlyerId"), AFb1iSDK.getRevenue(this.component1.getRevenue().getMonetizationNetwork));
                    try {
                        int i4 = packageManager.getPackageInfo(str, 0).versionCode;
                        getMonetizationNetwork(str, String.valueOf(i4), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                    } catch (Throwable unused2) {
                    }
                    appsFlyerProperties.set("remote_debug_static_data", JSONObjectInstrumentation.toString(new JSONObject(this.AFAdRevenueData)));
                    equals = (toString + 43) % 128;
                }
            } else {
                appsFlyerProperties = AppsFlyerProperties.getInstance();
                string = appsFlyerProperties.getString("remote_debug_static_data");
                this.AFAdRevenueData.clear();
                if (string != null) {
                    this.AFAdRevenueData.putAll(AFg1lSDK.getMonetizationNetwork(new JSONObject(string)));
                } else {
                    getMediationNetwork(this.component1.getRevenue().AFAdRevenueData(), aFf1gSDK.getRevenue(), aFc1kSDK.AFAdRevenueData);
                    StringBuilder sb2 = new StringBuilder("6.17.0.");
                    sb2.append(AFa1tSDK.getMonetizationNetwork);
                    getCurrencyIso4217Code(sb2.toString(), this.component1.registerClient().getMediationNetwork(), appsFlyerProperties.getString("KSAppsFlyerId"), AFb1iSDK.getRevenue(this.component1.getRevenue().getMonetizationNetwork));
                    int i5 = packageManager.getPackageInfo(str, 0).versionCode;
                    getMonetizationNetwork(str, String.valueOf(i5), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                    appsFlyerProperties.set("remote_debug_static_data", JSONObjectInstrumentation.toString(new JSONObject(this.AFAdRevenueData)));
                    equals = (toString + 43) % 128;
                }
            }
            this.AFAdRevenueData.put("launch_counter", String.valueOf(this.component1.getRevenue().getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0)));
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean registerClient() {
        int i2 = toString + 9;
        equals = i2 % 128;
        int i3 = i2 % 2;
        return this.component1.component2().getMediationNetwork("participantInProxy", false);
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final boolean component4() {
        int i2 = equals;
        int i3 = i2 + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
        toString = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.component4;
        if (i4 != 0) {
            throw null;
        }
        toString = (i2 + 119) % 128;
        return z;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void o_(String str, PackageManager packageManager) {
        int i2 = equals + 117;
        toString = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                this.component1.getCurrencyIso4217Code().getRevenue(p_(str, packageManager), this.component1.registerClient().getMediationNetwork());
                throw null;
            }
            AFd1mSDK revenue = this.component1.getCurrencyIso4217Code().getRevenue(p_(str, packageManager), this.component1.registerClient().getMediationNetwork());
            if (revenue == null) {
                AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
                return;
            }
            this.component1.getMonetizationNetwork().execute(new androidx.activity.o(revenue, 29));
            int i3 = toString + 19;
            equals = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final synchronized void getRevenue() {
        equals = (toString + 125) % 128;
        this.getMonetizationNetwork = false;
        AFAdRevenueData();
        equals();
        toString = (equals + 121) % 128;
    }

    private static String[] getRevenue(String str, StackTraceElement[] stackTraceElementArr) {
        int i2 = toString;
        equals = (i2 + 55) % 128;
        if (stackTraceElementArr != null) {
            String[] strArr = new String[stackTraceElementArr.length + 1];
            strArr[0] = str;
            for (int i3 = 1; i3 < stackTraceElementArr.length; i3++) {
                strArr[i3] = stackTraceElementArr[i3].toString();
            }
            return strArr;
        }
        int i4 = i2 + 91;
        equals = i4 % 128;
        if (i4 % 2 != 0) {
            return new String[]{str};
        }
        String[] strArr2 = new String[0];
        strArr2[1] = str;
        return strArr2;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getRevenue(String str, int i2, String str2) {
        equals = (toString + 29) % 128;
        getCurrencyIso4217Code("server_response", str, String.valueOf(i2), str2);
        int i3 = equals + 121;
        toString = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getMonetizationNetwork(String str, String str2) {
        int i2 = toString + 53;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            String[] strArr = new String[1];
            strArr[1] = str2;
            getCurrencyIso4217Code(null, str, strArr);
        } else {
            getCurrencyIso4217Code(null, str, str2);
        }
        int i3 = equals + 45;
        toString = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getMonetizationNetwork(Throwable th) {
        StackTraceElement[] stackTrace;
        equals = (toString + 45) % 128;
        Throwable cause = th.getCause();
        String simpleName = th.getClass().getSimpleName();
        String message = cause == null ? th.getMessage() : cause.getMessage();
        if (cause == null) {
            int i2 = equals + 73;
            toString = i2 % 128;
            if (i2 % 2 == 0) {
                stackTrace = th.getStackTrace();
            } else {
                th.getStackTrace();
                throw null;
            }
        } else {
            stackTrace = cause.getStackTrace();
            equals = (toString + 3) % 128;
        }
        getCurrencyIso4217Code(LogLevel.EXCEPTION, simpleName, getRevenue(message, stackTrace));
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final synchronized void AFAdRevenueData() {
        toString = (equals + 31) % 128;
        this.AFAdRevenueData.clear();
        this.getCurrencyIso4217Code.clear();
        this.getMediationNetwork = 0;
        int i2 = toString + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
    }

    private boolean AFAdRevenueData(String str) {
        int i2 = equals + 125;
        toString = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 31 / 0;
            if (AFk1ySDK.getCurrencyIso4217Code(str)) {
                return true;
            }
        } else if (AFk1ySDK.getCurrencyIso4217Code(str)) {
            return true;
        }
        Context context = this.component1.getRevenue().getRevenue.getMonetizationNetwork;
        boolean zEquals = str.equals(AFj1iSDK.getMediationNetwork(context, context.getPackageName()));
        int i4 = toString + 93;
        equals = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return zEquals;
    }

    private boolean getMonetizationNetwork(float f2) {
        double d2 = f2;
        if (d2 >= 1.0d) {
            return true;
        }
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            equals = (toString + 39) % 128;
            return false;
        }
        if (component2() > f2) {
            return false;
        }
        toString = (equals + 67) % 128;
        return true;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i2 = toString + 41;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            aFd1kSDK.component1.component2().getCurrencyIso4217Code("participantInProxy", zBooleanValue);
            int i3 = 89 / 0;
        } else {
            aFd1kSDK.component1.component2().getCurrencyIso4217Code("participantInProxy", zBooleanValue);
        }
        toString = (equals + 31) % 128;
        return null;
    }

    private void getMonetizationNetwork(boolean z) {
        getMediationNetwork(new Object[]{this, Boolean.valueOf(z)}, 124011145, -124011142, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final boolean getMonetizationNetwork() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -1790300573, 1790300573, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final synchronized void getMediationNetwork() {
        try {
            int i2 = (toString + 35) % 128;
            equals = i2;
            if (!this.component4) {
                int i3 = i2 + 23;
                toString = i3 % 128;
                int i4 = i3 % 2;
                boolean z = this.getMonetizationNetwork;
                if (i4 != 0) {
                    throw null;
                }
                if (!z) {
                    return;
                }
                throw th;
            }
            this.component4 = false;
            this.getMonetizationNetwork = false;
            try {
                getCurrencyIso4217Code("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            } catch (Throwable th) {
                AFLogger.INSTANCE.e(AFg1cSDK.PROXY, "Error while stopping remote debugger", th, true, true, true);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0072 A[Catch: all -> 0x006d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0057, B:13:0x0072), top: B:31:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x007e A[Catch: all -> 0x00a1, TRY_ENTER, TryCatch #0 {all -> 0x00a1, blocks: (B:3:0x0001, B:6:0x005f, B:8:0x0065, B:15:0x007e, B:17:0x0084, B:19:0x008d, B:23:0x0092, B:25:0x0098), top: B:30:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0084 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:3:0x0001, B:6:0x005f, B:8:0x0065, B:15:0x007e, B:17:0x0084, B:19:0x008d, B:23:0x0092, B:25:0x0098), top: B:30:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    private synchronized void getMediationNetwork(String str, String str2, String str3) {
        int i2;
        try {
            Map<String, Object> map = this.AFAdRevenueData;
            Object[] objArr = new Object[1];
            a(428417108 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (45453 - TextUtils.indexOf((CharSequence) "", '0', 0)), "嗊褠踙\ue7b1", "ᒸي醼뇗ൎ", "\u0000\u0000\u0000\u0000", objArr);
            map.put(((String) objArr[0]).intern(), Build.BRAND);
            this.AFAdRevenueData.put("model", Build.MODEL);
            this.AFAdRevenueData.put("platform", LoggingConstants.THREE_DS_ANDROID);
            this.AFAdRevenueData.put("platform_version", Build.VERSION.RELEASE);
            if (str != null) {
                equals = (toString + 111) % 128;
                if (str.length() > 0) {
                    this.AFAdRevenueData.put("advertiserId", str);
                }
                if (str2 != null) {
                    i2 = toString + 27;
                    equals = i2 % 128;
                    if (i2 % 2 != 0) {
                        if (str2.length() > 0) {
                            this.AFAdRevenueData.put("imei", str2);
                        }
                    } else {
                        throw null;
                    }
                }
                if (str3 != null && str3.length() > 0) {
                    this.AFAdRevenueData.put("android_id", str3);
                }
            } else {
                if (str2 != null) {
                    i2 = toString + 27;
                    equals = i2 % 128;
                    if (i2 % 2 != 0) {
                        if (str2.length() > 0) {
                            this.AFAdRevenueData.put("imei", str2);
                        }
                    } else {
                        throw null;
                    }
                }
                if (str3 != null) {
                    this.AFAdRevenueData.put("android_id", str3);
                }
            }
            throw th;
        } catch (Throwable unused) {
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getMediationNetwork(String str, String... strArr) {
        getMediationNetwork(new Object[]{this, str, strArr}, 595413115, -595413114, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getCurrencyIso4217Code() {
        int i2 = toString + 23;
        int i3 = i2 % 128;
        equals = i3;
        this.component2 = i2 % 2 == 0;
        int i4 = i3 + 63;
        toString = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        if (aFd1kSDK.component2) {
            int i2 = equals;
            toString = (i2 + 49) % 128;
            if (aFd1kSDK.getMonetizationNetwork || aFd1kSDK.component4) {
                int i3 = i2 + 57;
                toString = i3 % 128;
                if (i3 % 2 == 0) {
                    return Boolean.TRUE;
                }
                throw null;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: all -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x000b, B:17:0x0034, B:26:0x005b), top: B:41:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x0001, B:7:0x0017, B:12:0x0028, B:10:0x0022, B:19:0x0040, B:24:0x0051, B:22:0x004b, B:28:0x0067, B:33:0x0078, B:31:0x0072), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x0001, B:7:0x0017, B:12:0x0028, B:10:0x0022, B:19:0x0040, B:24:0x0051, B:22:0x004b, B:28:0x0067, B:33:0x0078, B:31:0x0072), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x0001, B:7:0x0017, B:12:0x0028, B:10:0x0022, B:19:0x0040, B:24:0x0051, B:22:0x004b, B:28:0x0067, B:33:0x0078, B:31:0x0072), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[Catch: all -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x000b, B:17:0x0034, B:26:0x005b), top: B:41:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067 A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x0001, B:7:0x0017, B:12:0x0028, B:10:0x0022, B:19:0x0040, B:24:0x0051, B:22:0x004b, B:28:0x0067, B:33:0x0078, B:31:0x0072), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x0001, B:7:0x0017, B:12:0x0028, B:10:0x0022, B:19:0x0040, B:24:0x0051, B:22:0x004b, B:28:0x0067, B:33:0x0078, B:31:0x0072), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x0001, B:7:0x0017, B:12:0x0028, B:10:0x0022, B:19:0x0040, B:24:0x0051, B:22:0x004b, B:28:0x0067, B:33:0x0078, B:31:0x0072), top: B:43:0x0001 }] */
    private synchronized void getCurrencyIso4217Code(String str, String str2, String str3, String str4) {
        int i2;
        int i3;
        try {
            this.AFAdRevenueData.put("sdk_version", str);
            if (str2 != null) {
                int i4 = toString + 61;
                equals = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 47 / 0;
                    if (str2.length() > 0) {
                        this.AFAdRevenueData.put("devkey", str2);
                    }
                } else if (str2.length() > 0) {
                    this.AFAdRevenueData.put("devkey", str2);
                }
                if (str3 != null) {
                    i3 = toString + 19;
                    equals = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i6 = 74 / 0;
                        if (str3.length() > 0) {
                            this.AFAdRevenueData.put("originalAppsFlyerId", str3);
                        }
                    } else if (str3.length() > 0) {
                        this.AFAdRevenueData.put("originalAppsFlyerId", str3);
                    }
                }
                if (str4 != null) {
                    i2 = toString + 61;
                    equals = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i7 = 79 / 0;
                        if (str4.length() > 0) {
                            this.AFAdRevenueData.put("uid", str4);
                        }
                    } else if (str4.length() > 0) {
                        this.AFAdRevenueData.put("uid", str4);
                    }
                }
            } else {
                if (str3 != null) {
                    i3 = toString + 19;
                    equals = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i8 = 74 / 0;
                        if (str3.length() > 0) {
                            this.AFAdRevenueData.put("originalAppsFlyerId", str3);
                        }
                    } else if (str3.length() > 0) {
                        this.AFAdRevenueData.put("originalAppsFlyerId", str3);
                    }
                }
                if (str4 != null) {
                    i2 = toString + 61;
                    equals = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i9 = 79 / 0;
                        if (str4.length() > 0) {
                            this.AFAdRevenueData.put("uid", str4);
                        }
                    } else if (str4.length() > 0) {
                        this.AFAdRevenueData.put("uid", str4);
                    }
                }
            }
            throw th;
        } catch (Throwable unused) {
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getCurrencyIso4217Code(String str, String str2) {
        int i2 = toString + 17;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            String[] strArr = new String[0];
            strArr[0] = str2;
            getCurrencyIso4217Code("server_request", str, strArr);
        } else {
            getCurrencyIso4217Code("server_request", str, str2);
        }
        int i3 = toString + 101;
        equals = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static boolean getCurrencyIso4217Code(String str) {
        toString = (equals + 65) % 128;
        if (!AFk1ySDK.getCurrencyIso4217Code(str)) {
            new AFd1sSDK();
            return AFd1sSDK.getMediationNetwork(component1(), str);
        }
        int i2 = toString + 97;
        equals = i2 % 128;
        return i2 % 2 != 0;
    }

    private static AFi1xSDK getCurrencyIso4217Code(AFi1wSDK aFi1wSDK) {
        if (aFi1wSDK != null) {
            int i2 = equals + 49;
            int i3 = i2 % 128;
            toString = i3;
            if (i2 % 2 == 0) {
                AFh1cSDK aFh1cSDK = aFi1wSDK.getMonetizationNetwork;
                if (aFh1cSDK != null) {
                    AFi1xSDK aFi1xSDK = aFh1cSDK.AFAdRevenueData;
                    equals = (i3 + 51) % 128;
                    return aFi1xSDK;
                }
            } else {
                AFh1cSDK aFh1cSDK2 = aFi1wSDK.getMonetizationNetwork;
                throw null;
            }
        }
        return null;
    }
}
