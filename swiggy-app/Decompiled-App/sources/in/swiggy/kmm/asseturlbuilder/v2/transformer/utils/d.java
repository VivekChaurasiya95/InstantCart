package in.swiggy.kmm.asseturlbuilder.v2.transformer.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84768a;
    public final IntRange b;

    public d(String str, IntRange intRange) {
        str.getClass();
        this.f84768a = str;
        this.b = intRange;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f84768a, dVar.f84768a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84768a.hashCode() * 31);
    }

    public final String toString() {
        return "BucketCandidate(key=" + this.f84768a + ", range=" + this.b + ")";
    }
}
