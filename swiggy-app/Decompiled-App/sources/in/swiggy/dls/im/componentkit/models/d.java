package in.swiggy.dls.im.componentkit.models;

import androidx.camera.camera2.internal.l;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CornerRadius f84214a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f84216d;

    public d(CornerRadius cornerRadius, e eVar, int i2, float f2) {
        this.f84214a = cornerRadius;
        this.b = eVar;
        this.f84215c = i2;
        this.f84216d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f84214a, dVar.f84214a) && Intrinsics.e(this.b, dVar.b) && this.f84215c == dVar.f84215c && Float.compare(this.f84216d, dVar.f84216d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f84216d) + l.b(this.f84215c, (this.b.hashCode() + (this.f84214a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "ContainerStyle(cornerRadius=" + this.f84214a + ", strokeStyle=" + this.b + ", backgroundColor=" + this.f84215c + ", elevation=" + this.f84216d + ")";
    }

    public /* synthetic */ d(CornerRadius cornerRadius, e eVar, int i2, int i3) {
        this(cornerRadius, eVar, (i3 & 4) != 0 ? 0 : i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
