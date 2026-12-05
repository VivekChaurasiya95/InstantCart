package in.swiggy.android.mediabucketizer.datastructure;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55626a;
    public final IntRange b;

    public a(String str, IntRange intRange) {
        str.getClass();
        this.f55626a = str;
        this.b = intRange;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f55626a, aVar.f55626a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f55626a.hashCode() * 31);
    }

    public final String toString() {
        return "BucketCandidate(key=" + this.f55626a + ", range=" + this.b + ")";
    }
}
