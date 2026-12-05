package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class u extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57688a;
    public final boolean b;

    public u(boolean z, boolean z2) {
        this.f57688a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f57688a == uVar.f57688a && this.b == uVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f57688a) * 31);
    }

    public final String toString() {
        return "LaunchForceOptionalUpdateActivity(forceUpdate=" + this.f57688a + ", followUx4Flow=" + this.b + ")";
    }
}
