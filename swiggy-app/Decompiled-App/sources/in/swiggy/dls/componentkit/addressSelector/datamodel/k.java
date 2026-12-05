package in.swiggy.dls.componentkit.addressSelector.datamodel;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79966a;
    public final Map b;

    public k(String str, Map map) {
        str.getClass();
        map.getClass();
        this.f79966a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f79966a, kVar.f79966a) && Intrinsics.e(this.b, kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f79966a.hashCode() * 31);
    }

    public final String toString() {
        return "DynamicLottieInfoDataHolder(key=" + this.f79966a + ", dynamicValue=" + this.b + ")";
    }
}
