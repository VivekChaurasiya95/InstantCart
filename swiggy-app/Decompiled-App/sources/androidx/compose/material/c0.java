package androidx.compose.material;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5475a;
    public final androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5486m;

    public c0(long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z) {
        androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(j2);
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.w0.f6823f;
        this.f5475a = androidx.compose.runtime.t.o(a0Var, w0Var);
        this.b = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j3), w0Var);
        this.f5476c = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j4), w0Var);
        this.f5477d = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j5), w0Var);
        this.f5478e = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j6), w0Var);
        this.f5479f = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j7), w0Var);
        this.f5480g = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j8), w0Var);
        this.f5481h = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j9), w0Var);
        this.f5482i = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j10), w0Var);
        this.f5483j = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j11), w0Var);
        this.f5484k = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j12), w0Var);
        this.f5485l = androidx.compose.runtime.t.o(new androidx.compose.ui.graphics.a0(j13), w0Var);
        this.f5486m = androidx.compose.runtime.t.o(Boolean.valueOf(z), w0Var);
    }

    public final long a() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5478e).getValue()).f7017a;
    }

    public final long b() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5480g).getValue()).f7017a;
    }

    public final long c() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5484k).getValue()).f7017a;
    }

    public final long d() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5475a).getValue()).f7017a;
    }

    public final long e() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.b).getValue()).f7017a;
    }

    public final long f() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5476c).getValue()).f7017a;
    }

    public final long g() {
        return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5479f).getValue()).f7017a;
    }

    public final boolean h() {
        return ((Boolean) ((androidx.compose.runtime.w2) this.f5486m).getValue()).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Colors(primary=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(d()));
        sb.append(", primaryVariant=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(e()));
        sb.append(", secondary=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(f()));
        sb.append(", secondaryVariant=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5477d).getValue()).f7017a));
        sb.append(", background=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(a()));
        sb.append(", surface=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(g()));
        sb.append(", error=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(b()));
        sb.append(", onPrimary=");
        androidx.appcompat.widget.a1.u(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5481h).getValue()).f7017a, ", onSecondary=", sb);
        androidx.appcompat.widget.a1.u(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5482i).getValue()).f7017a, ", onBackground=", sb);
        sb.append((Object) androidx.compose.ui.graphics.a0.j(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5483j).getValue()).f7017a));
        sb.append(", onSurface=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(c()));
        sb.append(", onError=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) this.f5485l).getValue()).f7017a));
        sb.append(", isLight=");
        sb.append(h());
        sb.append(')');
        return sb.toString();
    }
}
