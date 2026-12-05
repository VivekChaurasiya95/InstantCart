package in.swiggy.android.widget.page.section.navigator.compose.kit;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76052a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f76054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f76055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f76056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f76057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f76058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f76059i;

    public c(String str, String str2, String str3, TextColor textColor, TextColor textColor2, TextColor textColor3, TextColor textColor4, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textColor4.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f76052a = str;
        this.b = str2;
        this.f76053c = str3;
        this.f76054d = textColor;
        this.f76055e = textColor2;
        this.f76056f = textColor3;
        this.f76057g = textColor4;
        this.f76058h = textStyleV2;
        this.f76059i = textStyleV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f76052a, cVar.f76052a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f76053c, cVar.f76053c) && this.f76054d == cVar.f76054d && this.f76055e == cVar.f76055e && this.f76056f == cVar.f76056f && this.f76057g == cVar.f76057g && this.f76058h == cVar.f76058h && this.f76059i == cVar.f76059i;
    }

    public final int hashCode() {
        int iB = w.b(this.f76052a.hashCode() * 31, 31, this.b);
        String str = this.f76053c;
        return this.f76059i.hashCode() + h.b(this.f76058h, x0.c(this.f76057g, x0.c(this.f76056f, x0.c(this.f76055e, x0.c(this.f76054d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NavTabUi(id=", this.f76052a, ", title=", this.b, ", ctaLink=");
        o6.y(sbW, this.f76053c, ", selectedBgColor=", this.f76054d, ", unselectedBgColor=");
        x0.B(sbW, this.f76055e, ", selectedTextColor=", this.f76056f, ", unselectedTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f76057g, this.f76058h, ", selectedTextStyle=", ", unselectedTextStyle=", sbW);
        sbW.append(this.f76059i);
        sbW.append(")");
        return sbW.toString();
    }
}
