package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1gSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] component1 = {63633, 62277, 61193, 56317, 55253, 50050, 48743, 43590, 42524, 37626, 36515, 31377};
    private static long component3 = -7623911999770266845L;
    private static int copydefault = 0;
    private static int hashCode = 1;
    private long AFAdRevenueData;
    private volatile String component2;
    private volatile String component4;

    @NonNull
    private final AFf1eSDK getCurrencyIso4217Code;
    Map<String, Object> getMediationNetwork;

    @NonNull
    private final AFc1iSDK getRevenue;
    private boolean getMonetizationNetwork = false;
    private volatile boolean areAllFieldsValid = false;

    public AFf1gSDK(@NonNull AFc1iSDK aFc1iSDK, @NonNull AFf1eSDK aFf1eSDK) {
        this.getRevenue = aFc1iSDK;
        this.getCurrencyIso4217Code = aFf1eSDK;
    }

    private static void a(int i2, int i3, char c2, Object[] objArr) {
        int i4;
        AFk1hSDK aFk1hSDK = new AFk1hSDK();
        long[] jArr = new long[i2];
        aFk1hSDK.getMediationNetwork = 0;
        $10 = ($11 + 67) % 128;
        while (true) {
            int i5 = aFk1hSDK.getMediationNetwork;
            if (i5 >= i2) {
                break;
            }
            $11 = ($10 + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
            jArr[i5] = (((long) ((char) (((long) component1[i3 + i5]) ^ (-750476924154939152L)))) ^ (((long) i5) * ((-750476924154939152L) ^ component3))) ^ ((long) c2);
            aFk1hSDK.getMediationNetwork = i5 + 1;
        }
        char[] cArr = new char[i2];
        while (true) {
            aFk1hSDK.getMediationNetwork = 0;
            while (true) {
                i4 = aFk1hSDK.getMediationNetwork;
                if (i4 >= i2) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i6 = $10 + 83;
                $11 = i6 % 128;
                if (i6 % 2 == 0) {
                    break;
                }
                cArr[i4] = (char) jArr[i4];
                aFk1hSDK.getMediationNetwork = i4 + 1;
            }
            cArr[i4] = (char) jArr[i4];
        }
    }

    private boolean component1() {
        copydefault = (hashCode + 71) % 128;
        Map<String, Object> map = this.getMediationNetwork;
        if (map != null && !map.isEmpty()) {
            return true;
        }
        int i2 = hashCode + 117;
        copydefault = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private long component2() {
        int i2 = (copydefault + 59) % 128;
        hashCode = i2;
        long j2 = this.AFAdRevenueData;
        int i3 = i2 + 9;
        copydefault = i3 % 128;
        if (i3 % 2 == 0) {
            return j2;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x007f A[Catch: Exception -> 0x0061, InvocationTargetException -> 0x0063, TRY_LEAVE, TryCatch #2 {InvocationTargetException -> 0x0063, Exception -> 0x0061, blocks: (B:12:0x0045, B:23:0x007f, B:19:0x0065), top: B:45:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        String str;
        AFf1gSDK aFf1gSDK = (AFf1gSDK) objArr[0];
        AFc1qSDK aFc1qSDK = (AFc1qSDK) objArr[1];
        boolean z = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, false);
        String strAFAdRevenueData = aFc1qSDK.AFAdRevenueData("imeiCached", (String) null);
        if (z && AFk1ySDK.getMediationNetwork(aFf1gSDK.component2)) {
            Context context = aFf1gSDK.getRevenue.getMonetizationNetwork;
            if (context == null || !getMonetizationNetwork(context)) {
                str = null;
            } else {
                int i2 = copydefault + 93;
                hashCode = i2 % 128;
                try {
                    if (i2 % 2 == 0) {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        str = (String) telephonyManager.getClass().getMethod("getDeviceId", new Class[1]).invoke(telephonyManager, new Object[1]);
                        if (str == null) {
                            if (strAFAdRevenueData != null) {
                                AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(strAFAdRevenueData)));
                                copydefault = (hashCode + 21) % 128;
                            } else {
                                strAFAdRevenueData = null;
                            }
                            str = strAFAdRevenueData;
                        }
                    } else {
                        TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        str = (String) telephonyManager2.getClass().getMethod("getDeviceId", null).invoke(telephonyManager2, null);
                        if (str == null) {
                            if (strAFAdRevenueData != null) {
                                AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(strAFAdRevenueData)));
                                copydefault = (hashCode + 21) % 128;
                            } else {
                                strAFAdRevenueData = null;
                            }
                            str = strAFAdRevenueData;
                        }
                    }
                } catch (InvocationTargetException e2) {
                    if (strAFAdRevenueData != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(strAFAdRevenueData));
                    } else {
                        strAFAdRevenueData = null;
                    }
                    StringBuilder sb = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
                    sb.append(e2.getMessage());
                    AFLogger.afErrorLog(sb.toString(), e2);
                } catch (Exception e3) {
                    if (strAFAdRevenueData != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(strAFAdRevenueData));
                    } else {
                        strAFAdRevenueData = null;
                    }
                    StringBuilder sb2 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
                    sb2.append(e3.getMessage());
                    AFLogger.afErrorLog(sb2.toString(), e3);
                }
            }
        } else if (aFf1gSDK.component2 != null) {
            str = aFf1gSDK.component2;
        } else {
            str = null;
        }
        if (AFk1ySDK.getMediationNetwork(str)) {
            AFLogger.afInfoLog("IMEI was not collected.");
            return null;
        }
        hashCode = (copydefault + 7) % 128;
        aFc1qSDK.getMediationNetwork("imeiCached", str);
        return str;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFf1gSDK aFf1gSDK = (AFf1gSDK) objArr[0];
        copydefault = (hashCode + 89) % 128;
        aFf1gSDK.getMediationNetwork.put("ttr", Long.valueOf(System.currentTimeMillis() - aFf1gSDK.AFAdRevenueData));
        aFf1gSDK.getMediationNetwork.put("lvl_timestamp", Long.valueOf(aFf1gSDK.component2()));
        int i2 = hashCode + 15;
        copydefault = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public static void getRevenue(Map<String, Object> map, AFc1pSDK aFc1pSDK) {
        int i2 = hashCode + 15;
        copydefault = i2 % 128;
        if (i2 % 2 != 0) {
            AFk1ySDK.getMediationNetwork(aFc1pSDK.getMediationNetwork);
            throw null;
        }
        int i3 = 0;
        if (AFk1ySDK.getMediationNetwork(aFc1pSDK.getMediationNetwork)) {
            String currencyIso4217Code = aFc1pSDK.getCurrencyIso4217Code("com.appsflyer.security.uuid");
            if (AFk1ySDK.getMediationNetwork(currencyIso4217Code)) {
                int i4 = copydefault + 121;
                hashCode = i4 % 128;
                if (i4 % 2 == 0) {
                    AFc1pSDK.getRevenue();
                    throw null;
                }
                currencyIso4217Code = AFc1pSDK.getRevenue();
            }
            aFc1pSDK.getMediationNetwork = currencyIso4217Code.substring(0, 8);
        }
        String str = aFc1pSDK.getMediationNetwork;
        try {
            Object[] objArr = new Object[1];
            a(12 - Color.argb(0, 0, 0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, (char) TextUtils.indexOf("", "", 0), objArr);
            long j2 = Long.parseLong(String.valueOf(map.get(((String) objArr[0]).intern())));
            char[] charArray = str.toCharArray();
            int i5 = ((int) (j2 % 94)) + 33;
            while (i3 < charArray.length) {
                int i6 = copydefault + 61;
                hashCode = i6 % 128;
                if (i6 % 2 == 0) {
                    charArray[i3] = (char) (charArray[i3] ^ i5);
                    i3 += 117;
                } else {
                    charArray[i3] = (char) (charArray[i3] ^ i5);
                    i3++;
                }
            }
            map.put("sbid", new String(charArray));
            int i7 = copydefault + 9;
            hashCode = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
        } catch (Exception e2) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception occurred while generating sbid ", e2);
        }
    }

    public final void AFAdRevenueData(AFc1pSDK aFc1pSDK) {
        this.AFAdRevenueData = System.currentTimeMillis();
        this.getMonetizationNetwork = this.getCurrencyIso4217Code.getMediationNetwork(getMediationNetwork(aFc1pSDK), this.getRevenue.getMonetizationNetwork, new AFf1eSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFf1gSDK.5
            @Override // com.appsflyer.internal.AFf1eSDK.AFa1vSDK
            public final void AFAdRevenueData(@NonNull String str, @NonNull String str2) {
                AFf1gSDK.this.getMediationNetwork = new ConcurrentHashMap();
                AFf1gSDK.this.getMediationNetwork.put("signedData", str);
                AFf1gSDK.this.getMediationNetwork.put("signature", str2);
                AFf1gSDK aFf1gSDK = AFf1gSDK.this;
                AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK}, 2120438481, -2120438480, System.identityHashCode(aFf1gSDK));
                AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
            }

            @Override // com.appsflyer.internal.AFf1eSDK.AFa1vSDK
            public final void AFAdRevenueData(String str, Exception exc) {
                AFf1gSDK.this.getMediationNetwork = new ConcurrentHashMap();
                String message = exc.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                AFf1gSDK aFf1gSDK = AFf1gSDK.this;
                AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK}, 2120438481, -2120438480, System.identityHashCode(aFf1gSDK));
                AFf1gSDK.this.getMediationNetwork.put("error", message);
                AFLogger.afErrorLog(str, exc, true, true, false);
            }
        });
        hashCode = (copydefault + 33) % 128;
    }

    public final void areAllFieldsValid() {
        getCurrencyIso4217Code(new Object[]{this}, 2120438481, -2120438480, System.identityHashCode(this));
    }

    public final Map<String, Object> getMonetizationNetwork(Map<String, Object> map) {
        try {
            try {
                Object[] objArr = {map, this.getRevenue.getMonetizationNetwork};
                Map map2 = AFa1kSDK.f14941i;
                Object declaredConstructor = map2.get(611220697);
                if (declaredConstructor == null) {
                    declaredConstructor = ((Class) AFa1kSDK.getCurrencyIso4217Code((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + ModuleDescriptor.MODULE_VERSION, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 36 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).getDeclaredConstructor(Map.class, Context.class);
                    map2.put(611220697, declaredConstructor);
                }
                Map<String, Object> map3 = (Map) ((Constructor) declaredConstructor).newInstance(objArr);
                int i2 = copydefault + 45;
                hashCode = i2 % 128;
                if (i2 % 2 != 0) {
                    return map3;
                }
                throw null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", th2);
            return new HashMap();
        }
    }

    public final boolean AFAdRevenueData() {
        int i2 = copydefault + 59;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.areAllFieldsValid;
        if (i3 != 0) {
            return z;
        }
        throw null;
    }

    public final Map<String, Object> AFAdRevenueData(Map<String, Object> map) {
        AFc1gSDK aFc1gSDK = new AFc1gSDK(map, this.getRevenue.getMonetizationNetwork);
        int i2 = copydefault + 19;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            return aFc1gSDK;
        }
        throw null;
    }

    public final void AFAdRevenueData(String str) {
        copydefault = (hashCode + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
        this.component4 = str;
        copydefault = (hashCode + 85) % 128;
    }

    public static void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        getCurrencyIso4217Code(new Object[]{aFh1rSDK}, -211782083, 211782085, (int) System.currentTimeMillis());
    }

    public final String getMediationNetwork() {
        int i2 = copydefault + 39;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        String str = this.component4;
        if (i3 != 0) {
            return str;
        }
        throw null;
    }

    public final void getMediationNetwork(boolean z) {
        hashCode = (copydefault + 51) % 128;
        this.areAllFieldsValid = z;
        int i2 = hashCode + 59;
        copydefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
    }

    private long getMediationNetwork(AFc1pSDK aFc1pSDK) {
        StringBuilder sb = new StringBuilder();
        sb.append(AFb1iSDK.getRevenue(aFc1pSDK.getMonetizationNetwork));
        sb.append(component2());
        long mediationNetwork = AFj1cSDK.getMediationNetwork(AFj1cSDK.getCurrencyIso4217Code(sb.toString()));
        hashCode = (copydefault + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
        return mediationNetwork;
    }

    public final void getMediationNetwork(@NonNull String str) {
        int i2 = hashCode + 109;
        copydefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.component2 = str;
            int i3 = 29 / 0;
        } else {
            this.component2 = str;
        }
    }

    public final String getMediationNetwork(AFc1qSDK aFc1qSDK) {
        return (String) getCurrencyIso4217Code(new Object[]{this, aFc1qSDK}, -1198101809, 1198101809, System.identityHashCode(this));
    }

    public final boolean getMonetizationNetwork() {
        int i2 = copydefault;
        hashCode = (i2 + 49) % 128;
        if (this.getMonetizationNetwork) {
            int i3 = i2 + 81;
            hashCode = i3 % 128;
            int i4 = i3 % 2;
            boolean zComponent1 = component1();
            if (i4 == 0) {
                int i5 = 94 / 0;
                if (!zComponent1) {
                    return true;
                }
            } else if (!zComponent1) {
                return true;
            }
        }
        int i6 = hashCode + 113;
        copydefault = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private static boolean getMonetizationNetwork(Context context) {
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i2 = hashCode + 79;
            copydefault = i2 % 128;
            if (i2 % 2 == 0 ? !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) : !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, true)) {
                if (AFa1tSDK.getCurrencyIso4217Code(context)) {
                    return false;
                }
            }
        }
        hashCode = (copydefault + 53) % 128;
        return true;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) throws Throwable {
        try {
            new AFb1sSDK((AFh1rSDK) objArr[0]).afInfoLog();
            copydefault = (hashCode + 3) % 128;
            return null;
        } catch (Exception e2) {
            AFLogger.afErrorLogForExcManagerOnly("native: reflection init failed", e2);
            return null;
        }
    }

    public final String getRevenue() {
        int i2 = hashCode + 43;
        copydefault = i2 % 128;
        int i3 = i2 % 2;
        String str = this.component2;
        if (i3 != 0) {
            throw null;
        }
        copydefault = (hashCode + 69) % 128;
        return str;
    }

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i2, int i3, int i4) {
        int i5 = ~i3;
        int i6 = ~i4;
        int i7 = (((~(i2 | i6)) | (~(i4 | (~i2))) | i5) * 45) + (((~(i3 | i2)) | (~(i5 | i4))) * (-45)) + (((~(i5 | i6)) | i2) * (-90)) + (i3 * 46) + (i2 * 46);
        if (i7 != 1) {
            return i7 != 2 ? getCurrencyIso4217Code(objArr) : getRevenue(objArr);
        }
        return getMediationNetwork(objArr);
    }

    @NonNull
    public final Map<String, Object> getCurrencyIso4217Code() {
        HashMap map = new HashMap();
        if (component1()) {
            int i2 = copydefault + 13;
            hashCode = i2 % 128;
            int i3 = i2 % 2;
            Map<String, Object> map2 = this.getMediationNetwork;
            if (i3 != 0) {
                map.put("lvl", map2);
                return map;
            }
            map.put("lvl", map2);
            throw null;
        }
        if (this.getMonetizationNetwork) {
            this.getMediationNetwork = new HashMap();
            getCurrencyIso4217Code(new Object[]{this}, 2120438481, -2120438480, System.identityHashCode(this));
            this.getMediationNetwork.put("error", "pending LVL response");
            map.put("lvl", this.getMediationNetwork);
            copydefault = (hashCode + 35) % 128;
        }
        return map;
    }
}
