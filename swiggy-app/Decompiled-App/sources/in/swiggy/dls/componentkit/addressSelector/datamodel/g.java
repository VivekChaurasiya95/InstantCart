package in.swiggy.dls.componentkit.addressSelector.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f79959a;

    public g(e eVar) {
        this.f79959a = eVar;
    }

    public final e a() {
        return this.f79959a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f79959a.equals(((g) obj).f79959a);
    }

    public final int hashCode() {
        return this.f79959a.hashCode();
    }

    public final String toString() {
        return "Enabled(profileData=" + this.f79959a + ")";
    }
}
