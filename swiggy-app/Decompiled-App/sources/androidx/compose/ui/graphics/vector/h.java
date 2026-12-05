package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f7337i;

    public h(float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        super(3);
        this.f7331c = f2;
        this.f7332d = f3;
        this.f7333e = f4;
        this.f7334f = z;
        this.f7335g = z2;
        this.f7336h = f5;
        this.f7337i = f6;
    }

    public final float a() {
        return this.f7336h;
    }

    public final float b() {
        return this.f7337i;
    }

    public final float c() {
        return this.f7331c;
    }

    public final float d() {
        return this.f7333e;
    }

    public final float e() {
        return this.f7332d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f7331c, hVar.f7331c) == 0 && Float.compare(this.f7332d, hVar.f7332d) == 0 && Float.compare(this.f7333e, hVar.f7333e) == 0 && this.f7334f == hVar.f7334f && this.f7335g == hVar.f7335g && Float.compare(this.f7336h, hVar.f7336h) == 0 && Float.compare(this.f7337i, hVar.f7337i) == 0;
    }

    public final boolean f() {
        return this.f7334f;
    }

    public final boolean g() {
        return this.f7335g;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7337i) + androidx.appcompat.widget.a1.c(this.f7336h, defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.c(this.f7333e, androidx.appcompat.widget.a1.c(this.f7332d, Float.hashCode(this.f7331c) * 31, 31), 31), 31, this.f7334f), 31, this.f7335g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f7331c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f7332d);
        sb.append(", theta=");
        sb.append(this.f7333e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f7334f);
        sb.append(", isPositiveArc=");
        sb.append(this.f7335g);
        sb.append(", arcStartX=");
        sb.append(this.f7336h);
        sb.append(", arcStartY=");
        return androidx.appcompat.widget.a1.k(sb, this.f7337i, ')');
    }
}
