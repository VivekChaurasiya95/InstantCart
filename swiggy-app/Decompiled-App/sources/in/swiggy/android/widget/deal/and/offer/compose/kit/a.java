package in.swiggy.android.widget.deal.and.offer.compose.kit;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f70085a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f70087d;

    public a(ArrayList arrayList, o oVar, long j2, long j3) {
        this.f70085a = arrayList;
        this.b = oVar;
        this.f70086c = j2;
        this.f70087d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f70085a.equals(aVar.f70085a) && Intrinsics.e(this.b, aVar.b) && this.f70086c == aVar.f70086c && this.f70087d == aVar.f70087d;
    }

    public final int hashCode() {
        int iHashCode = this.f70085a.hashCode() * 31;
        o oVar = this.b;
        return Long.hashCode(this.f70087d) + androidx.camera.camera2.internal.l.c((iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31, 31, this.f70086c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddonCarouselUi(offers=");
        sb.append(this.f70085a);
        sb.append(", dotIndicator=");
        sb.append(this.b);
        sb.append(", autoScrollIntervalMs=");
        sb.append(this.f70086c);
        return androidx.compose.ui.unit.a.k(this.f70087d, ", autoScrollResetMs=", ")", sb);
    }
}
