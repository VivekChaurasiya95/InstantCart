package in.swiggy.android.widget.stackedDiscovery.models;

import in.swiggy.dls.im.componentkit.items.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f78592a = new f();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f78592a, ((a) obj).f78592a);
    }

    public final int hashCode() {
        return this.f78592a.hashCode();
    }

    public final String toString() {
        return "StackedDiscoveryConfig(alternateTopBgAssets=" + this.f78592a + ")";
    }
}
