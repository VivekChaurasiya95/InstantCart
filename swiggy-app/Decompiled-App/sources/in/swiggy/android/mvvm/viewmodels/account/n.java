package in.swiggy.android.mvvm.viewmodels.account;

import android.text.Spannable;
import android.text.SpannableString;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends in.swiggy.android.base.h {
    public final int A;
    public final String B;
    public String C;
    public String D;
    public final String v;
    public final Spannable w;
    public final Spannable x;
    public final String y;
    public final boolean z;

    public n(String str, SpannableString spannableString, SpannableString spannableString2, String str2, boolean z, int i2) {
        spannableString.getClass();
        spannableString2.getClass();
        this.v = str;
        this.w = spannableString;
        this.x = spannableString2;
        this.y = str2;
        this.z = z;
        this.A = i2;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.B = lowerCase;
        this.C = "";
        this.D = "";
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
