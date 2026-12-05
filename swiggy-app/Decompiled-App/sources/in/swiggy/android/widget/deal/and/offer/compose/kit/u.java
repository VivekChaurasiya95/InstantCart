package in.swiggy.android.widget.deal.and.offer.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70158a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f70160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f70163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f70164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f70166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f70167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f70168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f70169m;

    public u(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, String str3, String str4, TextColor textColor2, TextStyleV2 textStyleV3, String str5, String str6, String str7, List list, String str8) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        list.getClass();
        this.f70158a = str;
        this.b = str2;
        this.f70159c = textColor;
        this.f70160d = textStyleV2;
        this.f70161e = str3;
        this.f70162f = str4;
        this.f70163g = textColor2;
        this.f70164h = textStyleV3;
        this.f70165i = str5;
        this.f70166j = str6;
        this.f70167k = str7;
        this.f70168l = list;
        this.f70169m = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f70158a, uVar.f70158a) && this.b.equals(uVar.b) && this.f70159c == uVar.f70159c && this.f70160d == uVar.f70160d && this.f70161e.equals(uVar.f70161e) && this.f70162f.equals(uVar.f70162f) && this.f70163g == uVar.f70163g && this.f70164h == uVar.f70164h && this.f70165i.equals(uVar.f70165i) && Intrinsics.e(this.f70166j, uVar.f70166j) && Intrinsics.e(this.f70167k, uVar.f70167k) && Intrinsics.e(this.f70168l, uVar.f70168l) && Intrinsics.e(this.f70169m, uVar.f70169m);
    }

    public final int hashCode() {
        int iB = w.b(com.swiggy.gandalf.widgets.v2.h.b(this.f70164h, x0.c(this.f70163g, w.b(w.b(com.swiggy.gandalf.widgets.v2.h.b(this.f70160d, x0.c(this.f70159c, w.b(this.f70158a.hashCode() * 31, 31, this.b), 31), 31), 31, this.f70161e), 31, this.f70162f), 31), 31), 31, this.f70165i);
        String str = this.f70166j;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70167k;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f70168l);
        String str3 = this.f70169m;
        return iD + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TabOfferUi(id=", this.f70158a, ", title=", this.b, ", titleColor=");
        b.e(this.f70159c, this.f70160d, ", titleStyle=", ", subtitle=", sbW);
        androidx.compose.ui.unit.a.z(sbW, this.f70161e, ", description=", this.f70162f, ", descriptionColor=");
        b.e(this.f70163g, this.f70164h, ", descriptionStyle=", ", imageUrl=", sbW);
        androidx.compose.ui.unit.a.z(sbW, this.f70165i, ", deeplink=", this.f70166j, ", ctaType=");
        androidx.activity.a.A(sbW, this.f70167k, ", callouts=", this.f70168l, ", themeBackgroundUrl=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f70169m, ")");
    }
}
