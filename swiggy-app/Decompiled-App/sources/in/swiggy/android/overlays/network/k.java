package in.swiggy.android.overlays.network;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61435a;
    public final i b;

    public k(List list, i iVar) {
        list.getClass();
        this.f61435a = list;
        this.b = iVar;
    }

    public final List a() {
        return this.f61435a;
    }

    public final i b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f61435a, kVar.f61435a) && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.f61433a.hashCode() + (this.f61435a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackPollingRequest(orderDetails=" + this.f61435a + ", overlaySourceMeta=" + this.b + ")";
    }
}
