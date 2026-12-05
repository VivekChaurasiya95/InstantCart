package org.jetbrains.compose.resources.vector;

import androidx.compose.ui.unit.d;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.collections.u;
import kotlin.text.StringsKt;
import kotlin.text.c0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final Object[] a(Object obj, Object obj2, Object[] objArr, int i2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        u.i(objArr, 0, objArr2, i2, 6);
        u.g(objArr, i2 + 2, objArr2, i2, objArr.length);
        objArr2[i2] = obj;
        objArr2[i2 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] b(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        u.i(objArr, 0, objArr2, i2, 6);
        u.g(objArr, i2, objArr2, i2 + 2, objArr.length);
        return objArr2;
    }

    public static final int c(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final int d(String str) {
        if (!x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
            kotlinx.io.a.q("Invalid color value ".concat(str));
            return 0;
        }
        int length = str.length();
        if (length == 4) {
            int iD = c0.d(str.substring(1));
            return ((iD & 15) * 17) | (((iD >> 8) & 15) * 1114112) | (((iD >> 4) & 15) * 4352) | (-16777216);
        }
        if (length == 5) {
            int iD2 = c0.d(str.substring(1));
            return ((iD2 & 15) * 17) | (((iD2 >> 12) & 15) * 285212672) | (((iD2 >> 8) & 15) * 1114112) | (((iD2 >> 4) & 15) * 4352) | (-16777216);
        }
        if (length == 7) {
            return c0.d(str.substring(1)) | (-16777216);
        }
        if (length != 9) {
            return -16777216;
        }
        return c0.d(str.substring(1));
    }

    public static final float e(String str, d dVar) {
        dVar.getClass();
        if (str == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (x.p(str, "dp", false)) {
            return Float.parseFloat(StringsKt.Z(str, "dp"));
        }
        if (x.p(str, ComposeSessionReplayConstants.CSS.PX_UNIT, false)) {
            return dVar.o0(Float.parseFloat(StringsKt.Z(str, ComposeSessionReplayConstants.CSS.PX_UNIT)));
        }
        kotlinx.io.a.y("value should ends with dp or px");
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final int f(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1073910849) {
            if (iHashCode != -436781190) {
                if (iHashCode == 94742715 && str.equals("clamp")) {
                    return 0;
                }
            } else if (str.equals("repeated")) {
                return 1;
            }
        } else if (str.equals("mirror")) {
            return 2;
        }
        kotlinx.io.a.y("unknown tileMode: ".concat(str));
        return 0;
    }
}
