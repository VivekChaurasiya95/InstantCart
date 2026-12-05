package in.swiggy.android.ondevicellm.food;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61120a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f61122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f61124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61125g;

    public b(String str, Boolean bool, int i2, long j2, String str2, List list, String str3) {
        str.getClass();
        list.getClass();
        this.f61120a = str;
        this.b = bool;
        this.f61121c = i2;
        this.f61122d = j2;
        this.f61123e = str2;
        this.f61124f = list;
        this.f61125g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f61120a, bVar.f61120a) && Intrinsics.e(this.b, bVar.b) && this.f61121c == bVar.f61121c && this.f61122d == bVar.f61122d && Intrinsics.e(this.f61123e, bVar.f61123e) && Intrinsics.e(this.f61124f, bVar.f61124f) && Intrinsics.e(this.f61125g, bVar.f61125g);
    }

    public final int hashCode() {
        int iHashCode = this.f61120a.hashCode() * 31;
        Boolean bool = this.b;
        int iC = l.c(l.b(this.f61121c, (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31, 31), 31, this.f61122d);
        String str = this.f61123e;
        int iD = l.d((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f61124f);
        String str2 = this.f61125g;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FoodOrderLine(dishName=");
        sb.append(this.f61120a);
        sb.append(", isVeg=");
        sb.append(this.b);
        sb.append(", quantity=");
        sb.append(this.f61121c);
        sb.append(", orderTimeSeconds=");
        sb.append(this.f61122d);
        sb.append(", restaurantName=");
        sb.append(this.f61123e);
        sb.append(", cuisineTags=");
        sb.append(this.f61124f);
        return w.p(sb, ", orderId=", this.f61125g, ")");
    }
}
