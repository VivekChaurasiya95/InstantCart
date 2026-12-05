package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends com.facebook.appevents.ml.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27997a;

    public x(String str) {
        this.f27997a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f27997a.equals(((x) obj).f27997a);
    }

    public final int hashCode() {
        return this.f27997a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Invalid(error=", this.f27997a, ")");
    }
}
