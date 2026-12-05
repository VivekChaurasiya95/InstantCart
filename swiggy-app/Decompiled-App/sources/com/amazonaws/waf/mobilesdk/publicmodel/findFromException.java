package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class findFromException extends TypeAdapter<valueOf> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int SDKError = 1;
    private static int valueOf;
    private static char[] e1 = {19000, 24730, 8043, 13771, 57521, 8024, 13816, 18971, 24764};
    private static long values = 1596813801830999595L;

    /* JADX WARN: Code duplicated, block: B:51:0x024c  */
    /* JADX WARN: Code duplicated, block: B:52:0x024d  */
    private static void a(char c2, int i2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        com.b.a.e1 e1Var = new com.b.a.e1();
        long[] jArr = new long[i3];
        e1Var.valueOf = 0;
        while (true) {
            int i4 = e1Var.valueOf;
            if (i4 >= i3) {
                break;
            }
            int i5 = $10 + 1;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i6 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(e1[i2 - i4])};
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(148664779);
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), ViewConfiguration.getLongPressTimeout() >> 16, View.resolveSizeAndState(0, 0, 0) + 41, -325807827, false, "l", new Class[]{cls2});
                    }
                    Long l2 = (Long) ((Method) objFindFromException).invoke(null, objArr2);
                    l2.longValue();
                    Object[] objArr3 = {l2, Long.valueOf(i4), Long.valueOf(values), Integer.valueOf(c2)};
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-280116630);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2538), 336 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), Color.rgb(0, 0, 0) + 16777259, 184885900, false, "n", new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i4] = ((Long) ((Method) objFindFromException2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {e1Var, e1Var};
                    Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1125395961);
                    if (objFindFromException3 == null) {
                        objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 49088), ((Process.getThreadPriority(0) + 20) >> 6) + 423, (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 68, 1487090401, false, "s", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objFindFromException3).invoke(null, objArr4);
                } catch (Throwable th) {
                    cause = th.getCause();
                    if (cause != null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(e1[i2 + i4])};
                Object objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(148664779);
                if (objFindFromException4 == null) {
                    objFindFromException4 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (-1) - ImageFormat.getBitsPerPixel(0), View.MeasureSpec.getMode(0) + 41, -325807827, false, "l", new Class[]{cls2});
                }
                Long l3 = (Long) ((Method) objFindFromException4).invoke(null, objArr5);
                l3.longValue();
                Object[] objArr6 = {l3, Long.valueOf(i4), Long.valueOf(values), Integer.valueOf(c2)};
                Object objFindFromException5 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-280116630);
                if (objFindFromException5 == null) {
                    objFindFromException5 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (2538 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), (Process.myTid() >> 22) + 336, (ViewConfiguration.getWindowTouchSlop() >> 8) + 43, 184885900, false, "n", new Class[]{cls, cls, cls, cls2});
                }
                jArr[i4] = ((Long) ((Method) objFindFromException5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {e1Var, e1Var};
                Object objFindFromException6 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1125395961);
                if (objFindFromException6 == null) {
                    objFindFromException6 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (KeyEvent.getDeadChar(0, 0) + 49089), 423 - Color.argb(0, 0, 0, 0), 69 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 1487090401, false, "s", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException6).invoke(null, objArr7);
            }
            cause = th.getCause();
            if (cause != null) {
                throw th;
            }
            throw cause;
        }
        char[] cArr = new char[i3];
        e1Var.valueOf = 0;
        while (true) {
            int i7 = e1Var.valueOf;
            if (i7 >= i3) {
                objArr[0] = new String(cArr);
                $10 = ($11 + 71) % 128;
                return;
            }
            $10 = ($11 + 79) % 128;
            cArr[i7] = (char) jArr[i7];
            Object[] objArr8 = {e1Var, e1Var};
            Object objFindFromException7 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-1125395961);
            if (objFindFromException7 == null) {
                objFindFromException7 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (49089 - TextUtils.getOffsetAfter("", 0)), 423 - KeyEvent.keyCodeFromString(""), 68 - (Process.myTid() >> 22), 1487090401, false, "s", new Class[]{Object.class, Object.class});
            }
            ((Method) objFindFromException7).invoke(null, objArr8);
        }
    }

    private static void e1(JsonWriter jsonWriter, valueOf valueof) throws Throwable {
        valueOf = (SDKError + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
        jsonWriter.beginObject();
        Object[] objArr = new Object[1];
        a((char) (34527 - (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1))), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1, TextUtils.lastIndexOf("", '0') + 6, objArr);
        jsonWriter.name(((String) objArr[0]).intern()).value(valueof.e1);
        if (valueof.SDKError != null) {
            int i2 = SDKError + 21;
            valueOf = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr2 = new Object[1];
                a((char) (54206 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 68)), 2 >> (ViewConfiguration.getScrollBarSize() + 58), 4 - (ViewConfiguration.getDoubleTapTimeout() >>> 43), objArr2);
                jsonWriter.name(((String) objArr2[0]).intern()).value(valueof.SDKError);
            } else {
                Object[] objArr3 = new Object[1];
                a((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 54206), 5 - (ViewConfiguration.getScrollBarSize() >> 8), 4 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr3);
                jsonWriter.name(((String) objArr3[0]).intern()).value(valueof.SDKError);
            }
        }
        jsonWriter.endObject();
    }

    private static valueOf findFromException(JsonReader jsonReader) throws Throwable {
        int i2;
        valueOf valueof = new valueOf();
        jsonReader.beginObject();
        String strNextName = null;
        while (jsonReader.hasNext()) {
            valueOf = (SDKError + 87) % 128;
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NAME) {
                strNextName = jsonReader.nextName();
            } else {
                if (strNextName != null) {
                    SDKError = (valueOf + 67) % 128;
                    if (jsonTokenPeek != JsonToken.NULL) {
                        int iHashCode = strNextName.hashCode();
                        if (iHashCode != 3206119) {
                            if (iHashCode == 100358090) {
                                Object[] objArr = new Object[1];
                                a((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 34528), Color.red(0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4, objArr);
                                if (strNextName.equals(((String) objArr[0]).intern())) {
                                    int i3 = valueOf + 3;
                                    SDKError = i3 % 128;
                                    if (i3 % 2 == 0) {
                                        valueof.SDKError = jsonReader.nextString();
                                        i2 = SDKError + 41;
                                        valueOf = i2 % 128;
                                    } else {
                                        valueof.e1 = jsonReader.nextString();
                                    }
                                }
                            }
                            jsonReader.skipValue();
                        } else {
                            Object[] objArr2 = new Object[1];
                            a((char) (54206 - View.MeasureSpec.makeMeasureSpec(0, 0)), 5 - TextUtils.getOffsetAfter("", 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 4, objArr2);
                            if (strNextName.equals(((String) objArr2[0]).intern())) {
                                valueof.SDKError = jsonReader.nextString();
                                i2 = SDKError + 41;
                                valueOf = i2 % 128;
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                    }
                }
                jsonReader.nextNull();
                i2 = SDKError + 95;
                valueOf = i2 % 128;
            }
        }
        jsonReader.endObject();
        int i4 = valueOf + 65;
        SDKError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return valueof;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final /* synthetic */ valueOf read2(JsonReader jsonReader) throws Throwable {
        int i2 = valueOf + 61;
        SDKError = i2 % 128;
        if (i2 % 2 == 0) {
            findFromException(jsonReader);
            throw null;
        }
        valueOf valueofFindFromException = findFromException(jsonReader);
        int i3 = valueOf + 23;
        SDKError = i3 % 128;
        if (i3 % 2 != 0) {
            return valueofFindFromException;
        }
        throw null;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* synthetic */ void write(JsonWriter jsonWriter, valueOf valueof) throws Throwable {
        int i2 = valueOf + 119;
        SDKError = i2 % 128;
        int i3 = i2 % 2;
        e1(jsonWriter, valueof);
        if (i3 == 0) {
            throw null;
        }
    }
}
