package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w1 f11490a;
    public w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11494f;

    public k(w1 w1Var, w1 w1Var2, int i2, int i3, int i4, int i5) {
        this.f11490a = w1Var;
        this.b = w1Var2;
        this.f11491c = i2;
        this.f11492d = i3;
        this.f11493e = i4;
        this.f11494f = i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
        sb.append(this.f11490a);
        sb.append(", newHolder=");
        sb.append(this.b);
        sb.append(", fromX=");
        sb.append(this.f11491c);
        sb.append(", fromY=");
        sb.append(this.f11492d);
        sb.append(", toX=");
        sb.append(this.f11493e);
        sb.append(", toY=");
        return defpackage.w.o(sb, this.f11494f, '}');
    }
}
