package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels;

import defpackage.w;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82501a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ButtonType f82502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f82506g;

    public b(String str, boolean z, ButtonType buttonType, String str2, String str3, boolean z2, k kVar) {
        str.getClass();
        buttonType.getClass();
        this.f82501a = str;
        this.b = z;
        this.f82502c = buttonType;
        this.f82503d = str2;
        this.f82504e = str3;
        this.f82505f = z2;
        this.f82506g = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82501a, bVar.f82501a) && this.b == bVar.b && this.f82502c == bVar.f82502c && Intrinsics.e(this.f82503d, bVar.f82503d) && Intrinsics.e(this.f82504e, bVar.f82504e) && this.f82505f == bVar.f82505f && Intrinsics.e(this.f82506g, bVar.f82506g);
    }

    public final int hashCode() {
        int iHashCode = (this.f82502c.hashCode() + w.c(this.f82501a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.f82503d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f82504e;
        int iC = w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 29791, this.f82505f);
        k kVar = this.f82506g;
        return iC + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("DealProceedDataModel(ctaText=", this.f82501a, ", isEnabled=", this.b, ", type=");
        sbR.append(this.f82502c);
        sbR.append(", ctaBackgroundColor=");
        sbR.append(this.f82503d);
        sbR.append(", ctaTextColor=");
        androidx.compose.ui.unit.a.A(sbR, this.f82504e, ", hasInfo=", this.f82505f, ", title=null, subTitle=null, nudge=");
        sbR.append(this.f82506g);
        sbR.append(")");
        return sbR.toString();
    }
}
