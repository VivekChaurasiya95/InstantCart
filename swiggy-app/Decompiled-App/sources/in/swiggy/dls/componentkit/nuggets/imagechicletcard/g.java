package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81230a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OfferType f81231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81232d;

    public g(String str, TextStyleV2 textStyleV2, OfferType offerType, int i2) {
        str.getClass();
        textStyleV2.getClass();
        offerType.getClass();
        this.f81230a = str;
        this.b = textStyleV2;
        this.f81231c = offerType;
        this.f81232d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f81230a, gVar.f81230a) && this.b == gVar.b && this.f81231c == gVar.f81231c && this.f81232d == gVar.f81232d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81232d) + ((this.f81231c.hashCode() + h.b(this.b, this.f81230a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "OfferDataModel(text=" + this.f81230a + ", textStyle=" + this.b + ", type=" + this.f81231c + ", bottomMargin=" + this.f81232d + ")";
    }

    public /* synthetic */ g(String str, OfferType offerType, int i2) {
        this((i2 & 1) != 0 ? "" : str, TextStyleV2.CAPTION_NEUTRAL_BLACK, offerType, in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
    }
}
