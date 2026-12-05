package in.swiggy.android.widget.staggered.grid.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78715a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f78716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f78717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StaggeredScaleType f78720g;

    public i(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, String str3, String str4, StaggeredScaleType staggeredScaleType) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        staggeredScaleType.getClass();
        this.f78715a = str;
        this.b = str2;
        this.f78716c = textColor;
        this.f78717d = textStyleV2;
        this.f78718e = str3;
        this.f78719f = str4;
        this.f78720g = staggeredScaleType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f78715a, iVar.f78715a) && Intrinsics.e(this.b, iVar.b) && this.f78716c == iVar.f78716c && this.f78717d == iVar.f78717d && Intrinsics.e(this.f78718e, iVar.f78718e) && Intrinsics.e(this.f78719f, iVar.f78719f) && this.f78720g == iVar.f78720g;
    }

    public final int hashCode() {
        int iHashCode = this.f78715a.hashCode() * 31;
        String str = this.b;
        int iB = com.swiggy.gandalf.widgets.v2.h.b(this.f78717d, x0.c(this.f78716c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f78718e;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f78719f;
        return this.f78720g.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Image(imageId=", this.f78715a, ", overlayText=", this.b, ", overlayTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f78716c, this.f78717d, ", overlayTextStyle=", ", overlayBackgroundColorHex=", sbW);
        androidx.compose.ui.unit.a.z(sbW, this.f78718e, ", overlayIconUrl=", this.f78719f, ", scaleType=");
        sbW.append(this.f78720g);
        sbW.append(")");
        return sbW.toString();
    }
}
