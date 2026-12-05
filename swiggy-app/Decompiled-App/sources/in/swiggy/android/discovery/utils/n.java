package in.swiggy.android.discovery.utils;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43216a;
    public final String b;

    public n(String str, String str2) {
        this.f43216a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f43216a.equals(nVar.f43216a) && this.b.equals(nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43216a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("StageKey(screenName=", this.f43216a, ", stage=", this.b, ")");
    }
}
