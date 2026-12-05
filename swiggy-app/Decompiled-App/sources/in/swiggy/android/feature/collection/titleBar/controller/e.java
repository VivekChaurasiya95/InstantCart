package in.swiggy.android.feature.collection.titleBar.controller;

import in.swiggy.android.dls.titleBar.state.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f48224a;

    public e(t tVar) {
        tVar.getClass();
        this.f48224a = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f48224a, ((e) obj).f48224a);
    }

    public final int hashCode() {
        return this.f48224a.hashCode();
    }

    public final String toString() {
        return "StateChanged(state=" + this.f48224a + ")";
    }
}
