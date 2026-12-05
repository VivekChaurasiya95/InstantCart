package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82380a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f82383e;

    public /* synthetic */ a(String str, String str2, String str3, String str4, int i2) {
        this((i2 & 1) != 0 ? null : str, str2, (i2 & 4) != 0 ? null : str3, str4, (i) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82380a, aVar.f82380a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f82381c, aVar.f82381c) && Intrinsics.e(this.f82382d, aVar.f82382d) && Intrinsics.e(this.f82383e, aVar.f82383e);
    }

    public final int hashCode() {
        String str = this.f82380a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82381c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82382d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        i iVar = this.f82383e;
        return iHashCode4 + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BackgroundDetails(image=", this.f82380a, ", color=", this.b, ", lottie=");
        androidx.compose.ui.unit.a.z(sbW, this.f82381c, ", backgroundColor=", this.f82382d, ", gradient=");
        sbW.append(this.f82383e);
        sbW.append(")");
        return sbW.toString();
    }

    public a(String str, String str2, String str3, String str4, i iVar) {
        this.f82380a = str;
        this.b = str2;
        this.f82381c = str3;
        this.f82382d = str4;
        this.f82383e = iVar;
    }
}
