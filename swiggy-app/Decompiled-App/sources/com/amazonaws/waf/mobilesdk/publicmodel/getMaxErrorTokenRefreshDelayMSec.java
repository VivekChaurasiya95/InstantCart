package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.b.a.getTokenRefreshDelaySec;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.c;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class getMaxErrorTokenRefreshDelayMSec extends TypeAdapter<getValue> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char SDKError = 15288;
    private static char e1 = 46003;
    private static char findFromException = 26070;
    private static int getValue = 1;
    private static char valueOf = 46834;
    private static int values;

    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        getTokenRefreshDelaySec gettokenrefreshdelaysec = new getTokenRefreshDelaySec();
        int i3 = 2;
        char[] cArr = new char[charArray.length - 2];
        gettokenrefreshdelaysec.valueOf = 2;
        char[] cArr2 = new char[2];
        $11 = ($10 + 23) % 128;
        while (true) {
            int i4 = gettokenrefreshdelaysec.valueOf;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i2);
                return;
            }
            int i5 = $11 + 65;
            $10 = i5 % 128;
            char c2 = 1;
            if (i5 % i3 != 0) {
                cArr2[0] = charArray[i4];
                cArr2[1] = charArray[i4 / 0];
            } else {
                cArr2[0] = charArray[i4];
                cArr2[1] = charArray[i4 + 1];
            }
            int i6 = 58224;
            int i7 = 0;
            while (i7 < 16) {
                char c3 = cArr2[c2];
                char c4 = cArr2[0];
                char c5 = c2;
                int i8 = (c4 + i6) ^ ((c4 << 4) + ((char) (((long) SDKError) ^ (-5852064941011484695L))));
                int i9 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(findFromException);
                    objArr2[i3] = Integer.valueOf(i9);
                    objArr2[c5] = Integer.valueOf(i8);
                    objArr2[0] = Integer.valueOf(c3);
                    Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-26776158);
                    Class cls = Integer.TYPE;
                    if (objFindFromException == null) {
                        objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (Process.getGidForName("") + 1), 379 - Gravity.getAbsoluteGravity(0, 0), 45 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 439323972, false, "w", new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c6 = cArr2[0];
                    int i10 = i3;
                    int i11 = (cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) valueOf) ^ (-5852064941011484695L))));
                    int i12 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e1);
                    objArr3[i10] = Integer.valueOf(i12);
                    objArr3[c5] = Integer.valueOf(i11);
                    objArr3[0] = Integer.valueOf(c6);
                    Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-26776158);
                    if (objFindFromException2 == null) {
                        objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), 378 - MotionEvent.axisFromString(""), 44 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 439323972, false, "w", new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objFindFromException2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                    i7++;
                    c2 = c5;
                    i3 = i10;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i13 = i3;
            char c7 = c2;
            int i14 = gettokenrefreshdelaysec.valueOf;
            cArr[i14 - 2] = (char) (cArr2[0] ^ charArray[i14 - 2]);
            cArr[i14 - 1] = (char) (charArray[i14 - 1] ^ cArr2[c7]);
            i3 = i13;
            Object[] objArr4 = new Object[i3];
            objArr4[c7] = gettokenrefreshdelaysec;
            objArr4[0] = gettokenrefreshdelaysec;
            Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-982691388);
            if (objFindFromException3 == null) {
                objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 379 - (ViewConfiguration.getTapTimeout() >> 16), 44 - (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), 556118306, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objFindFromException3).invoke(null, objArr4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0092 A[LOOP:0: B:10:0x008c->B:12:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:14:0x00b0 A[PHI: r0
  0x00b0: PHI (r0v17 java.lang.Object) = (r0v9 java.lang.Object), (r0v41 java.lang.Object) binds: [B:8:0x0065, B:5:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:18:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:19:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:23:0x010c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0067 A[PHI: r0
  0x0067: PHI (r0v10 java.lang.Object) = (r0v9 java.lang.Object), (r0v41 java.lang.Object) binds: [B:8:0x0065, B:5:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    private static void valueOf(JsonWriter jsonWriter, getValue getvalue) throws Throwable {
        Object objValues;
        int i2;
        int i3 = values + 87;
        getValue = i3 % 128;
        if (i3 % 2 == 0) {
            jsonWriter.beginObject();
            Object[] objArr = new Object[1];
            a("͙콾쓞跔絺롯", 2 % Drawable.resolveOpacity(1, 1), objArr);
            jsonWriter.name(((String) objArr[0]).intern()).value(getvalue.SDKError());
            objValues = getvalue.values();
            if (objValues instanceof Map) {
                Object[] objArr2 = new Object[1];
                a("峛ᤙჃｹ\ufdce谚\ua6f9קּ", 5 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr2);
                jsonWriter.name(((String) objArr2[0]).intern());
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) objValues).entrySet()) {
                    jsonWriter.name((String) entry.getKey()).value((String) entry.getValue());
                }
                jsonWriter.endObject();
            } else {
                if (objValues instanceof String) {
                    Object[] objArr3 = new Object[1];
                    a("✣ん貓닼䀪꾫휔\u0ab4濹\uf743\uf064\uda2c\u0effਹ̬⤜嶿뗽䃔킱㍭乲櫼\u1ae4ᯚ蕞椄箳犪佗鳩珛日돏퍬\udc7f鼲楎\ufb42帐", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 38, objArr3);
                    c.t(((String) objArr3[0]).intern());
                    return;
                }
                i2 = getValue + 23;
                values = i2 % 128;
                if (i2 % 2 != 0) {
                    Object[] objArr4 = new Object[1];
                    a("峛ᤙჃｹ\ufdce谚\ua6f9קּ", View.MeasureSpec.getSize(1) + 3, objArr4);
                    jsonWriter.name(((String) objArr4[0]).intern()).value((String) getvalue.values());
                } else {
                    Object[] objArr5 = new Object[1];
                    a("峛ᤙჃｹ\ufdce谚\ua6f9קּ", 5 - View.MeasureSpec.getSize(0), objArr5);
                    jsonWriter.name(((String) objArr5[0]).intern()).value((String) getvalue.values());
                }
                values = (getValue + 101) % 128;
            }
        } else {
            jsonWriter.beginObject();
            Object[] objArr6 = new Object[1];
            a("͙콾쓞跔絺롯", Drawable.resolveOpacity(0, 0) + 4, objArr6);
            jsonWriter.name(((String) objArr6[0]).intern()).value(getvalue.SDKError());
            objValues = getvalue.values();
            if (objValues instanceof Map) {
                Object[] objArr7 = new Object[1];
                a("峛ᤙჃｹ\ufdce谚\ua6f9קּ", 5 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr7);
                jsonWriter.name(((String) objArr7[0]).intern());
                jsonWriter.beginObject();
                while (r8.hasNext()) {
                    jsonWriter.name((String) entry.getKey()).value((String) entry.getValue());
                }
                jsonWriter.endObject();
            } else {
                if (objValues instanceof String) {
                    Object[] objArr8 = new Object[1];
                    a("✣ん貓닼䀪꾫휔\u0ab4濹\uf743\uf064\uda2c\u0effਹ̬⤜嶿뗽䃔킱㍭乲櫼\u1ae4ᯚ蕞椄箳犪佗鳩珛日돏퍬\udc7f鼲楎\ufb42帐", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 38, objArr8);
                    c.t(((String) objArr8[0]).intern());
                    return;
                }
                i2 = getValue + 23;
                values = i2 % 128;
                if (i2 % 2 != 0) {
                    Object[] objArr9 = new Object[1];
                    a("峛ᤙჃｹ\ufdce谚\ua6f9קּ", View.MeasureSpec.getSize(1) + 3, objArr9);
                    jsonWriter.name(((String) objArr9[0]).intern()).value((String) getvalue.values());
                } else {
                    Object[] objArr10 = new Object[1];
                    a("峛ᤙჃｹ\ufdce谚\ua6f9קּ", 5 - View.MeasureSpec.getSize(0), objArr10);
                    jsonWriter.name(((String) objArr10[0]).intern()).value((String) getvalue.values());
                }
                values = (getValue + 101) % 128;
            }
        }
        jsonWriter.endObject();
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final /* synthetic */ getValue read2(JsonReader jsonReader) throws Throwable {
        getValue = (values + 17) % 128;
        getValue getvalueValueOf = valueOf();
        values = (getValue + 91) % 128;
        return getvalueValueOf;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* synthetic */ void write(JsonWriter jsonWriter, getValue getvalue) throws Throwable {
        values = (getValue + 3) % 128;
        valueOf(jsonWriter, getvalue);
        int i2 = getValue + 43;
        values = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 62 / 0;
        }
    }

    private static getValue valueOf() throws Throwable {
        Object[] objArr = new Object[1];
        a("毎庀⌐针彝켊㯍菸飯⎣闾랜浩㶖㷰쀢枛햐᧳ḵ툉즔徧휥緫誽\ue6cc䟱혀庠\ud9f9셇꿃\uf06c쳄\ue7ad亚ᦲ\ue77aજ㍊\ue96c吥\ue427", (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (PointF.length(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 42, objArr);
        throw new UnsupportedOperationException(((String) objArr[0]).intern());
    }
}
