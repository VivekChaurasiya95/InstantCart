package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70948a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70953g;

    public s(String str, float f2, float f3, float f4, float f5, float f6, float f7) {
        str.getClass();
        this.f70948a = str;
        this.b = f2;
        this.f70949c = f3;
        this.f70950d = f4;
        this.f70951e = f5;
        this.f70952f = f6;
        this.f70953g = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f70948a, sVar.f70948a) && Float.compare(this.b, sVar.b) == 0 && Float.compare(this.f70949c, sVar.f70949c) == 0 && Float.compare(this.f70950d, sVar.f70950d) == 0 && Float.compare(this.f70951e, sVar.f70951e) == 0 && Float.compare(this.f70952f, sVar.f70952f) == 0 && Float.compare(this.f70953g, sVar.f70953g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70953g) + a1.c(this.f70952f, a1.c(this.f70951e, a1.c(this.f70950d, a1.c(this.f70949c, a1.c(this.b, this.f70948a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("DishImageBadgeUi(imageId=", this.f70948a, ", widthRatio=", this.b, ", heightRatio=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f70949c, ", paddingStartDp=", this.f70950d, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f70951e, ", paddingEndDp=", this.f70952f, ", paddingBottomDp=");
        return androidx.activity.a.h(this.f70953g, ")", sbJ);
    }
}
