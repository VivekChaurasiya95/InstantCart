package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes3.dex */
public final class isTokenNullOrEmpty {

    /* JADX INFO: renamed from: com.amazonaws.waf.mobilesdk.publicmodel.isTokenNullOrEmpty$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] valueOf;
        static final /* synthetic */ int[] values;

        static {
            int[] iArr = new int[SDKError.values().length];
            valueOf = iArr;
            try {
                iArr[SDKError.SDKError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                valueOf[SDKError.findFromException.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                valueOf[SDKError.e1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                valueOf[SDKError.values.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e1.values().length];
            values = iArr2;
            try {
                iArr2[e1.valueOf.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                values[e1.e1.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                values[e1.SDKError.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                values[e1.findFromException.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                values[e1.values.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes.dex */
    public static final class SDKError {
        private static int $10 = 0;
        private static int $11 = 1;
        public static final SDKError SDKError;
        private static int WAFToken = 0;
        public static final SDKError e1;
        public static final SDKError findFromException;
        private static int getMetricName = 1;
        private static int getValue = 1;
        private static char[] isTokenNullOrEmpty;
        private static int toString;
        private static final /* synthetic */ SDKError[] valueOf;
        public static final SDKError values;

        static {
            SDKError();
            Object[] objArr = new Object[1];
            a(true, "\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{63, 12, 173, 0}, objArr);
            SDKError = new SDKError(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            a(true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{75, 12, 0, 0}, objArr2);
            findFromException = new SDKError(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            a(false, "\u0001\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{87, 7, 0, 0}, objArr3);
            e1 = new SDKError(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            a(true, "\u0000\u0001\u0001\u0001", new int[]{94, 4, 0, 1}, objArr4);
            values = new SDKError(((String) objArr4[0]).intern(), 3);
            valueOf = e1();
            getMetricName = (toString + 79) % 128;
        }

        private SDKError(String str, int i2) {
            super(str, i2);
        }

        public static void SDKError() {
            isTokenNullOrEmpty = new char[]{49862, 49762, 49760, 49791, 49760, 49765, 49773, 49768, 49785, 49763, 49767, 49682, 49817, 49863, 49857, 49863, 49859, 49857, 49865, 49860, 49859, 49860, 49862, 49869, 49882, 49739, 49737, 49732, 49737, 49778, 49786, 49917, 49677, 49718, 49702, 49724, 49749, 49749, 50057, 50063, 50101, 49757, 49788, 49785, 49751, 49750, 49729, 50082, 50103, 50103, 50097, 50060, 50061, 49752, 49737, 50090, 50103, 50060, 50102, 50105, 50087, 50082, 50100, 49709, 49749, 49755, 49750, 49755, 49756, 49748, 49747, 49744, 49754, 49758, 49749, 49796, 49894, 49892, 49891, 49892, 49897, 49889, 49891, 49895, 49889, 49895, 49894, 49796, 49889, 49897, 49892, 49891, 49892, 49894, 49802, 49892, 49892, 49891};
        }

        private static void a(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            byte[] bArr;
            long j2;
            int i2;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                $11 = ($10 + 31) % 128;
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr2 = (byte[]) bytes;
            com.b.a.isTokenNullOrEmpty istokennullorempty = new com.b.a.isTokenNullOrEmpty();
            int i3 = 0;
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = 2;
            int i7 = iArr[2];
            int i8 = iArr[3];
            char[] cArr = isTokenNullOrEmpty;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                j2 = 0;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i9 = 0;
                while (i9 < length) {
                    int i10 = $10 + 47;
                    int i11 = i3;
                    $11 = i10 % 128;
                    if (i10 % 2 == 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i9])};
                            Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(814089786);
                            if (objFindFromException == null) {
                                objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (2538 - TextUtils.indexOf("", "")), 336 - ExpandableListView.getPackedPositionGroup(0L), Color.blue(i11) + 43, -724637988, false, "p", new Class[]{cls});
                            }
                            cArr2[i9] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                            i9 /= 0;
                            i3 = i11;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr[i9])};
                        Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(814089786);
                        if (objFindFromException2 == null) {
                            objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (2538 - (Process.myPid() >> 22)), 336 - TextUtils.indexOf("", "", i11), (ViewConfiguration.getEdgeSlop() >> 16) + 43, -724637988, false, "p", new Class[]{cls});
                        }
                        cArr2[i9] = ((Character) ((Method) objFindFromException2).invoke(null, objArr3)).charValue();
                        i9++;
                        bArr2 = bArr2;
                        i3 = 0;
                    }
                }
                bArr = bArr2;
                $11 = ($10 + 25) % 128;
                cArr = cArr2;
            } else {
                bArr = bArr2;
                j2 = 0;
            }
            char[] cArr3 = new char[i5];
            System.arraycopy(cArr, i4, cArr3, 0, i5);
            if (bArr != null) {
                char[] cArr4 = new char[i5];
                istokennullorempty.e1 = 0;
                char c2 = 0;
                while (true) {
                    int i12 = istokennullorempty.e1;
                    if (i12 >= i5) {
                        break;
                    }
                    if (bArr[i12] == 1) {
                        char c3 = cArr3[i12];
                        Object[] objArr4 = new Object[i6];
                        objArr4[1] = Integer.valueOf(c2);
                        objArr4[0] = Integer.valueOf(c3);
                        Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1655089647);
                        if (objFindFromException3 == null) {
                            objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (View.resolveSizeAndState(0, 0, 0) + 4059), ExpandableListView.getPackedPositionChild(j2) + 492, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 41, 2031204087, false, "r", new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objFindFromException3).invoke(null, objArr4)).charValue();
                        $10 = ($11 + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c2)};
                        Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-606826756);
                        if (objFindFromException4 == null) {
                            objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 59176), View.getDefaultSize(0, 0) + 240, 44 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1067216410, false, "t", new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objFindFromException4).invoke(null, objArr5)).charValue();
                    }
                    c2 = cArr4[istokennullorempty.e1];
                    Object[] objArr6 = {istokennullorempty, istokennullorempty};
                    Object objFindFromException5 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1000587824);
                    if (objFindFromException5 == null) {
                        objFindFromException5 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (MotionEvent.axisFromString("") + 4060), View.MeasureSpec.getSize(0) + 491, 41 - View.getDefaultSize(0, 0), 538238262, false, "q", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException5).invoke(null, objArr6);
                    i6 = 2;
                }
                cArr3 = cArr4;
            }
            if (i8 > 0) {
                char[] cArr5 = new char[i5];
                i2 = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i5);
                int i13 = i5 - i8;
                System.arraycopy(cArr5, 0, cArr3, i13, i8);
                System.arraycopy(cArr5, i8, cArr3, 0, i13);
            } else {
                i2 = 0;
            }
            if (z) {
                char[] cArr6 = new char[i5];
                istokennullorempty.e1 = i2;
                while (true) {
                    int i14 = istokennullorempty.e1;
                    if (i14 >= i5) {
                        break;
                    }
                    cArr6[i14] = cArr3[(i5 - i14) - 1];
                    istokennullorempty.e1 = i14 + 1;
                }
                cArr3 = cArr6;
            }
            if (i7 > 0) {
                istokennullorempty.e1 = 0;
                while (true) {
                    int i15 = istokennullorempty.e1;
                    if (i15 >= i5) {
                        break;
                    }
                    cArr3[i15] = (char) (cArr3[i15] - iArr[2]);
                    istokennullorempty.e1 = i15 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        private static /* synthetic */ SDKError[] e1() {
            int i2 = WAFToken + 65;
            getValue = i2 % 128;
            if (i2 % 2 != 0) {
                return new SDKError[]{SDKError, findFromException, e1, values};
            }
            SDKError[] sDKErrorArr = new SDKError[2];
            sDKErrorArr[1] = SDKError;
            sDKErrorArr[1] = findFromException;
            sDKErrorArr[3] = e1;
            sDKErrorArr[5] = values;
            return sDKErrorArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static SDKError findFromException(String str) throws Throwable {
            switch (str.hashCode()) {
                case -1000041669:
                    Object[] objArr = new Object[1];
                    a(true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{0, 12, 100, 0}, objArr);
                    if (str.equals(((String) objArr[0]).intern())) {
                        WAFToken = (getValue + 93) % 128;
                        return SDKError;
                    }
                    Object[] objArr2 = new Object[1];
                    a(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{35, 28, 174, 11}, objArr2);
                    a.m(((String) objArr2[0]).intern(), new Object[]{str});
                    return null;
                case -660217249:
                    Object[] objArr3 = new Object[1];
                    a(true, "\u0000\u0001\u0000\u0001\u0000\u0000\u0000", new int[]{24, 7, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, 0}, objArr3);
                    if (str.equals(((String) objArr3[0]).intern())) {
                        getValue = (WAFToken + 85) % 128;
                        return e1;
                    }
                    Object[] objArr4 = new Object[1];
                    a(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{35, 28, 174, 11}, objArr4);
                    a.m(((String) objArr4[0]).intern(), new Object[]{str});
                    return null;
                case 2433880:
                    Object[] objArr5 = new Object[1];
                    a(false, "\u0001\u0001\u0001\u0001", new int[]{31, 4, 50, 3}, objArr5);
                    if (str.equals(((String) objArr5[0]).intern())) {
                        return values;
                    }
                    Object[] objArr6 = new Object[1];
                    a(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{35, 28, 174, 11}, objArr6);
                    a.m(((String) objArr6[0]).intern(), new Object[]{str});
                    return null;
                case 249515570:
                    Object[] objArr7 = new Object[1];
                    a(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{12, 12, 0, 11}, objArr7);
                    if (str.equals(((String) objArr7[0]).intern())) {
                        int i2 = getValue + 15;
                        WAFToken = i2 % 128;
                        if (i2 % 2 == 0) {
                            return findFromException;
                        }
                        return SDKError;
                    }
                    Object[] objArr8 = new Object[1];
                    a(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{35, 28, 174, 11}, objArr8);
                    a.m(((String) objArr8[0]).intern(), new Object[]{str});
                    return null;
                default:
                    Object[] objArr9 = new Object[1];
                    a(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{35, 28, 174, 11}, objArr9);
                    a.m(((String) objArr9[0]).intern(), new Object[]{str});
                    return null;
            }
        }

        public static SDKError valueOf(String str) {
            int i2 = WAFToken + 81;
            getValue = i2 % 128;
            if (i2 % 2 == 0) {
                Enum.valueOf(SDKError.class, str);
                throw null;
            }
            SDKError sDKError = (SDKError) Enum.valueOf(SDKError.class, str);
            WAFToken = (getValue + 65) % 128;
            return sDKError;
        }

        public static SDKError[] values() {
            getValue = (WAFToken + 7) % 128;
            SDKError[] sDKErrorArr = (SDKError[]) valueOf.clone();
            int i2 = WAFToken + 63;
            getValue = i2 % 128;
            if (i2 % 2 != 0) {
                return sDKErrorArr;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r0 != 4) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            return name();
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            r0 = new java.lang.Object[1];
            a(false, "\u0001\u0001\u0001\u0001", new int[]{31, 4, 50, 3}, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
        
            return ((java.lang.String) r0[0]).intern();
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
        
            if (r0 != 4) goto L15;
         */
        @Override // java.lang.Enum
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String toString() throws Throwable {
            int i2 = WAFToken + 121;
            getValue = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = AnonymousClass5.valueOf[ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                        }
                        Object[] objArr = new Object[1];
                        a(true, "\u0000\u0001\u0000\u0001\u0000\u0000\u0000", new int[]{24, 7, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, 0}, objArr);
                        String strIntern = ((String) objArr[0]).intern();
                        WAFToken = (getValue + 109) % 128;
                        return strIntern;
                    }
                    Object[] objArr2 = new Object[1];
                    a(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{12, 12, 0, 11}, objArr2);
                    return ((String) objArr2[0]).intern();
                }
                Object[] objArr3 = new Object[1];
                a(true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{0, 12, 100, 0}, objArr3);
                String strIntern2 = ((String) objArr3[0]).intern();
                getValue = (WAFToken + 73) % 128;
                return strIntern2;
            }
            int i4 = AnonymousClass5.valueOf[ordinal()];
            int i5 = 85 / 0;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                    }
                    Object[] objArr4 = new Object[1];
                    a(true, "\u0000\u0001\u0000\u0001\u0000\u0000\u0000", new int[]{24, 7, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, 0}, objArr4);
                    String strIntern3 = ((String) objArr4[0]).intern();
                    WAFToken = (getValue + 109) % 128;
                    return strIntern3;
                }
                Object[] objArr5 = new Object[1];
                a(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{12, 12, 0, 11}, objArr5);
                return ((String) objArr5[0]).intern();
            }
            Object[] objArr6 = new Object[1];
            a(true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{0, 12, 100, 0}, objArr6);
            String strIntern4 = ((String) objArr6[0]).intern();
            getValue = (WAFToken + 73) % 128;
            return strIntern4;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class findFromException {
        private static int $10 = 0;
        private static int $11 = 1;
        public static final findFromException SDKError;
        private static int WAFConfiguration = 0;
        public static final findFromException WAFToken;
        private static int builder = 0;
        public static final findFromException e1;
        public static final findFromException findFromException;
        private static int getApplicationIntegrationURL = 0;
        private static int getApplicationIntegrationURLObject = 0;
        private static char[] getDomainName = null;
        private static int getMaxRetryCount = 0;
        public static final findFromException getMetricName;
        private static byte[] getTokenRefreshDelaySec = null;
        public static final findFromException getValue;
        private static int isBackgroundRefreshEnabled = 1;
        private static int isContinueRetryAfterLimitReached = 1;
        private static short[] isSetTokenCookie;
        private static findFromException isTokenNullOrEmpty;
        public static final findFromException toString;
        public static final findFromException valueOf;
        public static final findFromException values;
        private String getMaxErrorTokenRefreshDelayMSec;

        static {
            e1();
            Object[] objArr = new Object[1];
            a((-110) - TextUtils.getOffsetAfter("", 0), (-1877403692) - KeyEvent.getDeadChar(0, 0), (short) ((-51) - (Process.myTid() >> 22)), 1895395731 + ((Process.getThreadPriority(0) + 20) >> 6), (byte) View.resolveSizeAndState(0, 0, 0), objArr);
            isTokenNullOrEmpty = new findFromException(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            a(((byte) KeyEvent.getModifierMetaStateMask()) - 109, (-1877403692) - Drawable.resolveOpacity(0, 0), (short) ((ViewConfiguration.getFadingEdgeLength() >> 16) - 50), View.MeasureSpec.getSize(0) + 1895395753, (byte) Color.blue(0), objArr2);
            e1 = new findFromException(((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            b(new int[]{0, 23, 0, 0}, false, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000", objArr3);
            values = new findFromException(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            a(((Process.getThreadPriority(0) + 20) >> 6) - 110, (Process.myTid() >> 22) - 1877403692, (short) (Color.red(0) + 117), 1895395781 - KeyEvent.getDeadChar(0, 0), (byte) TextUtils.getOffsetBefore("", 0), objArr4);
            findFromException = new findFromException(((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) - 110, (-1877403682) + ExpandableListView.getPackedPositionType(0L), (short) (47 - (ViewConfiguration.getTouchSlop() >> 8)), Drawable.resolveOpacity(0, 0) + 1895395805, (byte) (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), objArr5);
            valueOf = new findFromException(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            b(new int[]{23, 15, 0, 2}, false, "\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", objArr6);
            SDKError = new findFromException(((String) objArr6[0]).intern());
            Object[] objArr7 = new Object[1];
            a((-110) - (ViewConfiguration.getFadingEdgeLength() >> 16), View.MeasureSpec.getSize(0) - 1877403684, (short) (KeyEvent.normalizeMetaState(0) + 3), ImageFormat.getBitsPerPixel(0) + 1895395834, (byte) (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), objArr7);
            getMetricName = new findFromException(((String) objArr7[0]).intern());
            Object[] objArr8 = new Object[1];
            b(new int[]{38, 25, 0, 0}, false, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000", objArr8);
            WAFToken = new findFromException(((String) objArr8[0]).intern());
            Object[] objArr9 = new Object[1];
            b(new int[]{63, 19, 0, 0}, true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", objArr9);
            toString = new findFromException(((String) objArr9[0]).intern());
            Object[] objArr10 = new Object[1];
            b(new int[]{82, 22, 0, 7}, false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", objArr10);
            getValue = new findFromException(((String) objArr10[0]).intern());
            int i2 = getMaxRetryCount + 93;
            isContinueRetryAfterLimitReached = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        public findFromException(String str) {
            this.getMaxErrorTokenRefreshDelayMSec = str;
        }

        private static void a(int i2, int i3, short s, int i4, byte b, Object[] objArr) throws Throwable {
            long j2;
            boolean z;
            long j3;
            com.b.a.toString tostring = new com.b.a.toString();
            StringBuilder sb = new StringBuilder();
            try {
                Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(WAFConfiguration)};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-2045339790);
                Class cls = Integer.TYPE;
                if (objFindFromException == null) {
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) ExpandableListView.getPackedPositionType(0L), ExpandableListView.getPackedPositionType(0L), ExpandableListView.getPackedPositionGroup(0L) + 41, 1650358164, false, PayUAnalyticsConstant.PA_CT_DATA_PARAM, new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objFindFromException).invoke(null, objArr2)).intValue();
                int i5 = iIntValue == -1 ? 1 : 0;
                if (i5 != 0) {
                    int i6 = $11 + 37;
                    $10 = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                    byte[] bArr = getTokenRefreshDelaySec;
                    if (bArr != null) {
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        j3 = 0;
                        int i7 = 0;
                        while (i7 < length) {
                            int i8 = $10 + 13;
                            $11 = i8 % 128;
                            if (i8 % 2 == 0) {
                                Object[] objArr3 = {Integer.valueOf(bArr[i7])};
                                Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1920850691);
                                if (objFindFromException2 == null) {
                                    objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ExpandableListView.getPackedPositionChild(0L) + 4060), 491 - (ViewConfiguration.getFadingEdgeLength() >> 16), Process.getGidForName("") + 42, -1774896155, false, "c", new Class[]{cls});
                                }
                                bArr2[i7] = ((Byte) ((Method) objFindFromException2).invoke(null, objArr3)).byteValue();
                            } else {
                                Object[] objArr4 = {Integer.valueOf(bArr[i7])};
                                Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1920850691);
                                if (objFindFromException3 == null) {
                                    objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (4059 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 491 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 41, -1774896155, false, "c", new Class[]{cls});
                                }
                                bArr2[i7] = ((Byte) ((Method) objFindFromException3).invoke(null, objArr4)).byteValue();
                                i7++;
                            }
                        }
                        bArr = bArr2;
                    } else {
                        j3 = 0;
                    }
                    j2 = -3458839668147481339L;
                    if (bArr != null) {
                        $11 = ($10 + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
                        byte[] bArr3 = getTokenRefreshDelaySec;
                        Object[] objArr5 = {Integer.valueOf(i4), Integer.valueOf(getApplicationIntegrationURL)};
                        Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-2045339790);
                        if (objFindFromException4 == null) {
                            objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((ViewConfiguration.getZoomControlsTimeout() > j3 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j3 ? 0 : -1)) - 1), (AudioTrack.getMaxVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMaxVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) - 1, 40 - ImageFormat.getBitsPerPixel(0), 1650358164, false, PayUAnalyticsConstant.PA_CT_DATA_PARAM, new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objFindFromException4).invoke(null, objArr5)).intValue()]) ^ (-3458839668147481339L))) + ((int) (((long) WAFConfiguration) ^ (-3458839668147481339L))));
                    } else {
                        iIntValue = (short) (((short) (((long) isSetTokenCookie[i4 + ((int) (((long) getApplicationIntegrationURL) ^ (-3458839668147481339L)))]) ^ (-3458839668147481339L))) + ((int) (((long) WAFConfiguration) ^ (-3458839668147481339L))));
                    }
                } else {
                    j2 = -3458839668147481339L;
                }
                if (iIntValue > 0) {
                    $11 = ($10 + 35) % 128;
                    tostring.e1 = ((i4 + iIntValue) - 2) + ((int) (((long) getApplicationIntegrationURL) ^ j2)) + i5;
                    Object[] objArr6 = {tostring, Integer.valueOf(i3), Integer.valueOf(builder), sb};
                    Object objFindFromException5 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(175750230);
                    if (objFindFromException5 == null) {
                        objFindFromException5 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (49089 - View.MeasureSpec.makeMeasureSpec(0, 0)), View.MeasureSpec.makeMeasureSpec(0, 0) + 423, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 68, -298754896, false, "b", new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objFindFromException5).invoke(null, objArr6)).append(tostring.valueOf);
                    tostring.values = tostring.valueOf;
                    byte[] bArr4 = getTokenRefreshDelaySec;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        int i9 = 0;
                        while (i9 < length2) {
                            int i10 = $11;
                            $10 = (i10 + 31) % 128;
                            bArr5[i9] = (byte) (((long) bArr4[i9]) ^ j2);
                            i9++;
                            $10 = (i10 + 47) % 128;
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        $11 = ($10 + 121) % 128;
                        z = true;
                    } else {
                        z = false;
                    }
                    tostring.findFromException = 1;
                    while (tostring.findFromException < iIntValue) {
                        int i11 = tostring.e1;
                        if (z) {
                            byte[] bArr6 = getTokenRefreshDelaySec;
                            tostring.e1 = i11 - 1;
                            tostring.valueOf = (char) (tostring.values + (((byte) (((byte) (((long) bArr6[i11]) ^ j2)) + s)) ^ b));
                        } else {
                            short[] sArr = isSetTokenCookie;
                            tostring.e1 = i11 - 1;
                            tostring.valueOf = (char) (tostring.values + (((short) (((short) (((long) sArr[i11]) ^ j2)) + s)) ^ b));
                        }
                        sb.append(tostring.valueOf);
                        tostring.values = tostring.valueOf;
                        tostring.findFromException++;
                    }
                }
                objArr[0] = sb.toString();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00c3 A[PHI: r11
  0x00c3: PHI (r11v2 char) = (r11v1 char), (r11v8 char) binds: [B:28:0x00c1, B:25:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x00e0 A[Catch: all -> 0x01bf, TryCatch #0 {all -> 0x01bf, blocks: (B:10:0x0043, B:12:0x0054, B:13:0x007f, B:36:0x0120, B:38:0x013b, B:39:0x0168, B:42:0x017c, B:44:0x018e, B:45:0x01b5, B:30:0x00c7, B:32:0x00e0, B:33:0x010d), top: B:69:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x011d  */
        /* JADX WARN: Code duplicated, block: B:38:0x013b A[Catch: all -> 0x01bf, TryCatch #0 {all -> 0x01bf, blocks: (B:10:0x0043, B:12:0x0054, B:13:0x007f, B:36:0x0120, B:38:0x013b, B:39:0x0168, B:42:0x017c, B:44:0x018e, B:45:0x01b5, B:30:0x00c7, B:32:0x00e0, B:33:0x010d), top: B:69:0x0043 }] */
        private static void b(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
            long j2;
            int i2;
            char c2;
            Object objFindFromException;
            Object objFindFromException2;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                $11 = ($10 + 89) % 128;
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.b.a.isTokenNullOrEmpty istokennullorempty = new com.b.a.isTokenNullOrEmpty();
            int i3 = 0;
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = 2;
            int i7 = iArr[2];
            int i8 = iArr[3];
            char[] cArr = getDomainName;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                j2 = 0;
                $10 = ($11 + 63) % 128;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i9 = 0;
                while (i9 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i9])};
                        Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(814089786);
                        if (objFindFromException3 == null) {
                            objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (TextUtils.getCapsMode("", i3, i3) + 2538), (ViewConfiguration.getPressedStateDuration() >> 16) + 336, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 42, -724637988, false, "p", new Class[]{cls});
                        }
                        cArr2[i9] = ((Character) ((Method) objFindFromException3).invoke(null, objArr2)).charValue();
                        i9++;
                        i3 = 0;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            } else {
                j2 = 0;
            }
            char[] cArr3 = new char[i5];
            System.arraycopy(cArr, i4, cArr3, 0, i5);
            if (bArr != null) {
                char[] cArr4 = new char[i5];
                istokennullorempty.e1 = 0;
                char c3 = 0;
                while (true) {
                    int i10 = istokennullorempty.e1;
                    if (i10 >= i5) {
                        break;
                    }
                    int i11 = $11 + 87;
                    $10 = i11 % 128;
                    if (i11 % 2 != 0) {
                        c2 = 1;
                        if (bArr[i10] == 1) {
                            char c4 = cArr3[i10];
                            Object[] objArr3 = new Object[i6];
                            objArr3[c2] = Integer.valueOf(c3);
                            objArr3[0] = Integer.valueOf(c4);
                            objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1655089647);
                            if (objFindFromException == null) {
                                objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 4059), (ViewConfiguration.getFadingEdgeLength() >> 16) + 491, TextUtils.indexOf((CharSequence) "", '0') + 42, 2031204087, false, "r", new Class[]{cls, cls});
                            }
                            cArr4[i10] = ((Character) ((Method) objFindFromException).invoke(null, objArr3)).charValue();
                        } else {
                            Object[] objArr4 = {Integer.valueOf(cArr3[i10]), Integer.valueOf(c3)};
                            objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-606826756);
                            if (objFindFromException2 == null) {
                                objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (59176 - TextUtils.indexOf("", "")), (AudioTrack.getMaxVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMaxVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 239, View.combineMeasuredStates(0, 0) + 44, 1067216410, false, "t", new Class[]{cls, cls});
                            }
                            cArr4[i10] = ((Character) ((Method) objFindFromException2).invoke(null, objArr4)).charValue();
                        }
                    } else {
                        c2 = 1;
                        if (bArr[i10] == 1) {
                            char c5 = cArr3[i10];
                            Object[] objArr5 = new Object[i6];
                            objArr5[c2] = Integer.valueOf(c3);
                            objArr5[0] = Integer.valueOf(c5);
                            objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1655089647);
                            if (objFindFromException == null) {
                                objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 4059), (ViewConfiguration.getFadingEdgeLength() >> 16) + 491, TextUtils.indexOf((CharSequence) "", '0') + 42, 2031204087, false, "r", new Class[]{cls, cls});
                            }
                            cArr4[i10] = ((Character) ((Method) objFindFromException).invoke(null, objArr5)).charValue();
                        } else {
                            Object[] objArr6 = {Integer.valueOf(cArr3[i10]), Integer.valueOf(c3)};
                            objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-606826756);
                            if (objFindFromException2 == null) {
                                objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (59176 - TextUtils.indexOf("", "")), (AudioTrack.getMaxVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMaxVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 239, View.combineMeasuredStates(0, 0) + 44, 1067216410, false, "t", new Class[]{cls, cls});
                            }
                            cArr4[i10] = ((Character) ((Method) objFindFromException2).invoke(null, objArr6)).charValue();
                        }
                    }
                    c3 = cArr4[istokennullorempty.e1];
                    Object[] objArr7 = {istokennullorempty, istokennullorempty};
                    Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1000587824);
                    if (objFindFromException4 == null) {
                        objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (Color.blue(0) + 4059), 491 - Drawable.resolveOpacity(0, 0), 41 - KeyEvent.keyCodeFromString(""), 538238262, false, "q", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException4).invoke(null, objArr7);
                    i6 = 2;
                }
                cArr3 = cArr4;
            }
            if (i8 > 0) {
                char[] cArr5 = new char[i5];
                i2 = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i5);
                int i12 = i5 - i8;
                System.arraycopy(cArr5, 0, cArr3, i12, i8);
                System.arraycopy(cArr5, i8, cArr3, 0, i12);
            } else {
                i2 = 0;
            }
            if (z) {
                char[] cArr6 = new char[i5];
                istokennullorempty.e1 = i2;
                while (true) {
                    int i13 = istokennullorempty.e1;
                    if (i13 >= i5) {
                        break;
                    }
                    cArr6[i13] = cArr3[(i5 - i13) - 1];
                    istokennullorempty.e1 = i13 + 1;
                }
                cArr3 = cArr6;
            }
            if (i7 > 0) {
                $10 = ($11 + 95) % 128;
                istokennullorempty.e1 = 0;
                while (true) {
                    int i14 = istokennullorempty.e1;
                    if (i14 >= i5) {
                        break;
                    }
                    cArr3[i14] = (char) (cArr3[i14] - iArr[2]);
                    istokennullorempty.e1 = i14 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        public static void e1() {
            getApplicationIntegrationURL = 1242340200;
            WAFConfiguration = -989194904;
            builder = -1427309187;
            getTokenRefreshDelaySec = new byte[]{-84, 52, 49, 67, 37, 81, 27, 45, 68, 35, 58, 49, 67, 18, 57, 40, 42, 75, 22, 49, 64, 77, -86, 48, 59, 26, 54, 69, 47, 51, 66, 39, 45, 94, 10, 34, 69, 32, 59, 54, 64, 19, 62, 41, 43, 72, 23, 54, 65, 66, -82, -117, -110, 125, -119, -100, -122, -118, -91, 99, -105, -111, -127, -122, -69, 103, -111, -128, -126, -93, 110, -119, -104, -91, -86, -52, -48, -29, -78, -43, -46, -61, -43, -26, -54, -69, 1, -76, -54, -49, -33, -49, -44, -39, -49, -13, -98, -31, -53, -51, -37, -27, -88, 5, 12, -17, -5, 14, -16, 4, 23, -40, -6, 11, -17, 27, -19, -9, 14, -11, 12, -5, 21, -28, 3, -14, -4, 29, -82, -60, 94, 14, 17, -51, 0, 28, 5, 94, -49, 2, 1, 14, 25, 0, 95, -70, 1, 16, 11, 21, 15, 35};
            getDomainName = new char[]{49803, 49915, 49863, 49886, 49865, 49868, 49856, 49861, 49860, 49869, 49910, 49864, 49857, 49862, 49857, 49856, 49904, 49870, 49884, 49868, 49907, 49862, 49860, 49823, 49857, 49869, 49868, 49884, 49866, 49870, 49862, 49869, 49911, 49905, 49910, 49857, 49886, 49856, 49806, 49915, 49857, 49910, 49912, 49865, 49867, 49857, 49861, 49860, 49863, 49867, 49912, 49907, 49859, 49865, 49857, 49881, 49859, 49857, 49859, 49868, 49907, 49862, 49860, 49823, 49860, 49862, 49907, 49868, 49859, 49857, 49859, 49881, 49857, 49865, 49859, 49907, 49909, 49867, 49866, 49863, 49861, 49907, 49817, 49857, 49859, 49868, 49907, 49862, 49860, 49913, 49912, 49865, 49867, 49857, 49861, 49860, 49863, 49867, 49912, 49907, 49859, 49865, 49857, 49881};
        }

        public static findFromException values(String str) throws Throwable {
            switch (str.hashCode()) {
                case -1782550986:
                    Object[] objArr = new Object[1];
                    a((-109) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (-1877403684) - View.MeasureSpec.makeMeasureSpec(0, 0), (short) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2), TextUtils.lastIndexOf("", '0') + 1895395834, (byte) (TextUtils.lastIndexOf("", '0', 0) + 1), objArr);
                    if (str.equals(((String) objArr[0]).intern())) {
                        int i2 = (isBackgroundRefreshEnabled + 115) % 128;
                        getApplicationIntegrationURLObject = i2;
                        findFromException findfromexception = getMetricName;
                        int i3 = i2 + 15;
                        isBackgroundRefreshEnabled = i3 % 128;
                        if (i3 % 2 != 0) {
                            return findfromexception;
                        }
                        throw null;
                    }
                    break;
                case -412251848:
                    Object[] objArr2 = new Object[1];
                    b(new int[]{38, 25, 0, 0}, false, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000", objArr2);
                    if (str.equals(((String) objArr2[0]).intern())) {
                        isBackgroundRefreshEnabled = (getApplicationIntegrationURLObject + 61) % 128;
                        return WAFToken;
                    }
                    break;
                case -55676278:
                    Object[] objArr3 = new Object[1];
                    a((Process.myPid() >> 22) - 110, (-1877403692) - (Process.myPid() >> 22), (short) ((ViewConfiguration.getTouchSlop() >> 8) - 51), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1895395730, (byte) TextUtils.getOffsetBefore("", 0), objArr3);
                    if (str.equals(((String) objArr3[0]).intern())) {
                        isBackgroundRefreshEnabled = (getApplicationIntegrationURLObject + 97) % 128;
                        return isTokenNullOrEmpty;
                    }
                    break;
                case -2300480:
                    Object[] objArr4 = new Object[1];
                    a((-109) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), View.combineMeasuredStates(0, 0) - 1877403692, (short) (117 - Color.blue(0)), 1895395781 - View.MeasureSpec.getSize(0), (byte) (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr4);
                    if (str.equals(((String) objArr4[0]).intern())) {
                        findFromException findfromexception2 = findFromException;
                        getApplicationIntegrationURLObject = (isBackgroundRefreshEnabled + 111) % 128;
                        return findfromexception2;
                    }
                    break;
                case 854679170:
                    Object[] objArr5 = new Object[1];
                    b(new int[]{82, 22, 0, 7}, false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", objArr5);
                    if (str.equals(((String) objArr5[0]).intern())) {
                        return getValue;
                    }
                    break;
                case 986475099:
                    Object[] objArr6 = new Object[1];
                    a(TextUtils.indexOf((CharSequence) "", '0', 0) - 109, TextUtils.getTrimmedLength("") - 1877403682, (short) ((PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 47), TextUtils.indexOf("", "") + 1895395805, (byte) Color.red(0), objArr6);
                    if (str.equals(((String) objArr6[0]).intern())) {
                        return valueOf;
                    }
                    break;
                case 1322833683:
                    Object[] objArr7 = new Object[1];
                    a((-110) - View.MeasureSpec.getMode(0), (-1877403691) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (short) ((-50) - (ViewConfiguration.getScrollBarSize() >> 8)), 1895395754 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), objArr7);
                    if (str.equals(((String) objArr7[0]).intern())) {
                        return e1;
                    }
                    break;
                case 1721168992:
                    Object[] objArr8 = new Object[1];
                    b(new int[]{0, 23, 0, 0}, false, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000", objArr8);
                    if (str.equals(((String) objArr8[0]).intern())) {
                        return values;
                    }
                    break;
                case 1801592861:
                    Object[] objArr9 = new Object[1];
                    b(new int[]{63, 19, 0, 0}, true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", objArr9);
                    if (str.equals(((String) objArr9[0]).intern())) {
                        isBackgroundRefreshEnabled = (getApplicationIntegrationURLObject + 77) % 128;
                        return toString;
                    }
                    break;
                case 1803035142:
                    Object[] objArr10 = new Object[1];
                    b(new int[]{23, 15, 0, 2}, false, "\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", objArr10);
                    if (str.equals(((String) objArr10[0]).intern())) {
                        return SDKError;
                    }
                    break;
            }
            Object[] objArr11 = new Object[1];
            a((-110) - Color.argb(0, 0, 0, 0), (-1877403684) - ((byte) KeyEvent.getModifierMetaStateMask()), (short) ((KeyEvent.getMaxKeyCode() >> 16) - 13), 1895395858 - TextUtils.lastIndexOf("", '0', 0, 0), (byte) (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr11);
            a.m(((String) objArr11[0]).intern(), new Object[]{str});
            return null;
        }

        public String toString() {
            int i2 = getApplicationIntegrationURLObject + 35;
            isBackgroundRefreshEnabled = i2 % 128;
            int i3 = i2 % 2;
            String str = this.getMaxErrorTokenRefreshDelayMSec;
            if (i3 == 0) {
                int i4 = 42 / 0;
            }
            return str;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class valueOf {
        private static int $10 = 0;
        private static int $11 = 1;
        private static int SDKError = 0;
        private static int e1 = 0;

        @SerializedName("NotAvailableInOSVersion")
        public static final valueOf findFromException;
        private static int getValue = 1;
        private static int isTokenNullOrEmpty = 0;
        private static int toString = 1;

        @SerializedName("AccessDenied")
        public static final valueOf valueOf;
        private static final /* synthetic */ valueOf[] values;

        static {
            findFromException();
            Object[] objArr = new Object[1];
            a(5 - (ViewConfiguration.getTapTimeout() >> 16), "\n￼\ufffa\ufffa\ufff8\ufffb￼\u0000\u0005￼\ufffb\u0016\n", true, (ViewConfiguration.getPressedStateDuration() >> 16) + 13, 156 - ExpandableListView.getPackedPositionGroup(0L), objArr);
            valueOf = new valueOf(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            a(20 - TextUtils.indexOf("", ""), "\ufffb\ufffe\ufff3\ufff4\ufffe\ufff7\u0011\ufffb\u0000\u0011\u0001\u0005\u0011\b\ufff7\u0004\u0005\ufffb\u0001\u0000\u0000\u0001\u0006\u0011\ufff3\b\ufff3", false, ExpandableListView.getPackedPositionChild(0L) + 28, Gravity.getAbsoluteGravity(0, 0) + 161, objArr2);
            findFromException = new valueOf(((String) objArr2[0]).intern(), 1);
            values = e1();
            isTokenNullOrEmpty = (toString + 45) % 128;
        }

        private valueOf(String str, int i2) {
            super(str, i2);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x013f  */
        /* JADX WARN: Code duplicated, block: B:39:0x0140  */
        private static void a(int i2, String str, boolean z, int i3, int i4, Object[] objArr) throws Throwable {
            Throwable cause;
            int i5;
            int i6 = $10 + 115;
            $11 = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            com.b.a.getValue getvalue = new com.b.a.getValue();
            char[] cArr = new char[i3];
            getvalue.values = 0;
            while (true) {
                int i7 = getvalue.values;
                if (i7 >= i3) {
                    break;
                }
                $11 = ($10 + 83) % 128;
                char c2 = charArray[i7];
                getvalue.SDKError = c2;
                char c3 = (char) (i4 + c2);
                cArr[i7] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(SDKError)};
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-165184503);
                    if (objFindFromException == null) {
                        char cMyTid = (char) ((Process.myTid() >> 22) + 4059);
                        int iIndexOf = TextUtils.indexOf("", "", 0) + 491;
                        int iGreen = 41 - Color.green(0);
                        i5 = 1435115697;
                        Class cls = Integer.TYPE;
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values(cMyTid, iIndexOf, iGreen, 309304559, false, "j", new Class[]{cls, cls});
                    } else {
                        i5 = 1435115697;
                    }
                    cArr[i7] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {getvalue, getvalue};
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(i5);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((Process.getThreadPriority(0) + 20) >> 6), 379 - (KeyEvent.getMaxKeyCode() >> 16), Color.argb(0, 0, 0, 0) + 44, -1312636841, false, "f", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException2).invoke(null, objArr3);
                } catch (Throwable th) {
                    cause = th.getCause();
                    if (cause != null) {
                        throw th;
                    }
                    throw cause;
                }
                cause = th.getCause();
                if (cause != null) {
                    throw th;
                }
                throw cause;
            }
            if (i2 > 0) {
                getvalue.e1 = i2;
                char[] cArr2 = new char[i3];
                System.arraycopy(cArr, 0, cArr2, 0, i3);
                int i8 = getvalue.e1;
                System.arraycopy(cArr2, 0, cArr, i3 - i8, i8);
                int i9 = getvalue.e1;
                System.arraycopy(cArr2, i9, cArr, 0, i3 - i9);
            }
            if (z) {
                $10 = ($11 + 115) % 128;
                char[] cArr3 = new char[i3];
                getvalue.values = 0;
                while (true) {
                    int i10 = getvalue.values;
                    if (i10 >= i3) {
                        break;
                    }
                    cArr3[i10] = cArr[(i3 - i10) - 1];
                    Object[] objArr4 = {getvalue, getvalue};
                    Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1435115697);
                    if (objFindFromException3 == null) {
                        objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), KeyEvent.getDeadChar(0, 0) + 379, 44 - Color.argb(0, 0, 0, 0), -1312636841, false, "f", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException3).invoke(null, objArr4);
                }
                $11 = ($10 + 111) % 128;
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
            $11 = ($10 + 25) % 128;
        }

        private static /* synthetic */ valueOf[] e1() {
            int i2 = e1;
            valueOf[] valueofArr = {valueOf, findFromException};
            int i3 = i2 + 51;
            getValue = i3 % 128;
            if (i3 % 2 != 0) {
                return valueofArr;
            }
            throw null;
        }

        public static void findFromException() {
            SDKError = 1254674964;
        }

        public static valueOf valueOf(String str) {
            e1 = (getValue + 9) % 128;
            valueOf valueof = (valueOf) Enum.valueOf(valueOf.class, str);
            int i2 = e1 + 29;
            getValue = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 37 / 0;
            }
            return valueof;
        }

        public static valueOf[] values() {
            valueOf[] valueofArr;
            int i2 = e1 + 25;
            getValue = i2 % 128;
            if (i2 % 2 == 0) {
                valueofArr = (valueOf[]) values.clone();
                int i3 = 82 / 0;
            } else {
                valueofArr = (valueOf[]) values.clone();
            }
            int i4 = e1 + 37;
            getValue = i4 % 128;
            if (i4 % 2 != 0) {
                return valueofArr;
            }
            throw null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes.dex */
    public static final class e1 {
        private static int $10 = 0;
        private static int $11 = 1;
        public static final e1 SDKError;
        private static int WAFToken = 1;
        public static final e1 e1;
        public static final e1 findFromException;
        private static int getMaxErrorTokenRefreshDelayMSec = 1;
        private static int getMetricName;
        private static int getValue;
        private static final /* synthetic */ e1[] isTokenNullOrEmpty;
        private static int toString;
        public static final e1 valueOf;
        public static final e1 values;

        static {
            SDKError();
            Object[] objArr = new Object[1];
            a(Color.rgb(0, 0, 0) + 16777224, "￭\ufff4\ufff1 ￭\u001f\ufff4%#\ufff4\ufff3\u001e\ufff3\u001e\ufff3\ufff5\ufff4\ufff5￭\ufff6\u001e\ufff4\ufff0\u001e\ufff1\u001e\uffef￮\ufff4\uffef\ufff0\ufff5￭!\ufff4￮\ufff5\ufff3#\ufff1\ufff5\ufff1#\ufff2\ufff5￮!\u001e\ufff3\uffef\ufff2\ufff3\uffef\"\ufff6\u001e￭\ufff5\u001e\ufff0\"# ￭#", true, 65 - TextUtils.getOffsetBefore("", 0), 162 - Process.getGidForName(""), objArr);
            valueOf = new e1(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            a(29 - (Process.myTid() >> 22), "\u001b\ufff0\u001d￪\u001d\u001b\ufff0\u001c￭\u001e￭￭\u0019\u001a￨\ufff0\u001d￮￭￮\u001e\u001c\uffef￭\ufff1\u001e￪\uffef ￪￨￨￫\u001e￪\u001a￩￮￪\u0019\ufff0￨\u001a￬￭\u001c￫\uffef￪\u001a\u001e\u001a￫\u0019\u001a\u001c\uffef\ufff0￮\ufff1￭\u001a\u001b\u001b\uffef", true, View.combineMeasuredStates(0, 0) + 65, 168 - View.combineMeasuredStates(0, 0), objArr2);
            e1 = new e1(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            a((ViewConfiguration.getJumpTapTimeout() >> 16) + 44, "\u0019\u001d￫￩￮￮￨\uffef￪\u001b\ufff1\u001a￮\u001d\u001e\u0019\u001c￬\u001b\uffef￩￪\ufff0\u0019\u001a\u001e\u001c￬\u0019￪\ufff0\ufff0\ufff0\uffef\u001a￭￫\u001e￫￮\u001a\ufff1\u0019 \u001c￩\u001c￪\u001e￪\u001b￨\uffef￫\u001a\u001e\u001b￩￮\uffef￪￬\ufff1\u001e￭", true, (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 65, Gravity.getAbsoluteGravity(0, 0) + 168, objArr3);
            SDKError = new e1(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            a(TextUtils.indexOf("", "", 0) + 25, "\ufff0￭\u001b￬￬￨\u001a￨\uffe7\u001b￫\uffe7\ufff0\u0018\uffef\u001a￩\ufff0\u0019￩￨￬\u001b￪\u0019\u001f\u0019\ufff0￪￫\u0019\ufff0￩\u0019￩\u0019\u0019￬￨\u001c\u0019\u0019￪\uffef\u0018\u001c￭\u001b\u001b\u001a\u001a￭\u0018\u001c￬\u001d\ufff0￭￭\uffe7\u0018\u001b￫￮\u0019", false, 64 - ExpandableListView.getPackedPositionChild(0L), 169 - Color.alpha(0), objArr4);
            findFromException = new e1(((String) objArr4[0]).intern(), 3);
            Object[] objArr5 = new Object[1];
            a(28 - TextUtils.indexOf("", "", 0), "\u001b\u001b￬\uffe7\uffef\uffe7\uffe7￫\uffe7\uffe7\uffef￬￦\u001a\u0019\u0018\u0018￫￨\u001a￩\u0019￪￮\u0019\u001b￨￫\u001e\u0017\uffef\u001c\u0017\u0017\u001c\u001c\u001a￩\uffe7\u0018￪\u001a￫\u001b\u001a\u001b￨\u0017￨\u001b\uffe7\uffef\u001a￨\u001a￭\u001c\u001a￫￨￫\u001c￬￬\u001c", false, TextUtils.indexOf((CharSequence) "", '0') + 66, (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 170, objArr5);
            values = new e1(((String) objArr5[0]).intern(), 4);
            isTokenNullOrEmpty = valueOf();
            int i2 = toString + 97;
            getMaxErrorTokenRefreshDelayMSec = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        private e1(String str, int i2) {
            super(str, i2);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static e1 SDKError(String str) throws Throwable {
            switch (str.hashCode()) {
                case -1885793887:
                    Object[] objArr = new Object[1];
                    a(TextUtils.indexOf("", "", 0, 0) + 8, "￭\ufff4\ufff1 ￭\u001f\ufff4%#\ufff4\ufff3\u001e\ufff3\u001e\ufff3\ufff5\ufff4\ufff5￭\ufff6\u001e\ufff4\ufff0\u001e\ufff1\u001e\uffef￮\ufff4\uffef\ufff0\ufff5￭!\ufff4￮\ufff5\ufff3#\ufff1\ufff5\ufff1#\ufff2\ufff5￮!\u001e\ufff3\uffef\ufff2\ufff3\uffef\"\ufff6\u001e￭\ufff5\u001e\ufff0\"# ￭#", true, 65 - (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), 163 - ((Process.getThreadPriority(0) + 20) >> 6), objArr);
                    if (str.equals(((String) objArr[0]).intern())) {
                        return valueOf;
                    }
                    Object[] objArr2 = new Object[1];
                    a((Process.myTid() >> 22) + 5, "\u0014\u0013\u0010\u0013\ufffaￌ\u0018ￊￌￅ\n\u0015\u001e\u0019ￅ\n\u0015\u001e\ufff9\n\f\u0013\n\u0011\u0011\u0006\r￨ￅ\u0013\u001c", true, 31 - (Process.myPid() >> 22), 187 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr2);
                    a.m(((String) objArr2[0]).intern(), new Object[]{str});
                    return null;
                case 108626900:
                    Object[] objArr3 = new Object[1];
                    a(TextUtils.getCapsMode("", 0, 0) + 25, "\ufff0￭\u001b￬￬￨\u001a￨\uffe7\u001b￫\uffe7\ufff0\u0018\uffef\u001a￩\ufff0\u0019￩￨￬\u001b￪\u0019\u001f\u0019\ufff0￪￫\u0019\ufff0￩\u0019￩\u0019\u0019￬￨\u001c\u0019\u0019￪\uffef\u0018\u001c￭\u001b\u001b\u001a\u001a￭\u0018\u001c￬\u001d\ufff0￭￭\uffe7\u0018\u001b￫￮\u0019", false, 66 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 170 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr3);
                    if (str.equals(((String) objArr3[0]).intern())) {
                        int i2 = (WAFToken + 29) % 128;
                        getValue = i2;
                        e1 e1Var = findFromException;
                        WAFToken = (i2 + 11) % 128;
                        return e1Var;
                    }
                    Object[] objArr4 = new Object[1];
                    a((Process.myTid() >> 22) + 5, "\u0014\u0013\u0010\u0013\ufffaￌ\u0018ￊￌￅ\n\u0015\u001e\u0019ￅ\n\u0015\u001e\ufff9\n\f\u0013\n\u0011\u0011\u0006\r￨ￅ\u0013\u001c", true, 31 - (Process.myPid() >> 22), 187 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr4);
                    a.m(((String) objArr4[0]).intern(), new Object[]{str});
                    return null;
                case 124343049:
                    Object[] objArr5 = new Object[1];
                    a(43 - TextUtils.lastIndexOf("", '0'), "\u0019\u001d￫￩￮￮￨\uffef￪\u001b\ufff1\u001a￮\u001d\u001e\u0019\u001c￬\u001b\uffef￩￪\ufff0\u0019\u001a\u001e\u001c￬\u0019￪\ufff0\ufff0\ufff0\uffef\u001a￭￫\u001e￫￮\u001a\ufff1\u0019 \u001c￩\u001c￪\u001e￪\u001b￨\uffef￫\u001a\u001e\u001b￩￮\uffef￪￬\ufff1\u001e￭", true, 65 - TextUtils.getOffsetBefore("", 0), 168 - View.getDefaultSize(0, 0), objArr5);
                    if (str.equals(((String) objArr5[0]).intern())) {
                        getValue = (WAFToken + 71) % 128;
                        return SDKError;
                    }
                    Object[] objArr6 = new Object[1];
                    a((Process.myTid() >> 22) + 5, "\u0014\u0013\u0010\u0013\ufffaￌ\u0018ￊￌￅ\n\u0015\u001e\u0019ￅ\n\u0015\u001e\ufff9\n\f\u0013\n\u0011\u0011\u0006\r￨ￅ\u0013\u001c", true, 31 - (Process.myPid() >> 22), 187 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr6);
                    a.m(((String) objArr6[0]).intern(), new Object[]{str});
                    return null;
                case 865119582:
                    Object[] objArr7 = new Object[1];
                    a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 29, "\u001b\ufff0\u001d￪\u001d\u001b\ufff0\u001c￭\u001e￭￭\u0019\u001a￨\ufff0\u001d￮￭￮\u001e\u001c\uffef￭\ufff1\u001e￪\uffef ￪￨￨￫\u001e￪\u001a￩￮￪\u0019\ufff0￨\u001a￬￭\u001c￫\uffef￪\u001a\u001e\u001a￫\u0019\u001a\u001c\uffef\ufff0￮\ufff1￭\u001a\u001b\u001b\uffef", true, ExpandableListView.getPackedPositionType(0L) + 65, 168 - (Process.myPid() >> 22), objArr7);
                    if (str.equals(((String) objArr7[0]).intern())) {
                        return e1;
                    }
                    Object[] objArr8 = new Object[1];
                    a((Process.myTid() >> 22) + 5, "\u0014\u0013\u0010\u0013\ufffaￌ\u0018ￊￌￅ\n\u0015\u001e\u0019ￅ\n\u0015\u001e\ufff9\n\f\u0013\n\u0011\u0011\u0006\r￨ￅ\u0013\u001c", true, 31 - (Process.myPid() >> 22), 187 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr8);
                    a.m(((String) objArr8[0]).intern(), new Object[]{str});
                    return null;
                case 1387914477:
                    Object[] objArr9 = new Object[1];
                    a(View.getDefaultSize(0, 0) + 28, "\u001b\u001b￬\uffe7\uffef\uffe7\uffe7￫\uffe7\uffe7\uffef￬￦\u001a\u0019\u0018\u0018￫￨\u001a￩\u0019￪￮\u0019\u001b￨￫\u001e\u0017\uffef\u001c\u0017\u0017\u001c\u001c\u001a￩\uffe7\u0018￪\u001a￫\u001b\u001a\u001b￨\u0017￨\u001b\uffe7\uffef\u001a￨\u001a￭\u001c\u001a￫￨￫\u001c￬￬\u001c", false, (Process.myTid() >> 22) + 65, 171 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr9);
                    if (str.equals(((String) objArr9[0]).intern())) {
                        int i3 = getValue + 109;
                        int i4 = i3 % 128;
                        WAFToken = i4;
                        if (i3 % 2 != 0) {
                            e1 e1Var2 = values;
                            int i5 = i4 + 15;
                            getValue = i5 % 128;
                            if (i5 % 2 != 0) {
                                int i6 = 46 / 0;
                            }
                            return e1Var2;
                        }
                        return SDKError;
                    }
                    Object[] objArr10 = new Object[1];
                    a((Process.myTid() >> 22) + 5, "\u0014\u0013\u0010\u0013\ufffaￌ\u0018ￊￌￅ\n\u0015\u001e\u0019ￅ\n\u0015\u001e\ufff9\n\f\u0013\n\u0011\u0011\u0006\r￨ￅ\u0013\u001c", true, 31 - (Process.myPid() >> 22), 187 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr10);
                    a.m(((String) objArr10[0]).intern(), new Object[]{str});
                    return null;
                default:
                    Object[] objArr11 = new Object[1];
                    a((Process.myTid() >> 22) + 5, "\u0014\u0013\u0010\u0013\ufffaￌ\u0018ￊￌￅ\n\u0015\u001e\u0019ￅ\n\u0015\u001e\ufff9\n\f\u0013\n\u0011\u0011\u0006\r￨ￅ\u0013\u001c", true, 31 - (Process.myPid() >> 22), 187 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr11);
                    a.m(((String) objArr11[0]).intern(), new Object[]{str});
                    return null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0142  */
        /* JADX WARN: Code duplicated, block: B:39:0x0143  */
        private static void a(int i2, String str, boolean z, int i3, int i4, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i5;
            if (str != null) {
                $11 = ($10 + 115) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.b.a.getValue getvalue = new com.b.a.getValue();
            char[] cArr2 = new char[i3];
            getvalue.values = 0;
            int i6 = $10 + 61;
            while (true) {
                $11 = i6 % 128;
                int i7 = getvalue.values;
                if (i7 >= i3) {
                    break;
                }
                char c2 = cArr[i7];
                getvalue.SDKError = c2;
                char c3 = (char) (i4 + c2);
                cArr2[i7] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(getMetricName)};
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-165184503);
                    if (objFindFromException == null) {
                        char touchSlop = (char) (4059 - (ViewConfiguration.getTouchSlop() >> 8));
                        int scrollDefaultDelay = 491 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        i5 = 1435115697;
                        int iIndexOf = 40 - TextUtils.indexOf((CharSequence) "", '0');
                        Class cls = Integer.TYPE;
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values(touchSlop, scrollDefaultDelay, iIndexOf, 309304559, false, "j", new Class[]{cls, cls});
                    } else {
                        i5 = 1435115697;
                    }
                    cArr2[i7] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {getvalue, getvalue};
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(i5);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), MotionEvent.axisFromString("") + 380, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 43, -1312636841, false, "f", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException2).invoke(null, objArr3);
                    i6 = $10 + 13;
                } catch (Throwable th) {
                    cause = th.getCause();
                    if (cause != null) {
                        throw th;
                    }
                    throw cause;
                }
                cause = th.getCause();
                if (cause != null) {
                    throw th;
                }
                throw cause;
            }
            if (i2 > 0) {
                getvalue.e1 = i2;
                char[] cArr3 = new char[i3];
                System.arraycopy(cArr2, 0, cArr3, 0, i3);
                int i8 = getvalue.e1;
                System.arraycopy(cArr3, 0, cArr2, i3 - i8, i8);
                int i9 = getvalue.e1;
                System.arraycopy(cArr3, i9, cArr2, 0, i3 - i9);
            }
            if (z) {
                $11 = ($10 + 47) % 128;
                char[] cArr4 = new char[i3];
                getvalue.values = 0;
                while (true) {
                    int i10 = getvalue.values;
                    if (i10 >= i3) {
                        break;
                    }
                    cArr4[i10] = cArr2[(i3 - i10) - 1];
                    Object[] objArr4 = {getvalue, getvalue};
                    Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1435115697);
                    if (objFindFromException3 == null) {
                        objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) View.resolveSize(0, 0), 379 - KeyEvent.getDeadChar(0, 0), 44 - ExpandableListView.getPackedPositionType(0L), -1312636841, false, "f", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        public static e1 valueOf(String str) {
            int i2 = getValue + 11;
            WAFToken = i2 % 128;
            int i3 = i2 % 2;
            e1 e1Var = (e1) Enum.valueOf(e1.class, str);
            if (i3 == 0) {
                int i4 = 85 / 0;
            }
            int i5 = getValue + 17;
            WAFToken = i5 % 128;
            if (i5 % 2 != 0) {
                return e1Var;
            }
            throw null;
        }

        public static e1[] values() {
            getValue = (WAFToken + 59) % 128;
            e1[] e1VarArr = (e1[]) isTokenNullOrEmpty.clone();
            getValue = (WAFToken + 9) % 128;
            return e1VarArr;
        }

        @Override // java.lang.Enum
        public final String toString() throws Throwable {
            int i2 = AnonymousClass5.values[ordinal()];
            if (i2 == 1) {
                Object[] objArr = new Object[1];
                a(Color.alpha(0) + 8, "￭\ufff4\ufff1 ￭\u001f\ufff4%#\ufff4\ufff3\u001e\ufff3\u001e\ufff3\ufff5\ufff4\ufff5￭\ufff6\u001e\ufff4\ufff0\u001e\ufff1\u001e\uffef￮\ufff4\uffef\ufff0\ufff5￭!\ufff4￮\ufff5\ufff3#\ufff1\ufff5\ufff1#\ufff2\ufff5￮!\u001e\ufff3\uffef\ufff2\ufff3\uffef\"\ufff6\u001e￭\ufff5\u001e\ufff0\"# ￭#", true, 65 - Gravity.getAbsoluteGravity(0, 0), 163 - ((Process.getThreadPriority(0) + 20) >> 6), objArr);
                return ((String) objArr[0]).intern();
            }
            if (i2 == 2) {
                Object[] objArr2 = new Object[1];
                a((ViewConfiguration.getWindowTouchSlop() >> 8) + 29, "\u001b\ufff0\u001d￪\u001d\u001b\ufff0\u001c￭\u001e￭￭\u0019\u001a￨\ufff0\u001d￮￭￮\u001e\u001c\uffef￭\ufff1\u001e￪\uffef ￪￨￨￫\u001e￪\u001a￩￮￪\u0019\ufff0￨\u001a￬￭\u001c￫\uffef￪\u001a\u001e\u001a￫\u0019\u001a\u001c\uffef\ufff0￮\ufff1￭\u001a\u001b\u001b\uffef", true, 64 - ImageFormat.getBitsPerPixel(0), 168 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr2);
                return ((String) objArr2[0]).intern();
            }
            if (i2 == 3) {
                Object[] objArr3 = new Object[1];
                a(44 - ExpandableListView.getPackedPositionType(0L), "\u0019\u001d￫￩￮￮￨\uffef￪\u001b\ufff1\u001a￮\u001d\u001e\u0019\u001c￬\u001b\uffef￩￪\ufff0\u0019\u001a\u001e\u001c￬\u0019￪\ufff0\ufff0\ufff0\uffef\u001a￭￫\u001e￫￮\u001a\ufff1\u0019 \u001c￩\u001c￪\u001e￪\u001b￨\uffef￫\u001a\u001e\u001b￩￮\uffef￪￬\ufff1\u001e￭", true, Gravity.getAbsoluteGravity(0, 0) + 65, 168 - TextUtils.getOffsetBefore("", 0), objArr3);
                return ((String) objArr3[0]).intern();
            }
            if (i2 == 4) {
                Object[] objArr4 = new Object[1];
                a(ExpandableListView.getPackedPositionGroup(0L) + 25, "\ufff0￭\u001b￬￬￨\u001a￨\uffe7\u001b￫\uffe7\ufff0\u0018\uffef\u001a￩\ufff0\u0019￩￨￬\u001b￪\u0019\u001f\u0019\ufff0￪￫\u0019\ufff0￩\u0019￩\u0019\u0019￬￨\u001c\u0019\u0019￪\uffef\u0018\u001c￭\u001b\u001b\u001a\u001a￭\u0018\u001c￬\u001d\ufff0￭￭\uffe7\u0018\u001b￫￮\u0019", false, 65 - (Process.myTid() >> 22), Color.rgb(0, 0, 0) + 16777385, objArr4);
                String strIntern = ((String) objArr4[0]).intern();
                WAFToken = (getValue + 125) % 128;
                return strIntern;
            }
            if (i2 != 5) {
                return name();
            }
            Object[] objArr5 = new Object[1];
            a(28 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u001b\u001b￬\uffe7\uffef\uffe7\uffe7￫\uffe7\uffe7\uffef￬￦\u001a\u0019\u0018\u0018￫￨\u001a￩\u0019￪￮\u0019\u001b￨￫\u001e\u0017\uffef\u001c\u0017\u0017\u001c\u001c\u001a￩\uffe7\u0018￪\u001a￫\u001b\u001a\u001b￨\u0017￨\u001b\uffe7\uffef\u001a￨\u001a￭\u001c\u001a￫￨￫\u001c￬￬\u001c", false, 'q' - AndroidCharacter.getMirror('0'), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 170, objArr5);
            String strIntern2 = ((String) objArr5[0]).intern();
            int i3 = WAFToken + 91;
            getValue = i3 % 128;
            if (i3 % 2 == 0) {
                return strIntern2;
            }
            throw null;
        }

        private static /* synthetic */ e1[] valueOf() {
            int i2 = (getValue + 95) % 128;
            WAFToken = i2;
            e1[] e1VarArr = {valueOf, e1, SDKError, findFromException, values};
            int i3 = i2 + 19;
            getValue = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 0 / 0;
            }
            return e1VarArr;
        }

        public static void SDKError() {
            getMetricName = 1254674983;
        }
    }
}
