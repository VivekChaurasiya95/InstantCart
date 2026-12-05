package in.swiggy.android.widget.background.layout.compose.factory;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69008a;
    public final List b;

    public h(boolean z, List list) {
        list.getClass();
        this.f69008a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69008a == hVar.f69008a && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f69008a) * 31);
    }

    public final String toString() {
        return "BackgroundLayoutPreloadResult(succeeded=" + this.f69008a + ", failedAssets=" + this.b + ")";
    }
}
