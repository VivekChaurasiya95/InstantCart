package androidx.compose.runtime.tooling;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6808a;
    public final Integer b;

    public i(int i2, Integer num) {
        this.f6808a = i2;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f6808a == iVar.f6808a && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f6808a) * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f6808a + ", dataOffset=" + this.b + ')';
    }
}
