package in.swiggy.android.widget.stacked.widget.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f78420a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f78425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InstamartStackedItemPlaceholder f78426h;

    public a(int i2, float f2, float f3, float f4, float f5, float f6, float f7, InstamartStackedItemPlaceholder instamartStackedItemPlaceholder) {
        instamartStackedItemPlaceholder.getClass();
        this.f78420a = i2;
        this.b = f2;
        this.f78421c = f3;
        this.f78422d = f4;
        this.f78423e = f5;
        this.f78424f = f6;
        this.f78425g = f7;
        this.f78426h = instamartStackedItemPlaceholder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f78420a == aVar.f78420a && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f78421c, aVar.f78421c) == 0 && Float.compare(this.f78422d, aVar.f78422d) == 0 && Float.compare(this.f78423e, aVar.f78423e) == 0 && Float.compare(this.f78424f, aVar.f78424f) == 0 && Float.compare(this.f78425g, aVar.f78425g) == 0 && this.f78426h == aVar.f78426h;
    }

    public final int hashCode() {
        return this.f78426h.hashCode() + a1.c(this.f78425g, a1.c(this.f78424f, a1.c(this.f78423e, a1.c(this.f78422d, a1.c(this.f78421c, a1.c(this.b, androidx.camera.camera2.internal.l.b(4, Integer.hashCode(this.f78420a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstamartStackedItemShimmerUiModel(rows=");
        sb.append(this.f78420a);
        sb.append(", columnCount=4, itemSpacingDp=");
        sb.append(this.b);
        sb.append(", lineSpacingDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78421c, ", paddingStartDp=", this.f78422d, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78423e, ", paddingEndDp=", this.f78424f, ", paddingBottomDp=");
        sb.append(this.f78425g);
        sb.append(", placeholder=");
        sb.append(this.f78426h);
        sb.append(")");
        return sb.toString();
    }
}
