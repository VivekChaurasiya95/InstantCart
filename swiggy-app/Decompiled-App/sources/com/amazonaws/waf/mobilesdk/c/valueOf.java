package com.amazonaws.waf.mobilesdk.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazonaws.waf.mobilesdk.a.e1;
import com.amazonaws.waf.mobilesdk.publicmodel.getValue;
import com.amazonaws.waf.mobilesdk.publicmodel.toString;
import com.b.a.getApplicationIntegrationURL;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class valueOf extends TypeAdapter<values> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int isTokenNullOrEmpty = 0;
    private static int toString = 1;
    private Gson findFromException;
    private static char[] values = {32908, 32905, 32910, 32917, 32906, 32915, 32904, 32924, 32912, 32922, 32925, 32918, 32916, 32914, 32909, 32921, 32896, 32927, 32923};
    private static int e1 = 1566736417;
    private static boolean SDKError = true;
    private static boolean valueOf = true;

    public valueOf(Gson gson) {
        this.findFromException = gson;
    }

    private static void a(int[] iArr, String str, int i2, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        int length;
        char[] cArr;
        int i3;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 101) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        getApplicationIntegrationURL getapplicationintegrationurl = new getApplicationIntegrationURL();
        char[] cArr3 = values;
        Class cls = Integer.TYPE;
        int i4 = 2;
        if (cArr3 != null) {
            int i5 = $10 + 99;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                length = cArr3.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr3.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                int i6 = $11 + 53;
                $10 = i6 % 128;
                if (i6 % i4 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object objFindFromException = e1.findFromException(831537656);
                        if (objFindFromException == null) {
                            objFindFromException = e1.values((char) (59176 - ExpandableListView.getPackedPositionType(0L)), 239 - ImageFormat.getBitsPerPixel(0), 44 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -707223266, false, "e", new Class[]{cls});
                        }
                        cArr[i3] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i3])};
                    Object objFindFromException2 = e1.findFromException(831537656);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = e1.values((char) (59175 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), TextUtils.lastIndexOf("", '0', 0, 0) + 241, 45 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -707223266, false, "e", new Class[]{cls});
                    }
                    cArr[i3] = ((Character) ((Method) objFindFromException2).invoke(null, objArr3)).charValue();
                    i3++;
                }
                i4 = 2;
            }
            cArr3 = cArr;
        }
        Object[] objArr4 = {Integer.valueOf(e1)};
        Object objFindFromException3 = e1.findFromException(831597238);
        if (objFindFromException3 == null) {
            objFindFromException3 = e1.values((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 59176), 241 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (Process.myPid() >> 22) + 44, -707147184, false, "g", new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objFindFromException3).invoke(null, objArr4)).intValue();
        if (valueOf) {
            $11 = ($10 + 109) % 128;
            int length2 = bArr.length;
            getapplicationintegrationurl.valueOf = length2;
            char[] cArr4 = new char[length2];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i7 = getapplicationintegrationurl.values;
                int i8 = getapplicationintegrationurl.valueOf;
                if (i7 >= i8) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i7] = (char) (cArr3[bArr[(i8 - 1) - i7] + i2] - iIntValue);
                Object[] objArr5 = {getapplicationintegrationurl, getapplicationintegrationurl};
                Object objFindFromException4 = e1.findFromException(1858762419);
                if (objFindFromException4 == null) {
                    objFindFromException4 = e1.values((char) TextUtils.getOffsetBefore("", 0), Color.green(0) + 379, 44 - Color.argb(0, 0, 0, 0), -1971153323, false, "h", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException4).invoke(null, objArr5);
                $11 = ($10 + 29) % 128;
            }
        } else if (SDKError) {
            int length3 = cArr2.length;
            getapplicationintegrationurl.valueOf = length3;
            char[] cArr5 = new char[length3];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i9 = getapplicationintegrationurl.values;
                int i10 = getapplicationintegrationurl.valueOf;
                if (i9 >= i10) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i9] = (char) (cArr3[cArr2[(i10 - 1) - i9] - i2] - iIntValue);
                Object[] objArr6 = {getapplicationintegrationurl, getapplicationintegrationurl};
                Object objFindFromException5 = e1.findFromException(1858762419);
                if (objFindFromException5 == null) {
                    objFindFromException5 = e1.values((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), View.combineMeasuredStates(0, 0) + 379, (TypedValue.complexToFloat(0) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 44, -1971153323, false, "h", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException5).invoke(null, objArr6);
                $11 = ($10 + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
            }
        } else {
            int length4 = iArr.length;
            getapplicationintegrationurl.valueOf = length4;
            char[] cArr6 = new char[length4];
            getapplicationintegrationurl.values = 0;
            while (true) {
                int i11 = getapplicationintegrationurl.values;
                int i12 = getapplicationintegrationurl.valueOf;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i11] = (char) (cArr3[iArr[(i12 - 1) - i11] - i2] - iIntValue);
                    getapplicationintegrationurl.values = i11 + 1;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:52:0x0184  */
    private values valueOf(JsonReader jsonReader) throws Throwable {
        values valuesVar = new values();
        jsonReader.beginObject();
        String strNextName = null;
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NAME) {
                strNextName = jsonReader.nextName();
            } else if (strNextName != null && jsonTokenPeek != JsonToken.NULL) {
                byte b = 1;
                switch (strNextName.hashCode()) {
                    case -1357712437:
                        Object[] objArr = new Object[1];
                        a(null, null, TextUtils.lastIndexOf("", '0', 0) + 128, "\u008b\u0086\u0085\u008c\u0084\u0081", objArr);
                        if (!strNextName.equals(((String) objArr[0]).intern())) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case -1326197564:
                        Object[] objArr2 = new Object[1];
                        a(null, null, ExpandableListView.getPackedPositionChild(0L) + 128, "\u0086\u008c\u0083\u008e\u0089\u008f", objArr2);
                        if (!strNextName.equals(((String) objArr2[0]).intern())) {
                            b = -1;
                        } else {
                            b = 4;
                        }
                        break;
                    case 118:
                        Object[] objArr3 = new Object[1];
                        a(null, null, View.resolveSizeAndState(0, 0, 0) + 127, "\u0093", objArr3);
                        if (!strNextName.equals(((String) objArr3[0]).intern())) {
                            b = -1;
                        } else {
                            b = 63;
                            int i2 = toString + 63;
                            isTokenNullOrEmpty = i2 % 128;
                            if (i2 % 2 == 0) {
                                b = 8;
                            }
                        }
                        break;
                    case 166968901:
                        Object[] objArr4 = new Object[1];
                        a(null, null, Gravity.getAbsoluteGravity(0, 0) + 127, "\u0086\u0085\u008d\u0089\u008b\u0091\u0087\u0086\u008c\u008b\u0088\u008c\u0090\u0085", objArr4);
                        if (!strNextName.equals(((String) objArr4[0]).intern())) {
                            b = -1;
                        } else {
                            b = 6;
                        }
                        break;
                    case 955826371:
                        Object[] objArr5 = new Object[1];
                        a(null, null, 127 - View.MeasureSpec.getSize(0), "\u0088\u0081\u008c\u0092\u008b\u0085\u008e", objArr5);
                        if (!strNextName.equals(((String) objArr5[0]).intern())) {
                            b = -1;
                        } else {
                            int i3 = toString + 99;
                            int i4 = i3 % 128;
                            isTokenNullOrEmpty = i4;
                            b = i3 % 2 != 0 ? (byte) 74 : (byte) 7;
                            toString = (i4 + 87) % 128;
                        }
                        break;
                    case 1402633315:
                        Object[] objArr6 = new Object[1];
                        a(null, null, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 127, "\u0085\u0087\u0086\u0085\u0084\u0084\u0083\u0082\u0081", objArr6);
                        if (!strNextName.equals(((String) objArr6[0]).intern())) {
                            b = -1;
                        } else {
                            int i5 = toString + 71;
                            isTokenNullOrEmpty = i5 % 128;
                            if (i5 % 2 == 0) {
                                b = 0;
                            }
                        }
                        break;
                    case 1491946873:
                        Object[] objArr7 = new Object[1];
                        a(null, null, TextUtils.lastIndexOf("", '0', 0) + 128, "\u0086\u0089\u008c\u008b\u008a\u0084\u0089\u0088", objArr7);
                        if (!strNextName.equals(((String) objArr7[0]).intern())) {
                            b = -1;
                        } else {
                            toString = (isTokenNullOrEmpty + 77) % 128;
                        }
                        break;
                    case 1536908355:
                        Object[] objArr8 = new Object[1];
                        a(null, null, View.resolveSizeAndState(0, 0, 0) + 127, "\u008e\u008a\u0088\u008d\u0081\u0085\u0082\u0081", objArr8);
                        if (!strNextName.equals(((String) objArr8[0]).intern())) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case 2088265419:
                        Object[] objArr9 = new Object[1];
                        a(null, null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 126, "\u0088\u0084\u0083\u0086\u0087\u008c\u0088", objArr9);
                        if (!strNextName.equals(((String) objArr9[0]).intern())) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        valuesVar.findFromException = (com.amazonaws.waf.mobilesdk.publicmodel.valueOf) this.findFromException.getAdapter(com.amazonaws.waf.mobilesdk.publicmodel.valueOf.class).read2(jsonReader);
                        break;
                    case 1:
                        valuesVar.values = jsonReader.nextString();
                        break;
                    case 2:
                        valuesVar.valueOf = jsonReader.nextString();
                        break;
                    case 3:
                        valuesVar.e1 = jsonReader.nextString();
                        break;
                    case 4:
                        valuesVar.SDKError = jsonReader.nextString();
                        break;
                    case 5:
                        jsonReader.beginArray();
                        valuesVar.WAFToken = new ArrayList();
                        while (jsonReader.hasNext()) {
                            valuesVar.WAFToken.add((getValue) this.findFromException.getAdapter(getValue.class).read2(jsonReader));
                        }
                        jsonReader.endArray();
                        break;
                    case 6:
                        valuesVar.isTokenNullOrEmpty = jsonReader.nextString();
                        break;
                    case 7:
                        jsonReader.beginArray();
                        valuesVar.toString = new ArrayList();
                        while (jsonReader.hasNext()) {
                            int i6 = toString + 113;
                            isTokenNullOrEmpty = i6 % 128;
                            int i7 = i6 % 2;
                            Gson gson = this.findFromException;
                            if (i7 != 0) {
                                valuesVar.toString.add((toString) gson.getAdapter(toString.class).read2(jsonReader));
                                throw null;
                            }
                            valuesVar.toString.add((toString) gson.getAdapter(toString.class).read2(jsonReader));
                        }
                        jsonReader.endArray();
                        break;
                    case 8:
                        valuesVar.getValue = jsonReader.nextString();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                jsonReader.nextNull();
            }
        }
        jsonReader.endObject();
        return valuesVar;
    }

    private void values(JsonWriter jsonWriter, values valuesVar) throws Throwable {
        toString = (isTokenNullOrEmpty + 11) % 128;
        jsonWriter.beginObject();
        Object[] objArr = new Object[1];
        a(null, null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 126, "\u0085\u0087\u0086\u0085\u0084\u0084\u0083\u0082\u0081", objArr);
        jsonWriter.name(((String) objArr[0]).intern());
        this.findFromException.getAdapter(com.amazonaws.waf.mobilesdk.publicmodel.valueOf.class).write(jsonWriter, valuesVar.findFromException);
        Object[] objArr2 = new Object[1];
        a(null, null, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 126, "\u0086\u0089\u008c\u008b\u008a\u0084\u0089\u0088", objArr2);
        jsonWriter.name(((String) objArr2[0]).intern()).value(valuesVar.values);
        Object[] objArr3 = new Object[1];
        a(null, null, ExpandableListView.getPackedPositionType(0L) + 127, "\u008e\u008a\u0088\u008d\u0081\u0085\u0082\u0081", objArr3);
        jsonWriter.name(((String) objArr3[0]).intern()).value(valuesVar.valueOf);
        Object[] objArr4 = new Object[1];
        a(null, null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, "\u008b\u0086\u0085\u008c\u0084\u0081", objArr4);
        jsonWriter.name(((String) objArr4[0]).intern()).value(valuesVar.e1);
        Object[] objArr5 = new Object[1];
        a(null, null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u0086\u008c\u0083\u008e\u0089\u008f", objArr5);
        jsonWriter.name(((String) objArr5[0]).intern()).value(valuesVar.SDKError);
        Object[] objArr6 = new Object[1];
        a(null, null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, "\u0088\u0084\u0083\u0086\u0087\u008c\u0088", objArr6);
        jsonWriter.name(((String) objArr6[0]).intern());
        valueOf(jsonWriter, valuesVar.WAFToken, getValue.class);
        Object[] objArr7 = new Object[1];
        a(null, null, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 126, "\u0086\u0085\u008d\u0089\u008b\u0091\u0087\u0086\u008c\u008b\u0088\u008c\u0090\u0085", objArr7);
        jsonWriter.name(((String) objArr7[0]).intern()).value(valuesVar.isTokenNullOrEmpty);
        Object[] objArr8 = new Object[1];
        a(null, null, (KeyEvent.getMaxKeyCode() >> 16) + 127, "\u0088\u0081\u008c\u0092\u008b\u0085\u008e", objArr8);
        jsonWriter.name(((String) objArr8[0]).intern());
        valueOf(jsonWriter, valuesVar.toString, toString.class);
        Object[] objArr9 = new Object[1];
        a(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0093", objArr9);
        jsonWriter.name(((String) objArr9[0]).intern()).value(valuesVar.getValue);
        jsonWriter.endObject();
        isTokenNullOrEmpty = (toString + 59) % 128;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final /* synthetic */ values read2(JsonReader jsonReader) throws Throwable {
        toString = (isTokenNullOrEmpty + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
        values valuesVarValueOf = valueOf(jsonReader);
        toString = (isTokenNullOrEmpty + 11) % 128;
        return valuesVarValueOf;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* synthetic */ void write(JsonWriter jsonWriter, values valuesVar) throws Throwable {
        int i2 = toString + 83;
        isTokenNullOrEmpty = i2 % 128;
        int i3 = i2 % 2;
        values(jsonWriter, valuesVar);
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
    }

    private <T> void valueOf(JsonWriter jsonWriter, List<T> list, Class<T> cls) throws IOException {
        isTokenNullOrEmpty = (toString + 43) % 128;
        jsonWriter.beginArray();
        TypeAdapter<T> adapter = this.findFromException.getAdapter(TypeToken.get((Class) cls));
        Iterator<T> it = list.iterator();
        toString = (isTokenNullOrEmpty + 95) % 128;
        while (it.hasNext()) {
            adapter.write(jsonWriter, it.next());
        }
        jsonWriter.endArray();
    }
}
