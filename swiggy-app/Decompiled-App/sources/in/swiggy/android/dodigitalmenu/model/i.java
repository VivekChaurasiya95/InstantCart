package in.swiggy.android.dodigitalmenu.model;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f45979a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45980c;

    public i(float f2, float f3, float f4) {
        this.f45979a = f2;
        this.b = f3;
        this.f45980c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f45979a, iVar.f45979a) == 0 && Float.compare(this.b, iVar.b) == 0 && Float.compare(this.f45980c, iVar.f45980c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f45980c) + a1.c(this.b, Float.hashCode(this.f45979a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f45980c, ")", w.t("Initial(x=", this.f45979a, ", y=", this.b, ", progress="));
    }
}
