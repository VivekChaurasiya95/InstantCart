package in.swiggy.android.widget.compose.kit;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f69942a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f69943c;

    public q(m mVar, int i2, Map map) {
        map.getClass();
        this.f69942a = mVar;
        this.b = i2;
        this.f69943c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f69942a, qVar.f69942a) && this.b == qVar.b && Intrinsics.e(this.f69943c, qVar.f69943c);
    }

    public final int hashCode() {
        return this.f69943c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f69942a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridItemFactoryParams(gridEntityFactoryParams=");
        sb.append(this.f69942a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", extraAnalyticsData=");
        return androidx.appcompat.widget.a1.n(sb, this.f69943c, ")");
    }

    public /* synthetic */ q(m mVar, int i2) {
        this(mVar, i2, kotlin.collections.p0.c());
    }
}
