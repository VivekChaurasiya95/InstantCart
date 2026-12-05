package in.swiggy.android.nux.onboarding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 {
    public static String a(int i2, int i3, String str, boolean z) {
        str.getClass();
        if (!com.bumptech.glide.d.d0(str) || str.length() <= i2) {
            return str;
        }
        int length = str.length() - 1;
        int i4 = 0;
        boolean z2 = false;
        while (i4 <= length) {
            boolean z3 = Intrinsics.f(str.charAt(!z2 ? i4 : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                }
                length--;
            } else if (z3) {
                i4++;
            } else {
                z2 = true;
            }
        }
        String strM = com.airbnb.lottie.compose.a.m("\\D", com.airbnb.lottie.compose.a.m("\\s+", str.subSequence(i4, length + 1).toString(), ""), "");
        if (kotlin.text.x.x(strM, "+91", false)) {
            strM = kotlin.text.x.t(strM, "+91", "", false);
        }
        if (kotlin.text.x.x(strM, "00", false)) {
            strM = strM.substring(2, strM.length());
        }
        if (kotlin.text.x.x(strM, "0", false)) {
            strM = strM.substring(1, strM.length());
        }
        if (strM.length() > i3) {
            return z ? kotlin.text.b0.I(i3, strM) : kotlin.text.b0.J(i3, strM);
        }
        return strM;
    }

    public static String c(int i2, String str) {
        str.getClass();
        if (!com.bumptech.glide.d.d0(str) || str.length() <= i2) {
            return str;
        }
        int length = str.length() - 1;
        int i3 = 0;
        boolean z = false;
        while (i3 <= length) {
            boolean z2 = Intrinsics.f(str.charAt(!z ? i3 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i3++;
            } else {
                z = true;
            }
        }
        String strM = com.airbnb.lottie.compose.a.m("\\s+", str.subSequence(i3, length + 1).toString(), "");
        return kotlin.text.x.x(strM, "+91", false) ? kotlin.text.x.t(strM, "+91", "", false) : strM;
    }
}
