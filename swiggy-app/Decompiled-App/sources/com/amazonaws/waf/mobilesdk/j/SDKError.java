package com.amazonaws.waf.mobilesdk.j;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazonaws.waf.mobilesdk.a.e1;
import com.amazonaws.waf.mobilesdk.a.isTokenNullOrEmptyX29582$SDKError;
import com.amazonaws.waf.mobilesdk.publicmodel.WAFToken;
import com.amazonaws.waf.mobilesdk.publicmodel.getValue;
import com.amazonaws.waf.mobilesdk.publicmodel.isTokenNullOrEmpty;
import com.amazonaws.waf.mobilesdk.publicmodel.valueOf;
import com.amazonaws.waf.mobilesdk.publicmodel.values;
import com.amazonaws.waf.mobilesdk.token.WAFConfiguration;
import com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver;
import com.amazonaws.waf.mobilesdk.token.WAFTokenResultCallback;
import com.b.a.getMaxErrorTokenRefreshDelayMSec;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.i;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class SDKError {
    private static int $10 = 0;
    private static int $11 = 1;
    private static final String SDKError;
    private static long WAFConfiguration1 = 0;
    private static final isTokenNullOrEmpty.e1 e1;
    private static int getCookieDomain = 0;
    private static int getDeviceIdProvider = 1;
    private static int getTokenCookiePath = 0;
    private static int maxErrorTokenRefreshDelayMSec = 1;
    private final Object WAFConfiguration;
    private int WAFToken;
    private List<WAFTokenResultCallback> builder;
    private ExecutorService findFromException;
    private volatile WAFTokenRefreshObserver getApplicationIntegrationURL;
    private final Object getApplicationIntegrationURLObject;
    private ScheduledFuture<?> getDomainName;
    private boolean getMaxErrorTokenRefreshDelayMSec;
    private Object getMaxRetryCount;
    private findFromException getMetricName;
    private volatile Runnable getTokenRefreshDelaySec;
    private WAFConfiguration getValue;
    private final AtomicBoolean isBackgroundRefreshEnabled;
    private volatile Timestamp isContinueRetryAfterLimitReached;
    private final AtomicBoolean isSetTokenCookie;
    private Object isTokenNullOrEmpty;
    private Gson toString;
    private Context valueOf;
    private ScheduledExecutorService values;

    /* JADX INFO: renamed from: com.amazonaws.waf.mobilesdk.j.SDKError$SDKError, reason: collision with other inner class name */
    public interface InterfaceC0026SDKError {
        void invoke(WAFTokenRefreshObserver wAFTokenRefreshObserver);
    }

    static {
        valueOf();
        SDKError = "SDKError";
        e1 = isTokenNullOrEmpty.e1.values;
        getTokenCookiePath = (maxErrorTokenRefreshDelayMSec + 83) % 128;
    }

    public SDKError(Context context, WAFConfiguration wAFConfiguration) throws Throwable {
        try {
            Object objFindFromException = e1.findFromException(-766303617);
            this.values = (ScheduledExecutorService) ((Method) (objFindFromException == null ? e1.values((char) ((TypedValue.complexToFloat(0) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 63084), 94 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (KeyEvent.getMaxKeyCode() >> 16) + 43, 907788953, false, "findFromException", new Class[0]) : objFindFromException)).invoke(null, null);
            try {
                Object objFindFromException2 = e1.findFromException(546297107);
                this.findFromException = (ExecutorService) ((Method) (objFindFromException2 == null ? e1.values((char) (63084 - TextUtils.getOffsetBefore("", 0)), Color.rgb(0, 0, 0) + 16777310, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 42, -993577483, false, "values", new Class[0]) : objFindFromException2)).invoke(null, null);
                this.WAFToken = 0;
                this.getMaxErrorTokenRefreshDelayMSec = false;
                this.WAFConfiguration = new Object();
                this.isBackgroundRefreshEnabled = new AtomicBoolean(false);
                this.isSetTokenCookie = new AtomicBoolean(false);
                this.getApplicationIntegrationURLObject = new Object();
                this.isContinueRetryAfterLimitReached = null;
                this.valueOf = context;
                this.getValue = wAFConfiguration;
                this.getMetricName = new findFromException.e1();
                this.builder = new ArrayList();
                try {
                    Object objFindFromException3 = e1.findFromException(-534736465);
                    this.isTokenNullOrEmpty = ((Constructor) (objFindFromException3 == null ? e1.values((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 2538), View.getDefaultSize(0, 0) + 336, 42 - TextUtils.indexOf((CharSequence) "", '0'), 73953609, false, null, new Class[0]) : objFindFromException3)).newInstance(null);
                    this.toString = new GsonBuilder().registerTypeAdapterFactory(new com.amazonaws.waf.mobilesdk.e.e1()).create();
                    try {
                        Object objFindFromException4 = e1.findFromException(-763406295);
                        this.getMaxRetryCount = ((Constructor) (objFindFromException4 == null ? e1.values((char) (32754 - (TypedValue.complexToFloat(0) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1))), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 137, Gravity.getAbsoluteGravity(0, 0) + 54, 909621455, false, null, new Class[0]) : objFindFromException4)).newInstance(null);
                        if (wAFConfiguration.isBackgroundRefreshEnabled()) {
                            values();
                        }
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            } catch (Throwable th3) {
                Throwable cause3 = th3.getCause();
                if (cause3 == null) {
                    throw th3;
                }
                throw cause3;
            }
        } catch (Throwable th4) {
            Throwable cause4 = th4.getCause();
            if (cause4 == null) {
                throw th4;
            }
            throw cause4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void WAFConfiguration() {
        int i2 = getCookieDomain + 81;
        getDeviceIdProvider = i2 % 128;
        int i3 = i2 % 2;
        AtomicBoolean atomicBoolean = this.isBackgroundRefreshEnabled;
        if (i3 != 0 ? !atomicBoolean.compareAndSet(false, true) : !atomicBoolean.compareAndSet(true, true)) {
            getDeviceIdProvider = (getCookieDomain + 97) % 128;
            return;
        }
        try {
            findFromException(e1$17c9c262(this.isTokenNullOrEmpty));
        } finally {
            this.isBackgroundRefreshEnabled.set(false);
        }
    }

    private void WAFToken() {
        long time;
        getCookieDomain = (getDeviceIdProvider + 81) % 128;
        if (this.isContinueRetryAfterLimitReached != null) {
            time = this.isContinueRetryAfterLimitReached.getTime() - System.currentTimeMillis();
            getDeviceIdProvider = (getCookieDomain + 67) % 128;
        } else {
            time = 0;
        }
        e1(time);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x01d4  */
    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        long j2;
        $11 = ($10 + 101) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        getMaxErrorTokenRefreshDelayMSec getmaxerrortokenrefreshdelaymsec = new getMaxErrorTokenRefreshDelayMSec();
        getmaxerrortokenrefreshdelaymsec.findFromException = i2;
        int length = charArray.length;
        long[] jArr = new long[length];
        getmaxerrortokenrefreshdelaymsec.values = 0;
        while (true) {
            int i3 = getmaxerrortokenrefreshdelaymsec.values;
            if (i3 >= charArray.length) {
                break;
            }
            int i4 = $10 + 37;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            Class cls = Integer.TYPE;
            if (i5 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(charArray[i3]), getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                    Object objFindFromException = e1.findFromException(363609800);
                    if (objFindFromException == null) {
                        j2 = 532170259440957357L;
                        objFindFromException = e1.values((char) (49090 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), TextUtils.indexOf((CharSequence) "", '0') + 424, 67 - TextUtils.lastIndexOf("", '0', 0, 0), -236659154, false, "i", new Class[]{cls, Object.class, Object.class});
                    } else {
                        j2 = 532170259440957357L;
                    }
                    jArr[i3] = ((Long) ((Method) objFindFromException).invoke(null, objArr2)).longValue() & (WAFConfiguration1 ^ j2);
                    Object[] objArr3 = {getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                    Object objFindFromException2 = e1.findFromException(301999091);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = e1.values((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 59175), 240 - (ViewConfiguration.getJumpTapTimeout() >> 16), 44 - View.MeasureSpec.getMode(0), -163003627, false, "k", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException2).invoke(null, objArr3);
                } catch (Throwable th) {
                    cause = th.getCause();
                    if (cause != null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr4 = {Integer.valueOf(charArray[i3]), getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                Object objFindFromException3 = e1.findFromException(363609800);
                if (objFindFromException3 == null) {
                    objFindFromException3 = e1.values((char) (49088 - TextUtils.lastIndexOf("", '0', 0, 0)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 424, (ViewConfiguration.getWindowTouchSlop() >> 8) + 68, -236659154, false, "i", new Class[]{cls, Object.class, Object.class});
                }
                jArr[i3] = ((Long) ((Method) objFindFromException3).invoke(null, objArr4)).longValue() ^ (WAFConfiguration1 ^ 532170259440957357L);
                Object[] objArr5 = {getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
                Object objFindFromException4 = e1.findFromException(301999091);
                if (objFindFromException4 == null) {
                    objFindFromException4 = e1.values((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 59176), (ViewConfiguration.getEdgeSlop() >> 16) + 240, 44 - Gravity.getAbsoluteGravity(0, 0), -163003627, false, "k", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException4).invoke(null, objArr5);
            }
            $10 = ($11 + 65) % 128;
            cause = th.getCause();
            if (cause != null) {
                throw th;
            }
            throw cause;
        }
        char[] cArr = new char[length];
        getmaxerrortokenrefreshdelaymsec.values = 0;
        while (true) {
            int i6 = getmaxerrortokenrefreshdelaymsec.values;
            if (i6 >= charArray.length) {
                break;
            }
            cArr[i6] = (char) jArr[i6];
            Object[] objArr6 = {getmaxerrortokenrefreshdelaymsec, getmaxerrortokenrefreshdelaymsec};
            Object objFindFromException5 = e1.findFromException(301999091);
            if (objFindFromException5 == null) {
                objFindFromException5 = e1.values((char) (59176 - (ViewConfiguration.getScrollBarSize() >> 8)), 240 - TextUtils.indexOf("", ""), 43 - Process.getGidForName(""), -163003627, false, "k", new Class[]{Object.class, Object.class});
            }
            ((Method) objFindFromException5).invoke(null, objArr6);
        }
        objArr[0] = new String(cArr);
        int i7 = $10 + 71;
        $11 = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    private void e1(long j2) {
        synchronized (this.getApplicationIntegrationURLObject) {
            try {
                ScheduledFuture<?> scheduledFuture = this.getDomainName;
                if (scheduledFuture != null && !scheduledFuture.isDone()) {
                    long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                    if (delay > 0 && delay <= j2) {
                        if (this.isContinueRetryAfterLimitReached != null) {
                            this.isContinueRetryAfterLimitReached = new Timestamp(System.currentTimeMillis() + delay);
                        }
                        return;
                    }
                    scheduledFuture.cancel(false);
                }
                this.getDomainName = this.values.schedule(this.getTokenRefreshDelaySec, j2, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12991. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private com.amazonaws.waf.mobilesdk.j.findFromException e1$17c9c262(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 1299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.waf.mobilesdk.j.SDKError.e1$17c9c262(java.lang.Object):com.amazonaws.waf.mobilesdk.j.findFromException");
    }

    public static /* synthetic */ Object findFromException(int i2, int i3, int i4, Object[] objArr, int i5, int i6, int i7) {
        int i8 = ~i3;
        int i9 = ~i5;
        int i10 = ~(i8 | i9);
        int i11 = (~((~i7) | i8)) | i10;
        int i12 = (~(i7 | i8)) | i10;
        int i13 = ~(i9 | i3);
        int i14 = ((-1146093568) * i2) + ((-1784676352) * i6) + ((-370147328) * i4) + (23337000 * i13) + (i12 * 23337000) + (i11 * 23337000) + ((-393484327) * i5) + ((i3 * (-393484327)) - 513802240);
        int i15 = ((-1414784667) * i2) + (104229478 * i6) + i3 + i5 + i4;
        int i16 = i15 * i15;
        int i17 = ((-1043988480) * i16) + i14;
        int i18 = i13 * 872;
        int i19 = i4 * 256726089;
        int i20 = i6 * (-1692676330);
        int i21 = i2 * (-87465523);
        int i22 = i16 * 964034560;
        int i23 = i22 + i21 + i20 + i19 + i18 + (i12 * 872) + (i11 * 872) + (i5 * 256725217) + ((i3 * 256725217) - 1927268364);
        switch ((i23 * i23 * (-1055260672)) + i17) {
            case 1:
                return e1(objArr);
            case 2:
                return valueOf(objArr);
            case 3:
                return SDKError(objArr);
            case 4:
                SDKError sDKError = (SDKError) objArr[0];
                if (sDKError.isContinueRetryAfterLimitReached == null) {
                    return Boolean.TRUE;
                }
                if (System.currentTimeMillis() > sDKError.isContinueRetryAfterLimitReached.getTime() + 5000) {
                    getDeviceIdProvider = (getCookieDomain + 109) % 128;
                    return Boolean.TRUE;
                }
                getCookieDomain = (getDeviceIdProvider + 71) % 128;
                return Boolean.FALSE;
            case 5:
                return values(objArr);
            case 6:
                Gson gson = (Gson) objArr[0];
                String str = (String) objArr[1];
                getDeviceIdProvider = (getCookieDomain + 53) % 128;
                WAFToken wAFToken = (WAFToken) (gson == null ? gson.fromJson(str, WAFToken.class) : GsonInstrumentation.fromJson(gson, str, WAFToken.class));
                getDeviceIdProvider = (getCookieDomain + 89) % 128;
                return wAFToken;
            default:
                SDKError sDKError2 = (SDKError) objArr[0];
                int i24 = getCookieDomain;
                getDeviceIdProvider = (i24 + 3) % 128;
                findFromException findfromexception = sDKError2.getMetricName;
                getDeviceIdProvider = (i24 + 23) % 128;
                return findfromexception;
        }
    }

    private static void findFromException$556a3625(Object obj, findFromException findfromexception, int i2) throws Throwable {
        getCookieDomain = (getDeviceIdProvider + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
        try {
            Object[] objArr = {isTokenNullOrEmpty.findFromException.SDKError, Double.valueOf(i2), isTokenNullOrEmpty.SDKError.values};
            Object objFindFromException = e1.findFromException(-892793581);
            if (objFindFromException == null) {
                objFindFromException = e1.values((char) (2538 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 336, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 44, 780266997, false, "SDKError", new Class[]{isTokenNullOrEmpty.findFromException.class, Double.TYPE, isTokenNullOrEmpty.SDKError.class});
            }
            ((Method) objFindFromException).invoke(obj, objArr);
            findfromexception.valueOf$6416a96(obj);
            int i3 = getDeviceIdProvider + 3;
            getCookieDomain = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ values getMetricName() throws Exception {
        getCookieDomain = (getDeviceIdProvider + 89) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = this.getMaxRetryCount;
        try {
            Object[] objArr = {this.getValue.getApplicationIntegrationURLObject()};
            Object objFindFromException = e1.findFromException(620519684);
            if (objFindFromException == null) {
                objFindFromException = e1.values((char) (32754 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 137, 54 - KeyEvent.getDeadChar(0, 0), -1061912094, false, "e1", new Class[]{URL.class});
            }
            String str = (String) ((Method) objFindFromException).invoke(obj, objArr);
            Gson gson = this.toString;
            values valuesVar = (values) (gson == null ? gson.fromJson(str, values.class) : GsonInstrumentation.fromJson(gson, str, values.class));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            Object obj2 = this.isTokenNullOrEmpty;
            Object[] objArr2 = {isTokenNullOrEmpty.findFromException.WAFToken, Double.valueOf(jCurrentTimeMillis2), isTokenNullOrEmpty.SDKError.findFromException};
            Object objFindFromException2 = e1.findFromException(-892793581);
            if (objFindFromException2 == null) {
                objFindFromException2 = e1.values((char) (2538 - ExpandableListView.getPackedPositionType(0L)), 336 - ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 43, 780266997, false, "SDKError", new Class[]{isTokenNullOrEmpty.findFromException.class, Double.TYPE, isTokenNullOrEmpty.SDKError.class});
            }
            ((Method) objFindFromException2).invoke(obj2, objArr2);
            if (valuesVar == null) {
                throw new com.amazonaws.waf.mobilesdk.d.e1("Unable to retrieve get challenge object");
            }
            getDeviceIdProvider = (getCookieDomain + 15) % 128;
            return valuesVar;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private Future<values> getValue() {
        getCookieDomain = (getDeviceIdProvider + 47) % 128;
        Future<values> futureSubmit = this.findFromException.submit(new f(this, 0));
        getDeviceIdProvider = (getCookieDomain + 49) % 128;
        return futureSubmit;
    }

    private boolean isTokenNullOrEmpty() {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        return ((Boolean) findFromException(values.valueOf(), -2095941441, iValueOf2, new Object[]{this}, 2095941445, iValueOf3, iValueOf)).booleanValue();
    }

    public static void valueOf(findFromException findfromexception, List<WAFTokenResultCallback> list) {
        getDeviceIdProvider = (getCookieDomain + 57) % 128;
        if (findfromexception.SDKError()) {
            WAFToken wAFTokenE1 = findfromexception.e1();
            Iterator<WAFTokenResultCallback> it = list.iterator();
            while (it.hasNext()) {
                getCookieDomain = (getDeviceIdProvider + 19) % 128;
                try {
                    it.next().onTokenResult(wAFTokenE1, null);
                } catch (Exception e2) {
                    LogInstrumentation.e(SDKError, "Exception occurred in customer implementation of tokenResultCallback", e2);
                }
            }
            return;
        }
        Iterator<WAFTokenResultCallback> it2 = list.iterator();
        while (it2.hasNext()) {
            getCookieDomain = (getDeviceIdProvider + 43) % 128;
            try {
                it2.next().onTokenResult(null, findfromexception.valueOf());
            } catch (Exception e3) {
                LogInstrumentation.e(SDKError, "Exception occurred in customer implementation of tokenResultCallback", e3);
            }
        }
    }

    private String values(values valuesVar, List<getValue> list, String str, String str2) throws Exception {
        WAFToken wAFTokenE1 = this.getMetricName.e1();
        valueOf valueofSDKError = valuesVar.SDKError();
        Object[] objArr = new Object[1];
        a("\ue780ꇒ欿㒄ﻺ롙䆫", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 18012, objArr);
        String strIntern = ((String) objArr[0]).intern();
        String domainName = this.getValue.getDomainName();
        String value = wAFTokenE1 == null ? null : wAFTokenE1.getValue();
        Object obj = this.isTokenNullOrEmpty;
        try {
            Object objFindFromException = e1.findFromException(-1022169165);
            if (objFindFromException == null) {
                objFindFromException = e1.values((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 2538), 336 - (ViewConfiguration.getLongPressTimeout() >> 16), TextUtils.lastIndexOf("", '0', 0) + 44, 660213589, false, "findFromException", new Class[0]);
            }
            final com.amazonaws.waf.mobilesdk.c.values valuesVar2 = new com.amazonaws.waf.mobilesdk.c.values(valueofSDKError, str2, str, strIntern, domainName, list, value, (List) ((Method) objFindFromException).invoke(obj, null));
            if (valuesVar.values() != e1) {
                Gson gson = this.toString;
                String json = gson == null ? gson.toJson(valuesVar2) : GsonInstrumentation.toJson(gson, valuesVar2);
                Object obj2 = this.getMaxRetryCount;
                Object[] objArr2 = {this.getValue.getApplicationIntegrationURLObject(), json};
                Object objFindFromException2 = e1.findFromException(-1304161928);
                if (objFindFromException2 == null) {
                    objFindFromException2 = e1.values((char) (32754 - ((Process.getThreadPriority(0) + 20) >> 6)), Color.green(0) + 137, 54 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 1443688862, false, "valueOf", new Class[]{URL.class, String.class});
                }
                String str3 = (String) ((Method) objFindFromException2).invoke(obj2, objArr2);
                Object[] objArr3 = {SDKError, JSONObjectInstrumentation.toString(new JSONObject(json), 2)};
                Object objFindFromException3 = e1.findFromException(-628702921);
                if (objFindFromException3 == null) {
                    objFindFromException3 = e1.values((char) (63083 - ImageFormat.getBitsPerPixel(0)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 93, 43 - (Process.myTid() >> 22), 1053696465, false, "SDKError", new Class[]{String.class, String.class});
                }
                ((Method) objFindFromException3).invoke(null, objArr3);
                return str3;
            }
            int iE1 = valuesVar.e1();
            Boolean boolValues = values(this.valueOf);
            if (boolValues != null && !boolValues.booleanValue()) {
                throw new com.amazonaws.waf.mobilesdk.d.SDKError(com.amazonaws.waf.mobilesdk.publicmodel.SDKError.NETWORK_UNAVAILABLE);
            }
            Object objFindFromException4 = e1.findFromException(205555679);
            if (objFindFromException4 == null) {
                objFindFromException4 = e1.values((char) (Process.myTid() >> 22), 379 - (Process.myTid() >> 22), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 44, -402102471, false, null, new Class[0]);
            }
            final Object objNewInstance = ((Constructor) objFindFromException4).newInstance(null);
            Object[] objArr4 = {Integer.valueOf(iE1)};
            Object objFindFromException5 = e1.findFromException(2118738068);
            Class cls = Integer.TYPE;
            if (objFindFromException5 == null) {
                objFindFromException5 = e1.values((char) (64660 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), 41 - View.MeasureSpec.makeMeasureSpec(0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 54, -1711177614, false, "values", new Class[]{cls});
            }
            final int iIntValue = ((Integer) ((Method) objFindFromException5).invoke(null, objArr4)).intValue();
            Object obj3 = this.getMaxRetryCount;
            URL applicationIntegrationURLObject = this.getValue.getApplicationIntegrationURLObject();
            Object objFindFromException6 = e1.findFromException(1137458051);
            if (objFindFromException6 == null) {
                objFindFromException6 = e1.values((char) Color.argb(0, 0, 0, 0), 379 - Color.red(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 43, -1484465307, false, "findFromException", new Class[0]);
            }
            Object[] objArr5 = {applicationIntegrationURLObject, ((Method) objFindFromException6).invoke(objNewInstance, null), 10000, new isTokenNullOrEmptyX29582$SDKError() { // from class: com.amazonaws.waf.mobilesdk.j.d
                @Override // com.amazonaws.waf.mobilesdk.a.isTokenNullOrEmptyX29582$SDKError
                public final void writeTo(OutputStream outputStream) throws Exception {
                    SDKError.values$5d7b0eb2(objNewInstance, iIntValue, valuesVar2, outputStream);
                }
            }};
            Object objFindFromException7 = e1.findFromException(-377000468);
            if (objFindFromException7 == null) {
                objFindFromException7 = e1.values((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 32754), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 137, (KeyEvent.getMaxKeyCode() >> 16) + 54, 231705866, false, "valueOf", new Class[]{URL.class, String.class, cls, isTokenNullOrEmptyX29582$SDKError.class});
            }
            return (String) ((Method) objFindFromException7).invoke(obj3, objArr5);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void values$5d7b0eb2(Object obj, int i2, com.amazonaws.waf.mobilesdk.c.values valuesVar, OutputStream outputStream) throws Exception {
        getDeviceIdProvider = (getCookieDomain + 125) % 128;
        try {
            Object[] objArr = {outputStream, Integer.valueOf(i2), valuesVar};
            Object objFindFromException = e1.findFromException(-1502913993);
            if (objFindFromException == null) {
                objFindFromException = e1.values((char) Color.blue(0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 378, 44 - ExpandableListView.getPackedPositionType(0L), 1109637841, false, "e1", new Class[]{OutputStream.class, Integer.TYPE, com.amazonaws.waf.mobilesdk.c.values.class});
            }
            ((Method) objFindFromException).invoke(obj, objArr);
            int i3 = getCookieDomain + 121;
            getDeviceIdProvider = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public final Runnable SDKError(final WAFTokenResultCallback wAFTokenResultCallback) {
        Runnable runnable;
        synchronized (this.WAFConfiguration) {
            try {
                final int i2 = 0;
                if (this.getMetricName.SDKError()) {
                    runnable = new Runnable(this) { // from class: com.amazonaws.waf.mobilesdk.j.e
                        public final /* synthetic */ SDKError b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            WAFTokenResultCallback wAFTokenResultCallback2 = wAFTokenResultCallback;
                            SDKError sDKError = this.b;
                            switch (i3) {
                                case 0:
                                    sDKError.e1(wAFTokenResultCallback2);
                                    break;
                                default:
                                    sDKError.findFromException(wAFTokenResultCallback2);
                                    break;
                            }
                        }
                    };
                } else {
                    final int i3 = 1;
                    if (this.getMaxErrorTokenRefreshDelayMSec) {
                        runnable = new Runnable(this) { // from class: com.amazonaws.waf.mobilesdk.j.e
                            public final /* synthetic */ SDKError b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                WAFTokenResultCallback wAFTokenResultCallback2 = wAFTokenResultCallback;
                                SDKError sDKError = this.b;
                                switch (i4) {
                                    case 0:
                                        sDKError.e1(wAFTokenResultCallback2);
                                        break;
                                    default:
                                        sDKError.findFromException(wAFTokenResultCallback2);
                                        break;
                                }
                            }
                        };
                    } else {
                        this.builder.add(wAFTokenResultCallback);
                        Runnable runnable2 = this.getTokenRefreshDelaySec;
                        int iValueOf = values.valueOf();
                        int iValueOf2 = values.valueOf();
                        int iValueOf3 = values.valueOf();
                        if (((Boolean) findFromException(values.valueOf(), -2095941441, iValueOf2, new Object[]{this}, 2095941445, iValueOf3, iValueOf)).booleanValue() && runnable2 != null && this.isSetTokenCookie.compareAndSet(false, true)) {
                            try {
                                this.values.execute(new a(i3, this, runnable2));
                            } catch (Exception e2) {
                                this.isSetTokenCookie.set(false);
                                LogInstrumentation.e(SDKError, "Failed to submit eager refresh task", e2);
                            }
                        }
                        runnable = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getValue(long j2, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        getCookieDomain = (getDeviceIdProvider + 109) % 128;
        wAFTokenRefreshObserver.onRefreshStart(j2);
        getDeviceIdProvider = (getCookieDomain + 3) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e1(long j2, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        int i2 = getCookieDomain + 75;
        getDeviceIdProvider = i2 % 128;
        int i3 = i2 % 2;
        wAFTokenRefreshObserver.onChallengeAcquired(j2);
        if (i3 == 0) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e1(long j2, com.amazonaws.waf.mobilesdk.publicmodel.SDKError sDKError, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        int i2 = getDeviceIdProvider + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
        getCookieDomain = i2 % 128;
        int i3 = i2 % 2;
        wAFTokenRefreshObserver.onRefreshFailed(j2, sDKError);
        if (i3 != 0) {
            throw null;
        }
    }

    public final void e1() {
        ScheduledExecutorService scheduledExecutorService = this.values;
        if (scheduledExecutorService != null) {
            int i2 = getDeviceIdProvider + 121;
            getCookieDomain = i2 % 128;
            if (i2 % 2 == 0) {
                scheduledExecutorService.shutdown();
            } else {
                scheduledExecutorService.shutdown();
                throw null;
            }
        }
        ExecutorService executorService = this.findFromException;
        if (executorService != null) {
            getCookieDomain = (getDeviceIdProvider + 49) % 128;
            executorService.shutdown();
            getDeviceIdProvider = (getCookieDomain + 45) % 128;
        }
    }

    private void e1(WAFTokenRefreshObserver wAFTokenRefreshObserver, InterfaceC0026SDKError interfaceC0026SDKError) {
        int i2 = getDeviceIdProvider + 7;
        getCookieDomain = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (wAFTokenRefreshObserver != null) {
            this.findFromException.execute(new a(0, interfaceC0026SDKError, wAFTokenRefreshObserver));
        }
        int i3 = getDeviceIdProvider + 47;
        getCookieDomain = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object e1(Object[] objArr) {
        ArrayList arrayList;
        SDKError sDKError = (SDKError) objArr[0];
        findFromException findfromexception = (findFromException) objArr[1];
        synchronized (sDKError.WAFConfiguration) {
            sDKError.getMetricName = findfromexception;
            arrayList = new ArrayList(sDKError.builder);
            sDKError.builder.clear();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(WAFTokenResultCallback wAFTokenResultCallback) {
        int i2 = getCookieDomain + 65;
        getDeviceIdProvider = i2 % 128;
        int i3 = i2 % 2;
        findFromException findfromexception = this.getMetricName;
        try {
            if (i3 == 0) {
                wAFTokenResultCallback.onTokenResult(findfromexception.e1(), null);
                throw null;
            }
            wAFTokenResultCallback.onTokenResult(findfromexception.e1(), null);
            int i4 = getDeviceIdProvider + 13;
            getCookieDomain = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Exception e2) {
            LogInstrumentation.e(SDKError, "Exception occurred in customer implementation of tokenResultCallback", e2);
        }
    }

    private static WAFToken e1(Gson gson, String str) {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        return (WAFToken) findFromException(values.valueOf(), 522012722, iValueOf2, new Object[]{gson, str}, -522012716, iValueOf3, iValueOf);
    }

    private static /* synthetic */ Object valueOf(Object[] objArr) {
        long jLongValue = ((Number) objArr[0]).longValue();
        WAFTokenRefreshObserver wAFTokenRefreshObserver = (WAFTokenRefreshObserver) objArr[1];
        int i2 = getCookieDomain + 93;
        getDeviceIdProvider = i2 % 128;
        if (i2 % 2 == 0) {
            wAFTokenRefreshObserver.onRefreshFailed(jLongValue, com.amazonaws.waf.mobilesdk.publicmodel.SDKError.NETWORK_UNAVAILABLE);
            throw null;
        }
        wAFTokenRefreshObserver.onRefreshFailed(jLongValue, com.amazonaws.waf.mobilesdk.publicmodel.SDKError.NETWORK_UNAVAILABLE);
        int i3 = getCookieDomain + 121;
        getDeviceIdProvider = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 37 / 0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void valueOf(InterfaceC0026SDKError interfaceC0026SDKError, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        getDeviceIdProvider = (getCookieDomain + 21) % 128;
        try {
            interfaceC0026SDKError.invoke(wAFTokenRefreshObserver);
            getDeviceIdProvider = (getCookieDomain + 33) % 128;
        } catch (Exception e2) {
            LogInstrumentation.e(SDKError, "Exception in observer callback", e2);
        }
    }

    public final void valueOf(String str) {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        findFromException(values.valueOf(), -923948785, iValueOf2, new Object[]{this, str}, 923948788, iValueOf3, iValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void valueOf(long j2, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        Object[] objArr = {Long.valueOf(j2), wAFTokenRefreshObserver};
        int iValueOf = values.valueOf();
        findFromException(values.valueOf(), -1047616231, values.valueOf(), objArr, 1047616233, values.valueOf(), iValueOf);
    }

    public static void valueOf() {
        WAFConfiguration1 = 6238875930177474636L;
    }

    private static /* synthetic */ Object SDKError(Object[] objArr) throws Throwable {
        SDKError sDKError = (SDKError) objArr[0];
        String str = (String) objArr[1];
        long jCurrentTimeMillis = System.currentTimeMillis();
        long tokenRefreshDelaySec = sDKError.getValue.getTokenRefreshDelaySec() * 1000;
        WAFToken wAFToken = new WAFToken(str);
        findFromException.values valuesVarE1 = findFromException.e1(wAFToken, sDKError.getValue);
        sDKError.isContinueRetryAfterLimitReached = new Timestamp(jCurrentTimeMillis + tokenRefreshDelaySec);
        sDKError.SDKError(valuesVarE1);
        if (sDKError.getValue.isSetTokenCookie()) {
            int i2 = getCookieDomain + 55;
            getDeviceIdProvider = i2 % 128;
            if (i2 % 2 != 0) {
                sDKError.findFromException(wAFToken);
            } else {
                sDKError.findFromException(wAFToken);
                throw null;
            }
        }
        return null;
    }

    private boolean SDKError(int i2) {
        if (i2 < this.getValue.getMaxRetryCount()) {
            getCookieDomain = (getDeviceIdProvider + 5) % 128;
            return false;
        }
        int i3 = (getCookieDomain + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
        getDeviceIdProvider = i3;
        getCookieDomain = (i3 + 109) % 128;
        return true;
    }

    private long SDKError(findFromException findfromexception, int i2) {
        getCookieDomain = (getDeviceIdProvider + 111) % 128;
        if (findfromexception.valueOf() == null) {
            int i3 = getDeviceIdProvider + 9;
            getCookieDomain = i3 % 128;
            int i4 = i3 % 2;
            WAFConfiguration wAFConfiguration = this.getValue;
            if (i4 != 0) {
                return wAFConfiguration.getTokenRefreshDelaySec() & 1000;
            }
            return wAFConfiguration.getTokenRefreshDelaySec() * 1000;
        }
        return Math.min(((long) Math.pow(2.0d, i2)) * 100, this.getValue.getMaxErrorTokenRefreshDelayMSec());
    }

    private void SDKError(findFromException findfromexception) {
        synchronized (this.WAFConfiguration) {
            this.getMetricName = findfromexception;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void SDKError(long j2, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        getCookieDomain = (getDeviceIdProvider + 59) % 128;
        wAFTokenRefreshObserver.onRefreshEnd(j2);
        getDeviceIdProvider = (getCookieDomain + 53) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void SDKError(Runnable runnable) {
        int i2 = getCookieDomain + 89;
        getDeviceIdProvider = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                runnable.run();
                this.isSetTokenCookie.set(true);
            } else {
                runnable.run();
                this.isSetTokenCookie.set(false);
            }
        } catch (Throwable th) {
            this.isSetTokenCookie.set(false);
            throw th;
        }
    }

    public final findFromException SDKError() {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        return (findFromException) findFromException(values.valueOf(), 1079202022, iValueOf2, new Object[]{this}, -1079202017, iValueOf3, iValueOf);
    }

    public final void findFromException(WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        int i2 = getDeviceIdProvider + 63;
        getCookieDomain = i2 % 128;
        if (i2 % 2 == 0) {
            this.getApplicationIntegrationURL = wAFTokenRefreshObserver;
        } else {
            this.getApplicationIntegrationURL = wAFTokenRefreshObserver;
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void findFromException(long j2, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        int i2 = getDeviceIdProvider + 7;
        getCookieDomain = i2 % 128;
        int i3 = i2 % 2;
        wAFTokenRefreshObserver.onChallengeVerified(j2);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:10:0x002f, B:12:0x003c, B:13:0x0063, B:15:0x007b, B:17:0x0091, B:18:0x00bb), top: B:26:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x002f A[EXC_TOP_SPLITTER, PHI: r7
  0x002f: PHI (r7v1 long) = (r7v0 long), (r7v4 long) binds: [B:8:0x002c, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private String findFromException(values valuesVar) throws Exception {
        long jCurrentTimeMillis;
        Object objFindFromException;
        int i2 = getDeviceIdProvider + 19;
        getCookieDomain = i2 % 128;
        String str = null;
        if (i2 % 2 != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            int i3 = 73 / 0;
            if (valuesVar.values() != e1) {
                try {
                    Object[] objArr = {valuesVar};
                    objFindFromException = e1.findFromException(1553817452);
                    if (objFindFromException == null) {
                        objFindFromException = e1.values((char) (59176 - ExpandableListView.getPackedPositionGroup(0L)), 240 - (Process.myTid() >> 22), 44 - View.MeasureSpec.getSize(0), -1193951350, false, "e1", new Class[]{values.class});
                    }
                    str = (String) ((Method) objFindFromException).invoke(null, objArr);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (valuesVar.values() != e1) {
                Object[] objArr2 = {valuesVar};
                objFindFromException = e1.findFromException(1553817452);
                if (objFindFromException == null) {
                    objFindFromException = e1.values((char) (59176 - ExpandableListView.getPackedPositionGroup(0L)), 240 - (Process.myTid() >> 22), 44 - View.MeasureSpec.getSize(0), -1193951350, false, "e1", new Class[]{values.class});
                }
                str = (String) ((Method) objFindFromException).invoke(null, objArr2);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Object obj = this.isTokenNullOrEmpty;
        Object[] objArr3 = {isTokenNullOrEmpty.findFromException.getValue, Double.valueOf(jCurrentTimeMillis2), isTokenNullOrEmpty.SDKError.findFromException};
        Object objFindFromException2 = e1.findFromException(-892793581);
        if (objFindFromException2 == null) {
            objFindFromException2 = e1.values((char) (2537 - ExpandableListView.getPackedPositionChild(0L)), 336 - TextUtils.indexOf("", "", 0, 0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 42, 780266997, false, "SDKError", new Class[]{isTokenNullOrEmpty.findFromException.class, Double.TYPE, isTokenNullOrEmpty.SDKError.class});
        }
        ((Method) objFindFromException2).invoke(obj, objArr3);
        getDeviceIdProvider = (getCookieDomain + 59) % 128;
        return str;
    }

    private void findFromException(findFromException findfromexception) throws Throwable {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        if (((Boolean) findFromException(values.valueOf(), -2095941441, iValueOf2, new Object[]{this}, 2095941445, iValueOf3, iValueOf)).booleanValue()) {
            int i2 = getDeviceIdProvider + 79;
            getCookieDomain = i2 % 128;
            if (i2 % 2 != 0) {
                this.WAFToken = 0;
                this.getMaxErrorTokenRefreshDelayMSec = false;
            } else {
                this.WAFToken = 0;
                this.getMaxErrorTokenRefreshDelayMSec = false;
            }
        }
        this.isContinueRetryAfterLimitReached = new Timestamp(System.currentTimeMillis() + SDKError(findfromexception, this.WAFToken));
        if (findfromexception.valueOf() != null && !SDKError(this.WAFToken)) {
            if (SDKError(this.WAFToken + 1)) {
                int iValueOf4 = values.valueOf();
                int iValueOf5 = values.valueOf();
                int iValueOf6 = values.valueOf();
                valueOf(findfromexception, (List<WAFTokenResultCallback>) findFromException(values.valueOf(), -2124777708, iValueOf5, new Object[]{this, findfromexception}, 2124777709, iValueOf6, iValueOf4));
                this.getMaxErrorTokenRefreshDelayMSec = true;
                getCookieDomain = (getDeviceIdProvider + 67) % 128;
            } else {
                SDKError(findfromexception);
            }
            this.WAFToken = Math.min(this.WAFToken + 1, 1000000);
            WAFToken();
        } else {
            int iValueOf7 = values.valueOf();
            int iValueOf8 = values.valueOf();
            int iValueOf9 = values.valueOf();
            List list = (List) findFromException(values.valueOf(), -2124777708, iValueOf8, new Object[]{this, findfromexception}, 2124777709, iValueOf9, iValueOf7);
            WAFToken();
            valueOf(this.getMetricName, (List<WAFTokenResultCallback>) list);
            if (findfromexception.valueOf() == null) {
                this.WAFToken = 0;
                this.getMaxErrorTokenRefreshDelayMSec = false;
            } else {
                this.getMaxErrorTokenRefreshDelayMSec = true;
                if (!this.getValue.isContinueRetryAfterLimitReached()) {
                    this.WAFToken = 0;
                }
            }
        }
        findFromException$556a3625(this.isTokenNullOrEmpty, findfromexception, this.WAFToken);
        getDeviceIdProvider = (getCookieDomain + 25) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final void findFromException(WAFToken wAFToken) throws Throwable {
        CookieManager cookieManager;
        int i2 = getCookieDomain + 5;
        getDeviceIdProvider = i2 % 128;
        if (i2 % 2 == 0) {
            cookieManager = (CookieManager) CookieHandler.getDefault();
            int i3 = 75 / 0;
            if (cookieManager == null) {
                cookieManager = new CookieManager();
                CookieHandler.setDefault(cookieManager);
                getCookieDomain = (getDeviceIdProvider + 117) % 128;
            }
        } else {
            cookieManager = (CookieManager) CookieHandler.getDefault();
            if (cookieManager == null) {
                cookieManager = new CookieManager();
                CookieHandler.setDefault(cookieManager);
                getCookieDomain = (getDeviceIdProvider + 117) % 128;
            }
        }
        try {
            Object[] objArr = new Object[1];
            a("\ue780ⓧ慰궟\uea52㚵猡뿛ﰝ㥷䗠艟컃", ExpandableListView.getPackedPositionType(0L) + 50033, objArr);
            HttpCookie httpCookie = new HttpCookie(((String) objArr[0]).intern(), wAFToken.getValue());
            httpCookie.setDomain(this.getValue.getCookieDomain());
            httpCookie.setMaxAge(86400L);
            httpCookie.setPath(this.getValue.getTokenCookiePath());
            httpCookie.setVersion(0);
            cookieManager.getCookieStore().add(new URI(this.getValue.getCookieDomain()), httpCookie);
        } catch (URISyntaxException e2) {
            LogInstrumentation.e(SDKError, "Unable to store waf token in cookie handler : ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void findFromException(WAFTokenResultCallback wAFTokenResultCallback) {
        int i2 = getDeviceIdProvider + 31;
        getCookieDomain = i2 % 128;
        int i3 = i2 % 2;
        findFromException findfromexception = this.getMetricName;
        try {
            if (i3 != 0) {
                wAFTokenResultCallback.onTokenResult(null, findfromexception.valueOf());
                int i4 = 83 / 0;
            } else {
                wAFTokenResultCallback.onTokenResult(null, findfromexception.valueOf());
            }
            getDeviceIdProvider = (getCookieDomain + 25) % 128;
        } catch (Exception e2) {
            LogInstrumentation.e(SDKError, "Exception occurred in customer implementation of tokenResultCallback", e2);
        }
    }

    @Generated
    public final findFromException findFromException() {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        return (findFromException) findFromException(values.valueOf(), -1318993240, iValueOf2, new Object[]{this}, 1318993240, iValueOf3, iValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void values(long j2, WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        getDeviceIdProvider = (getCookieDomain + 73) % 128;
        wAFTokenRefreshObserver.onChallengeSolved(j2);
        int i2 = getDeviceIdProvider + 17;
        getCookieDomain = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    private static Boolean values(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            boolean z = false;
            if (activeNetworkInfo != null) {
                int i2 = getCookieDomain + 81;
                getDeviceIdProvider = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 16 / 0;
                    if (activeNetworkInfo.isConnected()) {
                        getCookieDomain = (getDeviceIdProvider + 85) % 128;
                        z = true;
                    }
                } else if (activeNetworkInfo.isConnected()) {
                    getCookieDomain = (getDeviceIdProvider + 85) % 128;
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        } catch (SecurityException unused) {
            return null;
        }
    }

    private void values() {
        int i2 = getCookieDomain + 47;
        getDeviceIdProvider = i2 % 128;
        if (i2 % 2 == 0) {
            this.getTokenRefreshDelaySec = new i(this, 9);
            e1(0L);
        } else {
            this.getTokenRefreshDelaySec = new i(this, 9);
            e1(0L);
        }
    }

    private static /* synthetic */ Object values(Object[] objArr) throws Throwable {
        int i2 = 0;
        SDKError sDKError = (SDKError) objArr[0];
        getCookieDomain = (getDeviceIdProvider + 39) % 128;
        if (sDKError.getValue.isBackgroundRefreshEnabled() && sDKError.getMetricName.SDKError()) {
            int i3 = getCookieDomain + 5;
            getDeviceIdProvider = i3 % 128;
            int i4 = i3 % 2;
            findFromException findfromexception = sDKError.getMetricName;
            if (i4 != 0) {
                return findfromexception;
            }
            throw null;
        }
        findFromException e1Var = new findFromException.e1();
        try {
            Object objFindFromException = e1.findFromException(-534736465);
            if (objFindFromException == null) {
                objFindFromException = e1.values((char) (2538 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 336 - (Process.myPid() >> 22), 42 - Process.getGidForName(""), 73953609, false, null, new Class[0]);
            }
            Object objNewInstance = ((Constructor) objFindFromException).newInstance(null);
            while (!e1Var.SDKError() && i2 < sDKError.getValue.getMaxRetryCount()) {
                try {
                    getDeviceIdProvider = (getCookieDomain + 119) % 128;
                    e1Var = sDKError.e1$17c9c262(objNewInstance);
                    if (e1Var.valueOf() != null) {
                        Thread.sleep(sDKError.SDKError(e1Var, i2));
                        i2++;
                        findFromException$556a3625(objNewInstance, e1Var, i2);
                    }
                } catch (Exception e2) {
                    LogInstrumentation.e(SDKError, "Unable to retrieve a new token", e2);
                    com.amazonaws.waf.mobilesdk.publicmodel.SDKError sDKErrorFindFromException = com.amazonaws.waf.mobilesdk.publicmodel.SDKError.findFromException(e2);
                    WAFToken wAFTokenE1 = sDKError.getMetricName.e1();
                    findFromException.e1 e1Var2 = new findFromException.e1();
                    e1Var2.SDKError = sDKErrorFindFromException;
                    e1Var2.findFromException = wAFTokenE1;
                    e1Var = e1Var2;
                }
            }
            sDKError.getMetricName = e1Var;
            return e1Var;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private List<WAFTokenResultCallback> values(findFromException findfromexception) {
        int iValueOf = values.valueOf();
        int iValueOf2 = values.valueOf();
        int iValueOf3 = values.valueOf();
        return (List) findFromException(values.valueOf(), -2124777708, iValueOf2, new Object[]{this, findfromexception}, 2124777709, iValueOf3, iValueOf);
    }
}
