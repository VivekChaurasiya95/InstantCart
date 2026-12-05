package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27990a;

    public p(String str) {
        str.getClass();
        this.f27990a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.e(this.f27990a, ((p) obj).f27990a);
    }

    public final int hashCode() {
        return this.f27990a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("AddressLine1(value=", this.f27990a, ")");
    }
}
