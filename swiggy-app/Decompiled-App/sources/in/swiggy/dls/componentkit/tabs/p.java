package in.swiggy.dls.componentkit.tabs;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f82170a;

    public p(Integer num) {
        this.f82170a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.e(this.f82170a, ((p) obj).f82170a);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(true) * 31;
        Integer num = this.f82170a;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "TextWithMediaOptions(hideTextIfEmpty=true, borderWidth=" + this.f82170a + ")";
    }
}
