package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77685a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f77688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RigThumbnailChicletOfferType f77690g;

    public e1(String str, String str2, String str3, String str4, TextStyleV2 textStyleV2, boolean z, RigThumbnailChicletOfferType rigThumbnailChicletOfferType) {
        str.getClass();
        textStyleV2.getClass();
        rigThumbnailChicletOfferType.getClass();
        this.f77685a = str;
        this.b = str2;
        this.f77686c = str3;
        this.f77687d = str4;
        this.f77688e = textStyleV2;
        this.f77689f = z;
        this.f77690g = rigThumbnailChicletOfferType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return Intrinsics.e(this.f77685a, e1Var.f77685a) && Intrinsics.e(this.b, e1Var.b) && this.f77686c.equals(e1Var.f77686c) && Intrinsics.e(this.f77687d, e1Var.f77687d) && this.f77688e == e1Var.f77688e && this.f77689f == e1Var.f77689f && this.f77690g == e1Var.f77690g;
    }

    public final int hashCode() {
        int iHashCode = this.f77685a.hashCode() * 31;
        String str = this.b;
        int iB = defpackage.w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f77686c);
        String str2 = this.f77687d;
        return this.f77690g.hashCode() + defpackage.w.c(com.swiggy.gandalf.widgets.v2.h.b(this.f77688e, (iB + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.f77689f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigThumbnailChicletOfferUiModel(title=", this.f77685a, ", description=", this.b, ", overLine=");
        androidx.compose.ui.unit.a.z(sbW, this.f77686c, ", offerText=", this.f77687d, ", offerTextStyle=");
        sbW.append(this.f77688e);
        sbW.append(", usePocketHeroContainerBackground=");
        sbW.append(this.f77689f);
        sbW.append(", type=");
        sbW.append(this.f77690g);
        sbW.append(")");
        return sbW.toString();
    }
}
