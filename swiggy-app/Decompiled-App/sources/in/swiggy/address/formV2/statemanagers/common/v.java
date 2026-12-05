package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27996a;

    public v(String str) {
        str.getClass();
        this.f27996a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.e(this.f27996a, ((v) obj).f27996a);
    }

    public final int hashCode() {
        return this.f27996a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("TextDirection(value=", this.f27996a, ")");
    }
}
