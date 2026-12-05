package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72718a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OpenItemV4ActualPricePosition f72720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f72722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f72723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f72724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f72725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f72726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f72727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v f72728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f72729m;

    public y(String str, String str2, String str3, OpenItemV4ActualPricePosition openItemV4ActualPricePosition, boolean z, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, TextColor textColor2, float f2, r rVar, v vVar, boolean z2) {
        openItemV4ActualPricePosition.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        textColor.getClass();
        textColor2.getClass();
        this.f72718a = str;
        this.b = str2;
        this.f72719c = str3;
        this.f72720d = openItemV4ActualPricePosition;
        this.f72721e = z;
        this.f72722f = textStyleV2;
        this.f72723g = textStyleV3;
        this.f72724h = textColor;
        this.f72725i = textColor2;
        this.f72726j = f2;
        this.f72727k = rVar;
        this.f72728l = vVar;
        this.f72729m = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f72718a, yVar.f72718a) && Intrinsics.e(this.b, yVar.b) && Intrinsics.e(this.f72719c, yVar.f72719c) && this.f72720d == yVar.f72720d && this.f72721e == yVar.f72721e && this.f72722f == yVar.f72722f && this.f72723g == yVar.f72723g && this.f72724h == yVar.f72724h && this.f72725i == yVar.f72725i && Float.compare(this.f72726j, yVar.f72726j) == 0 && Intrinsics.e(this.f72727k, yVar.f72727k) && Intrinsics.e(this.f72728l, yVar.f72728l) && this.f72729m == yVar.f72729m;
    }

    public final int hashCode() {
        String str = this.f72718a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72719c;
        int iC = a1.c(this.f72726j, x0.c(this.f72725i, x0.c(this.f72724h, com.swiggy.gandalf.widgets.v2.h.b(this.f72723g, com.swiggy.gandalf.widgets.v2.h.b(this.f72722f, defpackage.w.c((this.f72720d.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31, this.f72721e), 31), 31), 31), 31), 31);
        r rVar = this.f72727k;
        int iHashCode3 = (iC + (rVar == null ? 0 : rVar.hashCode())) * 31;
        v vVar = this.f72728l;
        return Boolean.hashCode(this.f72729m) + ((iHashCode3 + (vVar != null ? vVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4PriceUiModel(finalPrice=", this.f72718a, ", actualPrice=", this.b, ", pricePerUnit=");
        sbW.append(this.f72719c);
        sbW.append(", actualPricePosition=");
        sbW.append(this.f72720d);
        sbW.append(", isFinalPriceStruck=");
        sbW.append(this.f72721e);
        sbW.append(", finalPriceTextStyle=");
        sbW.append(this.f72722f);
        sbW.append(", actualPriceTextStyle=");
        j4.s(this.f72724h, this.f72723g, ", actualPriceTextColor=", ", pricePerUnitTextColor=", sbW);
        sbW.append(this.f72725i);
        sbW.append(", pricePerUnitAlpha=");
        sbW.append(this.f72726j);
        sbW.append(", maxSaver=");
        sbW.append(this.f72727k);
        sbW.append(", passPrice=");
        sbW.append(this.f72728l);
        sbW.append(", hasPassPriceVariation=");
        return defpackage.w.q(sbW, this.f72729m, ")");
    }
}
