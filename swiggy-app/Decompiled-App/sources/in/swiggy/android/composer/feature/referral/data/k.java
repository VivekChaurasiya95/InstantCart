package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38241a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f38243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReferralCtaType f38244e;

    public k(String str, String str2, Function0 function0, ReferralCtaType referralCtaType, int i2) {
        referralCtaType.getClass();
        this.f38241a = str;
        this.b = str2;
        this.f38242c = false;
        this.f38243d = function0;
        this.f38244e = referralCtaType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f38241a, kVar.f38241a) && Intrinsics.e(this.b, kVar.b) && this.f38242c == kVar.f38242c && this.f38243d.equals(kVar.f38243d) && this.f38244e == kVar.f38244e;
    }

    public final int hashCode() {
        String str = this.f38241a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 961;
        String str2 = this.b;
        return this.f38244e.hashCode() + androidx.activity.a.e(this.f38243d, defpackage.w.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f38242c), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CtaDataModel(title=", this.f38241a, ", subtitle=null, link=", this.b, ", isSwiggyMoneyTxtHighlighted=");
        sbW.append(this.f38242c);
        sbW.append(", logClickEvent=");
        sbW.append(this.f38243d);
        sbW.append(", type=");
        sbW.append(this.f38244e);
        sbW.append(")");
        return sbW.toString();
    }
}
