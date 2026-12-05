package in.swiggy.android.widget.discovery.facets.compose.kit;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70660a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f70668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f70669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f70670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f70671m;

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, TextColor textColor, TextColor textColor2, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        String str10 = (i2 & 2) != 0 ? null : str2;
        String str11 = (i2 & 4) != 0 ? null : str3;
        String str12 = (i2 & 8) != 0 ? null : str4;
        String str13 = (i2 & 16) != 0 ? null : str5;
        String str14 = (i2 & 32) != 0 ? null : str6;
        String str15 = (i2 & 64) != 0 ? null : str7;
        String str16 = (i2 & 128) != 0 ? null : str8;
        String str17 = (i2 & 256) != 0 ? null : str9;
        boolean z3 = (i2 & 512) != 0 ? false : z;
        boolean z4 = (i2 & 1024) == 0 ? z2 : false;
        TextColor textColor3 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : textColor;
        TextColor textColor4 = (i2 & 4096) == 0 ? textColor2 : null;
        this.f70660a = str;
        this.b = str10;
        this.f70661c = str11;
        this.f70662d = str12;
        this.f70663e = str13;
        this.f70664f = str14;
        this.f70665g = str15;
        this.f70666h = str16;
        this.f70667i = str17;
        this.f70668j = z3;
        this.f70669k = z4;
        this.f70670l = textColor3;
        this.f70671m = textColor4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f70660a, eVar.f70660a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f70661c, eVar.f70661c) && Intrinsics.e(this.f70662d, eVar.f70662d) && Intrinsics.e(this.f70663e, eVar.f70663e) && Intrinsics.e(this.f70664f, eVar.f70664f) && Intrinsics.e(this.f70665g, eVar.f70665g) && Intrinsics.e(this.f70666h, eVar.f70666h) && Intrinsics.e(this.f70667i, eVar.f70667i) && this.f70668j == eVar.f70668j && this.f70669k == eVar.f70669k && this.f70670l == eVar.f70670l && this.f70671m == eVar.f70671m;
    }

    public final int hashCode() {
        String str = this.f70660a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70661c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f70662d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f70663e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f70664f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f70665g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f70666h;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f70667i;
        int iC = w.c(w.c((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.f70668j), 31, this.f70669k);
        TextColor textColor = this.f70670l;
        int iHashCode9 = (iC + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f70671m;
        return iHashCode9 + (textColor2 != null ? textColor2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryFacetVisualUiModel(iconAssetId=", this.f70660a, ", selectedIconAssetId=", this.b, ", iconUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f70661c, ", selectedIconUrl=", this.f70662d, ", lottieUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f70663e, ", highlightColor=", this.f70664f, ", shadowColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f70665g, ", selectedTextColor=", this.f70666h, ", unselectedTextColor=");
        androidx.compose.ui.unit.a.A(sbW, this.f70667i, ", animateHighlight=", this.f70668j, ", isHighlightedFilterEnabled=");
        sbW.append(this.f70669k);
        sbW.append(", selectedTextColorToken=");
        sbW.append(this.f70670l);
        sbW.append(", unselectedTextColorToken=");
        return o6.p(sbW, this.f70671m, ")");
    }
}
