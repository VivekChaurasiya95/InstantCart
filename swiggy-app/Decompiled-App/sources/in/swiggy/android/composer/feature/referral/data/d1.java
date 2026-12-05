package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38187a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f38191f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return Intrinsics.e(this.f38187a, d1Var.f38187a) && Intrinsics.e(this.b, d1Var.b) && this.f38188c == d1Var.f38188c && this.f38189d.equals(d1Var.f38189d) && Intrinsics.e(this.f38190e, d1Var.f38190e) && Intrinsics.e(this.f38191f, d1Var.f38191f);
    }

    public final int hashCode() {
        String str = this.f38187a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f38188c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f38189d);
        String str3 = this.f38190e;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        Function0 function0 = this.f38191f;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f38187a;
        String str2 = this.b;
        int i2 = this.f38188c;
        String str3 = this.f38189d;
        String str4 = this.f38190e;
        Function0 function0 = this.f38191f;
        StringBuilder sbW = defpackage.w.w("SwiggyApiErrorDataModel(title=", str, ", description=", str2, ", drawable=");
        androidx.compose.ui.unit.a.x(sbW, i2, ", cause=", str3, ", btnText=");
        sbW.append(str4);
        sbW.append(", btnClickAction=");
        sbW.append(function0);
        sbW.append(")");
        return sbW.toString();
    }
}
