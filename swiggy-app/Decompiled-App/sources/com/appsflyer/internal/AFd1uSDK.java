package com.appsflyer.internal;

import android.os.Build;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFd1uSDK implements AFd1vSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFLogger = 1;
    private static int copydefault;

    @NotNull
    private final Lazy AFAdRevenueData;

    @NotNull
    private final Lazy areAllFieldsValid;

    @NotNull
    private final String component1;
    private AFd1vSDK.AFa1ySDK component2;

    @NotNull
    private final Lazy component3;

    @NotNull
    private final Lazy component4;

    @NotNull
    private final Lazy getCurrencyIso4217Code;

    @NotNull
    private AFc1dSDK getMediationNetwork;

    @NotNull
    private final Lazy getMonetizationNetwork;

    @NotNull
    private final Lazy getRevenue;
    private static char[] hashCode = {8636, 8652, 8639, 8648, 8626};
    private static int equals = -771284898;
    private static boolean toString = true;
    private static boolean copy = true;

    public AFd1uSDK(@NotNull AFc1dSDK aFc1dSDK) {
        aFc1dSDK.getClass();
        this.getMediationNetwork = aFc1dSDK;
        this.AFAdRevenueData = LazyKt.lazy(new Function0<AFf1oSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AFf1oSDK invoke() {
                AFf1oSDK aFf1oSDKComponent1 = AFd1uSDK.getCurrencyIso4217Code(AFd1uSDK.this).component1();
                aFf1oSDKComponent1.getClass();
                return aFf1oSDKComponent1;
            }
        });
        this.getMonetizationNetwork = LazyKt.lazy(new Function0<AFc1pSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AFc1pSDK invoke() {
                AFc1pSDK revenue = AFd1uSDK.getCurrencyIso4217Code(AFd1uSDK.this).getRevenue();
                revenue.getClass();
                return revenue;
            }
        });
        this.getRevenue = LazyKt.lazy(new Function0<AFc1qSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AFc1qSDK invoke() {
                AFc1qSDK aFc1qSDKComponent2 = AFd1uSDK.getCurrencyIso4217Code(AFd1uSDK.this).component2();
                aFc1qSDKComponent2.getClass();
                return aFc1qSDKComponent2;
            }
        });
        this.getCurrencyIso4217Code = LazyKt.lazy(new Function0<AFf1gSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
            public final AFf1gSDK invoke() {
                AFf1gSDK aFf1gSDKRegisterClient = AFd1uSDK.getCurrencyIso4217Code(AFd1uSDK.this).registerClient();
                aFf1gSDKRegisterClient.getClass();
                return aFf1gSDKRegisterClient;
            }
        });
        this.areAllFieldsValid = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFd1uSDK.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                ExecutorService monetizationNetwork = AFd1uSDK.getCurrencyIso4217Code(AFd1uSDK.this).getMonetizationNetwork();
                monetizationNetwork.getClass();
                return monetizationNetwork;
            }
        });
        this.component1 = "6.17.0";
        this.component4 = LazyKt.lazy(new Function0<AFc1bSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
            public final AFc1bSDK invoke() {
                AFc1iSDK aFc1iSDKAFInAppEventType = AFd1uSDK.getCurrencyIso4217Code(AFd1uSDK.this).AFInAppEventType();
                aFc1iSDKAFInAppEventType.getClass();
                return new AFc1bSDK(aFc1iSDKAFInAppEventType);
            }
        });
        this.component3 = LazyKt.lazy(new Function0<AFd1ySDK>() { // from class: com.appsflyer.internal.AFd1uSDK.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AFd1ySDK invoke() {
                return new AFd1ySDK(AFd1uSDK.this.getRevenue());
            }
        });
    }

    private final Map<String, String> AFAdRevenueData(AFh1dSDK aFh1dSDK) throws UnsupportedEncodingException {
        Object[] objArr = new Object[1];
        a("\u0085\u0084\u0083\u0082\u0081", null, null, ExpandableListView.getPackedPositionType(0L) + 127, objArr);
        Map<String, String> mapG = p0.g(new Pair(((String) objArr[0]).intern(), Build.BRAND), new Pair("model", Build.MODEL), new Pair("app_id", getMediationNetwork().getRevenue.getMonetizationNetwork.getPackageName()), new Pair("p_ex", new AFa1vSDK().getMonetizationNetwork()), new Pair("api", String.valueOf(Build.VERSION.SDK_INT)), new Pair("sdk", this.component1), new Pair("uid", AFb1iSDK.getRevenue(getMediationNetwork().getMonetizationNetwork)), new Pair("exc_config", aFh1dSDK.getMonetizationNetwork()));
        int i2 = copydefault + 125;
        AFLogger = i2 % 128;
        if (i2 % 2 != 0) {
            return mapG;
        }
        throw null;
    }

    private static void a(String str, int[] iArr, String str2, int i2, Object[] objArr) throws UnsupportedEncodingException {
        int length;
        char[] cArr;
        int i3;
        Object charArray = str2;
        if (str2 != null) {
            $10 = ($11 + 39) % 128;
            charArray = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        AFk1nSDK aFk1nSDK = new AFk1nSDK();
        char[] cArr3 = hashCode;
        if (cArr3 != null) {
            int i4 = $11 + 61;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                length = cArr3.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr3.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                $10 = ($11 + 97) % 128;
                cArr[i3] = (char) (((long) cArr3[i3]) ^ (-5879130172463570806L));
                i3++;
            }
            cArr3 = cArr;
        }
        int i5 = (int) ((-5879130172463570806L) ^ ((long) equals));
        if (copy) {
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
                    $11 = ($10 + 19) % 128;
                    cArr4[i6] = (char) (cArr3[bArr[(i7 - 1) - i6] + i2] - i5);
                    aFk1nSDK.AFAdRevenueData = i6 + 1;
                }
            }
        } else {
            if (toString) {
                int length3 = cArr2.length;
                aFk1nSDK.getMonetizationNetwork = length3;
                char[] cArr5 = new char[length3];
                aFk1nSDK.AFAdRevenueData = 0;
                while (true) {
                    int i8 = aFk1nSDK.AFAdRevenueData;
                    int i9 = aFk1nSDK.getMonetizationNetwork;
                    if (i8 >= i9) {
                        break;
                    }
                    cArr5[i8] = (char) (cArr3[cArr2[(i9 - 1) - i8] - i2] - i5);
                    aFk1nSDK.AFAdRevenueData = i8 + 1;
                }
                String str3 = new String(cArr5);
                int i10 = $11 + 27;
                $10 = i10 % 128;
                if (i10 % 2 == 0) {
                    objArr[0] = str3;
                    return;
                } else {
                    int i11 = 15 / 0;
                    objArr[0] = str3;
                    return;
                }
            }
            int length4 = iArr.length;
            aFk1nSDK.getMonetizationNetwork = length4;
            char[] cArr6 = new char[length4];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i12 = aFk1nSDK.AFAdRevenueData;
                int i13 = aFk1nSDK.getMonetizationNetwork;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i12] = (char) (cArr3[iArr[(i13 - 1) - i12] - i2] - i5);
                    aFk1nSDK.AFAdRevenueData = i12 + 1;
                }
            }
        }
    }

    private final ExecutorService areAllFieldsValid() {
        AFLogger = (copydefault + 47) % 128;
        ExecutorService executorService = (ExecutorService) this.areAllFieldsValid.getF87262a();
        AFLogger = (copydefault + 37) % 128;
        return executorService;
    }

    private final AFh1dSDK component1() {
        return (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
    }

    private final AFc1qSDK component2() {
        int i2 = copydefault + 19;
        AFLogger = i2 % 128;
        int i3 = i2 % 2;
        AFc1qSDK aFc1qSDK = (AFc1qSDK) this.getRevenue.getF87262a();
        if (i3 != 0) {
            return aFc1qSDK;
        }
        throw null;
    }

    @NotNull
    private AFd1xSDK component3() {
        return (AFd1xSDK) getMediationNetwork(new Object[]{this}, -704520981, 704520985, System.identityHashCode(this));
    }

    private final AFf1gSDK component4() {
        int i2 = AFLogger + 17;
        copydefault = i2 % 128;
        int i3 = i2 % 2;
        AFf1gSDK aFf1gSDK = (AFf1gSDK) this.getCurrencyIso4217Code.getF87262a();
        if (i3 != 0) {
            throw null;
        }
        AFLogger = (copydefault + 117) % 128;
        return aFf1gSDK;
    }

    private final synchronized void copy() {
        boolean monetizationNetwork;
        try {
            AFh1dSDK aFh1dSDK = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
            if (aFh1dSDK != null) {
                int i2 = copydefault + 57;
                AFLogger = i2 % 128;
                int i3 = i2 % 2;
                int i4 = aFh1dSDK.AFAdRevenueData;
                if (i3 == 0) {
                    throw null;
                }
                if (i4 == -1) {
                    component2().getMonetizationNetwork("af_send_exc_to_server_window");
                } else if (component2().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L) == -1) {
                    AFLogger = (copydefault + 119) % 128;
                    getRevenue(aFh1dSDK);
                }
                monetizationNetwork = getMonetizationNetwork(aFh1dSDK);
            } else {
                monetizationNetwork = false;
            }
            AFd1vSDK.AFa1ySDK aFa1ySDK = this.component2;
            if (aFa1ySDK == null) {
                copydefault = (AFLogger + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
            } else {
                copydefault = (AFLogger + 73) % 128;
                aFa1ySDK.onConfigurationChanged(monetizationNetwork);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b3 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0104 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0111  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:82:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0194 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c6 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x001f, B:11:0x002b, B:13:0x0036, B:16:0x0054, B:19:0x0072, B:21:0x0083, B:23:0x008a, B:25:0x009c, B:35:0x00b3, B:37:0x00c0, B:39:0x00c8, B:41:0x00cc, B:43:0x00da, B:45:0x00e0, B:47:0x00ec, B:49:0x00f8, B:51:0x0104, B:53:0x0112, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x013e, B:63:0x0141, B:65:0x0147, B:67:0x0157, B:69:0x015b, B:71:0x0161, B:73:0x0171, B:75:0x0175, B:81:0x0184, B:88:0x01e7, B:90:0x01eb, B:92:0x01fb, B:93:0x0207, B:83:0x0194, B:85:0x01ae, B:86:0x01c6, B:78:0x017c, B:60:0x0135, B:33:0x00b0, B:87:0x01d7, B:29:0x00ab), top: B:100:0x0001, inners: #1 }] */
    private final synchronized void copydefault() {
        Integer numValueOf;
        String str;
        String str2;
        kotlin.text.n nVarE;
        int i2;
        MatchGroup matchGroupA;
        int iIntValue;
        MatchGroup matchGroupA2;
        int iIntValue2;
        MatchGroup matchGroupA3;
        int iIntValue3;
        String str3;
        Integer intOrNull;
        int i3;
        String str4;
        Integer intOrNull2;
        String str5;
        try {
            AFh1dSDK aFh1dSDK = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
            if ((aFh1dSDK != null ? aFh1dSDK.getMediationNetwork : -1L) < System.currentTimeMillis() / 1000) {
                int i4 = AFLogger + 47;
                copydefault = i4 % 128;
                if (i4 % 2 != 0) {
                    AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
                    component2().getMonetizationNetwork("af_send_exc_to_server_window");
                    getRevenue().getMonetizationNetwork();
                    return;
                } else {
                    AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
                    component2().getMonetizationNetwork("af_send_exc_to_server_window");
                    getRevenue().getMonetizationNetwork();
                    return;
                }
            }
            AFh1dSDK aFh1dSDK2 = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
            boolean monetizationNetwork = false;
            if (aFh1dSDK2 == null || !getMediationNetwork(aFh1dSDK2)) {
                component2().getMonetizationNetwork("af_send_exc_to_server_window");
                getRevenue().getMonetizationNetwork();
            } else {
                AFh1dSDK aFh1dSDK3 = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
                Pair<Integer, Integer> mediationNetwork = null;
                if (aFh1dSDK3 != null) {
                    int i5 = AFLogger + 111;
                    copydefault = i5 % 128;
                    int i6 = i5 % 2;
                    String str6 = aFh1dSDK3.getRevenue;
                    if (i6 != 0) {
                        int i7 = 76 / 0;
                        if (str6 != null) {
                            nVarE = new Regex("(\\d+).(\\d+).(\\d+).*").e(str6);
                            if (nVarE != null) {
                                matchGroupA = nVarE.f87565c.a(1);
                                if (matchGroupA != null || (str5 = matchGroupA.f87539a) == null) {
                                    iIntValue = 0;
                                } else {
                                    AFLogger = (copydefault + 119) % 128;
                                    Integer intOrNull3 = StringsKt.toIntOrNull(str5);
                                    if (intOrNull3 != null) {
                                        iIntValue = intOrNull3.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                }
                                int i8 = iIntValue * 1000000;
                                matchGroupA2 = nVarE.f87565c.a(2);
                                if (matchGroupA2 != null) {
                                    i3 = copydefault;
                                    AFLogger = (i3 + 95) % 128;
                                    str4 = matchGroupA2.f87539a;
                                    if (str4 != null) {
                                        AFLogger = (i3 + 113) % 128;
                                        intOrNull2 = StringsKt.toIntOrNull(str4);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                            copydefault = (AFLogger + 87) % 128;
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                } else {
                                    iIntValue2 = 0;
                                }
                                int i9 = (iIntValue2 * 1000) + i8;
                                matchGroupA3 = nVarE.f87565c.a(3);
                                if (matchGroupA3 != null || (str3 = matchGroupA3.f87539a) == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) {
                                    AFLogger = (copydefault + 85) % 128;
                                    iIntValue3 = 0;
                                } else {
                                    AFLogger = (copydefault + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
                                    iIntValue3 = intOrNull.intValue();
                                }
                                i2 = i9 + iIntValue3;
                            } else {
                                i2 = -1;
                            }
                            numValueOf = Integer.valueOf(i2);
                        } else {
                            numValueOf = null;
                        }
                    } else if (str6 != null) {
                        nVarE = new Regex("(\\d+).(\\d+).(\\d+).*").e(str6);
                        if (nVarE != null) {
                            matchGroupA = nVarE.f87565c.a(1);
                            if (matchGroupA != null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = 0;
                            }
                            int i10 = iIntValue * 1000000;
                            matchGroupA2 = nVarE.f87565c.a(2);
                            if (matchGroupA2 != null) {
                                i3 = copydefault;
                                AFLogger = (i3 + 95) % 128;
                                str4 = matchGroupA2.f87539a;
                                if (str4 != null) {
                                    AFLogger = (i3 + 113) % 128;
                                    intOrNull2 = StringsKt.toIntOrNull(str4);
                                    if (intOrNull2 != null) {
                                        iIntValue2 = intOrNull2.intValue();
                                        copydefault = (AFLogger + 87) % 128;
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                } else {
                                    iIntValue2 = 0;
                                }
                            } else {
                                iIntValue2 = 0;
                            }
                            int i11 = (iIntValue2 * 1000) + i10;
                            matchGroupA3 = nVarE.f87565c.a(3);
                            if (matchGroupA3 != null) {
                                AFLogger = (copydefault + 85) % 128;
                                iIntValue3 = 0;
                            } else {
                                AFLogger = (copydefault + 85) % 128;
                                iIntValue3 = 0;
                            }
                            i2 = i11 + iIntValue3;
                        } else {
                            i2 = -1;
                        }
                        numValueOf = Integer.valueOf(i2);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                AFh1dSDK aFh1dSDK4 = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
                Pair<Integer, Integer> revenue = (aFh1dSDK4 == null || (str2 = aFh1dSDK4.getRevenue) == null) ? null : AFd1rSDK.getRevenue(str2);
                AFh1dSDK aFh1dSDK5 = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
                if (aFh1dSDK5 != null && (str = aFh1dSDK5.getRevenue) != null) {
                    mediationNetwork = AFd1rSDK.getMediationNetwork(str);
                }
                if (numValueOf != null && numValueOf.intValue() == -1) {
                    if (revenue != null) {
                        getRevenue().AFAdRevenueData(((Number) revenue.f87263a).intValue(), ((Number) revenue.b).intValue());
                    } else if (mediationNetwork != null) {
                        getRevenue().AFAdRevenueData(((Number) mediationNetwork.f87263a).intValue(), ((Number) mediationNetwork.b).intValue());
                    } else {
                        component2().getMonetizationNetwork("af_send_exc_to_server_window");
                        getRevenue().getMonetizationNetwork();
                    }
                } else if (revenue == null) {
                    getRevenue().getRevenue(this.component1);
                } else if (revenue != null) {
                    getRevenue().AFAdRevenueData(((Number) revenue.f87263a).intValue(), ((Number) revenue.b).intValue());
                } else if (mediationNetwork != null) {
                    getRevenue().AFAdRevenueData(((Number) mediationNetwork.f87263a).intValue(), ((Number) mediationNetwork.b).intValue());
                } else {
                    component2().getMonetizationNetwork("af_send_exc_to_server_window");
                    getRevenue().getMonetizationNetwork();
                }
            }
            AFd1vSDK.AFa1ySDK aFa1ySDK = this.component2;
            if (aFa1ySDK != null) {
                AFh1dSDK aFh1dSDK6 = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
                if (aFh1dSDK6 != null) {
                    copydefault = (AFLogger + 71) % 128;
                    monetizationNetwork = getMonetizationNetwork(aFh1dSDK6);
                }
                aFa1ySDK.onConfigurationChanged(monetizationNetwork);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void equals() {
        AFh1dSDK aFh1dSDK;
        int i2 = copydefault + 119;
        AFLogger = i2 % 128;
        if (i2 % 2 == 0) {
            aFh1dSDK = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
            int i3 = 59 / 0;
            if (aFh1dSDK == null) {
                return;
            }
        } else {
            aFh1dSDK = (AFh1dSDK) getMediationNetwork(new Object[]{this}, 855295870, -855295867, System.identityHashCode(this));
            if (aFh1dSDK == null) {
                return;
            }
        }
        if (!getCurrencyIso4217Code(aFh1dSDK)) {
            AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
            return;
        }
        int i4 = AFLogger + 33;
        copydefault = i4 % 128;
        if (i4 % 2 != 0) {
            component4().getMediationNetwork();
            throw null;
        }
        String mediationNetwork = component4().getMediationNetwork();
        if (mediationNetwork != null) {
            String string = JSONObjectInstrumentation.toString(new JSONObject((Map) getMediationNetwork(new Object[]{AFAdRevenueData(aFh1dSDK), getRevenue().getMediationNetwork()}, -1072478634, 1072478634, (int) System.currentTimeMillis())));
            string.getClass();
            getCurrencyIso4217Code(string, mediationNetwork);
        }
    }

    private final boolean getCurrencyIso4217Code(AFh1dSDK aFh1dSDK) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long currencyIso4217Code = component2().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        if (aFh1dSDK.getMediationNetwork < jCurrentTimeMillis / 1000) {
            return false;
        }
        if (currencyIso4217Code != -1) {
            copydefault = (AFLogger + 27) % 128;
            if (currencyIso4217Code >= jCurrentTimeMillis) {
                int iAFAdRevenueData = component2().AFAdRevenueData("af_send_exc_min", -1);
                if (iAFAdRevenueData == -1 || getRevenue().getCurrencyIso4217Code() < iAFAdRevenueData) {
                    return false;
                }
                return getMediationNetwork(aFh1dSDK);
            }
        }
        copydefault = (AFLogger + 13) % 128;
        return false;
    }

    public static Object getMediationNetwork(Object[] objArr, int i2, int i3, int i4) {
        int i5 = (i3 * (-344)) + (i2 * (-344));
        int i6 = ~i2;
        int i7 = ~i3;
        int i8 = i6 | i7;
        int i9 = ((~(i8 | i4)) * 345) + (((~(i2 | i7)) | (~(i6 | (~i4)))) * 345) + (((~i8) | (~(i6 | i4))) * 345) + i5;
        if (i9 == 1) {
            return getCurrencyIso4217Code(objArr);
        }
        if (i9 == 2) {
            return AFAdRevenueData(objArr);
        }
        if (i9 == 3) {
            return getRevenue(objArr);
        }
        if (i9 == 4) {
            AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
            copydefault = (AFLogger + 59) % 128;
            AFd1xSDK aFd1xSDK = (AFd1xSDK) aFd1uSDK.component3.getF87262a();
            AFLogger = (copydefault + 5) % 128;
            return aFd1xSDK;
        }
        Map map = (Map) objArr[0];
        List list = (List) objArr[1];
        int i10 = AFLogger + 43;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            return p0.g(new Pair("deviceInfo", map), new Pair("excs", AFd1tSDK.getCurrencyIso4217Code(list)));
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = new Pair("deviceInfo", map);
        pairArr[0] = new Pair("excs", AFd1tSDK.getCurrencyIso4217Code(list));
        return p0.g(pairArr);
    }

    private final boolean getMonetizationNetwork(AFh1dSDK aFh1dSDK) {
        copydefault = (AFLogger + 67) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long currencyIso4217Code = component2().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        if (aFh1dSDK.getMediationNetwork < jCurrentTimeMillis / 1000) {
            copydefault = (AFLogger + 25) % 128;
            return false;
        }
        if (currencyIso4217Code == -1 || currencyIso4217Code < jCurrentTimeMillis) {
            return false;
        }
        return getMediationNetwork(aFh1dSDK);
    }

    private final void getRevenue(AFh1dSDK aFh1dSDK) {
        int i2;
        AFc1qSDK aFc1qSDKComponent2;
        int i3 = copydefault + 115;
        AFLogger = i3 % 128;
        int i4 = i3 % 2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (i4 == 0) {
            i2 = aFh1dSDK.getCurrencyIso4217Code;
            long jCurrentTimeMillis = System.currentTimeMillis() ^ timeUnit.toMillis(aFh1dSDK.AFAdRevenueData);
            aFc1qSDKComponent2 = component2();
            aFc1qSDKComponent2.getMonetizationNetwork("af_send_exc_to_server_window", jCurrentTimeMillis);
        } else {
            i2 = aFh1dSDK.getCurrencyIso4217Code;
            long millis = timeUnit.toMillis(aFh1dSDK.AFAdRevenueData) + System.currentTimeMillis();
            aFc1qSDKComponent2 = component2();
            aFc1qSDKComponent2.getMonetizationNetwork("af_send_exc_to_server_window", millis);
        }
        aFc1qSDKComponent2.getMediationNetwork("af_send_exc_min", i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(AFd1uSDK aFd1uSDK) {
        AFLogger = (copydefault + 9) % 128;
        aFd1uSDK.getClass();
        aFd1uSDK.copy();
        AFLogger = (copydefault + 51) % 128;
    }

    private final AFf1oSDK getMonetizationNetwork() {
        AFLogger = (copydefault + 99) % 128;
        AFf1oSDK aFf1oSDK = (AFf1oSDK) this.AFAdRevenueData.getF87262a();
        copydefault = (AFLogger + 11) % 128;
        return aFf1oSDK;
    }

    @NotNull
    public final AFc1aSDK getRevenue() {
        int i2 = copydefault + 41;
        AFLogger = i2 % 128;
        int i3 = i2 % 2;
        AFc1aSDK aFc1aSDK = (AFc1aSDK) this.component4.getF87262a();
        if (i3 != 0) {
            return aFc1aSDK;
        }
        throw null;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        AFLogger = (copydefault + 29) % 128;
        AFi1wSDK aFi1wSDK = aFd1uSDK.getMonetizationNetwork().getMediationNetwork.getCurrencyIso4217Code;
        if (aFi1wSDK != null) {
            int i2 = AFLogger + 37;
            copydefault = i2 % 128;
            if (i2 % 2 == 0) {
                AFh1cSDK aFh1cSDK = aFi1wSDK.getMonetizationNetwork;
                if (aFh1cSDK != null) {
                    return aFh1cSDK.getRevenue;
                }
            } else {
                AFh1cSDK aFh1cSDK2 = aFi1wSDK.getMonetizationNetwork;
                throw null;
            }
        }
        return null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        copydefault = (AFLogger + 43) % 128;
        aFd1uSDK.getClass();
        aFd1uSDK.equals();
        int i2 = copydefault + 69;
        AFLogger = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return null;
    }

    private final void getCurrencyIso4217Code(String str, String str2) {
        AFLogger = (copydefault + 53) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        ((AFd1xSDK) getMediationNetwork(new Object[]{this}, -704520981, 704520985, System.identityHashCode(this))).getMediationNetwork(bytes, androidx.compose.ui.unit.a.q("Authorization", AFj1cSDK.getRevenue(str, str2)), 2000);
        int i2 = copydefault + 95;
        AFLogger = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 81 / 0;
        }
    }

    public static final /* synthetic */ AFc1dSDK getCurrencyIso4217Code(AFd1uSDK aFd1uSDK) {
        int i2 = AFLogger + 117;
        int i3 = i2 % 128;
        copydefault = i3;
        int i4 = i2 % 2;
        AFc1dSDK aFc1dSDK = aFd1uSDK.getMediationNetwork;
        if (i4 != 0) {
            throw null;
        }
        AFLogger = (i3 + 47) % 128;
        return aFc1dSDK;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void getCurrencyIso4217Code() {
        getMediationNetwork(new Object[]{this}, 58037992, -58037990, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void AFAdRevenueData() {
        int i2 = copydefault + 61;
        AFLogger = i2 % 128;
        if (i2 % 2 != 0) {
            areAllFieldsValid().execute(new i(this, 0));
            copydefault = (AFLogger + 81) % 128;
        } else {
            areAllFieldsValid().execute(new i(this, 0));
            throw null;
        }
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        int i2 = AFLogger + 79;
        copydefault = i2 % 128;
        int i3 = 1;
        if (i2 % 2 != 0) {
            aFd1uSDK.areAllFieldsValid().execute(new j(aFd1uSDK, i3));
            int i4 = 76 / 0;
        } else {
            aFd1uSDK.areAllFieldsValid().execute(new j(aFd1uSDK, i3));
        }
        int i5 = copydefault + 21;
        AFLogger = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return null;
    }

    private final AFc1pSDK getMediationNetwork() {
        copydefault = (AFLogger + 87) % 128;
        AFc1pSDK aFc1pSDK = (AFc1pSDK) this.getMonetizationNetwork.getF87262a();
        AFLogger = (copydefault + 59) % 128;
        return aFc1pSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1uSDK aFd1uSDK, Throwable th, String str) {
        AFh1dSDK aFh1dSDK;
        int i2 = copydefault + 101;
        AFLogger = i2 % 128;
        if (i2 % 2 == 0) {
            aFd1uSDK.getClass();
            th.getClass();
            str.getClass();
            aFh1dSDK = (AFh1dSDK) getMediationNetwork(new Object[]{aFd1uSDK}, 855295870, -855295867, System.identityHashCode(aFd1uSDK));
            int i3 = 90 / 0;
            if (aFh1dSDK == null) {
                return;
            }
        } else {
            aFd1uSDK.getClass();
            th.getClass();
            str.getClass();
            aFh1dSDK = (AFh1dSDK) getMediationNetwork(new Object[]{aFd1uSDK}, 855295870, -855295867, System.identityHashCode(aFd1uSDK));
            if (aFh1dSDK == null) {
                return;
            }
        }
        if (aFd1uSDK.getMonetizationNetwork(aFh1dSDK)) {
            aFd1uSDK.getRevenue().AFAdRevenueData(th, str);
            AFLogger = (copydefault + 91) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void AFAdRevenueData(AFd1vSDK.AFa1ySDK aFa1ySDK) {
        int i2 = AFLogger + 21;
        copydefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.component2 = aFa1ySDK;
            areAllFieldsValid().execute(new j(this, 0));
        } else {
            this.component2 = aFa1ySDK;
            areAllFieldsValid().execute(new j(this, 0));
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void getMediationNetwork(@NotNull Throwable th, @NotNull String str) {
        copydefault = (AFLogger + 75) % 128;
        th.getClass();
        str.getClass();
        areAllFieldsValid().execute(new androidx.camera.camera2.internal.compat.g(15, this, th, str));
        AFLogger = (copydefault + 53) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFd1uSDK aFd1uSDK) {
        getMediationNetwork(new Object[]{aFd1uSDK}, 801406437, -801406436, (int) System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1uSDK aFd1uSDK) {
        copydefault = (AFLogger + 83) % 128;
        aFd1uSDK.getClass();
        aFd1uSDK.copydefault();
        AFLogger = (copydefault + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
    }

    private final boolean getMediationNetwork(AFh1dSDK aFh1dSDK) {
        new AFd1sSDK();
        String str = this.component1;
        String str2 = aFh1dSDK.getRevenue;
        str2.getClass();
        boolean mediationNetwork = AFd1sSDK.getMediationNetwork(str, str2);
        AFLogger = (copydefault + 79) % 128;
        return mediationNetwork;
    }

    private static Map<String, Object> getMediationNetwork(Map<String, ? extends Object> map, List<AFc1cSDK> list) {
        return (Map) getMediationNetwork(new Object[]{map, list}, -1072478634, 1072478634, (int) System.currentTimeMillis());
    }
}
