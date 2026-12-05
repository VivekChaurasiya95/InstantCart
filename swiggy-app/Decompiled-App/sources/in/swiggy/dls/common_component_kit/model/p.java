package in.swiggy.dls.common_component_kit.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f79678a;
    public final String b;

    public p(List list, String str) {
        this.f79678a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f79678a, pVar.f79678a) && Intrinsics.e(this.b, pVar.b);
    }

    public final int hashCode() {
        List list = this.f79678a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "RoundedHexagonDataModel(linearGradient=" + this.f79678a + ", backgroundColor=" + this.b + ")";
    }
}
