package in.swiggy.dls.componentkit.overlay;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f81474a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f81475c;

    public f(q qVar) {
        Map mapC = p0.c();
        this.f81474a = qVar;
        this.b = 121;
        this.f81475c = mapC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f81474a, fVar.f81474a) && this.b == fVar.b && Intrinsics.e(this.f81475c, fVar.f81475c);
    }

    public final int hashCode() {
        return this.f81475c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f81474a.hashCode() * 961, 31);
    }

    public final String toString() {
        int i2 = this.b;
        Map map = this.f81475c;
        StringBuilder sb = new StringBuilder("OverlayDataModel(type=");
        sb.append(this.f81474a);
        sb.append(", freebieAnimationInfo=null, imageCardWidth=");
        sb.append(i2);
        sb.append(", xpMetaData=");
        return a1.n(sb, map, ")");
    }
}
