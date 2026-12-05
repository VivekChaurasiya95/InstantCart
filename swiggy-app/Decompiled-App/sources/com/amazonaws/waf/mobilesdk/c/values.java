package com.amazonaws.waf.mobilesdk.c;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.amazonaws.waf.mobilesdk.a.e1;
import com.amazonaws.waf.mobilesdk.publicmodel.getValue;
import com.amazonaws.waf.mobilesdk.publicmodel.toString;
import com.b.a.isTokenNullOrEmpty;
import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.lang.reflect.Method;
import java.util.List;
import lombok.Generated;

/* JADX INFO: loaded from: classes.dex */
public class values {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int builder = 1;
    private static int getApplicationIntegrationURL;
    private static char[] getMetricName = {49887, 49742, 49736, 49736, 49737, 49736, 49743, 49743};

    @SerializedName("domain")
    String SDKError;

    @SerializedName("signals")
    List<getValue> WAFToken;

    @SerializedName("client")
    String e1;

    @SerializedName("challenge")
    com.amazonaws.waf.mobilesdk.publicmodel.valueOf findFromException;

    @SerializedName("v")
    String getValue;

    @SerializedName("existing_token")
    String isTokenNullOrEmpty;

    @SerializedName("metrics")
    List<toString> toString;

    @SerializedName("checksum")
    String valueOf;

    @SerializedName("solution")
    String values;

    public values(com.amazonaws.waf.mobilesdk.publicmodel.valueOf valueof, String str, String str2, String str3, String str4, List<getValue> list, String str5, List<toString> list2) throws Throwable {
        this.findFromException = valueof;
        this.values = str;
        this.valueOf = str2;
        this.e1 = str3;
        this.SDKError = str4;
        this.WAFToken = list;
        this.isTokenNullOrEmpty = str5;
        this.toString = list2;
        Object[] objArr = new Object[1];
        a("\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000", new int[]{0, 8, 177, 0}, true, objArr);
        this.getValue = ((String) objArr[0]).intern();
    }

