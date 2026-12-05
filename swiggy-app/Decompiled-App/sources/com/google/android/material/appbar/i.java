package com.google.android.material.appbar;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.x0;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.core.provider.j f21880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f21881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f21886i;

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    @Override // androidx.coordinatorlayout.widget.b
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y;
        boolean z;
        OverScroller overScroller;
        View view2;
        int iFindPointerIndex;
        if (this.f21885h < 0) {
            this.f21885h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f21882e) {
            int i2 = this.f21883f;
            if (i2 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i2)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.f21884g) > this.f21885h) {
                    this.f21884g = y2;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f21883f = -1;
                    int x = (int) motionEvent.getX();
                    y = (int) motionEvent.getY();
                    WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).p;
                    if (weakReference == null) {
                    }
                    this.f21882e = z;
                    if (z) {
                        this.f21884g = y;
                        this.f21883f = motionEvent.getPointerId(0);
                        if (this.f21886i == null) {
                            this.f21886i = VelocityTracker.obtain();
                        }
                        overScroller = this.f21881d;
                        if (overScroller != null) {
                            this.f21881d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.f21886i;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f21883f = -1;
                int x2 = (int) motionEvent.getX();
                y = (int) motionEvent.getY();
                WeakReference weakReference2 = ((AppBarLayout.BaseBehavior) this).p;
                z = !(weakReference2 == null && ((view2 = (View) weakReference2.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.p(view, x2, y);
                this.f21882e = z;
                if (z) {
                    this.f21884g = y;
                    this.f21883f = motionEvent.getPointerId(0);
                    if (this.f21886i == null) {
                        this.f21886i = VelocityTracker.obtain();
                    }
                    overScroller = this.f21881d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.f21881d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.f21886i;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102 A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.b
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        i iVar = this;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(iVar.f21883f);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = iVar.f21884g - y;
                    iVar.f21884g = y;
                    iVar.v(coordinatorLayout, view, iVar.u() - i2, -((AppBarLayout) view).getDownNestedScrollRange(), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i3 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    iVar.f21883f = motionEvent.getPointerId(i3);
                    iVar.f21884g = (int) (motionEvent.getY(i3) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = iVar.f21886i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !iVar.f21882e || z;
        }
        VelocityTracker velocityTracker3 = iVar.f21886i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            iVar.f21886i.computeCurrentVelocity(1000);
            float yVelocity = iVar.f21886i.getYVelocity(iVar.f21883f);
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i4 = -appBarLayout.getTotalScrollRange();
            Runnable runnable = iVar.f21880c;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                iVar.f21880c = null;
            }
            if (iVar.f21881d == null) {
                iVar.f21881d = new OverScroller(view.getContext());
            }
            iVar.f21881d.fling(0, iVar.s(), 0, Math.round(yVelocity), 0, 0, i4, 0);
            if (iVar.f21881d.computeScrollOffset()) {
                androidx.core.provider.j jVar = new androidx.core.provider.j(this, coordinatorLayout, view, false, 13);
                iVar = this;
                iVar.f21880c = jVar;
                WeakHashMap weakHashMap = x0.f10008a;
                view.postOnAnimation(jVar);
            } else {
                ((AppBarLayout.BaseBehavior) iVar).z(coordinatorLayout, appBarLayout);
                if (appBarLayout.f21848k) {
                    appBarLayout.f(appBarLayout.g(AppBarLayout.BaseBehavior.x(coordinatorLayout)));
                }
            }
            z = true;
        }
        iVar.f21882e = false;
        iVar.f21883f = -1;
        velocityTracker = iVar.f21886i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            iVar.f21886i = null;
        }
        velocityTracker2 = iVar.f21886i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (iVar.f21882e) {
        }
        z = false;
        iVar.f21882e = false;
        iVar.f21883f = -1;
        velocityTracker = iVar.f21886i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            iVar.f21886i = null;
        }
        velocityTracker2 = iVar.f21886i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (iVar.f21882e) {
        }
    }

    public abstract int u();

    public abstract int v(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4);
}
