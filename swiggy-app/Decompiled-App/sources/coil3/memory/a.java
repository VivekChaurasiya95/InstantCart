package coil3.memory;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13682a;
    public final Map b;

    public a(String str, Map map) {
        this.f13682a = str;
        this.b = in.swiggy.android.orderdetails.utils.b.k0(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f13682a, aVar.f13682a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13682a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f13682a + ", extras=" + this.b + ")";
    }
}
