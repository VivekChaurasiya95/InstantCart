package androidx.constraintlayout.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8919a;
    public final int b;

    public g(Object obj, int i2) {
        this.f8919a = obj;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f8919a.equals(gVar.f8919a) && this.b == gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f8919a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalAnchor(id=");
        sb.append(this.f8919a);
        sb.append(", index=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
