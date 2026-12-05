package in.swiggy.android.widget.deal.and.offer.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70132a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f70133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f70135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f70138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f70140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f70141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f70143m;
    public final float n;
    public final String o;
    public final String p;

    public p(String str, TextColor textColor, TextStyleV2 textStyleV2, String str2, List list, String str3, float f2, float f3, String str4, float f4, String str5, boolean z, boolean z2, float f5, String str6, String str7) {
        textColor.getClass();
        textStyleV2.getClass();
        list.getClass();
        this.f70132a = str;
        this.b = textColor;
        this.f70133c = textStyleV2;
        this.f70134d = str2;
        this.f70135e = list;
        this.f70136f = str3;
        this.f70137g = f2;
        this.f70138h = f3;
        this.f70139i = str4;
        this.f70140j = f4;
        this.f70141k = str5;
        this.f70142l = z;
        this.f70143m = z2;
        this.n = f5;
        this.o = str6;
        this.p = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f70132a.equals(pVar.f70132a) && this.b == pVar.b && this.f70133c == pVar.f70133c && Intrinsics.e(this.f70134d, pVar.f70134d) && Intrinsics.e(this.f70135e, pVar.f70135e) && Intrinsics.e(this.f70136f, pVar.f70136f) && Float.compare(this.f70137g, pVar.f70137g) == 0 && Float.compare(this.f70138h, pVar.f70138h) == 0 && Intrinsics.e(this.f70139i, pVar.f70139i) && Float.compare(this.f70140j, pVar.f70140j) == 0 && Intrinsics.e(this.f70141k, pVar.f70141k) && this.f70142l == pVar.f70142l && this.f70143m == pVar.f70143m && Float.compare(this.n, pVar.n) == 0 && Intrinsics.e(this.o, pVar.o) && Intrinsics.e(this.p, pVar.p);
    }

    public final int hashCode() {
        int iB = com.swiggy.gandalf.widgets.v2.h.b(this.f70133c, x0.c(this.b, this.f70132a.hashCode() * 31, 31), 31);
        String str = this.f70134d;
        int iD = androidx.camera.camera2.internal.l.d((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f70135e);
        String str2 = this.f70136f;
        int iC = a1.c(this.f70138h, a1.c(this.f70137g, (iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.f70139i;
        int iC2 = a1.c(this.f70140j, (iC + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.f70141k;
        int iC3 = a1.c(this.n, w.c(w.c((iC2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f70142l), 31, this.f70143m), 31);
        String str5 = this.o;
        int iHashCode = (iC3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.p;
        return iHashCode + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("NudgeUi(text=", this.f70132a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f70133c);
        sbS.append(", backgroundColorHex=");
        sbS.append(this.f70134d);
        sbS.append(", gradientColorsHex=");
        androidx.activity.a.B(sbS, this.f70135e, ", iconUrl=", this.f70136f, ", iconWidthDp=");
        com.google.android.gms.internal.ads.a.x(sbS, this.f70137g, ", iconHeightDp=", this.f70138h, ", subtextIconUrl=");
        sbS.append(this.f70139i);
        sbS.append(", subtextIconSizeDp=");
        sbS.append(this.f70140j);
        sbS.append(", chevronColorHex=");
        androidx.compose.ui.unit.a.A(sbS, this.f70141k, ", showChevron=", this.f70142l, ", textIconSeparator=");
        sbS.append(this.f70143m);
        sbS.append(", chevronHorizontalBias=");
        sbS.append(this.n);
        sbS.append(", deeplink=");
        return androidx.camera.camera2.internal.l.w(sbS, this.o, ", ctaType=", this.p, ")");
    }
}
