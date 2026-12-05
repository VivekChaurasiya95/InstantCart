package in.swiggy.android.track.v4.data.trackactions.model;

import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66756a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f66757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f66761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f66762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f66763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f66764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f66765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f66766l;

    public b(String str, String str2, TextStyleV2 textStyleV2, boolean z, String str3, String str4, TextStyleV2 textStyleV3, boolean z2, String str5, String str6, TextStyleV2 textStyleV4, boolean z3) {
        this.f66756a = str;
        this.b = str2;
        this.f66757c = textStyleV2;
        this.f66758d = z;
        this.f66759e = str3;
        this.f66760f = str4;
        this.f66761g = textStyleV3;
        this.f66762h = z2;
        this.f66763i = str5;
        this.f66764j = str6;
        this.f66765k = textStyleV4;
        this.f66766l = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f66756a.equals(bVar.f66756a) && Intrinsics.e(this.b, bVar.b) && this.f66757c == bVar.f66757c && this.f66758d == bVar.f66758d && this.f66759e.equals(bVar.f66759e) && Intrinsics.e(this.f66760f, bVar.f66760f) && this.f66761g == bVar.f66761g && this.f66762h == bVar.f66762h && Intrinsics.e(this.f66763i, bVar.f66763i) && Intrinsics.e(this.f66764j, bVar.f66764j) && this.f66765k == bVar.f66765k && this.f66766l == bVar.f66766l;
    }

    public final int hashCode() {
        int iHashCode = this.f66756a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f66757c;
        int iB = w.b(w.c((iHashCode2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31, 31, this.f66758d), 31, this.f66759e);
        String str2 = this.f66760f;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f66761g;
        int iC = w.c((iHashCode3 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31, 31, this.f66762h);
        String str3 = this.f66763i;
        int iHashCode4 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66764j;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TextStyleV2 textStyleV4 = this.f66765k;
        return Boolean.hashCode(this.f66766l) + ((iHashCode5 + (textStyleV4 != null ? textStyleV4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BillingLineItemData(label=", this.f66756a, ", labelColor=", this.b, ", labelStyle=");
        sbW.append(this.f66757c);
        sbW.append(", isLabelStrikethrough=");
        sbW.append(this.f66758d);
        sbW.append(", value=");
        androidx.compose.ui.unit.a.z(sbW, this.f66759e, ", valueColor=", this.f66760f, ", valueStyle=");
        sbW.append(this.f66761g);
        sbW.append(", isValueStrikethrough=");
        sbW.append(this.f66762h);
        sbW.append(", intermediateText=");
        androidx.compose.ui.unit.a.z(sbW, this.f66763i, ", intermediateColor=", this.f66764j, ", intermediateStyle=");
        sbW.append(this.f66765k);
        sbW.append(", isIntermediateStrikethrough=");
        sbW.append(this.f66766l);
        sbW.append(")");
        return sbW.toString();
    }
}
