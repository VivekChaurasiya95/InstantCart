package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27985a;

    public j(boolean z) {
        this.f27985a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27985a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f27985a == ((j) obj).f27985a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27985a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Floor(isFocused=", ")", this.f27985a);
    }
}
