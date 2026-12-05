package in.swiggy.android.widget.deal.and.offer.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70088a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f70090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f70092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f70093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70094h;

    public c(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, String str3, TextColor textColor2, TextStyleV2 textStyleV3, String str4) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        this.f70088a = str;
        this.b = str2;
        this.f70089c = textColor;
        this.f70090d = textStyleV2;
        this.f70091e = str3;
        this.f70092f = textColor2;
        this.f70093g = textStyleV3;
        this.f70094h = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f70088a, cVar.f70088a) && this.b.equals(cVar.b) && this.f70089c == cVar.f70089c && this.f70090d == cVar.f70090d && this.f70091e.equals(cVar.f70091e) && this.f70092f == cVar.f70092f && this.f70093g == cVar.f70093g && this.f70094h.equals(cVar.f70094h);
    }

    public final int hashCode() {
        return this.f70094h.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f70093g, x0.c(this.f70092f, w.b(com.swiggy.gandalf.widgets.v2.h.b(this.f70090d, x0.c(this.f70089c, w.b(this.f70088a.hashCode() * 31, 31, this.b), 31), 31), 31, this.f70091e), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AddonOfferUi(id=", this.f70088a, ", title=", this.b, ", titleColor=");
        b.e(this.f70089c, this.f70090d, ", titleStyle=", ", description=", sbW);
        o6.y(sbW, this.f70091e, ", descriptionColor=", this.f70092f, ", descriptionStyle=");
        sbW.append(this.f70093g);
        sbW.append(", imageUrl=");
        sbW.append(this.f70094h);
        sbW.append(")");
        return sbW.toString();
    }
}
