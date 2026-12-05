package in.swiggy.android.widget.tooltip.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.unit.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f78922a;
    public final in.swiggy.android.widget.instamart.tooltip.compose.kit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f78925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f78927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f78928h;

    public e(a aVar, in.swiggy.android.widget.instamart.tooltip.compose.kit.d dVar, float f2, d dVar2) {
        long jC = i0.c(4278322700L);
        long jC2 = i0.c(3439329279L);
        this.f78922a = aVar;
        this.b = dVar;
        this.f78923c = jC;
        this.f78924d = 0.8f;
        this.f78925e = jC2;
        this.f78926f = f2;
        this.f78927g = 10000L;
        this.f78928h = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f78922a, eVar.f78922a) && Intrinsics.e(this.b, eVar.b) && a0.d(this.f78923c, eVar.f78923c) && Float.compare(this.f78924d, eVar.f78924d) == 0 && a0.d(this.f78925e, eVar.f78925e) && g.c(this.f78926f, eVar.f78926f) && this.f78927g == eVar.f78927g && Intrinsics.e(this.f78928h, eVar.f78928h);
    }

    public final int hashCode() {
        int iHashCode = this.f78922a.hashCode() * 31;
        in.swiggy.android.widget.instamart.tooltip.compose.kit.d dVar = this.b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        int i2 = a0.f7016l;
        u uVar = v.b;
        return this.f78928h.hashCode() + l.c(a1.c(this.f78926f, l.c(a1.c(this.f78924d, l.c(iHashCode2, 31, this.f78923c), 31), 31, this.f78925e), 31), 961, this.f78927g);
    }

    public final String toString() {
        String strJ = a0.j(this.f78923c);
        String strJ2 = a0.j(this.f78925e);
        String strD = g.d(this.f78926f);
        StringBuilder sb = new StringBuilder("TooltipUiState(anchor=");
        sb.append(this.f78922a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", overlayColor=");
        sb.append(strJ);
        sb.append(", overlayAlpha=");
        sb.append(this.f78924d);
        sb.append(", highlightGlowColor=");
        androidx.compose.ui.unit.a.z(sb, strJ2, ", highlightGlowRadius=", strD, ", autoDismissAfterMs=");
        sb.append(this.f78927g);
        sb.append(", tooltipHorizontalBoundsPx=null, pointerStyle=");
        sb.append(this.f78928h);
        sb.append(")");
        return sb.toString();
    }
}
