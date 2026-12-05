package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7370f;

    public n(float f2, float f3, float f4, float f5) {
        super(1);
        this.f7367c = f2;
        this.f7368d = f3;
        this.f7369e = f4;
        this.f7370f = f5;
    }

    public final float a() {
        return this.f7367c;
    }

    public final float b() {
        return this.f7369e;
    }

    public final float c() {
        return this.f7368d;
    }

    public final float d() {
        return this.f7370f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f7367c, nVar.f7367c) == 0 && Float.compare(this.f7368d, nVar.f7368d) == 0 && Float.compare(this.f7369e, nVar.f7369e) == 0 && Float.compare(this.f7370f, nVar.f7370f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7370f) + androidx.appcompat.widget.a1.c(this.f7369e, androidx.appcompat.widget.a1.c(this.f7368d, Float.hashCode(this.f7367c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f7367c);
        sb.append(", y1=");
        sb.append(this.f7368d);
        sb.append(", x2=");
        sb.append(this.f7369e);
        sb.append(", y2=");
        return androidx.appcompat.widget.a1.k(sb, this.f7370f, ')');
    }
}
