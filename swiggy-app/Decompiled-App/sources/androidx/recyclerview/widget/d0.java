package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0 f11415a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11418e;

    public d0() {
        c();
    }

    public final void a() {
        boolean z = this.f11417d;
        n0 n0Var = this.f11415a;
        this.f11416c = z ? n0Var.i() : n0Var.m();
    }

    public final void b(View view, int i2) {
        int iO = this.f11415a.o();
        if (iO >= 0) {
            boolean z = this.f11417d;
            n0 n0Var = this.f11415a;
            if (z) {
                this.f11416c = this.f11415a.o() + n0Var.d(view);
            } else {
                this.f11416c = n0Var.g(view);
            }
            this.b = i2;
            return;
        }
        this.b = i2;
        boolean z2 = this.f11417d;
        n0 n0Var2 = this.f11415a;
        if (!z2) {
            int iG = n0Var2.g(view);
            int iM = iG - this.f11415a.m();
            this.f11416c = iG;
            if (iM > 0) {
                int i3 = (this.f11415a.i() - Math.min(0, (this.f11415a.i() - iO) - this.f11415a.d(view))) - (this.f11415a.e(view) + iG);
                if (i3 < 0) {
                    this.f11416c -= Math.min(iM, -i3);
                    return;
                }
                return;
            }
            return;
        }
        int i4 = (n0Var2.i() - iO) - this.f11415a.d(view);
        this.f11416c = this.f11415a.i() - i4;
        if (i4 > 0) {
            int iE = this.f11416c - this.f11415a.e(view);
            int iM2 = this.f11415a.m();
            int iMin = iE - (Math.min(this.f11415a.g(view) - iM2, 0) + iM2);
            if (iMin < 0) {
                this.f11416c = Math.min(i4, -iMin) + this.f11416c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.f11416c = Integer.MIN_VALUE;
        this.f11417d = false;
        this.f11418e = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.f11416c);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.f11417d);
        sb.append(", mValid=");
        return androidx.camera.camera2.internal.l.x(sb, this.f11418e, '}');
    }
}
