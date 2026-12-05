package in.swiggy.android.widget.page.section.navigator.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76046a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76048d;

    public a(float f2, float f3, float f4, float f5) {
        this.f76046a = f2;
        this.b = f3;
        this.f76047c = f4;
        this.f76048d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f76046a, aVar.f76046a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f76047c, aVar.f76047c) == 0 && Float.compare(this.f76048d, aVar.f76048d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76048d) + a1.c(this.f76047c, a1.c(this.b, Float.hashCode(this.f76046a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("CornerRadiusDp(topLeft=", this.f76046a, ", topRight=", this.b, ", bottomRight="), this.f76047c, ", bottomLeft=", this.f76048d, ")");
    }
}
