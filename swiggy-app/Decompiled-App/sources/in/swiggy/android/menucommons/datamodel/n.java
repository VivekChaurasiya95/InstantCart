package in.swiggy.android.menucommons.datamodel;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f56081a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56082c;

    public n(String str, String str2, ArrayList arrayList) {
        arrayList.getClass();
        this.f56081a = arrayList;
        this.b = str;
        this.f56082c = str2;
    }

    public final ArrayList a() {
        return this.f56081a;
    }

    public final String b() {
        return this.f56082c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f56081a, nVar.f56081a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f56082c, nVar.f56082c);
    }

    public final int hashCode() {
        int iHashCode = this.f56081a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f56082c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchBadgeInfoHalfCard(badges=");
        sb.append(this.f56081a);
        sb.append(", restaurantId=");
        sb.append(this.b);
        sb.append(", requestId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f56082c, ")");
    }
}
