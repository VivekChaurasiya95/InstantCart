package in.swiggy.android.instamart.pdp;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.e f54036a;

    public h(in.swiggy.android.tejas.commons.feature.e eVar) {
        eVar.getClass();
        this.f54036a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f54036a, ((h) obj).f54036a);
    }

    public final int hashCode() {
        return this.f54036a.hashCode();
    }

    public final String toString() {
        return "ShowMultiVariantHalfCard(data=" + this.f54036a + ")";
    }
}
