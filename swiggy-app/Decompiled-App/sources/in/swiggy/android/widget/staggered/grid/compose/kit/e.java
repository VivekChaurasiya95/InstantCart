package in.swiggy.android.widget.staggered.grid.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78697a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78699d;

    public e(float f2, float f3, float f4, float f5) {
        this.f78697a = f2;
        this.b = f3;
        this.f78698c = f4;
        this.f78699d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f78697a, eVar.f78697a) == 0 && Float.compare(this.b, eVar.b) == 0 && Float.compare(this.f78698c, eVar.f78698c) == 0 && Float.compare(this.f78699d, eVar.f78699d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78699d) + a1.c(this.f78698c, a1.c(this.b, Float.hashCode(this.f78697a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("StaggeredCornerRadiusDp(topLeft=", this.f78697a, ", topRight=", this.b, ", bottomRight="), this.f78698c, ", bottomLeft=", this.f78699d, ")");
    }
}
