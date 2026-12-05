package in.swiggy.android.widget.stacked.widget.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78428a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78432f;

    public c(String str, float f2, float f3, float f4, float f5, float f6) {
        str.getClass();
        this.f78428a = str;
        this.b = f2;
        this.f78429c = f3;
        this.f78430d = f4;
        this.f78431e = f5;
        this.f78432f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f78428a, cVar.f78428a) && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f78429c, cVar.f78429c) == 0 && Float.compare(this.f78430d, cVar.f78430d) == 0 && Float.compare(this.f78431e, cVar.f78431e) == 0 && Float.compare(this.f78432f, cVar.f78432f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78432f) + a1.c(this.f78431e, a1.c(this.f78430d, a1.c(this.f78429c, a1.c(this.b, this.f78428a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("StackedSeparatorUiModel(colorHex=", this.f78428a, ", heightDp=", this.b, ", paddingStartDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f78429c, ", paddingTopDp=", this.f78430d, ", paddingEndDp=");
        return androidx.activity.a.m(sbJ, this.f78431e, ", paddingBottomDp=", this.f78432f, ")");
    }
}
