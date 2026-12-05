package in.swiggy.dls.componentkit.deals.datamodels;

import defpackage.w;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80863a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f80864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyle f80865d;

    public f(String str, String str2, TextStyleV2 textStyleV2, TextStyle textStyle, int i2) {
        textStyleV2 = (i2 & 4) != 0 ? null : textStyleV2;
        textStyle = (i2 & 8) != 0 ? null : textStyle;
        str.getClass();
        str2.getClass();
        this.f80863a = str;
        this.b = str2;
        this.f80864c = textStyleV2;
        this.f80865d = textStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f80863a, fVar.f80863a) && Intrinsics.e(this.b, fVar.b) && this.f80864c == fVar.f80864c && this.f80865d == fVar.f80865d;
    }

    public final int hashCode() {
        int iB = w.b(this.f80863a.hashCode() * 31, 31, this.b);
        TextStyleV2 textStyleV2 = this.f80864c;
        int iHashCode = (iB + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyle textStyle = this.f80865d;
        return (iHashCode + (textStyle != null ? textStyle.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbW = w.w("TitleSubtitle(title=", this.f80863a, ", subtitle=", this.b, ", titleTextStyle=");
        sbW.append(this.f80864c);
        sbW.append(", subtitleTextStyle=");
        sbW.append(this.f80865d);
        sbW.append(", onClick=null)");
        return sbW.toString();
    }
}
