package in.swiggy.koordinates.addressDefaulting.models;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f84793a;
    public final com.swiggy.app.core.deviceid.lib.info.j b;

    public h(in.swiggy.koordinates.core.e eVar, com.swiggy.app.core.deviceid.lib.info.j jVar) {
        this.f84793a = eVar;
        this.b = jVar;
    }

    public final in.swiggy.koordinates.core.e a() {
        return this.f84793a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f84793a.equals(hVar.f84793a) && this.b.equals(hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84793a.hashCode() * 31);
    }

    public final String toString() {
        return "SplashLatLng(latLng=" + this.f84793a + ", splashTriggerSource=" + this.b + ')';
    }
}
