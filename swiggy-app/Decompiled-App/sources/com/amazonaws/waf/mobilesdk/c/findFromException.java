package com.amazonaws.waf.mobilesdk.c;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewConfiguration;
import com.amazonaws.waf.mobilesdk.a.e1;
import com.b.a.getMetricName;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;
import lombok.Generated;

/* JADX INFO: loaded from: classes.dex */
public final class findFromException {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int SDKError = 0;
    private static long findFromException = -374654024985049937L;
    private static int values = 1;
    private final String e1;

    @Generated
    public findFromException(String str) {
        this.e1 = str;
    }

    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i3 = $11 + 57;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                charArray = str.toCharArray();
                int i4 = 37 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        getMetricName getmetricname = new getMetricName();
        char[] cArrA = getMetricName.a(findFromException ^ (-7583935575141142713L), charArray, i2);
        getmetricname.findFromException = 4;
        while (true) {
            int i5 = getmetricname.findFromException;
            if (i5 >= cArrA.length) {
                break;
            }
            int i6 = i5 - 4;
            getmetricname.valueOf = i6;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i5] ^ cArrA[i5 % 4]), Long.valueOf(i6), Long.valueOf(findFromException)};
                Object objFindFromException = e1.findFromException(1137566403);
                if (objFindFromException == null) {
                    char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 49089);
                    int threadPriority = 423 - ((Process.getThreadPriority(0) + 20) >> 6);
                    int i7 = 68 - (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) > b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == b.DEFAULT_ASPECT_RATIO ? 0 : -1));
                    Class cls = Long.TYPE;
                    objFindFromException = e1.values(keyRepeatDelay, threadPriority, i7, -1484455387, false, "m", new Class[]{cls, cls, cls});
                }
                cArrA[i5] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {getmetricname, getmetricname};
                Object objFindFromException2 = e1.findFromException(1194042298);
                if (objFindFromException2 == null) {
                    objFindFromException2 = e1.values((char) (ViewConfiguration.getEdgeSlop() >> 16), Gravity.getAbsoluteGravity(0, 0) + 379, Color.alpha(0) + 44, -1553775780, false, "o", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArrA, 4, cArrA.length - 4);
        int i8 = $11 + 37;
        $10 = i8 % 128;
        if (i8 % 2 != 0) {
            throw null;
        }
    }

    @Generated
    public final boolean equals(Object obj) {
        if (obj == this) {
            SDKError = (values + 13) % 128;
            return true;
        }
        if (!(obj instanceof findFromException)) {
            values = (SDKError + 65) % 128;
            return false;
        }
        String strValueOf = valueOf();
        String strValueOf2 = ((findFromException) obj).valueOf();
        if (strValueOf != null) {
            return strValueOf.equals(strValueOf2);
        }
        int i2 = (values + PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) % 128;
        SDKError = i2;
        if (strValueOf2 != null) {
            values = (i2 + 59) % 128;
        }
    }

    @Generated
    public final int hashCode() {
        int iHashCode;
        String strValueOf = valueOf();
        if (strValueOf == null) {
            SDKError = (values + 21) % 128;
            iHashCode = 43;
        } else {
            iHashCode = strValueOf.hashCode();
        }
        return 59 + iHashCode;
    }

    @Generated
    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        a("폭꒣ቻ펾\uf780輢䗌瑖簬罇ᕝ쒹賁\u2ffeꔎᕐ\udd7e鸂璬敶洌产ѽ뗙붡㻞ퟮ٥", AndroidCharacter.getMirror('0') - '0', objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(valueOf());
        Object[] objArr2 = new Object[1];
        a("偂騜堞偫ꊔ", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, objArr2);
        sb.append(((String) objArr2[0]).intern());
        String string = sb.toString();
        SDKError = (values + 3) % 128;
        return string;
    }

    @Generated
    public final String valueOf() {
        int i2 = SDKError;
        String str = this.e1;
        values = (i2 + 59) % 128;
        return str;
    }
}
