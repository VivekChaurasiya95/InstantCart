package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27987a;

    public l(boolean z) {
        this.f27987a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27987a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f27987a == ((l) obj).f27987a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27987a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ReceiverPhone(isFocused=", ")", this.f27987a);
    }
}
