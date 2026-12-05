package in.swiggy.koordinates.addressDefaulting.models;

import androidx.compose.animation.core.v1;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f84789a;
    public final v1 b;

    public e(n nVar, v1 v1Var) {
        this.f84789a = nVar;
        this.b = v1Var;
    }

    public final v1 a() {
        return this.b;
    }

    public final n b() {
        return this.f84789a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f84789a.equals(eVar.f84789a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84789a.hashCode() * 31);
    }

    public final String toString() {
        return "GpsOffLatLng(lastKnownLocation=" + this.f84789a + ", halfCardTriggerSource=" + this.b + ')';
    }
}
