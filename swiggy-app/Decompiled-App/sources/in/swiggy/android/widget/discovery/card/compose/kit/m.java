package in.swiggy.android.widget.discovery.card.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f70446a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70448d;

    public m(float f2, float f3, float f4, float f5) {
        this.f70446a = f2;
        this.b = f3;
        this.f70447c = f4;
        this.f70448d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f70446a, mVar.f70446a) == 0 && Float.compare(this.b, mVar.b) == 0 && Float.compare(this.f70447c, mVar.f70447c) == 0 && Float.compare(this.f70448d, mVar.f70448d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70448d) + a1.c(this.f70447c, a1.c(this.b, Float.hashCode(this.f70446a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("DiscoveryCornerRadius(topStartDp=", this.f70446a, ", topEndDp=", this.b, ", bottomStartDp="), this.f70447c, ", bottomEndDp=", this.f70448d, ")");
    }
}
