package in.swiggy.android.perfkit.perfprofiling.battery;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61967a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61968c;

    public a(float f2, boolean z, boolean z2) {
        this.f61967a = z;
        this.b = f2;
        this.f61968c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61967a == aVar.f61967a && Float.compare(this.b, aVar.b) == 0 && this.f61968c == aVar.f61968c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61968c) + a1.c(this.b, Boolean.hashCode(this.f61967a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryMetrics(isCharging=");
        sb.append(this.f61967a);
        sb.append(", batteryPercentage=");
        sb.append(this.b);
        sb.append(", isBatterySaver=");
        return w.q(sb, this.f61968c, ")");
    }
}
