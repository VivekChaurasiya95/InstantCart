package in.swiggy.android.feature.collection.titleBar.models;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f48232a;

    public c(a aVar) {
        this.f48232a = aVar;
    }

    @Override // in.swiggy.android.feature.collection.titleBar.models.e
    public final a a() {
        return this.f48232a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f48232a.equals(((c) obj).f48232a);
    }

    public final int hashCode() {
        return this.f48232a.hashCode();
    }

    public final String toString() {
        return "Loading(config=" + this.f48232a + ")";
    }
}
