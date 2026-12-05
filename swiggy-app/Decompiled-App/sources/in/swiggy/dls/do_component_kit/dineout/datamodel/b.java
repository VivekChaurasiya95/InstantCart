package in.swiggy.dls.do_component_kit.dineout.datamodel;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82696a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f82698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f82699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f82700f;

    public b(String str, String str2, TextColor textColor, TextColor textColor2, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3) {
        textColor.getClass();
        textColor2.getClass();
        this.f82696a = str;
        this.b = str2;
        this.f82697c = textColor;
        this.f82698d = textColor2;
        this.f82699e = textStyleV2;
        this.f82700f = textStyleV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82696a, bVar.f82696a) && Intrinsics.e(this.b, bVar.b) && this.f82697c == bVar.f82697c && this.f82698d == bVar.f82698d && this.f82699e == bVar.f82699e && this.f82700f == bVar.f82700f;
    }

    public final int hashCode() {
        String str = this.f82696a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = x0.c(this.f82698d, x0.c(this.f82697c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        TextStyleV2 textStyleV2 = this.f82699e;
        int iHashCode2 = (iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f82700f;
        return iHashCode2 + (textStyleV3 != null ? textStyleV3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("EdpTextInfo(title=", this.f82696a, ", subtitle=", this.b, ", titleColor=");
        x0.B(sbW, this.f82697c, ", subtitleColor=", this.f82698d, ", titleTextStyle=");
        sbW.append(this.f82699e);
        sbW.append(", subtitleTextStyle=");
        sbW.append(this.f82700f);
        sbW.append(")");
        return sbW.toString();
    }
}
