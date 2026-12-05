package in.swiggy.android.contextualtriggerkit.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f39076a;
    public final boolean b;

    public d(a aVar, boolean z) {
        this.f39076a = aVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f39076a, dVar.f39076a) && this.b == dVar.b;
    }

    public final int hashCode() {
        a aVar = this.f39076a;
        return Boolean.hashCode(this.b) + ((aVar == null ? 0 : aVar.hashCode()) * 31);
    }

    public final String toString() {
        return "ShowContextualTriggerWithData(contextualTriggerData=" + this.f39076a + ", moveDirectlyToCollapsedState=" + this.b + ")";
    }
}
