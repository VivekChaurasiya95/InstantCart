package in.swiggy.dls.do_component_kit.offerwidget.model;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f83020a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f83021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f83022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f83023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f83024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f83025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f83026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f83030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f83031m;

    public k(TextColor textColor, TextColor textColor2, TextColor textColor3, TextColor textColor4, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor5, TextColor textColor6, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, in.swiggy.android.dls.imageloading.e eVar3, TextColor textColor7, TextColor textColor8, int i2) {
        textColor5 = (i2 & 64) != 0 ? null : textColor5;
        TextColor textColor9 = (i2 & 128) != 0 ? null : textColor6;
        in.swiggy.android.dls.imageloading.e eVar4 = (i2 & 512) != 0 ? null : eVar;
        in.swiggy.android.dls.imageloading.e eVar5 = (i2 & 1024) != 0 ? null : eVar2;
        in.swiggy.android.dls.imageloading.e eVar6 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : eVar3;
        TextColor textColor10 = (i2 & 4096) != 0 ? null : textColor7;
        TextColor textColor11 = (i2 & 8192) == 0 ? textColor8 : null;
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textColor4.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f83020a = textColor;
        this.b = textColor2;
        this.f83021c = textColor3;
        this.f83022d = textColor4;
        this.f83023e = textStyleV2;
        this.f83024f = textStyleV3;
        this.f83025g = textColor5;
        this.f83026h = textColor9;
        this.f83027i = eVar4;
        this.f83028j = eVar5;
        this.f83029k = eVar6;
        this.f83030l = textColor10;
        this.f83031m = textColor11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f83020a == kVar.f83020a && this.b == kVar.b && this.f83021c == kVar.f83021c && this.f83022d == kVar.f83022d && this.f83023e == kVar.f83023e && this.f83024f == kVar.f83024f && this.f83025g == kVar.f83025g && this.f83026h == kVar.f83026h && Intrinsics.e(this.f83027i, kVar.f83027i) && Intrinsics.e(this.f83028j, kVar.f83028j) && Intrinsics.e(this.f83029k, kVar.f83029k) && this.f83030l == kVar.f83030l && this.f83031m == kVar.f83031m;
    }

    public final int hashCode() {
        int iB = com.swiggy.gandalf.widgets.v2.h.b(this.f83024f, com.swiggy.gandalf.widgets.v2.h.b(this.f83023e, x0.c(this.f83022d, x0.c(this.f83021c, x0.c(this.b, this.f83020a.hashCode() * 31, 31), 31), 31), 31), 31);
        TextColor textColor = this.f83025g;
        int iHashCode = (iB + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f83026h;
        int iHashCode2 = (iHashCode + (textColor2 == null ? 0 : textColor2.hashCode())) * 961;
        in.swiggy.android.dls.imageloading.e eVar = this.f83027i;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f83028j;
        int iHashCode4 = (iHashCode3 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.f83029k;
        int iHashCode5 = (iHashCode4 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31;
        TextColor textColor3 = this.f83030l;
        int iHashCode6 = (iHashCode5 + (textColor3 == null ? 0 : textColor3.hashCode())) * 31;
        TextColor textColor4 = this.f83031m;
        return iHashCode6 + (textColor4 != null ? textColor4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabStyle(selectedBgColor=");
        sb.append(this.f83020a);
        sb.append(", unSelectedBgColor=");
        sb.append(this.b);
        sb.append(", selectedTextColor=");
        x0.B(sb, this.f83021c, ", unSelectedTextColor=", this.f83022d, ", selectedTextFont=");
        sb.append(this.f83023e);
        sb.append(", unSelectedTextFont=");
        sb.append(this.f83024f);
        sb.append(", disabledTextColor=");
        x0.B(sb, this.f83025g, ", disabledBorderColor=", this.f83026h, ", disabledTitleFont=null, disabledImage=");
        sb.append(this.f83027i);
        sb.append(", selectedImage=");
        sb.append(this.f83028j);
        sb.append(", unSelectedImage=");
        sb.append(this.f83029k);
        sb.append(", selectedBorderColor=");
        sb.append(this.f83030l);
        sb.append(", unSelectedBorderColor=");
        return o6.p(sb, this.f83031m, ")");
    }
}
