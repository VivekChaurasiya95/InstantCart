package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f46164a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f46165c;

    public f(float f2, float f3, float f4) {
        this.f46164a = f2;
        this.b = f3;
        this.f46165c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f46164a, fVar.f46164a) == 0 && Float.compare(this.b, fVar.b) == 0 && Float.compare(this.f46165c, fVar.f46165c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f46165c) + a1.c(this.b, Float.hashCode(this.f46164a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f46165c, ")", w.t("FabDimensions(fabSizePx=", this.f46164a, ", fabRestingCenterX=", this.b, ", fabRestingCenterY="));
    }
}
