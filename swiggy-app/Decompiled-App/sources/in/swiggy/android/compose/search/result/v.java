package in.swiggy.android.compose.search.result;

import in.swiggy.android.commonapp.search.compose.result.r0;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f37168a;

    public v(r0 r0Var) {
        this.f37168a = r0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f37168a.equals(((v) obj).f37168a);
    }

    public final int hashCode() {
        return this.f37168a.f31690a.hashCode();
    }

    public final String toString() {
        return "Success(payload=" + this.f37168a + ")";
    }
}
