package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class r extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7404h;

    public r(float f2, float f3, float f4, float f5, float f6, float f7) {
        super(2);
        this.f7399c = f2;
        this.f7400d = f3;
        this.f7401e = f4;
        this.f7402f = f5;
        this.f7403g = f6;
        this.f7404h = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f7399c, rVar.f7399c) == 0 && Float.compare(this.f7400d, rVar.f7400d) == 0 && Float.compare(this.f7401e, rVar.f7401e) == 0 && Float.compare(this.f7402f, rVar.f7402f) == 0 && Float.compare(this.f7403g, rVar.f7403g) == 0 && Float.compare(this.f7404h, rVar.f7404h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7404h) + androidx.appcompat.widget.a1.c(this.f7403g, androidx.appcompat.widget.a1.c(this.f7402f, androidx.appcompat.widget.a1.c(this.f7401e, androidx.appcompat.widget.a1.c(this.f7400d, Float.hashCode(this.f7399c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f7399c);
        sb.append(", dy1=");
        sb.append(this.f7400d);
        sb.append(", dx2=");
        sb.append(this.f7401e);
        sb.append(", dy2=");
        sb.append(this.f7402f);
        sb.append(", dx3=");
        sb.append(this.f7403g);
        sb.append(", dy3=");
        return androidx.appcompat.widget.a1.k(sb, this.f7404h, ')');
    }
}
