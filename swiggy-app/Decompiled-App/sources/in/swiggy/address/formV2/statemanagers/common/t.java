package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27994a;

    public t(String str) {
        str.getClass();
        this.f27994a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.e(this.f27994a, ((t) obj).f27994a);
    }

    public final int hashCode() {
        return this.f27994a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ReceiverPhone(value=", this.f27994a, ")");
    }
}
