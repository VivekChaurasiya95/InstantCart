package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27988a;

    public m(boolean z) {
        this.f27988a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27988a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f27988a == ((m) obj).f27988a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27988a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SaveAddressAs(isFocused=", ")", this.f27988a);
    }
}
