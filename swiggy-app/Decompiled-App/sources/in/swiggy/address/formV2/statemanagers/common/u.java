package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27995a;

    public u(String str) {
        str.getClass();
        this.f27995a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Intrinsics.e(this.f27995a, ((u) obj).f27995a);
    }

    public final int hashCode() {
        return this.f27995a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("SaveAddressAs(value=", this.f27995a, ")");
    }
}
