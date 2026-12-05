package com.amazonaws.waf.mobilesdk.b;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazonaws.waf.mobilesdk.token.WAFConfiguration;
import com.b.a.getApplicationIntegrationURL;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SDKError {
    private static int $10 = 0;
    private static int $11 = 1;
    private static boolean SDKError = false;
    private static int e1 = 0;
    private static char[] findFromException = null;
    private static int getMetricName = 0;
    private static int getValue = 1;
    private static int isTokenNullOrEmpty = 1;
    private static int valueOf;
    private static boolean values;

    static {
        findFromException();
        getMetricName = (getValue + 91) % 128;
    }

    private static void a(int[] iArr, String str, int i2, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        float f2;
        char[] cArr;
        String str3 = str2;
        int i4 = $10 + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
        $11 = i4 % 128;
        Object bytes = str3;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $11 = ($10 + 47) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        getApplicationIntegrationURL getapplicationintegrationurl = new getApplicationIntegrationURL();
        char[] cArr3 = findFromException;
        Class cls = Integer.TYPE;
        int i5 = 59176;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i6])};
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(831537656);
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (i5 - View.resolveSize(0, 0)), 240 - (TypedValue.complexToFraction(0, f3, f3) > f3 ? 1 : (TypedValue.complexToFraction(0, f3, f3) == f3 ? 0 : -1)), 43 - ((byte) KeyEvent.getModifierMetaStateMask()), -707223266, false, "e", new Class[]{cls});
                    }
                    cArr4[i6] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    i6++;
                    i5 = i5;
                    f3 = f3;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            i3 = i5;
            f2 = f3;
            $10 = ($11 + 61) % 128;
            cArr3 = cArr4;
        } else {
            i3 = 59176;
            f2 = 0.0f;
        }
        Object[] objArr3 = {Integer.valueOf(e1)};
        Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(831597238);
        if (objFindFromException2 == null) {
            objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (TextUtils.indexOf("", "", 0, 0) + i3), 240 - (ViewConfiguration.getScrollBarSize() >> 8), View.resolveSize(0, 0) + 44, -707147184, false, "g", new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objFindFromException2).invoke(null, objArr3)).intValue();
        if (SDKError) {
            int i7 = $11 + 113;
            $10 = i7 % 128;
            if (i7 % 2 != 0) {
                int length2 = bArr.length;
                getapplicationintegrationurl.valueOf = length2;
                cArr = new char[length2];
                getapplicationintegrationurl.values = 1;
            } else {
                int length3 = bArr.length;
                getapplicationintegrationurl.valueOf = length3;
                cArr = new char[length3];
                getapplicationintegrationurl.values = 0;
            }
            while (true) {
                int i8 = getapplicationintegrationurl.values;
                int i9 = getapplicationintegrationurl.valueOf;
                if (i8 >= i9) {
                    objArr[0] = new String(cArr);
                    return;
                }
                $11 = ($10 + 23) % 128;
                cArr[i8] = (char) (cArr3[bArr[(i9 - 1) - i8] + i2] - iIntValue);
                Object[] objArr4 = {getapplicationintegrationurl, getapplicationintegrationurl};
                Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1858762419);
                if (objFindFromException3 == null) {
                    objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), (AudioTrack.getMaxVolume() > f2 ? 1 : (AudioTrack.getMaxVolume() == f2 ? 0 : -1)) + 378, 44 - (ViewConfiguration.getFadingEdgeLength() >> 16), -1971153323, false, "h", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException3).invoke(null, objArr4);
            }
        } else if (values) {
            int length4 = cArr2.length;
            getapplicationintegrationurl.valueOf = length4;
            char[] cArr5 = new char[length4];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i10 = getapplicationintegrationurl.values;
                int i11 = getapplicationintegrationurl.valueOf;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i10] = (char) (cArr3[cArr2[(i11 - 1) - i10] - i2] - iIntValue);
                Object[] objArr5 = {getapplicationintegrationurl, getapplicationintegrationurl};
                Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1858762419);
                if (objFindFromException4 == null) {
                    objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) Color.blue(0), 379 - Color.green(0), 44 - (ViewConfiguration.getJumpTapTimeout() >> 16), -1971153323, false, "h", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException4).invoke(null, objArr5);
            }
        } else {
            int length5 = iArr.length;
            getapplicationintegrationurl.valueOf = length5;
            char[] cArr6 = new char[length5];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i12 = getapplicationintegrationurl.values;
                int i13 = getapplicationintegrationurl.valueOf;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i12] = (char) (cArr3[iArr[(i13 - 1) - i12] - i2] - iIntValue);
                    getapplicationintegrationurl.values = i12 + 1;
                }
            }
        }
    }

    public static void findFromException() {
        findFromException = new char[]{32827, 32976, 32975, 32972, 32978, 32971, 32782, 32986, 32977, 32984, 32987, 32989, 32983, 32969, 32804, 32815, 32973, 32970, 32998, 32990, 32988, 32968, 32830, 32979, 32816, 32829, 32981, 32823, 32811, 32985, 32982};
        e1 = 1566736494;
        values = true;
        SDKError = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[Catch: Exception -> 0x0025, e1 -> 0x0027, valueOf -> 0x002a, SecurityException -> 0x002d, findFromException -> 0x0030, PHI: r0
  0x0041: PHI (r0v5 com.amazonaws.waf.mobilesdk.publicmodel.getValue$SDKError) = 
  (r0v4 com.amazonaws.waf.mobilesdk.publicmodel.getValue$SDKError)
  (r0v9 com.amazonaws.waf.mobilesdk.publicmodel.getValue$SDKError)
 binds: [B:21:0x003f, B:6:0x0020] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #3 {e1 -> 0x0027, findFromException -> 0x0030, valueOf -> 0x002a, SecurityException -> 0x002d, Exception -> 0x0025, blocks: (B:5:0x001f, B:23:0x0077, B:22:0x0041), top: B:32:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0077 A[Catch: Exception -> 0x0025, e1 -> 0x0027, valueOf -> 0x002a, SecurityException -> 0x002d, findFromException -> 0x0030, PHI: r0
  0x0077: PHI (r0v7 com.amazonaws.waf.mobilesdk.publicmodel.getValue$SDKError) = 
  (r0v4 com.amazonaws.waf.mobilesdk.publicmodel.getValue$SDKError)
  (r0v9 com.amazonaws.waf.mobilesdk.publicmodel.getValue$SDKError)
 binds: [B:21:0x003f, B:6:0x0020] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {e1 -> 0x0027, findFromException -> 0x0030, valueOf -> 0x002a, SecurityException -> 0x002d, Exception -> 0x0025, blocks: (B:5:0x001f, B:23:0x0077, B:22:0x0041), top: B:32:0x001f }] */
    private static com.amazonaws.waf.mobilesdk.publicmodel.getValue valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.values valuesVar, e1<com.amazonaws.waf.mobilesdk.c.findFromException> e1Var) throws Throwable {
        com.amazonaws.waf.mobilesdk.publicmodel.getValue.SDKError sDKErrorFindFromException;
        int i2 = isTokenNullOrEmpty + 73;
        valueOf = i2 % 128;
        if (i2 % 2 != 0) {
            sDKErrorFindFromException = com.amazonaws.waf.mobilesdk.publicmodel.getValue.valueOf().findFromException(valuesVar.valueOf());
            try {
                int i3 = 85 / 0;
                if (e1Var == null) {
                    com.amazonaws.waf.mobilesdk.publicmodel.getValue.SDKError sDKErrorValueOf = sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.valueOf);
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    a(null, null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u0087\u008f\u0087\u0085\u0083\u0082\u008e\u008d\u008c\u0087\u0086\u0088\u0083\u008b\u0085\u0083\u008a\u0086\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
                    sb.append(((String) objArr[0]).intern());
                    sb.append(valuesVar.valueOf());
                    sDKErrorValueOf.values(sb.toString());
                } else {
                    sDKErrorFindFromException.e1(e1Var.get().valueOf());
                    valueOf = (isTokenNullOrEmpty + 1) % 128;
                }
            } catch (com.amazonaws.waf.mobilesdk.d.e1 e2) {
                Object[] objArr2 = new Object[1];
                a(null, null, TextUtils.indexOf("", "", 0, 0) + 127, "\u0087\u0095\u0089\u0096\u0087\u0092\u0086\u0095\u0095\u008b\u0091\u0091\u0089\u0087\u0082\u0089\u008d\u0088\u0094\u0086\u0091\u0093\u0086\u0087\u0085\u0083\u0082\u0095\u0086\u0088\u0082\u009c\u0087\u009b\u0092\u009a", objArr2);
                ((String) objArr2[0]).intern();
                valuesVar.valueOf();
                sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.valueOf).values(e2.getMessage());
            } catch (com.amazonaws.waf.mobilesdk.d.findFromException e3) {
                Object[] objArr3 = new Object[1];
                a(null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, "\u0087\u0095\u0089\u0096\u0087\u0092\u0086\u0095\u0095\u008b\u0091\u0091\u0089\u0087\u0082\u0089\u008d\u0088\u0094\u0086\u0091\u0093\u0086\u0087\u0092\u0086\u008d\u0082\u0086\u0092\u0087\u008c\u008c\u0086\u0091\u0091\u0090", objArr3);
                ((String) objArr3[0]).intern();
                valuesVar.valueOf();
                sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.e1).values(e3.getMessage());
            } catch (com.amazonaws.waf.mobilesdk.d.valueOf e4) {
                Object[] objArr4 = new Object[1];
                a(null, null, 127 - ExpandableListView.getPackedPositionGroup(0L), "\u0087\u0095\u0089\u0096\u0087\u0092\u0086\u0095\u0095\u008b\u0091\u0091\u0089\u0087\u0082\u0089\u008d\u0088\u0094\u0086\u0091\u0093\u0086\u0087\u0086\u0085\u0084\u008d\u0088\u0083\u0094\u0098\u0089\u0091\u0087\u0088\u0089\u0099", objArr4);
                ((String) objArr4[0]).intern();
                valuesVar.valueOf();
                sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.findFromException).values(e4.getMessage());
            } catch (SecurityException e5) {
                Object[] objArr5 = new Object[1];
                a(null, null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0087\u0085\u0083\u0082\u008e\u008d\u008c\u0087\u008e\u0082\u008d\u0088\u0083\u008b\u0085\u0083\u008a\u0086\u0087\u0095\u0089\u0096\u0087\u008e\u0082\u008d\u008c\u008c\u008d\u0098\u0087\u0082\u0089\u008d\u008c\u008c\u008d\u0098\u0095\u0086\u0097", objArr5);
                ((String) objArr5[0]).intern();
                valuesVar.valueOf();
                sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.e1).values(e5.getMessage());
            } catch (Exception e6) {
                Object[] objArr6 = new Object[1];
                a(null, null, (Process.myPid() >> 22) + 127, "\u0087\u0085\u0083\u0082\u008e\u008d\u008c\u0087\u008e\u0082\u008d\u0088\u0083\u008b\u0085\u0083\u008a\u0086\u0087\u0086\u0085\u008d\u009f\u009e\u0087\u0092\u0086\u0095\u0095\u008b\u0091\u0091\u0089\u0087\u0082\u0089\u008d\u0088\u0094\u0086\u0091\u0093\u009d", objArr6);
                ((String) objArr6[0]).intern();
                valuesVar.valueOf();
                sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.valueOf).values(e6.getMessage());
            }
        } else {
            sDKErrorFindFromException = com.amazonaws.waf.mobilesdk.publicmodel.getValue.valueOf().findFromException(valuesVar.valueOf());
            if (e1Var == null) {
                com.amazonaws.waf.mobilesdk.publicmodel.getValue.SDKError sDKErrorValueOf2 = sDKErrorFindFromException.valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1.valueOf);
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr7 = new Object[1];
                a(null, null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u0087\u008f\u0087\u0085\u0083\u0082\u008e\u008d\u008c\u0087\u0086\u0088\u0083\u008b\u0085\u0083\u008a\u0086\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr7);
                sb2.append(((String) objArr7[0]).intern());
                sb2.append(valuesVar.valueOf());
                sDKErrorValueOf2.values(sb2.toString());
            } else {
                sDKErrorFindFromException.e1(e1Var.get().valueOf());
                valueOf = (isTokenNullOrEmpty + 1) % 128;
            }
        }
        return sDKErrorFindFromException.SDKError();
    }

    public static List<com.amazonaws.waf.mobilesdk.publicmodel.getValue> values(Context context, WAFConfiguration wAFConfiguration) throws Throwable {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        List<getMetricName> list = null;
        try {
            List<getMetricName> listValueOf = valueOf(context, wAFConfiguration);
            try {
                Iterator<getMetricName> it = listValueOf.iterator();
                while (it.hasNext()) {
                    int i2 = valueOf + 3;
                    isTokenNullOrEmpty = i2 % 128;
                    if (i2 % 2 == 0) {
                        map.putAll(it.next().isTokenNullOrEmpty());
                        throw null;
                    }
                    map.putAll(it.next().isTokenNullOrEmpty());
                }
                Iterator it2 = Arrays.asList(com.amazonaws.waf.mobilesdk.c.SDKError.values.values()).iterator();
                while (it2.hasNext()) {
                    int i3 = isTokenNullOrEmpty + 57;
                    valueOf = i3 % 128;
                    if (i3 % 2 != 0) {
                        com.amazonaws.waf.mobilesdk.c.SDKError.values valuesVar = (com.amazonaws.waf.mobilesdk.c.SDKError.values) it2.next();
                        arrayList.add(valueOf(valuesVar, (e1<com.amazonaws.waf.mobilesdk.c.findFromException>) map.get(valuesVar)));
                        throw null;
                    }
                    com.amazonaws.waf.mobilesdk.c.SDKError.values valuesVar2 = (com.amazonaws.waf.mobilesdk.c.SDKError.values) it2.next();
                    arrayList.add(valueOf(valuesVar2, (e1<com.amazonaws.waf.mobilesdk.c.findFromException>) map.get(valuesVar2)));
                }
                for (getMetricName getmetricname : listValueOf) {
                }
                return arrayList;
            } catch (Throwable th) {
                th = th;
                list = listValueOf;
                if (list != null) {
                    for (getMetricName getmetricname2 : list) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static List<getMetricName> valueOf(Context context, WAFConfiguration wAFConfiguration) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new getValue(context, wAFConfiguration));
        arrayList.add(new WAFToken(context));
        arrayList.add(new valueOf(context));
        arrayList.add(new findFromException(context));
        int i2 = valueOf + 109;
        isTokenNullOrEmpty = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }
}
