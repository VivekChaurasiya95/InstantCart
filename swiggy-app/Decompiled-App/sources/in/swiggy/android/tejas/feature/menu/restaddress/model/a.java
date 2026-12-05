package in.swiggy.android.tejas.feature.menu.restaddress.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String area;
    private final String completeAddress;
    private final String name;

    public a(String str, String str2, String str3) {
        this.name = str;
        this.area = str2;
        this.completeAddress = str3;
    }

    public final String a() {
        return this.area;
    }

    public final String b() {
        return this.completeAddress;
    }

    public final String c() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.name, aVar.name) && Intrinsics.e(this.area, aVar.area) && Intrinsics.e(this.completeAddress, aVar.completeAddress);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.area;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.completeAddress;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.area;
        return l.v(w.w("RestaurantAddress(name=", str, ", area=", str2, ", completeAddress="), this.completeAddress, ")");
    }

    public a() {
        this(null, null, null);
    }
}
