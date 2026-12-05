package in.swiggy.dls.im.componentkit.croutons.cart;

import android.text.Spannable;
import android.text.SpannableString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spannable f83532a;
    public final boolean b;

    public g0(SpannableString spannableString, boolean z) {
        this.f83532a = spannableString;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f83532a, g0Var.f83532a) && this.b == g0Var.b;
    }

    public final int hashCode() {
        Spannable spannable = this.f83532a;
        return Boolean.hashCode(this.b) + ((spannable == null ? 0 : spannable.hashCode()) * 31);
    }

    public final String toString() {
        return "PreNudge(nudgeText=" + ((Object) this.f83532a) + ", isVisible=" + this.b + ")";
    }
}
