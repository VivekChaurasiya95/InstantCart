package in.swiggy.dls.im.componentkit.items;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83802a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f83803c;

    public d0(String str, Integer num, HashMap map, int i2) {
        num = (i2 & 2) != 0 ? null : num;
        map = (i2 & 4) != 0 ? null : map;
        str.getClass();
        this.f83802a = str;
        this.b = num;
        this.f83803c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f83802a, d0Var.f83802a) && Intrinsics.e(this.b, d0Var.b) && Intrinsics.e(this.f83803c, d0Var.f83803c);
    }

    public final int hashCode() {
        int iHashCode = this.f83802a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        HashMap map = this.f83803c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = com.appsflyer.internal.k.m("ImageItem(id=", this.f83802a, ", backgroundColorRes=", ", metaData=", this.b);
        sbM.append(this.f83803c);
        sbM.append(")");
        return sbM.toString();
    }
}
