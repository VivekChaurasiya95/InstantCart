package com.swiggy.android.dw.expression;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25452a;

    public o(boolean z) {
        this.f25452a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f25452a == ((o) obj).f25452a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25452a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("BooleanValue(value=", ")", this.f25452a);
    }
}
