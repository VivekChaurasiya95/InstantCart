package in.swiggy.koordinates.compass.core.dataModels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f84864a;
    public final q b;

    public j(in.swiggy.koordinates.core.e eVar, q qVar) {
        eVar.getClass();
        this.f84864a = eVar;
        this.b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f84864a, jVar.f84864a) && this.b.equals(jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84864a.hashCode() * 31);
    }

    public final String toString() {
        return "Location(latLng=" + this.f84864a + ", source=" + this.b + ')';
    }
}
