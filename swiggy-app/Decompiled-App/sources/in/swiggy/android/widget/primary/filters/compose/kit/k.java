package in.swiggy.android.widget.primary.filters.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76386a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76388d;

    public k(float f2, float f3, float f4, float f5) {
        this.f76386a = f2;
        this.b = f3;
        this.f76387c = f4;
        this.f76388d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f76386a, kVar.f76386a) == 0 && Float.compare(this.b, kVar.b) == 0 && Float.compare(this.f76387c, kVar.f76387c) == 0 && Float.compare(this.f76388d, kVar.f76388d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76388d) + a1.c(this.f76387c, a1.c(this.b, Float.hashCode(this.f76386a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("PrimaryFiltersPadding(leftDp=", this.f76386a, ", topDp=", this.b, ", rightDp="), this.f76387c, ", bottomDp=", this.f76388d, ")");
    }
}
