package coil3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final i b = new i(in.swiggy.android.orderdetails.utils.b.k0(new LinkedHashMap()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13608a;

    public i(Map map) {
        this.f13608a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f13608a, ((i) obj).f13608a);
    }

    public final int hashCode() {
        return this.f13608a.hashCode();
    }

    public final String toString() {
        return "Extras(data=" + this.f13608a + ")";
    }
}
