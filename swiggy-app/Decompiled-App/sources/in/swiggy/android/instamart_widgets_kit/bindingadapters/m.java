package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f55012a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f55013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f55014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f55015e;

    public m(float f2, float f3, float f4, float f5, float f6) {
        this.f55012a = f2;
        this.b = f3;
        this.f55013c = f4;
        this.f55014d = f5;
        this.f55015e = f6;
    }

    public final Pair a(float f2) {
        float f3 = this.f55015e;
        float f4 = f3 / 2.0f;
        float f5 = this.f55013c;
        float f6 = this.f55012a - (f5 * f4);
        float f7 = this.f55014d;
        float f8 = f2 / 100.0f;
        return new Pair(Float.valueOf((f5 * f3 * f8) + f6), Float.valueOf((f7 * f3 * f8) + (this.b - (f4 * f7))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f55012a, mVar.f55012a) == 0 && Float.compare(this.b, mVar.b) == 0 && Float.compare(this.f55013c, mVar.f55013c) == 0 && Float.compare(this.f55014d, mVar.f55014d) == 0 && Float.compare(this.f55015e, mVar.f55015e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f55015e) + a1.c(this.f55014d, a1.c(this.f55013c, a1.c(this.b, Float.hashCode(this.f55012a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("SpecGradientLine(centerX=", this.f55012a, ", centerY=", this.b, ", dirX=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f55013c, ", dirY=", this.f55014d, ", lineLength=");
        return androidx.activity.a.h(this.f55015e, ")", sbT);
    }
}
