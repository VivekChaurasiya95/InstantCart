package com.amazonaws.waf.mobilesdk.publicmodel;

import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.HashMap;
import lombok.Generated;

/* JADX INFO: loaded from: classes.dex */
public class getValue {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int WAFToken = 1;
    private static long findFromException = 0;
    private static int getValue = 1;
    private static int toString;
    private static int valueOf;
    private static final String values = null;
    private Object SDKError;
    private String e1;

    static {
        findFromException();
        int i2 = toString + 27;
        getValue = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
    }

    private getValue(SDKError sDKError) throws Throwable {
        this.e1 = sDKError.values;
        if (com.amazonaws.waf.mobilesdk.c.SDKError.e1.e1 == sDKError.valueOf) {
            this.SDKError = isTokenNullOrEmpty.valueOf.valueOf;
            return;
        }
        if (com.amazonaws.waf.mobilesdk.c.SDKError.e1.findFromException == sDKError.valueOf) {
            this.SDKError = isTokenNullOrEmpty.valueOf.findFromException;
            return;
        }
        HashMap map = new HashMap();
        if (com.amazonaws.waf.mobilesdk.c.SDKError.e1.SDKError == sDKError.valueOf) {
            Object[] objArr = new Object[1];
            a("꧍ꦝ鋩⭲ஃ破ﰗ퇟丌誑⌶", KeyEvent.keyCodeFromString("") + 1, objArr);
            map.put(((String) objArr[0]).intern(), sDKError.e1);
        } else {
            Object[] objArr2 = new Object[1];
            a("ჩႬ幇\ue7dc㢟䬿⳪ľ\uf73f", 1 - KeyEvent.getDeadChar(0, 0), objArr2);
            map.put(((String) objArr2[0]).intern(), com.amazonaws.waf.mobilesdk.b.values.findFromException(sDKError.valueOf, sDKError.SDKError));
        }
        this.SDKError = map;
    }

    private static void a(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = $10 + 61;
        int i4 = i3 % 128;
        $11 = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            $10 = (i4 + 109) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        com.b.a.getMetricName getmetricname = new com.b.a.getMetricName();
        char[] cArrA = com.b.a.getMetricName.a(findFromException ^ (-7583935575141142713L), charArray, i2);
        getmetricname.findFromException = 4;
        while (true) {
            int i5 = getmetricname.findFromException;
            if (i5 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 125) % 128;
            int i6 = i5 - 4;
            getmetricname.valueOf = i6;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i5] ^ cArrA[i5 % 4]), Long.valueOf(i6), Long.valueOf(findFromException)};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1137566403);
                if (objFindFromException == null) {
                    char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 49089);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 424;
                    int i7 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 68;
                    Class cls = Long.TYPE;
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values(cResolveSizeAndState, bitsPerPixel, i7, -1484455387, false, "m", new Class[]{cls, cls, cls});
                }
                cArrA[i5] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {getmetricname, getmetricname};
                Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1194042298);
                if (objFindFromException2 == null) {
                    objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) View.MeasureSpec.getMode(0), TextUtils.indexOf("", "", 0, 0) + 379, 44 - (Process.myPid() >> 22), -1553775780, false, "o", new Class[]{Object.class, Object.class});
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
    }

    public static void findFromException() {
        findFromException = 4563043011387201198L;
    }

    public static SDKError valueOf() {
        SDKError sDKError = new SDKError();
        int i2 = valueOf + 13;
        WAFToken = i2 % 128;
        if (i2 % 2 != 0) {
            return sDKError;
        }
        throw null;
    }

    @Generated
    public final String SDKError() {
        int i2 = valueOf;
        String str = this.e1;
        WAFToken = (i2 + 71) % 128;
        return str;
    }

    public final String toString() throws Throwable {
        int i2 = WAFToken + 95;
        valueOf = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = new Object[1];
            a("︸﹃蘣㿪〺䎆캲\ue368᧱鸂ᣐ\udbd7ㅐ뛾ï㎝䣴佉楙⩹惝柶凄˃砬習맳絽鎝", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1, objArr);
            return String.format(((String) objArr[0]).intern(), this.e1, this.SDKError.toString());
        }
        ViewConfiguration.getMaximumFlingVelocity();
        Object[] objArr2 = new Object[1];
        a("︸﹃蘣㿪〺䎆캲\ue368᧱鸂ᣐ\udbd7ㅐ뛾ï㎝䣴佉楙⩹惝柶凄˃砬習맳絽鎝", 0, objArr2);
        String strIntern = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[4];
        objArr3[0] = this.e1;
        objArr3[1] = this.SDKError.toString();
        return String.format(strIntern, objArr3);
    }

    @Generated
    public final Object values() {
        int i2 = WAFToken + 79;
        int i3 = i2 % 128;
        valueOf = i3;
        int i4 = i2 % 2;
        Object obj = this.SDKError;
        if (i4 != 0) {
            throw null;
        }
        WAFToken = (i3 + 85) % 128;
        return obj;
    }

    public static final class SDKError {
        private String values;
        private String e1 = "";
        private com.amazonaws.waf.mobilesdk.c.SDKError.e1 valueOf = com.amazonaws.waf.mobilesdk.c.SDKError.e1.SDKError;
        private String SDKError = "";

        public final getValue SDKError() {
            return new getValue(this, (byte) 0);
        }

        public final SDKError e1(String str) {
            if (str == null) {
                str = "";
            }
            this.e1 = str;
            return this;
        }

        public final SDKError findFromException(String str) {
            this.values = str;
            return this;
        }

        public final SDKError valueOf(com.amazonaws.waf.mobilesdk.c.SDKError.e1 e1Var) {
            this.valueOf = e1Var;
            return this;
        }

        public final SDKError values(String str) {
            this.SDKError = str;
            return this;
        }
    }

    public /* synthetic */ getValue(SDKError sDKError, byte b) {
        this(sDKError);
    }
}
