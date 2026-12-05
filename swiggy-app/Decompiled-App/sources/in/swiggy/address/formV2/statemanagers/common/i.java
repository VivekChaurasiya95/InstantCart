package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27984a;

    public i(boolean z) {
        this.f27984a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27984a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f27984a == ((i) obj).f27984a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27984a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("AddressLine2(isFocused=", ")", this.f27984a);
    }
}
