package coil3.request;

import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f13772a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f13772a.equals(((a) obj).f13772a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13772a.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.f13772a + ")";
    }
}
