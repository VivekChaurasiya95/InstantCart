package in.swiggy.android.widget.staggered.grid.compose;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.staggered.grid.compose.kit.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f78668a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78671e;

    public a(l lVar, float f2, float f3, float f4, float f5) {
        this.f78668a = lVar;
        this.b = f2;
        this.f78669c = f3;
        this.f78670d = f4;
        this.f78671e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f78668a.equals(aVar.f78668a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f78669c, aVar.f78669c) == 0 && Float.compare(this.f78670d, aVar.f78670d) == 0 && Float.compare(this.f78671e, aVar.f78671e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78671e) + a1.c(this.f78670d, a1.c(this.f78669c, a1.c(this.b, this.f78668a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlacedTile(tile=");
        sb.append(this.f78668a);
        sb.append(", leftDp=");
        sb.append(this.b);
        sb.append(", topDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78669c, ", widthDp=", this.f78670d, ", heightDp=");
        return androidx.activity.a.h(this.f78671e, ")", sb);
    }
}
