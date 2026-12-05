package in.swiggy.dls.componentkit.tabs;

import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f82157a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardThemeColor f82160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardThemeColor f82161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.a f82162g;

    public l(TextColor textColor, String str, TextColor textColor2, String str2, CardThemeColor cardThemeColor, CardThemeColor cardThemeColor2, in.swiggy.android.dls.a aVar, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 8) != 0 ? null : str2;
        cardThemeColor = (i2 & 16) != 0 ? null : cardThemeColor;
        cardThemeColor2 = (i2 & 32) != 0 ? null : cardThemeColor2;
        aVar = (i2 & 64) != 0 ? null : aVar;
        textColor.getClass();
        this.f82157a = textColor;
        this.b = str;
        this.f82158c = textColor2;
        this.f82159d = str2;
        this.f82160e = cardThemeColor;
        this.f82161f = cardThemeColor2;
        this.f82162g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f82157a == lVar.f82157a && Intrinsics.e(this.b, lVar.b) && this.f82158c == lVar.f82158c && Intrinsics.e(this.f82159d, lVar.f82159d) && this.f82160e == lVar.f82160e && this.f82161f == lVar.f82161f && Intrinsics.e(this.f82162g, lVar.f82162g);
    }

    public final int hashCode() {
        int iHashCode = this.f82157a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextColor textColor = this.f82158c;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        String str2 = this.f82159d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CardThemeColor cardThemeColor = this.f82160e;
        int iHashCode5 = (iHashCode4 + (cardThemeColor == null ? 0 : cardThemeColor.hashCode())) * 31;
        CardThemeColor cardThemeColor2 = this.f82161f;
        int iHashCode6 = (iHashCode5 + (cardThemeColor2 == null ? 0 : cardThemeColor2.hashCode())) * 31;
        in.swiggy.android.dls.a aVar = this.f82162g;
        return iHashCode6 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "TabProperties(selectedTabBgColor=" + this.f82157a + ", selectedTabBgColorHex=" + this.b + ", unselectedTabBgColor=" + this.f82158c + ", unSelectedTabBgColorHex=" + this.f82159d + ", selectedTabBorderColor=" + this.f82160e + ", unselectedTabBorderColor=" + this.f82161f + ", accessibility=" + this.f82162g + ")";
    }
}
