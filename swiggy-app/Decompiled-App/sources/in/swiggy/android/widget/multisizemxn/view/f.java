package in.swiggy.android.widget.multisizemxn.view;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76010a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76012d;

    public f(float f2, float f3, float f4, float f5) {
        this.f76010a = f2;
        this.b = f3;
        this.f76011c = f4;
        this.f76012d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f76010a, fVar.f76010a) == 0 && Float.compare(this.b, fVar.b) == 0 && Float.compare(this.f76011c, fVar.f76011c) == 0 && Float.compare(this.f76012d, fVar.f76012d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76012d) + a1.c(this.f76011c, a1.c(this.b, Float.hashCode(this.f76010a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("StaggeredMediaItemDataModel(width=", this.f76010a, ", height=", this.b, ", top="), this.f76011c, ", left=", this.f76012d, ")");
    }
}
