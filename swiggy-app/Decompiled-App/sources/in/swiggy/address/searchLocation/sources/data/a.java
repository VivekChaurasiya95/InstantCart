package in.swiggy.address.searchLocation.sources.data;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28559a = true;

    public a(int i2) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f28559a == ((a) obj).f28559a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + w.c(Boolean.hashCode(true) * 31, 31, this.f28559a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("AddressActions(isEditEnabled=true, isShareEnabled=", ", isDeleteEnabled=true)", this.f28559a);
    }
}
