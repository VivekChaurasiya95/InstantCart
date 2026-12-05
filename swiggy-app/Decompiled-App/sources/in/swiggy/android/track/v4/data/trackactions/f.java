package in.swiggy.android.track.v4.data.trackactions;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f66723a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66726e;

    public f(Integer num, String str, int i2, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f66723a = num;
        this.b = str;
        this.f66724c = i2;
        this.f66725d = str2;
        this.f66726e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66723a, fVar.f66723a) && Intrinsics.e(this.b, fVar.b) && this.f66724c == fVar.f66724c && Intrinsics.e(this.f66725d, fVar.f66725d) && Intrinsics.e(this.f66726e, fVar.f66726e);
    }

    public final int hashCode() {
        Integer num = this.f66723a;
        int iB = w.b(androidx.camera.camera2.internal.l.b(this.f66724c, w.b((num == null ? 0 : num.hashCode()) * 31, 31, this.b), 31), 31, this.f66725d);
        String str = this.f66726e;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderDetailsBillingItemUIState(vegIconRes=");
        sb.append(this.f66723a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", quantity=");
        androidx.compose.ui.unit.a.x(sb, this.f66724c, ", price=", this.f66725d, ", customisationText=");
        return androidx.camera.camera2.internal.l.v(sb, this.f66726e, ")");
    }
}
