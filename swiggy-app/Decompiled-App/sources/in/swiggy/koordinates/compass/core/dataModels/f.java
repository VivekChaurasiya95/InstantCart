package in.swiggy.koordinates.compass.core.dataModels;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f84861a;

    public f(a aVar) {
        this.f84861a = aVar;
    }

    public final a a() {
        return this.f84861a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f84861a.equals(((f) obj).f84861a);
    }

    public final int hashCode() {
        return this.f84861a.hashCode();
    }

    public final String toString() {
        return "Result(gpsLocation=" + this.f84861a + ')';
    }
}
