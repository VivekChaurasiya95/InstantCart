package in.swiggy.dls.componentkit.segmentchip;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82038a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f82040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f82042f;

    public a(String str, String str2, TextColor textColor, TextColor textColor2, String str3, String str4) {
        textColor.getClass();
        textColor2.getClass();
        this.f82038a = str;
        this.b = str2;
        this.f82039c = textColor;
        this.f82040d = textColor2;
        this.f82041e = str3;
        this.f82042f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82038a, aVar.f82038a) && Intrinsics.e(this.b, aVar.b) && this.f82039c == aVar.f82039c && this.f82040d == aVar.f82040d && Intrinsics.e(this.f82041e, aVar.f82041e) && Intrinsics.e(this.f82042f, aVar.f82042f);
    }

    public final int hashCode() {
        String str = this.f82038a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = x0.c(this.f82040d, x0.c(this.f82039c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.f82041e;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82042f;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SegmentChipColorDataModel(selectedBgColor=", this.f82038a, ", unselectedBgColor=", this.b, ", selectedTextColor=");
        x0.B(sbW, this.f82039c, ", unselectedTextColor=", this.f82040d, ", selectedBorderColor=");
        return l.w(sbW, this.f82041e, ", unselectedBorderColor=", this.f82042f, ")");
    }
}
