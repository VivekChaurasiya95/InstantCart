package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77053a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f77054c;

    public p(String str, String str2, Integer num) {
        str.getClass();
        this.f77053a = str;
        this.b = str2;
        this.f77054c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f77053a, pVar.f77053a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f77054c, pVar.f77054c);
    }

    public final int hashCode() {
        int iHashCode = this.f77053a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f77054c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.l(defpackage.w.w("OfferUiModel(text=", this.f77053a, ", iconImageId=", this.b, ", drawableRes="), this.f77054c, ")");
    }

    public /* synthetic */ p(int i2, Integer num, String str) {
        this(str, (String) null, (i2 & 4) != 0 ? null : num);
    }
}
