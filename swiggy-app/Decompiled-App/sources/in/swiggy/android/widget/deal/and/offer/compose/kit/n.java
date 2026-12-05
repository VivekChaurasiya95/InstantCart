package in.swiggy.android.widget.deal.and.offer.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70118a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f70120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f70122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f70123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70125i;

    public n(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, String str3, TextColor textColor2, TextStyleV2 textStyleV3, String str4, String str5) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        this.f70118a = str;
        this.b = str2;
        this.f70119c = textColor;
        this.f70120d = textStyleV2;
        this.f70121e = str3;
        this.f70122f = textColor2;
        this.f70123g = textStyleV3;
        this.f70124h = str4;
        this.f70125i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f70118a, nVar.f70118a) && this.b.equals(nVar.b) && this.f70119c == nVar.f70119c && this.f70120d == nVar.f70120d && this.f70121e.equals(nVar.f70121e) && this.f70122f == nVar.f70122f && this.f70123g == nVar.f70123g && this.f70124h.equals(nVar.f70124h) && Intrinsics.e(this.f70125i, nVar.f70125i);
    }

    public final int hashCode() {
        int iB = w.b(com.swiggy.gandalf.widgets.v2.h.b(this.f70123g, x0.c(this.f70122f, w.b(com.swiggy.gandalf.widgets.v2.h.b(this.f70120d, x0.c(this.f70119c, w.b(this.f70118a.hashCode() * 31, 31, this.b), 31), 31), 31, this.f70121e), 31), 31), 31, this.f70124h);
        String str = this.f70125i;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("DineCashUi(id=", this.f70118a, ", title=", this.b, ", titleColor=");
        b.e(this.f70119c, this.f70120d, ", titleStyle=", ", description=", sbW);
        o6.y(sbW, this.f70121e, ", descriptionColor=", this.f70122f, ", descriptionStyle=");
        sbW.append(this.f70123g);
        sbW.append(", iconUrl=");
        sbW.append(this.f70124h);
        sbW.append(", backgroundImageUrl=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f70125i, ")");
    }
}
