package in.swiggy.android.foodcart;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f51134a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f51137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f51138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f51139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f51140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f51141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f51142j;

    public /* synthetic */ f(boolean z, String str, String str2, String str3, Integer num, Integer num2, int i2) {
        this(z, str, str2, str3, (i2 & 16) != 0 ? null : "", false, null, null, (i2 & 256) != 0 ? null : num, (i2 & 512) != 0 ? null : num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f51134a == fVar.f51134a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f51135c, fVar.f51135c) && Intrinsics.e(this.f51136d, fVar.f51136d) && Intrinsics.e(this.f51137e, fVar.f51137e) && this.f51138f == fVar.f51138f && Intrinsics.e(this.f51139g, fVar.f51139g) && Intrinsics.e(this.f51140h, fVar.f51140h) && Intrinsics.e(this.f51141i, fVar.f51141i) && Intrinsics.e(this.f51142j, fVar.f51142j);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f51134a) * 31;
        String str = this.b;
        int iB = w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f51135c), 31, this.f51136d);
        String str2 = this.f51137e;
        int iC = w.c((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f51138f);
        String str3 = this.f51139g;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f51140h;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f51141i;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f51142j;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("LynxDefaultHeadersModel(isFromBottomBar=", ", selectedAddressId=", this.b, this.f51134a, ", cartSource=");
        androidx.compose.ui.unit.a.z(sbH, this.f51135c, ", cartEntry=", this.f51136d, ", orderId=");
        androidx.compose.ui.unit.a.A(sbH, this.f51137e, ", isR1FA=", this.f51138f, ", backAction=");
        androidx.compose.ui.unit.a.z(sbH, this.f51139g, ", backActionScreenName=", this.f51140h, ", statusBarHeight=");
        sbH.append(this.f51141i);
        sbH.append(", bottomBarHeight=");
        sbH.append(this.f51142j);
        sbH.append(")");
        return sbH.toString();
    }

    public f(boolean z, String str, String str2, String str3, String str4, boolean z2, String str5, String str6, Integer num, Integer num2) {
        this.f51134a = z;
        this.b = str;
        this.f51135c = str2;
        this.f51136d = str3;
        this.f51137e = str4;
        this.f51138f = z2;
        this.f51139g = str5;
        this.f51140h = str6;
        this.f51141i = num;
        this.f51142j = num2;
    }
}
