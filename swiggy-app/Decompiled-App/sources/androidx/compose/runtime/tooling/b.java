package androidx.compose.runtime.tooling;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6804a;
    public final Integer b;

    public b(int i2, com.bumptech.glide.f fVar, Integer num) {
        this.f6804a = i2;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6804a == bVar.f6804a && Intrinsics.e(null, null) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f6804a) * 31) + 0) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f6804a + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.b + ')';
    }
}
