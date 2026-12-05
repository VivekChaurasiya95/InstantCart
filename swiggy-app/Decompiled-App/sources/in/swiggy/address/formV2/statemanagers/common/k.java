package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27986a;

    public k(boolean z) {
        this.f27986a = z;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.o
    public final boolean a() {
        return this.f27986a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f27986a == ((k) obj).f27986a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27986a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ReceiverName(isFocused=", ")", this.f27986a);
    }
}
