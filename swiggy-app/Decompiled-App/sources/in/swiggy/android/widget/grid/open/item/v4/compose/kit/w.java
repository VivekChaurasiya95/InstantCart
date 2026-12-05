package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72702a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f72707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f72708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f72709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f72710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f72711k;

    public w(String str, String str2, String str3, String str4, boolean z, String str5, Integer num, TextColor textColor, TextColor textColor2) {
        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        textStyleV2.getClass();
        textColor.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        this.f72702a = str;
        this.b = str2;
        this.f72703c = str3;
        this.f72704d = str4;
        this.f72705e = z;
        this.f72706f = str5;
        this.f72707g = num;
        this.f72708h = textStyleV2;
        this.f72709i = textColor;
        this.f72710j = textStyleV3;
        this.f72711k = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f72702a, wVar.f72702a) && Intrinsics.e(this.b, wVar.b) && Intrinsics.e(this.f72703c, wVar.f72703c) && Intrinsics.e(this.f72704d, wVar.f72704d) && this.f72705e == wVar.f72705e && Intrinsics.e(this.f72706f, wVar.f72706f) && Intrinsics.e(this.f72707g, wVar.f72707g) && this.f72708h == wVar.f72708h && this.f72709i == wVar.f72709i && this.f72710j == wVar.f72710j && this.f72711k == wVar.f72711k;
    }

    public final int hashCode() {
        int iHashCode = this.f72702a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f72703c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72704d;
        int iC = defpackage.w.c((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f72705e);
        String str4 = this.f72706f;
        int iHashCode4 = (iC + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f72707g;
        return this.f72711k.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f72710j, x0.c(this.f72709i, com.swiggy.gandalf.widgets.v2.h.b(this.f72708h, (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4PriceFirstCalloutUiModel(title=", this.f72702a, ", subtext=", this.b, ", leadingImageUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f72703c, ", cta=", this.f72704d, ", isBxGy=");
        androidx.compose.ui.unit.a.B(sbW, this.f72705e, ", backgroundImageUrl=", this.f72706f, ", customTextColorArgb=");
        sbW.append(this.f72707g);
        sbW.append(", textStyle=");
        sbW.append(this.f72708h);
        sbW.append(", textColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f72709i, this.f72710j, ", subtextStyle=", ", subtextColor=", sbW);
        return o6.p(sbW, this.f72711k, ")");
    }
}
