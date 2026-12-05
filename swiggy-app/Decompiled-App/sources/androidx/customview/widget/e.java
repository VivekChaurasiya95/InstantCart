package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.appcompat.app.y;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.x0;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final d v = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10090a;
    public final int b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f10092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f10093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f10094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f10096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f10097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f10098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f10100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f10101m;
    public final float n;
    public final int o;
    public final OverScroller p;
    public final in.swiggy.android.commons.utils.c q;
    public View r;
    public boolean s;
    public final CoordinatorLayout t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10091c = -1;
    public final y u = new y(this, 8);

    public e(Context context, CoordinatorLayout coordinatorLayout, in.swiggy.android.commons.utils.c cVar) {
        if (cVar == null) {
            com.google.gson.internal.c.t("Callback may not be null");
            throw null;
        }
        this.t = coordinatorLayout;
        this.q = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.b = viewConfiguration.getScaledTouchSlop();
        this.f10101m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.p = new OverScroller(context, v);
    }

    public final void a() {
        this.f10091c = -1;
        float[] fArr = this.f10092d;
        if (fArr != null) {
            Arrays.fill(fArr, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f10093e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f10094f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f10095g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f10096h, 0);
            Arrays.fill(this.f10097i, 0);
            Arrays.fill(this.f10098j, 0);
            this.f10099k = 0;
        }
        VelocityTracker velocityTracker = this.f10100l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10100l = null;
        }
    }

    public final void b(View view, int i2) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.t;
        if (parent != coordinatorLayout) {
            kotlinx.io.a.h(coordinatorLayout, "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (", ")");
            return;
        }
        this.r = view;
        this.f10091c = i2;
        this.q.N(view, i2);
        n(1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0040 A[RETURN] */
    public final boolean c(View view, float f2, float f3) {
        if (view != null) {
            in.swiggy.android.commons.utils.c cVar = this.q;
            boolean z = cVar.B(view) > 0;
            boolean z2 = cVar.C() > 0;
            int i2 = this.b;
            if (z && z2) {
                if ((f3 * f3) + (f2 * f2) > i2 * i2) {
                    return true;
                }
            } else if (!z ? !(!z2 || Math.abs(f3) <= i2) : Math.abs(f2) > i2) {
                return true;
            }
        }
        return false;
    }

    public final void d(int i2) {
        float[] fArr = this.f10092d;
        if (fArr != null) {
            int i3 = this.f10099k;
            int i4 = 1 << i2;
            if ((i3 & i4) != 0) {
                fArr[i2] = 0.0f;
                this.f10093e[i2] = 0.0f;
                this.f10094f[i2] = 0.0f;
                this.f10095g[i2] = 0.0f;
                this.f10096h[i2] = 0;
                this.f10097i[i2] = 0;
                this.f10098j[i2] = 0;
                this.f10099k = (~i4) & i3;
            }
        }
    }

    public final int e(int i2, int i3, int i4) {
        if (i2 == 0) {
            return 0;
        }
        int width = this.t.getWidth();
        float f2 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i2) / width) - 0.5f) * 0.47123894f)) * f2) + f2;
        int iAbs = Math.abs(i3);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i2) / i4) + 1.0f) * 256.0f), 600);
    }

    public final boolean f() {
        if (this.f10090a == 2) {
            OverScroller overScroller = this.p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.r.getLeft();
            int top = currY - this.r.getTop();
            if (left != 0) {
                View view = this.r;
                WeakHashMap weakHashMap = x0.f10008a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.r;
                WeakHashMap weakHashMap2 = x0.f10008a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.q.P(this.r, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.t.post(this.u);
            }
        }
        return this.f10090a == 2;
    }

    public final View g(int i2, int i3) {
        CoordinatorLayout coordinatorLayout = this.t;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.q.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean h(int i2, int i3, int i4, int i5) {
        float f2;
        float f3;
        float f4;
        float f5;
        int left = this.r.getLeft();
        int top = this.r.getTop();
        int i6 = i2 - left;
        int i7 = i3 - top;
        OverScroller overScroller = this.p;
        if (i6 == 0 && i7 == 0) {
            overScroller.abortAnimation();
            n(0);
            return false;
        }
        View view = this.r;
        int i8 = (int) this.n;
        int i9 = (int) this.f10101m;
        int iAbs = Math.abs(i4);
        if (iAbs < i8) {
            i4 = 0;
        } else if (iAbs > i9) {
            i4 = i4 > 0 ? i9 : -i9;
        }
        int iAbs2 = Math.abs(i5);
        if (iAbs2 < i8) {
            i5 = 0;
        } else if (iAbs2 > i9) {
            i5 = i5 > 0 ? i9 : -i9;
        }
        int iAbs3 = Math.abs(i6);
        int iAbs4 = Math.abs(i7);
        int iAbs5 = Math.abs(i4);
        int iAbs6 = Math.abs(i5);
        int i10 = iAbs5 + iAbs6;
        int i11 = iAbs3 + iAbs4;
        if (i4 != 0) {
            f2 = iAbs5;
            f3 = i10;
        } else {
            f2 = iAbs3;
            f3 = i11;
        }
        float f6 = f2 / f3;
        if (i5 != 0) {
            f4 = iAbs6;
            f5 = i10;
        } else {
            f4 = iAbs4;
            f5 = i11;
        }
        float f7 = f4 / f5;
        in.swiggy.android.commons.utils.c cVar = this.q;
        overScroller.startScroll(left, top, i6, i7, (int) ((e(i7, i5, cVar.C()) * f7) + (e(i6, i4, cVar.B(view)) * f6)));
        n(2);
        return true;
    }

    public final boolean i(int i2) {
        if ((this.f10099k & (1 << i2)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i2 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void j(MotionEvent motionEvent) {
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f10100l == null) {
            this.f10100l = VelocityTracker.obtain();
        }
        this.f10100l.addMovement(motionEvent);
        int i3 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewG = g((int) x, (int) y);
            l(x, y, pointerId);
            q(viewG, pointerId);
            int i4 = this.f10096h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f10090a == 1) {
                k();
            }
            a();
            return;
        }
        in.swiggy.android.commons.utils.c cVar = this.q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f10090a == 1) {
                    this.s = true;
                    cVar.Q(this.r, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.s = false;
                    if (this.f10090a == 1) {
                        n(0);
                    }
                }
                a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                l(x2, y2, pointerId2);
                if (this.f10090a == 0) {
                    q(g((int) x2, (int) y2), pointerId2);
                    int i5 = this.f10096h[pointerId2];
                    return;
                }
                int i6 = (int) x2;
                int i7 = (int) y2;
                View view = this.r;
                if (view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom()) {
                    i3 = 1;
                }
                if (i3 != 0) {
                    q(this.r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f10090a == 1 && pointerId3 == this.f10091c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i3 >= pointerCount) {
                        i2 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i3);
                    if (pointerId4 != this.f10091c) {
                        View viewG2 = g((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                        View view2 = this.r;
                        if (viewG2 == view2 && q(view2, pointerId4)) {
                            i2 = this.f10091c;
                            break;
                        }
                    }
                    i3++;
                }
                if (i2 == -1) {
                    k();
                }
            }
            d(pointerId3);
            return;
        }
        if (this.f10090a == 1) {
            if (i(this.f10091c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f10091c);
                float x3 = motionEvent.getX(iFindPointerIndex);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f10094f;
                int i8 = this.f10091c;
                int i9 = (int) (x3 - fArr[i8]);
                int i10 = (int) (y3 - this.f10095g[i8]);
                int left = this.r.getLeft() + i9;
                int top = this.r.getTop() + i10;
                int left2 = this.r.getLeft();
                int top2 = this.r.getTop();
                if (i9 != 0) {
                    left = cVar.r(this.r, left);
                    WeakHashMap weakHashMap = x0.f10008a;
                    this.r.offsetLeftAndRight(left - left2);
                }
                if (i10 != 0) {
                    top = cVar.s(this.r, top);
                    WeakHashMap weakHashMap2 = x0.f10008a;
                    this.r.offsetTopAndBottom(top - top2);
                }
                if (i9 != 0 || i10 != 0) {
                    cVar.P(this.r, left, top);
                }
                m(motionEvent);
                return;
            }
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        while (i3 < pointerCount2) {
            int pointerId5 = motionEvent.getPointerId(i3);
            if (i(pointerId5)) {
                float x4 = motionEvent.getX(i3);
                float y4 = motionEvent.getY(i3);
                float f2 = x4 - this.f10092d[pointerId5];
                float f3 = y4 - this.f10093e[pointerId5];
                Math.abs(f2);
                Math.abs(f3);
                int i11 = this.f10096h[pointerId5];
                Math.abs(f3);
                Math.abs(f2);
                int i12 = this.f10096h[pointerId5];
                Math.abs(f2);
                Math.abs(f3);
                int i13 = this.f10096h[pointerId5];
                Math.abs(f3);
                Math.abs(f2);
                int i14 = this.f10096h[pointerId5];
                if (this.f10090a != 1) {
                    View viewG3 = g((int) x4, (int) y4);
                    if (c(viewG3, f2, f3) && q(viewG3, pointerId5)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i3++;
        }
        m(motionEvent);
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f10100l;
        float f2 = this.f10101m;
        velocityTracker.computeCurrentVelocity(1000, f2);
        float xVelocity = this.f10100l.getXVelocity(this.f10091c);
        float fAbs = Math.abs(xVelocity);
        float f3 = this.n;
        if (fAbs < f3) {
            xVelocity = 0.0f;
        } else if (fAbs > f2) {
            xVelocity = xVelocity > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f2 : -f2;
        }
        float yVelocity = this.f10100l.getYVelocity(this.f10091c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f3) {
            f2 = 0.0f;
        } else if (fAbs2 <= f2) {
            f2 = yVelocity;
        } else if (yVelocity <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = -f2;
        }
        this.s = true;
        this.q.Q(this.r, xVelocity, f2);
        this.s = false;
        if (this.f10090a == 1) {
            n(0);
        }
    }

    public final void l(float f2, float f3, int i2) {
        float[] fArr = this.f10092d;
        if (fArr == null || fArr.length <= i2) {
            int i3 = i2 + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f10093e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f10094f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f10095g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f10096h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f10097i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f10098j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f10092d = fArr2;
            this.f10093e = fArr3;
            this.f10094f = fArr4;
            this.f10095g = fArr5;
            this.f10096h = iArr;
            this.f10097i = iArr2;
            this.f10098j = iArr3;
        }
        float[] fArr9 = this.f10092d;
        this.f10094f[i2] = f2;
        fArr9[i2] = f2;
        float[] fArr10 = this.f10093e;
        this.f10095g[i2] = f3;
        fArr10[i2] = f3;
        int[] iArr7 = this.f10096h;
        int i4 = (int) f2;
        int i5 = (int) f3;
        CoordinatorLayout coordinatorLayout = this.t;
        int left = coordinatorLayout.getLeft();
        int i6 = this.o;
        int i7 = i4 < left + i6 ? 1 : 0;
        if (i5 < coordinatorLayout.getTop() + i6) {
            i7 |= 4;
        }
        if (i4 > coordinatorLayout.getRight() - i6) {
            i7 |= 2;
        }
        if (i5 > coordinatorLayout.getBottom() - i6) {
            i7 |= 8;
        }
        iArr7[i2] = i7;
        this.f10099k |= 1 << i2;
    }

    public final void m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            int pointerId = motionEvent.getPointerId(i2);
            if (i(pointerId)) {
                float x = motionEvent.getX(i2);
                float y = motionEvent.getY(i2);
                this.f10094f[pointerId] = x;
                this.f10095g[pointerId] = y;
            }
        }
    }

    public final void n(int i2) {
        this.t.removeCallbacks(this.u);
        if (this.f10090a != i2) {
            this.f10090a = i2;
            this.q.O(i2);
            if (this.f10090a == 0) {
                this.r = null;
            }
        }
    }

    public final boolean o(int i2, int i3) {
        if (this.s) {
            return h(i2, i3, (int) this.f10100l.getXVelocity(this.f10091c), (int) this.f10100l.getYVelocity(this.f10091c));
        }
        defpackage.e.f("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    public final boolean p(MotionEvent motionEvent) {
        View viewG;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f10100l == null) {
            this.f10100l = VelocityTracker.obtain();
        }
        this.f10100l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            l(x, y, pointerId);
            View viewG2 = g((int) x, (int) y);
            if (viewG2 == this.r && this.f10090a == 2) {
                q(viewG2, pointerId);
            }
            int i2 = this.f10096h[pointerId];
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                l(x2, y2, pointerId2);
                int i3 = this.f10090a;
                if (i3 == 0) {
                    int i4 = this.f10096h[pointerId2];
                } else if (i3 == 2 && (viewG = g((int) x2, (int) y2)) == this.r) {
                    q(viewG, pointerId2);
                }
            } else if (actionMasked == 6) {
                d(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f10092d != null && this.f10093e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i5 = 0; i5 < pointerCount; i5++) {
                int pointerId3 = motionEvent.getPointerId(i5);
                if (i(pointerId3)) {
                    float x3 = motionEvent.getX(i5);
                    float y3 = motionEvent.getY(i5);
                    float f2 = x3 - this.f10092d[pointerId3];
                    float f3 = y3 - this.f10093e[pointerId3];
                    View viewG3 = g((int) x3, (int) y3);
                    boolean z = viewG3 != null && c(viewG3, f2, f3);
                    if (!z) {
                        Math.abs(f2);
                        Math.abs(f3);
                        int i6 = this.f10096h[pointerId3];
                        Math.abs(f3);
                        Math.abs(f2);
                        int i7 = this.f10096h[pointerId3];
                        Math.abs(f2);
                        Math.abs(f3);
                        int i8 = this.f10096h[pointerId3];
                        Math.abs(f3);
                        Math.abs(f2);
                        int i9 = this.f10096h[pointerId3];
                        if (this.f10090a != 1) {
                            break;
                        }
                    } else {
                        int left = viewG3.getLeft();
                        in.swiggy.android.commons.utils.c cVar = this.q;
                        int iR = cVar.r(viewG3, ((int) f2) + left);
                        int top = viewG3.getTop();
                        int iS = cVar.s(viewG3, ((int) f3) + top);
                        int iB = cVar.B(viewG3);
                        int iC = cVar.C();
                        if ((iB == 0 || (iB > 0 && iR == left)) && (iC == 0 || (iC > 0 && iS == top))) {
                            break;
                        }
                        Math.abs(f2);
                        Math.abs(f3);
                        int i10 = this.f10096h[pointerId3];
                        Math.abs(f3);
                        Math.abs(f2);
                        int i11 = this.f10096h[pointerId3];
                        Math.abs(f2);
                        Math.abs(f3);
                        int i12 = this.f10096h[pointerId3];
                        Math.abs(f3);
                        Math.abs(f2);
                        int i13 = this.f10096h[pointerId3];
                        if (this.f10090a != 1 || (z && q(viewG3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m(motionEvent);
        }
        return this.f10090a == 1;
    }

    public final boolean q(View view, int i2) {
        if (view == this.r && this.f10091c == i2) {
            return true;
        }
        if (view == null || !this.q.c0(view, i2)) {
            return false;
        }
        this.f10091c = i2;
        b(view, i2);
        return true;
    }
}
