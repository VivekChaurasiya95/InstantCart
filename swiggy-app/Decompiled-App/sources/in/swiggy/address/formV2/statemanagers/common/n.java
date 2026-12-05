package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27989a;

    public n(boolean z) {
        this.f27989a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27989a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f27989a == ((n) obj).f27989a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27989a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("TextDirection(isFocused=", ")", this.f27989a);
    }
}
