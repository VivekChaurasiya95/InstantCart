package in.swiggy.android.widget.menu.reorder.compose;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75798a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f75799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f75800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f75801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f75802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f75803g;

    public n(String str, float f2, float f3, float f4, float f5, float f6, float f7) {
        str.getClass();
        this.f75798a = str;
        this.b = f2;
        this.f75799c = f3;
        this.f75800d = f4;
        this.f75801e = f5;
        this.f75802f = f6;
        this.f75803g = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f75798a, nVar.f75798a) && Float.compare(this.b, nVar.b) == 0 && Float.compare(this.f75799c, nVar.f75799c) == 0 && Float.compare(this.f75800d, nVar.f75800d) == 0 && Float.compare(this.f75801e, nVar.f75801e) == 0 && Float.compare(this.f75802f, nVar.f75802f) == 0 && Float.compare(this.f75803g, nVar.f75803g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f75803g) + a1.c(this.f75802f, a1.c(this.f75801e, a1.c(this.f75800d, a1.c(this.f75799c, a1.c(this.b, this.f75798a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("MenuReorderImageBadgeUi(imageId=", this.f75798a, ", widthRatio=", this.b, ", heightRatio=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f75799c, ", paddingStartDp=", this.f75800d, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f75801e, ", paddingEndDp=", this.f75802f, ", paddingBottomDp=");
        return androidx.activity.a.h(this.f75803g, ")", sbJ);
    }
}
