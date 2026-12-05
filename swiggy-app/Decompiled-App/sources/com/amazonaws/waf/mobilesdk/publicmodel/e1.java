package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends TypeAdapter<values> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int SDKError = 1;
    private static int findFromException = 1254675054;
    private static int valueOf;
    private Gson values;

    public e1(Gson gson) {
        this.values = gson;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x014e  */
    /* JADX WARN: Code duplicated, block: B:39:0x014f  */
    private static void a(int i2, boolean z, int i3, String str, int i4, Object[] objArr) throws Throwable {
        Throwable cause;
        int i5;
        int i6 = $10 + 19;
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
            $11 = ($10 + 67) % 128;
            char c2 = charArray[i7];
            getvalue.SDKError = c2;
            char c3 = (char) (i2 + c2);
            cArr[i7] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(findFromException)};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-165184503);
                if (objFindFromException == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 4060);
                    int i8 = (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 491;
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 41;
                    i5 = 1435115697;
                    Class cls = Integer.TYPE;
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values(cLastIndexOf, i8, keyRepeatDelay, 309304559, false, "j", new Class[]{cls, cls});
                } else {
                    i5 = 1435115697;
                }
                cArr[i7] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {getvalue, getvalue};
                Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(i5);
                if (objFindFromException2 == null) {
                    objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 379 - (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), 44 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -1312636841, false, "f", new Class[]{Object.class, Object.class});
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
        if (i4 > 0) {
            $11 = ($10 + 63) % 128;
            getvalue.e1 = i4;
            char[] cArr2 = new char[i3];
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            int i9 = getvalue.e1;
            System.arraycopy(cArr2, 0, cArr, i3 - i9, i9);
            int i10 = getvalue.e1;
            System.arraycopy(cArr2, i10, cArr, 0, i3 - i10);
        }
        if (z) {
            char[] cArr3 = new char[i3];
            getvalue.values = 0;
            while (true) {
                int i11 = getvalue.values;
                if (i11 >= i3) {
                    break;
                }
                $11 = ($10 + 125) % 128;
                cArr3[i11] = cArr[(i3 - i11) - 1];
                Object[] objArr4 = {getvalue, getvalue};
                Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1435115697);
                if (objFindFromException3 == null) {
                    objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), Drawable.resolveOpacity(0, 0) + 379, ExpandableListView.getPackedPositionChild(0L) + 45, -1312636841, false, "f", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException3).invoke(null, objArr4);
            }
            $10 = ($11 + 87) % 128;
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    private void valueOf(JsonWriter jsonWriter, values valuesVar) throws Throwable {
        valueOf = (SDKError + 39) % 128;
        jsonWriter.beginObject();
        Object[] objArr = new Object[1];
        a(144 - (ViewConfiguration.getScrollBarSize() >> 8), true, 9 - (ViewConfiguration.getPressedStateDuration() >> 16), "\ufffe\u0005\u0005\ufffa\u0001￼\ufffe\u0000\u0007", Color.red(0) + 6, objArr);
        jsonWriter.name(((String) objArr[0]).intern());
        this.values.getAdapter(valueOf.class).write(jsonWriter, valuesVar.SDKError);
        Object[] objArr2 = new Object[1];
        a(Gravity.getAbsoluteGravity(0, 0) + 148, false, 10 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\ufffe\ufff8\n\u0001\t\u000e\ufff9\ufffe\ufffb\ufffb", 6 - View.combineMeasuredStates(0, 0), objArr2);
        jsonWriter.name(((String) objArr2[0]).intern()).value(valuesVar.e1);
        Object[] objArr3 = new Object[1];
        a(145 - ExpandableListView.getPackedPositionChild(0L), false, (ViewConfiguration.getTouchSlop() >> 8) + 14, "\ufffa\uffff\ufff8\u0003\u0003￼\u0005\ufffe￼\ufff6\u000b\u0010\u0007￼", 14 - (TypedValue.complexToFloat(0) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), objArr3);
        jsonWriter.name(((String) objArr3[0]).intern()).value(valuesVar.values.toString());
        Object[] objArr4 = new Object[1];
        a(147 - TextUtils.getOffsetAfter("", 0), true, 9 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "\u0001\ufff9\ufffb\ufffe\ufff9\u0003\u000b\t", 5 - Color.green(0), objArr4);
        jsonWriter.name(((String) objArr4[0]).intern()).value(valuesVar.valueOf);
        jsonWriter.endObject();
        valueOf = (SDKError + PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE) % 128;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0131  */
    private values values(JsonReader jsonReader) throws Throwable {
        values valuesVar = new values();
        jsonReader.beginObject();
        String strNextName = null;
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NAME) {
                strNextName = jsonReader.nextName();
            } else {
                if (strNextName != null) {
                    int i2 = SDKError + 57;
                    valueOf = i2 % 128;
                    if (i2 % 2 != 0) {
                        JsonToken jsonToken = JsonToken.BEGIN_ARRAY;
                        throw null;
                    }
                    if (jsonTokenPeek != JsonToken.NULL) {
                        byte b = 4;
                        switch (strNextName.hashCode()) {
                            case 603197846:
                                Object[] objArr = new Object[1];
                                a((AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 146, false, (Process.myPid() >> 22) + 14, "\ufffa\uffff\ufff8\u0003\u0003￼\u0005\ufffe￼\ufff6\u000b\u0010\u0007￼", 14 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr);
                                if (!strNextName.equals(((String) objArr[0]).intern())) {
                                    b = -1;
                                } else {
                                    int i3 = SDKError + 49;
                                    valueOf = i3 % 128;
                                    if (i3 % 2 == 0) {
                                        b = 2;
                                    }
                                }
                                break;
                            case 1402633315:
                                Object[] objArr2 = new Object[1];
                                a(143 - Process.getGidForName(""), true, (AudioTrack.getMinVolume() > b.DEFAULT_ASPECT_RATIO ? 1 : (AudioTrack.getMinVolume() == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 9, "\ufffe\u0005\u0005\ufffa\u0001￼\ufffe\u0000\u0007", TextUtils.lastIndexOf("", '0', 0) + 7, objArr2);
                                if (!strNextName.equals(((String) objArr2[0]).intern())) {
                                    b = -1;
                                } else {
                                    int i4 = SDKError + 75;
                                    int i5 = i4 % 128;
                                    valueOf = i5;
                                    b = i4 % 2 != 0 ? (byte) 1 : (byte) 0;
                                    SDKError = (i5 + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
                                }
                                break;
                            case 1536908355:
                                Object[] objArr3 = new Object[1];
                                a(147 - Gravity.getAbsoluteGravity(0, 0), true, 8 - TextUtils.getOffsetAfter("", 0), "\u0001\ufff9\ufffb\ufffe\ufff9\u0003\u000b\t", 4 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr3);
                                if (!strNextName.equals(((String) objArr3[0]).intern())) {
                                    b = -1;
                                } else {
                                    b = 3;
                                }
                                break;
                            case 1829500859:
                                Object[] objArr4 = new Object[1];
                                a(KeyEvent.getDeadChar(0, 0) + 148, false, 10 - View.MeasureSpec.makeMeasureSpec(0, 0), "\ufffe\ufff8\n\u0001\t\u000e\ufff9\ufffe\ufffb\ufffb", 7 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr4);
                                if (!strNextName.equals(((String) objArr4[0]).intern())) {
                                    b = -1;
                                } else {
                                    int i6 = SDKError + 57;
                                    valueOf = i6 % 128;
                                    b = i6 % 2 == 0 ? (byte) 1 : (byte) 0;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            valuesVar.SDKError = (valueOf) this.values.getAdapter(valueOf.class).read2(jsonReader);
                        } else if (b == 1) {
                            valuesVar.e1 = jsonReader.nextInt();
                        } else if (b == 2) {
                            valuesVar.values = isTokenNullOrEmpty.e1.SDKError(jsonReader.nextString());
                        } else if (b != 3) {
                            jsonReader.skipValue();
                        } else {
                            valuesVar.valueOf = jsonReader.nextString();
                        }
                    }
                }
                jsonReader.nextNull();
                SDKError = (valueOf + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) % 128;
            }
        }
        jsonReader.endObject();
        return valuesVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final /* synthetic */ values read2(JsonReader jsonReader) throws Throwable {
        SDKError = (valueOf + BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU) % 128;
        values valuesVarValues = values(jsonReader);
        int i2 = valueOf + 1;
        SDKError = i2 % 128;
        if (i2 % 2 != 0) {
            return valuesVarValues;
        }
        throw null;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* synthetic */ void write(JsonWriter jsonWriter, values valuesVar) throws Throwable {
        valueOf = (SDKError + 111) % 128;
        valueOf(jsonWriter, valuesVar);
        int i2 = SDKError + 109;
        valueOf = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }
}
