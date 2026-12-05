package in.swiggy.android.instamart.utils;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f54187a;
    public final InstamartCacheMissReason b;

    public c(boolean z, InstamartCacheMissReason instamartCacheMissReason) {
        instamartCacheMissReason.getClass();
        this.f54187a = z;
        this.b = instamartCacheMissReason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f54187a == cVar.f54187a && this.b == cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f54187a) * 31);
    }

    public final String toString() {
        return "InstamartCacheValidationResult(isValid=" + this.f54187a + ", reason=" + this.b + ")";
    }
}
