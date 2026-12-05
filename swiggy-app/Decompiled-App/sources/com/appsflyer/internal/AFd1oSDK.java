package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFd1oSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    public static String AFAdRevenueData = null;
    private static int areAllFieldsValid = 0;
    private static int component1 = 0;
    private static int component3 = 0;
    private static int copy = 0;
    private static byte[] copydefault = null;
    private static String getRevenue = null;
    private static int hashCode = 1;
    private static short[] toString;
    private final AFj1fSDK component2;
    private final AFe1zSDK component4;
    private final AFc1pSDK getCurrencyIso4217Code;
    private final AppsFlyerProperties getMediationNetwork;
    private final AFd1lSDK getMonetizationNetwork;

    static {
        getMonetizationNetwork();
        AFAdRevenueData = "https://%sgcdsdk.%s/install_data/v5.0/";
        getRevenue = "https://%sonelink.%s/shortlink-sdk/v2";
        int i2 = hashCode + 37;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public AFd1oSDK(AFd1lSDK aFd1lSDK, AFc1pSDK aFc1pSDK, AppsFlyerProperties appsFlyerProperties, AFe1zSDK aFe1zSDK, AFj1fSDK aFj1fSDK) {
        this.getMonetizationNetwork = aFd1lSDK;
        this.getCurrencyIso4217Code = aFc1pSDK;
        this.getMediationNetwork = appsFlyerProperties;
        this.component4 = aFe1zSDK;
        this.component2 = aFj1fSDK;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a0 A[PHI: r7
  0x00a0: PHI (r7v6 int) = (r7v5 int), (r7v52 int) binds: [B:26:0x009e, B:23:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2 A[PHI: r7
  0x00a2: PHI (r7v49 int) = (r7v5 int), (r7v52 int) binds: [B:26:0x009e, B:23:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    private static void a(byte b, short s, int i2, int i3, int i4, Object[] objArr) {
        int i5;
        int i6;
        int i7;
        int length;
        byte[] bArr;
        int i8;
        AFk1lSDK aFk1lSDK = new AFk1lSDK();
        StringBuilder sb = new StringBuilder();
        int i9 = i2 + ((int) (((long) areAllFieldsValid) ^ (-612162971269904352L)));
        boolean z = i9 == -1;
        if (z) {
            int i10 = ($11 + 17) % 128;
            $10 = i10;
            byte[] bArr2 = copydefault;
            if (bArr2 != null) {
                int i11 = i10 + 95;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    length = bArr2.length;
                    bArr = new byte[length];
                    i8 = 1;
                } else {
                    length = bArr2.length;
                    bArr = new byte[length];
                    i8 = 0;
                }
                while (i8 < length) {
                    bArr[i8] = (byte) (((long) bArr2[i8]) ^ (-612162971269904352L));
                    i8++;
                }
                bArr2 = bArr;
            }
            i9 = bArr2 != null ? (byte) (((byte) (((long) copydefault[((int) (((long) component1) ^ (-612162971269904352L))) + i3]) ^ (-612162971269904352L))) + ((int) (((long) areAllFieldsValid) ^ (-612162971269904352L)))) : (short) (((short) (((long) toString[((int) (((long) component1) ^ (-612162971269904352L))) + i3]) ^ (-612162971269904352L))) + ((int) (((long) areAllFieldsValid) ^ (-612162971269904352L))));
        }
        if (i9 > 0) {
            int i12 = $11 + 55;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                i5 = ((i3 - i9) >> 5) << ((int) (((long) component1) & (-612162971269904352L)));
                if (z) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
            } else {
                i5 = ((i3 + i9) - 2) + ((int) (((long) component1) ^ (-612162971269904352L)));
                if (z) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
            }
            aFk1lSDK.getCurrencyIso4217Code = i5 + i6;
            char c2 = (char) (i4 + ((int) (((long) component3) ^ (-612162971269904352L))));
            aFk1lSDK.getMediationNetwork = c2;
            sb.append(c2);
            aFk1lSDK.AFAdRevenueData = aFk1lSDK.getMediationNetwork;
            byte[] bArr3 = copydefault;
            if (bArr3 != null) {
                int length2 = bArr3.length;
                byte[] bArr4 = new byte[length2];
                for (int i13 = 0; i13 < length2; i13++) {
                    bArr4[i13] = (byte) (((long) bArr3[i13]) ^ (-612162971269904352L));
                }
                bArr3 = bArr4;
            }
            boolean z2 = bArr3 != null;
            aFk1lSDK.getRevenue = 1;
            while (aFk1lSDK.getRevenue < i9) {
                if (z2) {
                    int i14 = $11 + 125;
                    $10 = i14 % 128;
                    int i15 = i14 % 2;
                    int i16 = aFk1lSDK.getCurrencyIso4217Code;
                    if (i15 != 0) {
                        byte[] bArr5 = copydefault;
                        aFk1lSDK.getCurrencyIso4217Code = i16;
                        i7 = aFk1lSDK.AFAdRevenueData % (((byte) (((byte) (((long) bArr5[i16]) - (-612162971269904352L))) % s)) ^ b);
                    } else {
                        byte[] bArr6 = copydefault;
                        aFk1lSDK.getCurrencyIso4217Code = i16 - 1;
                        i7 = aFk1lSDK.AFAdRevenueData + (((byte) (((byte) (((long) bArr6[i16]) ^ (-612162971269904352L))) + s)) ^ b);
                    }
                    aFk1lSDK.getMediationNetwork = (char) i7;
                } else {
                    short[] sArr = toString;
                    int i17 = aFk1lSDK.getCurrencyIso4217Code;
                    aFk1lSDK.getCurrencyIso4217Code = i17 - 1;
                    aFk1lSDK.getMediationNetwork = (char) (aFk1lSDK.AFAdRevenueData + (((short) (((short) (((long) sArr[i17]) ^ (-612162971269904352L))) + s)) ^ b));
                }
                sb.append(aFk1lSDK.getMediationNetwork);
                aFk1lSDK.AFAdRevenueData = aFk1lSDK.getMediationNetwork;
                aFk1lSDK.getRevenue++;
            }
        }
        objArr[0] = sb.toString();
    }

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i2, int i3, int i4) {
        String str;
        String str2;
        int i5 = ~i2;
        int i6 = ((~(i5 | i3 | i4)) * 521) + (i3 * 522) + (i2 * (-520));
        int i7 = ~(i2 | (~i3));
        int i8 = ((i7 | (~(i3 | (~i4) | i5))) * 521) + (i7 * (-1042)) + i6;
        if (i8 == 1) {
            AFd1oSDK aFd1oSDK = (AFd1oSDK) objArr[0];
            AFh1mSDK aFh1mSDK = (AFh1mSDK) objArr[1];
            AFd1nSDK revenue = aFd1oSDK.getRevenue(new AFd1cSDK(aFh1mSDK.component1, aFh1mSDK.AFAdRevenueData(), APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, true), new AFd1eSDK());
            hashCode = (copy + 67) % 128;
            return revenue;
        }
        String str3 = "";
        if (i8 != 2) {
            AFd1oSDK aFd1oSDK2 = (AFd1oSDK) objArr[0];
            HashMap mapP = androidx.compose.ui.unit.a.p("build_number", "6.17.0");
            mapP.put("counter", Integer.valueOf(aFd1oSDK2.getCurrencyIso4217Code.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0)));
            mapP.put("model", Build.MODEL);
            Object[] objArr2 = new Object[1];
            a((byte) (83 - MotionEvent.axisFromString("")), (short) (Gravity.getAbsoluteGravity(0, 0) + 43), (-88) - ((Process.getThreadPriority(0) + 20) >> 6), MotionEvent.axisFromString("") + 2017627781, KeyEvent.keyCodeFromString("") + 1432018452, objArr2);
            mapP.put(((String) objArr2[0]).intern(), Build.BRAND);
            mapP.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
            Context context = aFd1oSDK2.getCurrencyIso4217Code.getRevenue.getMonetizationNetwork;
            mapP.put("app_version_name", AFj1iSDK.getMediationNetwork(context, context.getPackageName()));
            mapP.put("app_id", aFd1oSDK2.getCurrencyIso4217Code.getRevenue.getMonetizationNetwork.getPackageName());
            mapP.put("platformextension", new AFa1vSDK().getMonetizationNetwork());
            hashCode = (copy + 93) % 128;
            return mapP;
        }
        AFd1oSDK aFd1oSDK3 = (AFd1oSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[2]).booleanValue();
        String str4 = (String) objArr[3];
        ((Number) objArr[4]).intValue();
        AFe1zSDK aFe1zSDK = aFd1oSDK3.component4;
        str4.getClass();
        if (zBooleanValue) {
            str = AFe1zSDK.getRevenue;
        } else {
            str = AFe1zSDK.getMediationNetwork;
            copy = (hashCode + 47) % 128;
        }
        if (zBooleanValue2) {
            hashCode = (copy + 115) % 128;
            str2 = "stg";
        } else {
            str2 = "";
        }
        if (AFe1zSDK.AFAdRevenueData()) {
            str3 = (String) aFe1zSDK.getMonetizationNetwork.getF87262a();
        } else {
            copy = (hashCode + 33) % 128;
        }
        AFd1cSDK aFd1cSDK = new AFd1cSDK(String.format(str, Arrays.copyOf(new Object[]{str3, str2, aFe1zSDK.getMediationNetwork(), str4}, 4)), APIConstants.HTTP_REQUEST_TYPE_GET);
        aFd1cSDK.component4 = 1500;
        return aFd1oSDK3.getRevenue(aFd1cSDK, new AFd1bSDK());
    }

    private Map<String, Object> getMediationNetwork() {
        return (Map) getCurrencyIso4217Code(new Object[]{this}, -1717475171, 1717475171, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007b  */
    public final AFd1nSDK<String> AFAdRevenueData(Map<String, Object> map, String str, String str2) {
        String strAFAdRevenueData;
        try {
            Object[] objArr = {map, str};
            Map map2 = AFa1kSDK.f14941i;
            Object method = map2.get(317123644);
            if (method == null) {
                method = ((Class) AFa1kSDK.getCurrencyIso4217Code((ViewConfiguration.getLongPressTimeout() >> 16) + 196, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 38 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).getMethod("getMediationNetwork", Map.class, String.class);
                map2.put(317123644, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            int i2 = hashCode;
            copy = (i2 + 95) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            if (str2 != null) {
                int i3 = i2 + 119;
                copy = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 83 / 0;
                    if (str2.length() != 0) {
                        hashCode = (copy + 75) % 128;
                        if (androidx.compose.ui.unit.a.C("4.?(\\d+)?.?(\\d+)", str2) && !androidx.compose.ui.unit.a.C("3.?(\\d+)?.?(\\d+)", str2)) {
                            strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%sars.%s/api/v2/android/validate_subscription_v2?app_id=");
                        }
                    }
                } else if (str2.length() != 0) {
                    hashCode = (copy + 75) % 128;
                    if (androidx.compose.ui.unit.a.C("4.?(\\d+)?.?(\\d+)", str2)) {
                    }
                }
                strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
            } else {
                strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
            }
            AFd1nSDK<String> revenue = getRevenue(new AFd1cSDK(aFj1fSDK.getRevenue(aFj1fSDK.getCurrencyIso4217Code(strAFAdRevenueData), false), bArr, APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, true), new AFd1eSDK());
            int i5 = hashCode + 33;
            copy = i5 % 128;
            if (i5 % 2 == 0) {
                return revenue;
            }
            throw null;
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    public final AFd1nSDK<String> getMonetizationNetwork(@NonNull String str, @NonNull Map<String, String> map, String str2, @NonNull UUID uuid, @NonNull String str3) {
        String string = uuid.toString();
        HashMap mapS = com.airbnb.lottie.compose.a.s("ttl", "-1", "uuid", string);
        mapS.put("data", map);
        mapS.put("meta", (Map) getCurrencyIso4217Code(new Object[]{this}, -1717475171, 1717475171, System.identityHashCode(this)));
        if (str2 != null) {
            int i2 = hashCode + 81;
            copy = i2 % 128;
            if (i2 % 2 != 0) {
                mapS.put("brand_domain", str2);
                int i3 = 19 / 0;
            } else {
                mapS.put("brand_domain", str2);
            }
            hashCode = (copy + 1) % 128;
        }
        JSONObject currencyIso4217Code = AFg1lSDK.getCurrencyIso4217Code(mapS);
        String string2 = currencyIso4217Code == null ? currencyIso4217Code.toString() : JSONObjectInstrumentation.toString(currencyIso4217Code);
        HashMap map2 = new HashMap();
        Object[] objArr = new Object[1];
        a((byte) (88 - TextUtils.indexOf("", "", 0)), (short) (((Process.getThreadPriority(0) + 20) >> 6) + 22), (AudioTrack.getMinVolume() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) - 88, Color.rgb(0, 0, 0) + 2034404984, 1432018419 - (ViewConfiguration.getScrollBarSize() >> 8), objArr);
        map2.put(((String) objArr[0]).intern(), getMonetizationNetwork(str3, string, APIConstants.HTTP_REQUEST_TYPE_POST, string2));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(getRevenue, AppsFlyerLib.getInstance().getHostPrefix(), AFa1tSDK.getCurrencyIso4217Code().getHostName()));
        sb.append(RemoteSettings.FORWARD_SLASH_STRING);
        sb.append(str);
        AFd1nSDK<String> revenue = getRevenue(new AFd1cSDK(sb.toString(), string2.getBytes(Charset.defaultCharset()), APIConstants.HTTP_REQUEST_TYPE_POST, map2, false), new AFd1eSDK(), true);
        int i4 = hashCode + 67;
        copy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return revenue;
    }

    public final AFd1nSDK<Map<String, String>> getRevenue(@NonNull String str, @NonNull String str2, @NonNull UUID uuid, @NonNull String str3) {
        String string = uuid.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(getRevenue, AppsFlyerLib.getInstance().getHostPrefix(), ((AFa1tSDK) AFa1tSDK.getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).getHostName()));
        sb.append(RemoteSettings.FORWARD_SLASH_STRING);
        sb.append(str);
        sb.append("?id=");
        sb.append(str2);
        String string2 = sb.toString();
        Map map = (Map) getCurrencyIso4217Code(new Object[]{this}, -1717475171, 1717475171, System.identityHashCode(this));
        String strValueOf = String.valueOf(map.get("build_number"));
        HashMap map2 = new HashMap();
        map2.put("Af-UUID", uuid.toString());
        map2.put("Af-Meta-Sdk-Ver", strValueOf);
        map2.put("Af-Meta-Counter", String.valueOf(map.get("counter")));
        map2.put("Af-Meta-Model", String.valueOf(map.get("model")));
        map2.put("Af-Meta-Platform", String.valueOf(map.get("platformextension")));
        map2.put("Af-Meta-System-Version", String.valueOf(map.get("sdk")));
        Object[] objArr = new Object[1];
        a((byte) (88 - Color.green(0)), (short) (22 - (TypedValue.complexToFloat(0) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1))), (-88) - Gravity.getAbsoluteGravity(0, 0), Drawable.resolveOpacity(0, 0) + 2017627768, 1432018418 - ImageFormat.getBitsPerPixel(0), objArr);
        map2.put(((String) objArr[0]).intern(), getMonetizationNetwork(str3, string, APIConstants.HTTP_REQUEST_TYPE_GET, string, str, str2, strValueOf));
        AFd1nSDK<Map<String, String>> revenue = getRevenue(new AFd1cSDK(string2, null, APIConstants.HTTP_REQUEST_TYPE_GET, map2, false), new AFd1dSDK());
        hashCode = (copy + 5) % 128;
        return revenue;
    }

    public final AFd1nSDK<String> getMediationNetwork(AFh1mSDK aFh1mSDK) {
        return (AFd1nSDK) getCurrencyIso4217Code(new Object[]{this, aFh1mSDK}, -44698683, 44698684, System.identityHashCode(this));
    }

    @NonNull
    public final AFd1nSDK<AFa1mSDK> AFAdRevenueData(AFa1pSDK aFa1pSDK) {
        JSONObject currencyIso4217Code = AFg1lSDK.getCurrencyIso4217Code(aFa1pSDK.AFAdRevenueData);
        AFd1nSDK<AFa1mSDK> revenue = getRevenue(new AFd1cSDK(aFa1pSDK.component1, (currencyIso4217Code == null ? currencyIso4217Code.toString() : JSONObjectInstrumentation.toString(currencyIso4217Code)).getBytes(Charset.defaultCharset()), APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, aFa1pSDK.getMonetizationNetwork()), new AFa1rSDK());
        int i2 = hashCode + 91;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 24 / 0;
        }
        return revenue;
    }

    public final AFd1nSDK<String> getMonetizationNetwork(Map<String, Object> map, String str) {
        hashCode = (copy + 117) % 128;
        try {
            Object[] objArr = {map, str};
            Map map2 = AFa1kSDK.f14941i;
            Object method = map2.get(317123644);
            if (method == null) {
                method = ((Class) AFa1kSDK.getCurrencyIso4217Code(Gravity.getAbsoluteGravity(0, 0) + 196, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 37 - TextUtils.getOffsetAfter("", 0))).getMethod("getMediationNetwork", Map.class, String.class);
                map2.put(317123644, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            hashCode = (copy + 69) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            return getRevenue(new AFd1cSDK(aFj1fSDK.getCurrencyIso4217Code(aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%svalidate-and-log.%s/api/v1.0/android/validateAndLog?app_id=")), bArr, APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, true), new AFd1eSDK());
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    private static String getMonetizationNetwork(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String strJoin = TextUtils.join("\u2063", (String[]) arrayList.toArray(new String[0]));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append("v2");
        String revenue = AFj1cSDK.getRevenue(strJoin, sb.toString());
        int i2 = hashCode + 41;
        copy = i2 % 128;
        if (i2 % 2 == 0) {
            return revenue;
        }
        throw null;
    }

    public final AFd1nSDK<Map<String, Object>> getRevenue(String str, String str2) {
        AFd1nSDK<Map<String, Object>> revenue = getRevenue(AFd1fSDK.getMonetizationNetwork(this.getCurrencyIso4217Code.getRevenue.getMonetizationNetwork.getPackageName(), AFb1iSDK.getRevenue(this.getCurrencyIso4217Code.getMonetizationNetwork), str, str2), new AFd1iSDK());
        copy = (hashCode + 79) % 128;
        return revenue;
    }

    public static void getMonetizationNetwork() {
        component1 = -411944536;
        areAllFieldsValid = 1624197239;
        component3 = -898995602;
        copydefault = new byte[]{-107, -75, -81, 99, 21, -75, 105, -80, 24, 72, -87, 71, -114, 87, 14, -80, 57};
    }

    public final AFd1nSDK<String> getRevenue(@NonNull String str) {
        AFd1cSDK aFd1cSDK = new AFd1cSDK(str, null, APIConstants.HTTP_REQUEST_TYPE_GET, Collections.EMPTY_MAP, false);
        aFd1cSDK.component4 = 10000;
        aFd1cSDK.getCurrencyIso4217Code = false;
        AFd1nSDK<String> revenue = getRevenue(aFd1cSDK, new AFd1eSDK());
        int i2 = hashCode + 19;
        copy = i2 % 128;
        if (i2 % 2 == 0) {
            return revenue;
        }
        throw null;
    }

    public final AFd1mSDK getRevenue(Map<String, Object> map, String str) {
        copy = (hashCode + 65) % 128;
        try {
            try {
                Object[] objArr = {map, str};
                Map map2 = AFa1kSDK.f14941i;
                Object method = map2.get(317123644);
                if (method == null) {
                    method = ((Class) AFa1kSDK.getCurrencyIso4217Code(197 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), TextUtils.lastIndexOf("", '0', 0, 0) + 38)).getMethod("getMediationNetwork", Map.class, String.class);
                    map2.put(317123644, method);
                }
                byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
                if (bArr == null) {
                    AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: failed to create bytes.", new IllegalArgumentException("Failed to create bytes from proxyData, bytes are null"), false, false);
                    return null;
                }
                copy = (hashCode + 19) % 128;
                return new AFd1mSDK(this.getCurrencyIso4217Code, bArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: reflection init failed.", th2, false, false);
            return null;
        }
    }

    private <T> AFd1nSDK<T> getRevenue(AFd1cSDK aFd1cSDK, AFe1ySDK<T> aFe1ySDK) {
        AFd1nSDK<T> revenue;
        int i2 = hashCode + 69;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            revenue = getRevenue(aFd1cSDK, aFe1ySDK, getRevenue());
            int i3 = 32 / 0;
        } else {
            revenue = getRevenue(aFd1cSDK, aFe1ySDK, getRevenue());
        }
        int i4 = hashCode + 71;
        copy = i4 % 128;
        if (i4 % 2 == 0) {
            return revenue;
        }
        throw null;
    }

    private boolean getRevenue() {
        if (this.getMediationNetwork.getBoolean(AppsFlyerProperties.HTTP_CACHE, true)) {
            return false;
        }
        int i2 = copy;
        int i3 = i2 + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
        hashCode = i3 % 128;
        boolean z = i3 % 2 != 0;
        hashCode = (i2 + 79) % 128;
        return z;
    }

    private <T> AFd1nSDK<T> getRevenue(AFd1cSDK aFd1cSDK, AFe1ySDK<T> aFe1ySDK, boolean z) {
        aFd1cSDK.getMediationNetwork = z;
        AFd1lSDK aFd1lSDK = this.getMonetizationNetwork;
        AFd1nSDK<T> aFd1nSDK = new AFd1nSDK<>(aFd1cSDK, aFd1lSDK.getRevenue, aFd1lSDK.getMonetizationNetwork, aFe1ySDK);
        copy = (hashCode + 109) % 128;
        return aFd1nSDK;
    }

    @NonNull
    public final AFd1nSDK<AFi1wSDK> getRevenue(boolean z, boolean z2, @NonNull String str, int i2) {
        return (AFd1nSDK) getCurrencyIso4217Code(new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), str, Integer.valueOf(i2)}, 662152322, -662152320, i2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0082  */
    public final AFd1nSDK<String> getCurrencyIso4217Code(Map<String, Object> map, String str, String str2) {
        String strAFAdRevenueData;
        try {
            Object[] objArr = {map, str};
            Map map2 = AFa1kSDK.f14941i;
            Object method = map2.get(317123644);
            if (method == null) {
                method = ((Class) AFa1kSDK.getCurrencyIso4217Code(196 - View.combineMeasuredStates(0, 0), (char) View.resolveSize(0, 0), 36 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).getMethod("getMediationNetwork", Map.class, String.class);
                map2.put(317123644, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            int i2 = hashCode;
            copy = (i2 + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            if (str2 != null) {
                copy = (i2 + 3) % 128;
                if (str2.length() != 0 && !androidx.compose.ui.unit.a.C("4.?(\\d+)?.?(\\d+)", str2) && !androidx.compose.ui.unit.a.C("3.?(\\d+)?.?(\\d+)", str2)) {
                    strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%sviap.%s/api/v1/android/validate_purchase_v2?app_id=");
                } else {
                    copy = (hashCode + 75) % 128;
                    strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%sviap.%s/api/v1/android/validate_purchase?app_id=");
                }
            } else {
                copy = (hashCode + 75) % 128;
                strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%sviap.%s/api/v1/android/validate_purchase?app_id=");
            }
            AFd1nSDK<String> revenue = getRevenue(new AFd1cSDK(aFj1fSDK.getRevenue(aFj1fSDK.getCurrencyIso4217Code(strAFAdRevenueData), false), bArr, APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, true), new AFd1eSDK());
            int i3 = hashCode + 67;
            copy = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 46 / 0;
            }
            return revenue;
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.ENGAGEMENT, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    public final AFd1nSDK<String> getCurrencyIso4217Code(AFh1rSDK aFh1rSDK, String str, AFc1iSDK aFc1iSDK) {
        String strAFAdRevenueData;
        String strAFAdRevenueData2;
        try {
            Object[] objArr = {aFh1rSDK, str, aFc1iSDK};
            Map map = AFa1kSDK.f14941i;
            Object method = map.get(-1609157430);
            if (method == null) {
                method = ((Class) AFa1kSDK.getCurrencyIso4217Code(TextUtils.indexOf("", "", 0, 0) + 196, (char) KeyEvent.normalizeMetaState(0), 37 - TextUtils.indexOf("", "", 0, 0))).getMethod("getMonetizationNetwork", AFh1rSDK.class, String.class, AFc1iSDK.class);
                map.put(-1609157430, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            hashCode = (copy + 13) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            aFh1rSDK.getClass();
            boolean mediationNetwork = aFh1rSDK.getMediationNetwork();
            boolean z = aFh1rSDK instanceof AFh1lSDK;
            boolean z2 = aFh1rSDK instanceof AFh1jSDK;
            boolean z3 = aFh1rSDK instanceof AFh1kSDK;
            boolean z4 = aFh1rSDK instanceof AFi1zSDK;
            boolean z5 = aFh1rSDK instanceof AFh1gSDK;
            boolean z6 = aFh1rSDK instanceof AFg1wSDK;
            if (aFh1rSDK instanceof AFh1eSDK) {
                strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%spia.%s/api/v1.0/pia-android-event?app_id=");
                copy = (hashCode + 21) % 128;
            } else {
                if (z3) {
                    strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.getRevenue);
                } else {
                    int i2 = hashCode + 19;
                    int i3 = i2 % 128;
                    copy = i3;
                    if (i2 % 2 != 0) {
                        throw null;
                    }
                    if (z2) {
                        strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.getRevenue);
                    } else if (z) {
                        int i4 = i3 + 13;
                        hashCode = i4 % 128;
                        if (i4 % 2 != 0) {
                            strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.getCurrencyIso4217Code);
                        } else {
                            aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.getCurrencyIso4217Code);
                            throw null;
                        }
                    } else if (z4) {
                        int i5 = i3 + 7;
                        hashCode = i5 % 128;
                        if (i5 % 2 != 0) {
                            strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.component3);
                        } else {
                            aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.component3);
                            throw null;
                        }
                    } else if (z5) {
                        strAFAdRevenueData2 = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData("https://%ssdk-services.%s/validate-android-signature");
                    } else if (z6) {
                        strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.areAllFieldsValid);
                    } else if (mediationNetwork) {
                        if (aFh1rSDK.component2 < 2) {
                            strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.getMediationNetwork);
                        } else {
                            strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.component1);
                        }
                    } else {
                        strAFAdRevenueData = aFj1fSDK.getMonetizationNetwork.AFAdRevenueData(AFj1fSDK.component2);
                    }
                }
                return getRevenue(new AFd1cSDK(strAFAdRevenueData2, bArr, APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, aFh1rSDK.getMonetizationNetwork()), new AFd1eSDK());
            }
            strAFAdRevenueData2 = aFj1fSDK.getRevenue(AFj1fSDK.AFAdRevenueData(aFj1fSDK.getCurrencyIso4217Code(strAFAdRevenueData), z), z6);
            return getRevenue(new AFd1cSDK(strAFAdRevenueData2, bArr, APIConstants.HTTP_REQUEST_TYPE_POST, Collections.EMPTY_MAP, aFh1rSDK.getMonetizationNetwork()), new AFd1eSDK());
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }
}
