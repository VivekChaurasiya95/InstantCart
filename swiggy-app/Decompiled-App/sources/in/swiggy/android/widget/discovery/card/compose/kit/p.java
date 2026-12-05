package in.swiggy.android.widget.discovery.card.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f70458a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70459c;

    public p(float f2, int i2, List list) {
        list.getClass();
        this.f70458a = list;
        this.b = i2;
        this.f70459c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f70458a, pVar.f70458a) && this.b == pVar.b && Float.compare(this.f70459c, pVar.f70459c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70459c) + androidx.camera.camera2.internal.l.b(this.b, this.f70458a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryGradientUiModel(colors=");
        sb.append(this.f70458a);
        sb.append(", angleDegrees=");
        sb.append(this.b);
        sb.append(", heightDp=");
        return androidx.activity.a.h(this.f70459c, ")", sb);
    }
}
