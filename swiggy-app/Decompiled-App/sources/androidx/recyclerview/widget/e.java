package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f11432a;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11433c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11434d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11435e = null;

    public e(l0 l0Var) {
        this.f11432a = l0Var;
    }

    public final void a() {
        int i2 = this.b;
        if (i2 == 0) {
            return;
        }
        l0 l0Var = this.f11432a;
        if (i2 == 1) {
            l0Var.d(this.f11433c, this.f11434d);
        } else if (i2 == 2) {
            l0Var.e(this.f11433c, this.f11434d);
        } else if (i2 == 3) {
            l0Var.f(this.f11433c, this.f11434d, this.f11435e);
        }
        this.f11435e = null;
        this.b = 0;
    }

    @Override // androidx.recyclerview.widget.l0
    public final void d(int i2, int i3) {
        int i4;
        if (this.b == 1 && i2 >= (i4 = this.f11433c)) {
            int i5 = this.f11434d;
            if (i2 <= i4 + i5) {
                this.f11434d = i5 + i3;
                this.f11433c = Math.min(i2, i4);
                return;
            }
        }
        a();
        this.f11433c = i2;
        this.f11434d = i3;
        this.b = 1;
    }

    @Override // androidx.recyclerview.widget.l0
    public final void e(int i2, int i3) {
        int i4;
        if (this.b == 2 && (i4 = this.f11433c) >= i2 && i4 <= i2 + i3) {
            this.f11434d += i3;
            this.f11433c = i2;
        } else {
            a();
            this.f11433c = i2;
            this.f11434d = i3;
            this.b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.l0
    public final void f(int i2, int i3, Object obj) {
        int i4;
        int i5;
        int i6;
        if (this.b == 3 && i2 <= (i5 = this.f11434d + (i4 = this.f11433c)) && (i6 = i2 + i3) >= i4 && this.f11435e == obj) {
            this.f11433c = Math.min(i2, i4);
            this.f11434d = Math.max(i5, i6) - this.f11433c;
            return;
        }
        a();
        this.f11433c = i2;
        this.f11434d = i3;
        this.f11435e = obj;
        this.b = 3;
    }

    @Override // androidx.recyclerview.widget.l0
    public final void i(int i2, int i3) {
        a();
        this.f11432a.i(i2, i3);
    }
}
