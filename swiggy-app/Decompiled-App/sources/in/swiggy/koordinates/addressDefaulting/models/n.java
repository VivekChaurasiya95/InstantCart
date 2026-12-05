package in.swiggy.koordinates.addressDefaulting.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f84808a;
    public final LastKnownLocationType b;

    public n(in.swiggy.koordinates.core.e eVar, LastKnownLocationType lastKnownLocationType) {
        eVar.getClass();
        lastKnownLocationType.getClass();
        this.f84808a = eVar;
        this.b = lastKnownLocationType;
    }

    public final in.swiggy.koordinates.core.e a() {
        return this.f84808a;
    }

    public final LastKnownLocationType b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f84808a, nVar.f84808a) && this.b == nVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84808a.hashCode() * 31);
    }

    public final String toString() {
        return "LatLng(latLng=" + this.f84808a + ", type=" + this.b + ')';
    }
}
