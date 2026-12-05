package in.swiggy.android.track.activities;

import in.swiggy.android.track.v4.repository.f;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66159a;
    public final f b;

    public a(String str, f fVar) {
        this.f66159a = str;
        this.b = fVar;
    }

    public final String a() {
        return this.f66159a;
    }

    public final f b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f66159a.equals(aVar.f66159a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66159a.hashCode() * 31);
    }

    public final String toString() {
        return "RestoredOrderState(orderId=" + this.f66159a + ", state=" + this.b + ")";
    }
}
