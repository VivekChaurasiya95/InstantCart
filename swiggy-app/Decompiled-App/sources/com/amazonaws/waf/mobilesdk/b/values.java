package com.amazonaws.waf.mobilesdk.b;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.b.a.getApplicationIntegrationURL;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class values {
    private static int $10 = 0;
    private static int $11 = 1;
    private static boolean SDKError = false;
    private static int e1 = 0;
    private static char[] findFromException = null;
    private static int getValue = 1;
    private static int isTokenNullOrEmpty = 1;
    private static int toString;
    private static int valueOf;
    private static boolean values;

    static {
        values();
        TextUtils.indexOf("", "");
        ViewConfiguration.getEdgeSlop();
        ViewConfiguration.getWindowTouchSlop();
        ViewConfiguration.getTouchSlop();
        Gravity.getAbsoluteGravity(0, 0);
        SystemClock.elapsedRealtime();
        Process.getElapsedCpuTime();
        ExpandableListView.getPackedPositionChild(0L);
        Process.myTid();
        View.MeasureSpec.getMode(0);
        Collections.unmodifiableList(Arrays.asList(new UUID(-1301668207276963122L, -6645017420763422227L), new UUID(-1301668207276963122L, -6645017420763422227L), new UUID(1186680826959645954L, -5988876978535335093L), new UUID(-2129748144642739255L, 8654423357094679310L)));
        new HashMap();
        toString = (getValue + 43) % 128;
    }

    public static String SDKError(String str) throws Throwable {
        StringBuilder sb = new StringBuilder(str);
        Object[] objArr = new Object[1];
        a(null, null, 126 - TextUtils.lastIndexOf("", '0'), "\u008e\u008d\u008c\u008b\u008a\u0089\u0081\u0088\u0087\u0081\u0086\u0086\u0085\u0084\u0081\u0083\u0082\u0081", objArr);
        sb.append(((String) objArr[0]).intern());
        String string = sb.toString();
        isTokenNullOrEmpty = (valueOf + 63) % 128;
        return string;
    }

    private static void a(int[] iArr, String str, int i2, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        getApplicationIntegrationURL getapplicationintegrationurl = new getApplicationIntegrationURL();
        char[] cArr = findFromException;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                $11 = ($10 + 65) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(831537656);
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 59177), 239 - MotionEvent.axisFromString(""), 44 - (Process.myTid() >> 22), -707223266, false, "e", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(e1)};
        Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(831597238);
        if (objFindFromException2 == null) {
            objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (Color.alpha(0) + 59176), 240 - View.MeasureSpec.makeMeasureSpec(0, 0), 44 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), -707147184, false, "g", new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objFindFromException2).invoke(null, objArr3)).intValue();
        if (values) {
            int length2 = bArr.length;
            getapplicationintegrationurl.valueOf = length2;
            char[] cArr3 = new char[length2];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i4 = getapplicationintegrationurl.values;
                int i5 = getapplicationintegrationurl.valueOf;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                Object[] objArr4 = {getapplicationintegrationurl, getapplicationintegrationurl};
                Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1858762419);
                if (objFindFromException3 == null) {
                    objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), View.combineMeasuredStates(0, 0) + 379, 44 - View.resolveSize(0, 0), -1971153323, false, "h", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException3).invoke(null, objArr4);
            }
        } else {
            if (!SDKError) {
                int length3 = iArr.length;
                getapplicationintegrationurl.valueOf = length3;
                char[] cArr4 = new char[length3];
                getapplicationintegrationurl.values = 0;
                while (true) {
                    int i6 = getapplicationintegrationurl.values;
                    int i7 = getapplicationintegrationurl.valueOf;
                    if (i6 >= i7) {
                        break;
                    }
                    cArr4[i6] = (char) (cArr[iArr[(i7 - 1) - i6] - i2] - iIntValue);
                    getapplicationintegrationurl.values = i6 + 1;
                }
                objArr[0] = new String(cArr4);
                int i8 = $10 + 9;
                $11 = i8 % 128;
                if (i8 % 2 == 0) {
                    throw null;
                }
                return;
            }
            $11 = ($10 + 69) % 128;
            int length4 = charArray.length;
            getapplicationintegrationurl.valueOf = length4;
            char[] cArr5 = new char[length4];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i9 = getapplicationintegrationurl.values;
                int i10 = getapplicationintegrationurl.valueOf;
                if (i9 >= i10) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i9] = (char) (cArr[charArray[(i10 - 1) - i9] - i2] - iIntValue);
                Object[] objArr5 = {getapplicationintegrationurl, getapplicationintegrationurl};
                Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1858762419);
                if (objFindFromException4 == null) {
                    objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) Drawable.resolveOpacity(0, 0), 380 - (AudioTrack.getMaxVolume() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMaxVolume() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 43, -1971153323, false, "h", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException4).invoke(null, objArr5);
            }
        }
    }

    public static String findFromException(com.amazonaws.waf.mobilesdk.c.SDKError.e1 e1Var, String str) throws Throwable {
        int i2 = isTokenNullOrEmpty + 45;
        valueOf = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = new Object[1];
            a(null, null, (Process.myTid() >> 22) + 127, "\u0083\u0094\u0081\u0093\u0081\u0089\u0098\u0090\u0083\u0083\u0089\u0097\u0081\u0088\u0087\u0088\u0088\u0096\u0081\u0095\u0083\u0094\u0081\u0093\u0081\u0089\u0092\u0087\u0091\u0081\u0083\u0085\u008c\u0090\u008c\u008f", objArr);
            return String.format(((String) objArr[0]).intern(), e1Var, str);
        }
        Object[] objArr2 = new Object[1];
        a(null, null, 79 / (Process.myTid() % 12), "\u0083\u0094\u0081\u0093\u0081\u0089\u0098\u0090\u0083\u0083\u0089\u0097\u0081\u0088\u0087\u0088\u0088\u0096\u0081\u0095\u0083\u0094\u0081\u0093\u0081\u0089\u0092\u0087\u0091\u0081\u0083\u0085\u008c\u0090\u008c\u008f", objArr2);
        String strIntern = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[5];
        objArr3[0] = e1Var;
        objArr3[0] = str;
        return String.format(strIntern, objArr3);
    }

    public static void values() {
        findFromException = new char[]{33141, 33082, 33216, 33223, 33230, 33081, 33220, 33219, 33086, 33222, 33221, 33217, 33226, 33031, 33056, 33074, 33040, 33073, 33035, 33150, 33145, 33054, 33062, 33084, 33072, 33231, 33028, 33087};
        e1 = 1566736725;
        SDKError = true;
        values = true;
    }
}
