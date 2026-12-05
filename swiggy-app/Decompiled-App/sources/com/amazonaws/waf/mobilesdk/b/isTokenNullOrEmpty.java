package com.amazonaws.waf.mobilesdk.b;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazonaws.waf.mobilesdk.publicmodel.getApplicationIntegrationURL;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class isTokenNullOrEmpty implements getApplicationIntegrationURL {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int SDKError = 1;
    private static int findFromException = 0;
    private static int getMetricName = 1;
    private static int valueOf;
    private static int values;
    private final Context e1;

    static {
        findFromException();
        ViewConfiguration.getMaximumDrawingCacheSize();
        View.combineMeasuredStates(0, 0);
        Color.rgb(0, 0, 0);
        values = (getMetricName + 69) % 128;
    }

    public isTokenNullOrEmpty(Context context) {
        this.e1 = context;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0135  */
    /* JADX WARN: Code duplicated, block: B:37:0x0136  */
    private static void a(int i2, boolean z, int i3, String str, int i4, Object[] objArr) throws Throwable {
        Throwable cause;
        int i5 = $10 + 97;
        $11 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.b.a.getValue getvalue = new com.b.a.getValue();
        char[] cArr = new char[i3];
        getvalue.values = 0;
        while (true) {
            int i6 = getvalue.values;
            if (i6 >= i3) {
                break;
            }
            $11 = ($10 + 85) % 128;
            char c2 = charArray[i6];
            getvalue.SDKError = c2;
            char c3 = (char) (i2 + c2);
            cArr[i6] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(findFromException)};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-165184503);
                if (objFindFromException == null) {
                    char cBlue = (char) (4059 - Color.blue(0));
                    int iIndexOf = 491 - TextUtils.indexOf("", "", 0, 0);
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 41;
                    Class cls = Integer.TYPE;
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values(cBlue, iIndexOf, maximumDrawingCacheSize, 309304559, false, "j", new Class[]{cls, cls});
                }
                cArr[i6] = ((Character) ((Method) objFindFromException).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {getvalue, getvalue};
                Object objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1435115697);
                if (objFindFromException2 == null) {
                    objFindFromException2 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), (TypedValue.complexToFraction(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (TypedValue.complexToFraction(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) + 379, 44 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1312636841, false, "f", new Class[]{Object.class, Object.class});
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
            getvalue.e1 = i4;
            char[] cArr2 = new char[i3];
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            int i7 = getvalue.e1;
            System.arraycopy(cArr2, 0, cArr, i3 - i7, i7);
            int i8 = getvalue.e1;
            System.arraycopy(cArr2, i8, cArr, 0, i3 - i8);
        }
        if (z) {
            char[] cArr3 = new char[i3];
            getvalue.values = 0;
            while (true) {
                int i9 = getvalue.values;
                if (i9 >= i3) {
                    break;
                }
                cArr3[i9] = cArr[(i3 - i9) - 1];
                Object[] objArr4 = {getvalue, getvalue};
                Object objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.findFromException(1435115697);
                if (objFindFromException3 == null) {
                    objFindFromException3 = com.amazonaws.waf.mobilesdk.a.e1.values((char) ((-1) - Process.getGidForName("")), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 380, 44 - View.MeasureSpec.getSize(0), -1312636841, false, "f", new Class[]{Object.class, Object.class});
                }
                ((Method) objFindFromException3).invoke(null, objArr4);
            }
            $10 = ($11 + 71) % 128;
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    public static void findFromException() {
        findFromException = 1254674992;
    }

    @Override // com.amazonaws.waf.mobilesdk.publicmodel.getApplicationIntegrationURL
    public final String values() throws Throwable {
        ContentResolver contentResolver = this.e1.getContentResolver();
        Object[] objArr = new Object[1];
        a(222 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), false, (ViewConfiguration.getJumpTapTimeout() >> 16) + 10, "\ufff8\u0002�\ufffa\u0007�\u000b\b\u0002�", 2 - TextUtils.lastIndexOf("", '0'), objArr);
        String string = Settings.Secure.getString(contentResolver, ((String) objArr[0]).intern());
        if (string != null && !string.trim().isEmpty()) {
            Object[] objArr2 = new Object[1];
            a(184 - ExpandableListView.getPackedPositionGroup(0L), false, TextUtils.indexOf("", "") + 16, "\ufff3#\ufff4\ufff5#\ufff5\ufff7\ufff1$\ufff4\ufff3\ufff8\"\ufff8\ufff6\ufff6", (-16777203) - Color.rgb(0, 0, 0), objArr2);
            if (!((String) objArr2[0]).intern().equals(string)) {
                int i2 = valueOf;
                int i3 = i2 + 27;
                SDKError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                SDKError = (i2 + 81) % 128;
                return string;
            }
        }
        Object[] objArr3 = new Object[1];
        a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 221, false, Color.alpha(0) + 11, "\ufffb￼\u0006\uffff\uffef\b\ufffb\u0010\ufffb\u0003\u0006", 4 - (ViewConfiguration.getTouchSlop() >> 8), objArr3);
        return ((String) objArr3[0]).intern();
    }
}
