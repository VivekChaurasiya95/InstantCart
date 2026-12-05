package in.swiggy.android.swiggylynx.ui.fragment.eventhandler;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f65966a;

    public d(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        this.f65966a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f65966a, ((d) obj).f65966a);
    }

    public final int hashCode() {
        return this.f65966a.hashCode();
    }

    public final String toString() {
        return "LocationChanged(location=" + this.f65966a + ")";
    }
}
