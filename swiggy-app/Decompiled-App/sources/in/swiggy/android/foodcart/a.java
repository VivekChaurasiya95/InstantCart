package in.swiggy.android.foodcart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51122a;
    public final String b;

    public a(String str, String str2) {
        this.f51122a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51122a, aVar.f51122a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f51122a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CartWebLaunchConfig(cartWebUrl=", this.f51122a, ", foodCartHeaders=", this.b, ")");
    }
}
