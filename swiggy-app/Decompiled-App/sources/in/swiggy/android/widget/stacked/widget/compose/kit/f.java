package in.swiggy.android.widget.stacked.widget.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78452a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f78457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f78458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f78459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f78460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f78461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f78462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f78463m;
    public final boolean n;

    public f(String str, String str2, String str3, String str4, float f2, float f3, float f4, float f5, TextColor textColor, TextColor textColor2, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, float f6, boolean z) {
        textColor.getClass();
        textColor2.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f78452a = str;
        this.b = str2;
        this.f78453c = str3;
        this.f78454d = str4;
        this.f78455e = f2;
        this.f78456f = f3;
        this.f78457g = f4;
        this.f78458h = f5;
        this.f78459i = textColor;
        this.f78460j = textColor2;
        this.f78461k = textStyleV2;
        this.f78462l = textStyleV3;
        this.f78463m = f6;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f78452a.equals(fVar.f78452a) && this.b.equals(fVar.b) && Intrinsics.e(this.f78453c, fVar.f78453c) && Intrinsics.e(this.f78454d, fVar.f78454d) && Float.compare(this.f78455e, fVar.f78455e) == 0 && Float.compare(this.f78456f, fVar.f78456f) == 0 && Float.compare(this.f78457g, fVar.f78457g) == 0 && Float.compare(this.f78458h, fVar.f78458h) == 0 && this.f78459i == fVar.f78459i && this.f78460j == fVar.f78460j && this.f78461k == fVar.f78461k && this.f78462l == fVar.f78462l && Float.compare(this.f78463m, fVar.f78463m) == 0 && this.n == fVar.n;
    }

    public final int hashCode() {
        int iB = w.b(this.f78452a.hashCode() * 31, 31, this.b);
        String str = this.f78453c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78454d;
        return Boolean.hashCode(this.n) + a1.c(this.f78463m, com.swiggy.gandalf.widgets.v2.h.b(this.f78462l, com.swiggy.gandalf.widgets.v2.h.b(this.f78461k, x0.c(this.f78460j, x0.c(this.f78459i, a1.c(this.f78458h, a1.c(this.f78457g, a1.c(this.f78456f, a1.c(this.f78455e, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StackedTabHeaderUiModel(title=", this.f78452a, ", subtitle=", this.b, ", subtitlePrefixIconAssetId=");
        androidx.compose.ui.unit.a.z(sbW, this.f78453c, ", ctaText=", this.f78454d, ", paddingStartDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f78455e, ", paddingTopDp=", this.f78456f, ", paddingEndDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f78457g, ", paddingBottomDp=", this.f78458h, ", titleTextColor=");
        x0.B(sbW, this.f78459i, ", subtitleTextColor=", this.f78460j, ", titleTextStyle=");
        sbW.append(this.f78461k);
        sbW.append(", subtitleTextStyle=");
        sbW.append(this.f78462l);
        sbW.append(", subtitleTopPaddingDp=");
        sbW.append(this.f78463m);
        sbW.append(", showSeparator=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }
}
