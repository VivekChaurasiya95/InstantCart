package in.swiggy.android.dls.tilt.model;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45259a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f45261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f45262e;

    public a(List list, float f2, float f3, float f4, float f5) {
        list.getClass();
        this.f45259a = list;
        this.b = f2;
        this.f45260c = f3;
        this.f45261d = f4;
        this.f45262e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f45259a, aVar.f45259a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f45260c, aVar.f45260c) == 0 && Float.compare(this.f45261d, aVar.f45261d) == 0 && Float.compare(this.f45262e, aVar.f45262e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f45262e) + a1.c(this.f45261d, a1.c(this.f45260c, a1.c(this.b, this.f45259a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HolographicEffect(colors=");
        sb.append(this.f45259a);
        sb.append(", glareIntensity=");
        sb.append(this.b);
        sb.append(", glareWidth=");
        com.google.android.gms.internal.ads.a.x(sb, this.f45260c, ", angle=", this.f45261d, ", speed=");
        return androidx.activity.a.h(this.f45262e, ")", sb);
    }
}
