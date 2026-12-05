package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27992a;

    public r(String str) {
        str.getClass();
        this.f27992a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.e(this.f27992a, ((r) obj).f27992a);
    }

    public final int hashCode() {
        return this.f27992a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Floor(value=", this.f27992a, ")");
    }
}
