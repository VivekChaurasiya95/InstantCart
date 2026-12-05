package in.swiggy.address.formV2.statemanagers.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27993a;

    public s(String str) {
        str.getClass();
        this.f27993a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Intrinsics.e(this.f27993a, ((s) obj).f27993a);
    }

    public final int hashCode() {
        return this.f27993a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ReceiverName(value=", this.f27993a, ")");
    }
}
