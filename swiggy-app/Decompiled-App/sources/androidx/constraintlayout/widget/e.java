package androidx.constraintlayout.widget;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class e extends ViewGroup.MarginLayoutParams {
    public int A;
    public int B;
    public int C;
    public int D;
    public float E;
    public float F;
    public String G;
    public float H;
    public float I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public float R;
    public float S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public String Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9446a;
    public boolean a0;
    public int b;
    public boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9447c;
    public boolean c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9448d;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9449e;
    public boolean e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9450f;
    public int f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9451g;
    public int g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9452h;
    public int h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9453i;
    public int i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9454j;
    public int j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9455k;
    public int k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9456l;
    public float l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9457m;
    public int m0;
    public int n;
    public int n0;
    public int o;
    public float o0;
    public int p;
    public androidx.constraintlayout.core.widgets.e p0;
    public int q;
    public float r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public e(int i2, int i3) {
        super(i2, i3);
        this.f9446a = -1;
        this.b = -1;
        this.f9447c = -1.0f;
        this.f9448d = true;
        this.f9449e = -1;
        this.f9450f = -1;
        this.f9451g = -1;
        this.f9452h = -1;
        this.f9453i = -1;
        this.f9454j = -1;
        this.f9455k = -1;
        this.f9456l = -1;
        this.f9457m = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.v = -1;
        this.w = Integer.MIN_VALUE;
        this.x = Integer.MIN_VALUE;
        this.y = Integer.MIN_VALUE;
        this.z = Integer.MIN_VALUE;
        this.A = Integer.MIN_VALUE;
        this.B = Integer.MIN_VALUE;
        this.C = Integer.MIN_VALUE;
        this.D = 0;
        this.E = 0.5f;
        this.F = 0.5f;
        this.G = null;
        this.H = -1.0f;
        this.I = -1.0f;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 1.0f;
        this.S = 1.0f;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = false;
        this.X = false;
        this.Y = null;
        this.Z = 0;
        this.a0 = true;
        this.b0 = true;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = Integer.MIN_VALUE;
        this.k0 = Integer.MIN_VALUE;
        this.l0 = 0.5f;
        this.p0 = new androidx.constraintlayout.core.widgets.e();
    }

    public final void a() {
        this.d0 = false;
        this.a0 = true;
        this.b0 = true;
        int i2 = ((ViewGroup.MarginLayoutParams) this).width;
        if (i2 == -2 && this.W) {
            this.a0 = false;
            if (this.L == 0) {
                this.L = 1;
            }
        }
        int i3 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i3 == -2 && this.X) {
            this.b0 = false;
            if (this.M == 0) {
                this.M = 1;
            }
        }
        if (i2 == 0 || i2 == -1) {
            this.a0 = false;
            if (i2 == 0 && this.L == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.W = true;
            }
        }
        if (i3 == 0 || i3 == -1) {
            this.b0 = false;
            if (i3 == 0 && this.M == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.X = true;
            }
        }
        if (this.f9447c == -1.0f && this.f9446a == -1 && this.b == -1) {
            return;
        }
        this.d0 = true;
        this.a0 = true;
        this.b0 = true;
        if (!(this.p0 instanceof androidx.constraintlayout.core.widgets.j)) {
            this.p0 = new androidx.constraintlayout.core.widgets.j();
        }
        ((androidx.constraintlayout.core.widgets.j) this.p0).W(this.V);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    public final void resolveLayoutDirection(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
        int i8 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
        super.resolveLayoutDirection(i2);
        boolean z = false;
        boolean z2 = 1 == getLayoutDirection();
        this.h0 = -1;
        this.i0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.j0 = this.w;
        this.k0 = this.y;
        float f2 = this.E;
        this.l0 = f2;
        int i9 = this.f9446a;
        this.m0 = i9;
        int i10 = this.b;
        this.n0 = i10;
        float f3 = this.f9447c;
        this.o0 = f3;
        int i11 = this.s;
        if (z2) {
            if (i11 != -1) {
                this.h0 = i11;
            } else {
                int i12 = this.t;
                if (i12 != -1) {
                    this.i0 = i12;
                } else {
                    i3 = this.u;
                    if (i3 != -1) {
                        this.g0 = i3;
                        z = true;
                    }
                    i4 = this.v;
                    if (i4 != -1) {
                        this.f0 = i4;
                        z = true;
                    }
                    i5 = this.A;
                    if (i5 != Integer.MIN_VALUE) {
                        this.k0 = i5;
                    }
                    i6 = this.B;
                    if (i6 != Integer.MIN_VALUE) {
                        this.j0 = i6;
                    }
                    if (z) {
                        this.l0 = 1.0f - f2;
                    }
                    if (this.d0 && this.V == 1 && this.f9448d) {
                        if (f3 != -1.0f) {
                            this.o0 = 1.0f - f3;
                            this.m0 = -1;
                            this.n0 = -1;
                        } else if (i9 != -1) {
                            this.n0 = i9;
                            this.m0 = -1;
                            this.o0 = -1.0f;
                        } else if (i10 != -1) {
                            this.m0 = i10;
                            this.n0 = -1;
                            this.o0 = -1.0f;
                        }
                    }
                }
            }
            z = true;
            i3 = this.u;
            if (i3 != -1) {
                this.g0 = i3;
                z = true;
            }
            i4 = this.v;
            if (i4 != -1) {
                this.f0 = i4;
                z = true;
            }
            i5 = this.A;
            if (i5 != Integer.MIN_VALUE) {
                this.k0 = i5;
            }
            i6 = this.B;
            if (i6 != Integer.MIN_VALUE) {
                this.j0 = i6;
            }
            if (z) {
                this.l0 = 1.0f - f2;
            }
            if (this.d0) {
                if (f3 != -1.0f) {
                    this.o0 = 1.0f - f3;
                    this.m0 = -1;
                    this.n0 = -1;
                } else if (i9 != -1) {
                    this.n0 = i9;
                    this.m0 = -1;
                    this.o0 = -1.0f;
                } else if (i10 != -1) {
                    this.m0 = i10;
                    this.n0 = -1;
                    this.o0 = -1.0f;
                }
            }
        } else {
            if (i11 != -1) {
                this.g0 = i11;
            }
            int i13 = this.t;
            if (i13 != -1) {
                this.f0 = i13;
            }
            int i14 = this.u;
            if (i14 != -1) {
                this.h0 = i14;
            }
            int i15 = this.v;
            if (i15 != -1) {
                this.i0 = i15;
            }
            int i16 = this.A;
            if (i16 != Integer.MIN_VALUE) {
                this.j0 = i16;
            }
            int i17 = this.B;
            if (i17 != Integer.MIN_VALUE) {
                this.k0 = i17;
            }
        }
        if (this.u == -1 && this.v == -1 && this.t == -1 && i11 == -1) {
            int i18 = this.f9451g;
            if (i18 != -1) {
                this.h0 = i18;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i8 > 0) {
                    ((ViewGroup.MarginLayoutParams) this).rightMargin = i8;
                }
            } else {
                int i19 = this.f9452h;
                if (i19 != -1) {
                    this.i0 = i19;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i8 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i8;
                    }
                }
            }
            int i20 = this.f9449e;
            if (i20 != -1) {
                this.f0 = i20;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i7 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i7;
                return;
            }
            int i21 = this.f9450f;
            if (i21 != -1) {
                this.g0 = i21;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i7 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i7;
            }
        }
    }
}
