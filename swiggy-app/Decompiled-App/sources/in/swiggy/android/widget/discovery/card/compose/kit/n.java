package in.swiggy.android.widget.discovery.card.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70449a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70453f;

    public n(float f2, long j2, String str, String str2, String str3, String str4) {
        this.f70449a = j2;
        this.b = f2;
        this.f70450c = str;
        this.f70451d = str2;
        this.f70452e = str3;
        this.f70453f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f70449a == nVar.f70449a && Float.compare(this.b, nVar.b) == 0 && this.f70450c.equals(nVar.f70450c) && this.f70451d.equals(nVar.f70451d) && this.f70452e.equals(nVar.f70452e) && this.f70453f.equals(nVar.f70453f);
    }

    public final int hashCode() {
        return this.f70453f.hashCode() + w.b(w.b(w.b(a1.c(this.b, Long.hashCode(this.f70449a) * 31, 31), 31, this.f70450c), 31, this.f70451d), 31, this.f70452e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryCountdownUiModel(endTimeEpochSeconds=");
        sb.append(this.f70449a);
        sb.append(", itemSpacingDp=");
        sb.append(this.b);
        androidx.compose.ui.unit.a.z(sb, ", dayLabel=", this.f70450c, ", hourLabel=", this.f70451d);
        androidx.compose.ui.unit.a.z(sb, ", minuteLabel=", this.f70452e, ", secondLabel=", this.f70453f);
        sb.append(")");
        return sb.toString();
    }
}
