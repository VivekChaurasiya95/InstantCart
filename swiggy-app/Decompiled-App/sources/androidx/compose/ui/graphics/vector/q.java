package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f7397i;

    public q(float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        super(3);
        this.f7391c = f2;
        this.f7392d = f3;
        this.f7393e = f4;
        this.f7394f = z;
        this.f7395g = z2;
        this.f7396h = f5;
        this.f7397i = f6;
    }

    public final float a() {
        return this.f7396h;
    }

    public final float b() {
        return this.f7397i;
    }

    public final float c() {
        return this.f7391c;
    }

    public final float d() {
        return this.f7393e;
    }

    public final float e() {
        return this.f7392d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f7391c, qVar.f7391c) == 0 && Float.compare(this.f7392d, qVar.f7392d) == 0 && Float.compare(this.f7393e, qVar.f7393e) == 0 && this.f7394f == qVar.f7394f && this.f7395g == qVar.f7395g && Float.compare(this.f7396h, qVar.f7396h) == 0 && Float.compare(this.f7397i, qVar.f7397i) == 0;
    }

    public final boolean f() {
        return this.f7394f;
    }

    public final boolean g() {
        return this.f7395g;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7397i) + androidx.appcompat.widget.a1.c(this.f7396h, defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.c(this.f7393e, androidx.appcompat.widget.a1.c(this.f7392d, Float.hashCode(this.f7391c) * 31, 31), 31), 31, this.f7394f), 31, this.f7395g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f7391c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f7392d);
        sb.append(", theta=");
        sb.append(this.f7393e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f7394f);
        sb.append(", isPositiveArc=");
        sb.append(this.f7395g);
        sb.append(", arcStartDx=");
        sb.append(this.f7396h);
        sb.append(", arcStartDy=");
        return androidx.appcompat.widget.a1.k(sb, this.f7397i, ')');
    }
}
