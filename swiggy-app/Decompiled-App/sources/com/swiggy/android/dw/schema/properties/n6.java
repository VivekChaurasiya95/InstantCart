package com.swiggy.android.dw.schema.properties;

import com.swiggy.android.dw.schema.model.v2.ThemePropertyType;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f26230a = new Regex("[A-Za-z][A-Za-z0-9._-]{0,63}");

    public static Pair a(String str) {
        ThemePropertyType themePropertyType;
        Object next;
        String str2;
        if (!kotlin.text.x.x(str, "$theme.", false)) {
            str = null;
        }
        String strX = str != null ? StringsKt.X(str, "$theme.") : null;
        String str3 = "color";
        if (strX != null) {
            Iterator<E> it = ThemePropertyType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int i2 = m6.f26223a[((ThemePropertyType) next).ordinal()];
                if (i2 == 1) {
                    str2 = "color";
                } else {
                    if (i2 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    str2 = "colorRef";
                }
            } while (!kotlin.text.x.x(strX, str2.concat(CLConstants.DOT_SALT_DELIMETER), false));
            themePropertyType = (ThemePropertyType) next;
        } else {
            themePropertyType = null;
        }
        if (themePropertyType != null) {
            int i3 = m6.f26223a[themePropertyType.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                str3 = "colorRef";
            }
            String strSubstring = strX.substring(str3.length() + 1);
            if (!f26230a.f(strSubstring)) {
                strSubstring = null;
            }
            if (strSubstring != null) {
                return new Pair(themePropertyType, strSubstring);
            }
        }
        return null;
    }
}
