package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7354h;

    public j(float f2, float f3, float f4, float f5, float f6, float f7) {
        super(2);
        this.f7349c = f2;
        this.f7350d = f3;
        this.f7351e = f4;
        this.f7352f = f5;
        this.f7353g = f6;
        this.f7354h = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f7349c, jVar.f7349c) == 0 && Float.compare(this.f7350d, jVar.f7350d) == 0 && Float.compare(this.f7351e, jVar.f7351e) == 0 && Float.compare(this.f7352f, jVar.f7352f) == 0 && Float.compare(this.f7353g, jVar.f7353g) == 0 && Float.compare(this.f7354h, jVar.f7354h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7354h) + androidx.appcompat.widget.a1.c(this.f7353g, androidx.appcompat.widget.a1.c(this.f7352f, androidx.appcompat.widget.a1.c(this.f7351e, androidx.appcompat.widget.a1.c(this.f7350d, Float.hashCode(this.f7349c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f7349c);
        sb.append(", y1=");
        sb.append(this.f7350d);
        sb.append(", x2=");
        sb.append(this.f7351e);
        sb.append(", y2=");
        sb.append(this.f7352f);
        sb.append(", x3=");
        sb.append(this.f7353g);
        sb.append(", y3=");
        return androidx.appcompat.widget.a1.k(sb, this.f7354h, ')');
    }
}
