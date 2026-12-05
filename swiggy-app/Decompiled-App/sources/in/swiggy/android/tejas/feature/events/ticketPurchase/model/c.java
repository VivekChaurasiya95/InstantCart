package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String discountText;

    @NotNull
    private final String displayFee;
    private final boolean isSoldOut;
    private final int max;
    private final int min;
    private final TextInfoV2 soldOutText;

    @NotNull
    private final String strikeThroughFee;
    private final TextInfoV2 title;

    public c(TextInfoV2 textInfoV2, String str, String str2, boolean z, TextInfoV2 textInfoV3, int i2, int i3, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.title = textInfoV2;
        this.displayFee = str;
        this.strikeThroughFee = str2;
        this.isSoldOut = z;
        this.soldOutText = textInfoV3;
        this.min = i2;
        this.max = i3;
        this.discountText = str3;
    }

    public final String a() {
        return this.discountText;
    }

    public final String b() {
        return this.displayFee;
    }

    public final int c() {
        return this.max;
    }

    public final int d() {
        return this.min;
    }

    public final TextInfoV2 e() {
        return this.soldOutText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.displayFee, cVar.displayFee) && Intrinsics.e(this.strikeThroughFee, cVar.strikeThroughFee) && this.isSoldOut == cVar.isSoldOut && Intrinsics.e(this.soldOutText, cVar.soldOutText) && this.min == cVar.min && this.max == cVar.max && Intrinsics.e(this.discountText, cVar.discountText);
    }

    public final String f() {
        return this.strikeThroughFee;
    }

    public final TextInfoV2 g() {
        return this.title;
    }

    public final boolean h() {
        return this.isSoldOut;
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iC = w.c(w.b(w.b((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.displayFee), 31, this.strikeThroughFee), 31, this.isSoldOut);
        TextInfoV2 textInfoV3 = this.soldOutText;
        return this.discountText.hashCode() + androidx.camera.camera2.internal.l.b(this.max, androidx.camera.camera2.internal.l.b(this.min, (iC + (textInfoV3 != null ? textInfoV3.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        TextInfoV2 textInfoV2 = this.title;
        String str = this.displayFee;
        String str2 = this.strikeThroughFee;
        boolean z = this.isSoldOut;
        TextInfoV2 textInfoV3 = this.soldOutText;
        int i2 = this.min;
        int i3 = this.max;
        String str3 = this.discountText;
        StringBuilder sb = new StringBuilder("InventoryDetailsV2(title=");
        sb.append(textInfoV2);
        sb.append(", displayFee=");
        sb.append(str);
        sb.append(", strikeThroughFee=");
        androidx.compose.ui.unit.a.A(sb, str2, ", isSoldOut=", z, ", soldOutText=");
        sb.append(textInfoV3);
        sb.append(", min=");
        sb.append(i2);
        sb.append(", max=");
        return com.google.android.gms.internal.ads.a.h(sb, i3, ", discountText=", str3, ")");
    }
}
