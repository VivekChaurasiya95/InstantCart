package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52390a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52391c;

    public m(String str, String str2, String str3) {
        str.getClass();
        this.f52390a = str;
        this.b = str2;
        this.f52391c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f52390a, mVar.f52390a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f52391c, mVar.f52391c);
    }

    public final int hashCode() {
        int iHashCode = this.f52390a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f52391c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("ToastMessage(message=", this.f52390a, ", screenName=", this.b, ", itemId="), this.f52391c, ")");
    }
}
