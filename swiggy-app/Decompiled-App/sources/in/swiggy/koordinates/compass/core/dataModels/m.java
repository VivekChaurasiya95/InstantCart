package in.swiggy.koordinates.compass.core.dataModels;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f84869a;

    public m(k kVar) {
        this.f84869a = kVar;
    }

    public final k a() {
        return this.f84869a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f84869a.equals(((m) obj).f84869a);
    }

    public final int hashCode() {
        return this.f84869a.hashCode();
    }

    public final String toString() {
        return "CustomPicked(info=" + this.f84869a + ')';
    }
}
