package androidx.work.impl.model;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12621a;
    public final Long b;

    public d(String str, Long l2) {
        this.f12621a = str;
        this.b = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f12621a.equals(dVar.f12621a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12621a.hashCode() * 31);
    }

    public final String toString() {
        return "Preference(key=" + this.f12621a + ", value=" + this.b + ')';
    }
}
