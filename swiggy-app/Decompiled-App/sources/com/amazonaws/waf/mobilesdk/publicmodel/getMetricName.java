package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class getMetricName extends TypeAdapter<toString> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long SDKError = 5430404573099847696L;
    private static int findFromException = 0;
    private static int valueOf = 1;

    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        $10 = ($11 + 39) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.b.a.getMetricName getmetricname = new com.b.a.getMetricName();
        char[] cArrA = com.b.a.getMetricName.a(SDKError ^ (-7583935575141142713L), charArray, i2);
        getmetricname.findFromException = 4;
        while (true) {
            int i3 = getmetricname.findFromException;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i4 = i3 - 4;
            getmetricname.valueOf = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(SDKError)};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1137566403);
                if (objFindFromException == null) {
                    char bitsPerPixel = (char) (49088 - ImageFormat.getBitsPerPixel(0));
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 423;
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 68;
                    Class cls = Long.TYPE;
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values(bitsPerPixel, packedPositionGroup, absoluteGravity, -1484455387, false, "m", new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {getmetricname, getmetricname};
                Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1194042298);
                if (objFindFromException2 == null) {
                    objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) (TypedValue.complexToFloat(0) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFloat(0) == b.DEFAULT_ASPECT_RATIO ? 0 : -1)), 379 - (Process.myTid() >> 22), TextUtils.indexOf("", "") + 44, -1553775780, false, "o", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException2).invoke(null, objArr3);
                $10 = ($11 + 9) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    private static toString valueOf(JsonReader jsonReader) throws Throwable {
        toString tostring = new toString();
        jsonReader.beginObject();
        String strNextName = null;
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NAME) {
                findFromException = (valueOf + 71) % 128;
                strNextName = jsonReader.nextName();
                findFromException = (valueOf + 119) % 128;
            } else if (strNextName == null || jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
            } else {
                int iHashCode = strNextName.hashCode();
                if (iHashCode == 3373707) {
                    Object[] objArr = new Object[1];
                    a("矉糕\udbb5瞧\udedf⏣敶삿", 1 - TextUtils.indexOf("", ""), objArr);
                    if (strNextName.equals(((String) objArr[0]).intern())) {
                        valueOf = (findFromException + 43) % 128;
                        tostring.SDKError = isTokenNullOrEmpty.findFromException.values(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (iHashCode != 3594628) {
                    if (iHashCode == 111972721) {
                        Object[] objArr2 = new Object[1];
                        a("\uea1b㤋梇\uea6d㧭昽홅➝霢", 1 - Color.alpha(0), objArr2);
                        if (strNextName.equals(((String) objArr2[0]).intern())) {
                            findFromException = (valueOf + 33) % 128;
                            tostring.valueOf = jsonReader.nextDouble();
                        }
                    }
                    jsonReader.skipValue();
                } else {
                    Object[] objArr3 = new Object[1];
                    a("貪⿌蠖賟\u0be2烵㛑ᖓ", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr3);
                    if (strNextName.equals(((String) objArr3[0]).intern())) {
                        tostring.findFromException = isTokenNullOrEmpty.SDKError.findFromException(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
        }
        jsonReader.endObject();
        return tostring;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final /* synthetic */ toString read2(JsonReader jsonReader) throws Throwable {
        int i2 = valueOf + 109;
        findFromException = i2 % 128;
        if (i2 % 2 != 0) {
            valueOf(jsonReader);
            throw null;
        }
        toString tostringValueOf = valueOf(jsonReader);
        int i3 = valueOf + 89;
        findFromException = i3 % 128;
        if (i3 % 2 == 0) {
            return tostringValueOf;
        }
        throw null;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* synthetic */ void write(JsonWriter jsonWriter, toString tostring) throws Throwable {
        findFromException = (valueOf + 19) % 128;
        valueOf(jsonWriter, tostring);
        int i2 = findFromException + 81;
        valueOf = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
    }

    private static void valueOf(JsonWriter jsonWriter, toString tostring) throws Throwable {
        findFromException = (valueOf + 25) % 128;
        jsonWriter.beginObject();
        Object[] objArr = new Object[1];
        a("矉糕\udbb5瞧\udedf⏣敶삿", 1 - TextUtils.getTrimmedLength(""), objArr);
        jsonWriter.name(((String) objArr[0]).intern()).value(tostring.SDKError.toString());
        Object[] objArr2 = new Object[1];
        a("\uea1b㤋梇\uea6d㧭昽홅➝霢", ExpandableListView.getPackedPositionGroup(0L) + 1, objArr2);
        jsonWriter.name(((String) objArr2[0]).intern()).value(tostring.valueOf);
        Object[] objArr3 = new Object[1];
        a("貪⿌蠖賟\u0be2烵㛑ᖓ", 1 - TextUtils.indexOf("", "", 0, 0), objArr3);
        jsonWriter.name(((String) objArr3[0]).intern()).value(tostring.findFromException.toString());
        jsonWriter.endObject();
        int i2 = valueOf + 29;
        findFromException = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
    }
}
