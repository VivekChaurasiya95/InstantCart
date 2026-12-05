package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27983a;

    public h(boolean z) {
        this.f27983a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27983a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f27983a == ((h) obj).f27983a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27983a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("AddressLine1(isFocused=", ")", this.f27983a);
    }
}
