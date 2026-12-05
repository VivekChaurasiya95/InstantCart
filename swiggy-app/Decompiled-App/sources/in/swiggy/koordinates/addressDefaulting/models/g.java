package in.swiggy.koordinates.addressDefaulting.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.a f84792a;
    public final com.swiggy.app.core.deviceid.lib.info.j b;

    public g(in.swiggy.koordinates.core.a aVar, com.swiggy.app.core.deviceid.lib.info.j jVar) {
        aVar.getClass();
        this.f84792a = aVar;
        this.b = jVar;
    }

    public final in.swiggy.koordinates.core.a a() {
        return this.f84792a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f84792a, gVar.f84792a) && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84792a.hashCode() * 31);
    }

    public final String toString() {
        return "SplashAddress(defaultedAddress=" + this.f84792a + ", splashTriggerSource=" + this.b + ')';
    }
}
