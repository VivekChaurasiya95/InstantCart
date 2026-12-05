package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70144a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f70146d;

    public q(TextColor textColor, TextStyleV2 textStyleV2, String str, String str2) {
        this.f70144a = str;
        this.b = str2;
        this.f70145c = textColor;
        this.f70146d = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f70144a, qVar.f70144a) && Intrinsics.e(this.b, qVar.b) && this.f70145c == qVar.f70145c && this.f70146d == qVar.f70146d;
    }

    public final int hashCode() {
        String str = this.f70144a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextColor textColor = this.f70145c;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f70146d;
        return iHashCode3 + (textStyleV2 != null ? textStyleV2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OfferCalloutUi(logo=", this.f70144a, ", text=", this.b, ", textColor=");
        sbW.append(this.f70145c);
        sbW.append(", textStyle=");
        sbW.append(this.f70146d);
        sbW.append(")");
        return sbW.toString();
    }
}
