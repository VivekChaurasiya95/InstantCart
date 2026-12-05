package coil.request;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13377a;
    public final String b;

    public p(Object obj, String str) {
        this.f13377a = obj;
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
        return Intrinsics.e(this.f13377a, pVar.f13377a) && Intrinsics.e(this.b, pVar.b);
    }

    public final int hashCode() {
        Object obj = this.f13377a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Entry(value=" + this.f13377a + ", memoryCacheKey=" + ((Object) this.b) + ')';
    }
}
