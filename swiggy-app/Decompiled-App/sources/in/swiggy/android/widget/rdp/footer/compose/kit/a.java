package in.swiggy.android.widget.rdp.footer.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76693a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f76696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f76698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f76701j;

    public a(String str, String str2, String str3, String str4, boolean z, String str5, String str6, boolean z2, String str7, String str8) {
        str4.getClass();
        this.f76693a = str;
        this.b = str2;
        this.f76694c = str3;
        this.f76695d = str4;
        this.f76696e = z;
        this.f76697f = str5;
        this.f76698g = str6;
        this.f76699h = z2;
        this.f76700i = str7;
        this.f76701j = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76693a.equals(aVar.f76693a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f76694c, aVar.f76694c) && Intrinsics.e(this.f76695d, aVar.f76695d) && this.f76696e == aVar.f76696e && this.f76697f.equals(aVar.f76697f) && this.f76698g.equals(aVar.f76698g) && this.f76699h == aVar.f76699h && Intrinsics.e(this.f76700i, aVar.f76700i) && Intrinsics.e(this.f76701j, aVar.f76701j);
    }

    public final int hashCode() {
        int iHashCode = this.f76693a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f76694c;
        int iC = w.c(w.b(w.b(w.c(w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f76695d), 31, this.f76696e), 31, this.f76697f), 31, this.f76698g), 31, this.f76699h);
        String str3 = this.f76700i;
        int iHashCode3 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f76701j;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FooterCtaUi(label=", this.f76693a, ", subLabel=", this.b, ", strikeThroughSubLabelPrefix=");
        androidx.compose.ui.unit.a.z(sbW, this.f76694c, ", buttonTypeRaw=", this.f76695d, ", enabled=");
        androidx.compose.ui.unit.a.B(sbW, this.f76696e, ", iconUrl=", this.f76697f, ", lottieUrl=");
        androidx.compose.ui.unit.a.A(sbW, this.f76698g, ", lottieVisible=", this.f76699h, ", ctaLink=");
        return l.w(sbW, this.f76700i, ", disabledTooltip=", this.f76701j, ")");
    }
}