    private static void a(String str, int[] iArr, boolean z, Object[] objArr) throws Throwable {
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        isTokenNullOrEmpty istokennullorempty = new isTokenNullOrEmpty();
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr = getMetricName;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i6])};
                    Object objFindFromException = e1.findFromException(814089786);
                    if (objFindFromException == null) {
                        objFindFromException = e1.values((char) (2537 - TextUtils.lastIndexOf("", '0', 0)), (ViewConfiguration.getScrollBarSize() >> 8) + 336, ((Process.getThreadPriority(0) + 20) >> 6) + 43, -724637988, false, "p", new Class[]{cls});
                    }
                    cArr2[i6] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    i6++;
                    $11 = ($10 + 17) % 128;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i3];
        System.arraycopy(cArr, i2, cArr3, 0, i3);
        if (bArr != null) {
            $10 = ($11 + 41) % 128;
            char[] cArr4 = new char[i3];
            istokennullorempty.e1 = 0;
            char c2 = 0;
            while (true) {
                int i7 = istokennullorempty.e1;
                if (i7 >= i3) {
                    break;
                }
                if (bArr[i7] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i7]), Integer.valueOf(c2)};
                    Object objFindFromException2 = e1.findFromException(-1655089647);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = e1.values((char) (4059 - ((Process.getThreadPriority(0) + 20) >> 6)), 492 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 41 - (ViewConfiguration.getEdgeSlop() >> 16), 2031204087, false, "r", new Class[]{cls, cls});
                    }
                    cArr4[i7] = ((Character) ((Method) objFindFromException2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i7]), Integer.valueOf(c2)};
                    Object objFindFromException3 = e1.findFromException(-606826756);
                    if (objFindFromException3 == null) {
                        objFindFromException3 = e1.values((char) (59176 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 240 - Color.blue(0), 44 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1067216410, false, "t", new Class[]{cls, cls});
                    }
                    cArr4[i7] = ((Character) ((Method) objFindFromException3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[istokennullorempty.e1];
                Object[] objArr5 = {istokennullorempty, istokennullorempty};
                Object objFindFromException4 = e1.findFromException(-1000587824);
                if (objFindFromException4 == null) {
                    objFindFromException4 = e1.values((char) (4059 - (KeyEvent.getMaxKeyCode() >> 16)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 491, 41 - Color.red(0), 538238262, false, "q", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i5 > 0) {
            int i8 = $10 + 51;
            $11 = i8 % 128;
            if (i8 % 2 == 0) {
                char[] cArr5 = new char[i3];
                System.arraycopy(cArr3, 0, cArr5, 1, i3);
                System.arraycopy(cArr5, 1, cArr3, i3 * i5, i5);
                System.arraycopy(cArr5, i5, cArr3, 1, i3 << i5);
            } else {
                char[] cArr6 = new char[i3];
                System.arraycopy(cArr3, 0, cArr6, 0, i3);
                int i9 = i3 - i5;
                System.arraycopy(cArr6, 0, cArr3, i9, i5);
                System.arraycopy(cArr6, i5, cArr3, 0, i9);
            }
        }
        if (z) {
            char[] cArr7 = new char[i3];
            istokennullorempty.e1 = 0;
            while (true) {
                int i10 = istokennullorempty.e1;
                if (i10 >= i3) {
                    break;
                }
                $10 = ($11 + 35) % 128;
                cArr7[i10] = cArr3[(i3 - i10) - 1];
                istokennullorempty.e1 = i10 + 1;
            }
            cArr3 = cArr7;
        }
        if (i4 > 0) {
            $11 = ($10 + 117) % 128;
            istokennullorempty.e1 = 0;
            while (true) {
                int i11 = istokennullorempty.e1;
                if (i11 >= i3) {
                    break;
                }
                cArr3[i11] = (char) (cArr3[i11] - iArr[2]);
                istokennullorempty.e1 = i11 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Generated
    public final String SDKError() {
        int i2 = builder + 67;
        int i3 = i2 % 128;
        getApplicationIntegrationURL = i3;
        int i4 = i2 % 2;
        String str = this.e1;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 31;
        builder = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Generated
    public final List<toString> WAFToken() {
        int i2 = getApplicationIntegrationURL + 31;
        int i3 = i2 % 128;
        builder = i3;
        int i4 = i2 % 2;
        List<toString> list = this.toString;
        if (i4 == 0) {
            throw null;
        }
        getApplicationIntegrationURL = (i3 + 65) % 128;
        return list;
    }

    @Generated
    public final List<getValue> e1() {
        int i2 = (builder + 79) % 128;
        getApplicationIntegrationURL = i2;
        List<getValue> list = this.WAFToken;
        int i3 = i2 + 9;
        builder = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 64 / 0;
        }
        return list;
    }

    @Generated
    public final com.amazonaws.waf.mobilesdk.publicmodel.valueOf findFromException() {
        int i2 = (getApplicationIntegrationURL + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
        builder = i2;
        com.amazonaws.waf.mobilesdk.publicmodel.valueOf valueof = this.findFromException;
        int i3 = i2 + 43;
        getApplicationIntegrationURL = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
        }
        return valueof;
    }

    @Generated
    public final String getValue() {
        int i2 = (getApplicationIntegrationURL + 99) % 128;
        builder = i2;
        String str = this.isTokenNullOrEmpty;
        int i3 = i2 + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
        getApplicationIntegrationURL = i3 % 128;
        if (i3 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Generated
    public final String valueOf() {
        int i2 = (getApplicationIntegrationURL + 63) % 128;
        builder = i2;
        String str = this.SDKError;
        getApplicationIntegrationURL = (i2 + 63) % 128;
        return str;
    }

    @Generated
    public final String values() {
        int i2 = (getApplicationIntegrationURL + 109) % 128;
        builder = i2;
        String str = this.valueOf;
        getApplicationIntegrationURL = (i2 + 7) % 128;
        return str;
    }

    public values() {
    }
}
