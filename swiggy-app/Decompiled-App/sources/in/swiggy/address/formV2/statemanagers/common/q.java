package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27991a;

    public q(String str) {
        str.getClass();
        this.f27991a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.e(this.f27991a, ((q) obj).f27991a);
    }

    public final int hashCode() {
        return this.f27991a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("AddressLine2(value=", this.f27991a, ")");
    }
}
