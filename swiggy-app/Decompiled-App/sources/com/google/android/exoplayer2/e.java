package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17178a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f17179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.exoplayer2.analytics.x f17181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.exoplayer2.source.e1 f17183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o0[] f17184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17185i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17188l;
    public final in.swiggy.android.widget.compact.item.compose.factory.j b = new in.swiggy.android.widget.compact.item.compose.factory.j((char) 0, 6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17186j = Long.MIN_VALUE;

    public e(int i2) {
        this.f17178a = i2;
    }

    public static int e(int i2, int i3, int i4) {
        return i2 | i3 | i4 | 128;
    }

    @Override // com.google.android.exoplayer2.q1
    public void b(int i2, Object obj) {
    }

    public final ExoPlaybackException f(Exception exc, o0 o0Var, boolean z, int i2) {
        int iX;
        if (o0Var == null || this.f17188l) {
            iX = 4;
        } else {
            this.f17188l = true;
            try {
                iX = x(o0Var) & 7;
                this.f17188l = false;
            } catch (ExoPlaybackException unused) {
                this.f17188l = false;
                iX = 4;
            } catch (Throwable th) {
                this.f17188l = false;
                throw th;
            }
        }
        return new ExoPlaybackException(1, exc, i2, h(), this.f17180d, o0Var, o0Var == null ? 4 : iX, z);
    }

    public com.google.android.exoplayer2.util.l g() {
        return null;
    }

    public abstract String h();

    public final boolean i() {
        return this.f17186j == Long.MIN_VALUE;
    }

    public abstract boolean j();

    public abstract boolean k();

    public abstract void l();

    public void m(boolean z, boolean z2) {
    }

    public abstract void n(long j2, boolean z);

    public void o() {
    }

    public void p() {
    }

    public void q() {
    }

    public abstract void r(o0[] o0VarArr, long j2, long j3);

    public final int s(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        com.google.android.exoplayer2.source.e1 e1Var = this.f17183g;
        e1Var.getClass();
        int iQ = e1Var.q(jVar, eVar, i2);
        if (iQ == -4) {
            if (eVar.c(4)) {
                this.f17186j = Long.MIN_VALUE;
                return this.f17187k ? -4 : -3;
            }
            long j2 = eVar.f17158f + this.f17185i;
            eVar.f17158f = j2;
            this.f17186j = Math.max(this.f17186j, j2);
            return iQ;
        }
        if (iQ == -5) {
            o0 o0Var = (o0) jVar.f69688c;
            o0Var.getClass();
            long j3 = o0Var.p;
            if (j3 != Long.MAX_VALUE) {
                n0 n0VarA = o0Var.a();
                n0VarA.o = j3 + this.f17185i;
                jVar.f69688c = new o0(n0VarA);
            }
        }
        return iQ;
    }

    public abstract void t(long j2, long j3);

    public final void u(o0[] o0VarArr, com.google.android.exoplayer2.source.e1 e1Var, long j2, long j3) {
        com.google.android.exoplayer2.util.c.i(!this.f17187k);
        this.f17183g = e1Var;
        if (this.f17186j == Long.MIN_VALUE) {
            this.f17186j = j2;
        }
        this.f17184h = o0VarArr;
        this.f17185i = j3;
        r(o0VarArr, j2, j3);
    }

    public final void v() {
        com.google.android.exoplayer2.util.c.i(this.f17182f == 0);
        this.b.i();
        o();
    }

    public abstract int x(o0 o0Var);

    public int y() {
        return 0;
    }

    public void w(float f2, float f3) {
    }
}
