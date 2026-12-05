package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11570a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverScroller f11571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Interpolator f11572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f11575g;

    public v1(RecyclerView recyclerView) {
        this.f11575g = recyclerView;
        r0 r0Var = RecyclerView.n2;
        this.f11572d = r0Var;
        this.f11573e = false;
        this.f11574f = false;
        this.f11571c = new OverScroller(recyclerView.getContext(), r0Var);
    }

    public final void a(int i2, int i3) {
        RecyclerView recyclerView = this.f11575g;
        recyclerView.setScrollState(2);
        this.b = 0;
        this.f11570a = 0;
        Interpolator interpolator = this.f11572d;
        r0 r0Var = RecyclerView.n2;
        if (interpolator != r0Var) {
            this.f11572d = r0Var;
            this.f11571c = new OverScroller(recyclerView.getContext(), r0Var);
        }
        this.f11571c.fling(0, 0, i2, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f11573e) {
            this.f11574f = true;
            return;
        }
        RecyclerView recyclerView = this.f11575g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i2, int i3, int i4, Interpolator interpolator) {
        RecyclerView recyclerView = this.f11575g;
        if (i4 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i2);
            int iAbs2 = Math.abs(i3);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i4 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i5 = i4;
        if (interpolator == null) {
            interpolator = RecyclerView.n2;
        }
        if (this.f11572d != interpolator) {
            this.f11572d = interpolator;
            this.f11571c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.b = 0;
        this.f11570a = 0;
        recyclerView.setScrollState(2);
        this.f11571c.startScroll(0, 0, i2, i3, i5);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        RecyclerView recyclerView = this.f11575g;
        int[] iArr = recyclerView.a2;
        if (recyclerView.n == null) {
            recyclerView.removeCallbacks(this);
            this.f11571c.abortAnimation();
            return;
        }
        this.f11574f = false;
        this.f11573e = true;
        recyclerView.s();
        OverScroller overScroller = this.f11571c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i7 = currX - this.f11570a;
            int i8 = currY - this.b;
            this.f11570a = currX;
            this.b = currY;
            int iR = RecyclerView.r(i7, recyclerView.I, recyclerView.K, recyclerView.getWidth());
            int iR2 = RecyclerView.r(i8, recyclerView.J, recyclerView.L, recyclerView.getHeight());
            int[] iArr2 = recyclerView.a2;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.y(iR, iArr2, iR2, null, 1)) {
                iR -= iArr[0];
                iR2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.q(iR, iR2);
            }
            if (recyclerView.f11358m != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.t0(iR, iR2, iArr);
                int i9 = iArr[0];
                int i10 = iArr[1];
                int i11 = iR - i9;
                int i12 = iR2 - i10;
                r1 r1Var = recyclerView.n.f11422e;
                if (r1Var != null && !r1Var.c() && r1Var.d()) {
                    int iB = recyclerView.p1.b();
                    if (iB == 0) {
                        r1Var.m();
                    } else if (r1Var.b() >= iB) {
                        r1Var.k(iB - 1);
                        r1Var.f(i9, i10);
                    } else {
                        r1Var.f(i9, i10);
                    }
                }
                i4 = i11;
                i5 = i9;
                i3 = i10;
                i2 = i12;
            } else {
                i2 = iR2;
                i3 = 0;
                i4 = iR;
                i5 = 0;
            }
            if (!recyclerView.p.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.a2;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.z(i5, i3, i4, i2, null, 1, iArr3);
            int i13 = i4 - iArr[0];
            int i14 = i2 - iArr[1];
            if (i5 != 0 || i3 != 0) {
                recyclerView.A(i5, i3);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i13 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i14 != 0));
            r1 r1Var2 = recyclerView.n.f11422e;
            if ((r1Var2 == null || !r1Var2.c()) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i13 < 0) {
                        i6 = -currVelocity;
                    } else {
                        i6 = i13 > 0 ? currVelocity : 0;
                    }
                    if (i14 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i14 <= 0) {
                        currVelocity = 0;
                    }
                    if (i6 < 0) {
                        recyclerView.C();
                        if (recyclerView.I.isFinished()) {
                            recyclerView.I.onAbsorb(-i6);
                        }
                    } else if (i6 > 0) {
                        recyclerView.D();
                        if (recyclerView.K.isFinished()) {
                            recyclerView.K.onAbsorb(i6);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.E();
                        if (recyclerView.J.isFinished()) {
                            recyclerView.J.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.B();
                        if (recyclerView.L.isFinished()) {
                            recyclerView.L.onAbsorb(currVelocity);
                        }
                    }
                    if (i6 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.l2) {
                    androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var = recyclerView.g1;
                    int[] iArr4 = (int[]) m0Var.f6353d;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    m0Var.f6352c = 0;
                }
            } else {
                b();
                a0 a0Var = recyclerView.e1;
                if (a0Var != null) {
                    a0Var.a(recyclerView, i5, i3);
                }
            }
        }
        r1 r1Var3 = recyclerView.n.f11422e;
        if (r1Var3 != null && r1Var3.c()) {
            r1Var3.f(0, 0);
        }
        this.f11573e = false;
        if (!this.f11574f) {
            recyclerView.setScrollState(0);
            recyclerView.B0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
            recyclerView.postOnAnimation(this);
        }
    }
}
