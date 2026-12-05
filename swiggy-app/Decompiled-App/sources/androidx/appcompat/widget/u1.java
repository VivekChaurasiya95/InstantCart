package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f823a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t1 f826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t1 f827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f830i = new int[2];

    public u1(View view) {
        this.f825d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f823a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.b = tapTimeout;
        this.f824c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        t1 t1Var = this.f827f;
        View view = this.f825d;
        if (t1Var != null) {
            view.removeCallbacks(t1Var);
        }
        t1 t1Var2 = this.f826e;
        if (t1Var2 != null) {
            view.removeCallbacks(t1Var2);
        }
    }

    public abstract androidx.appcompat.view.menu.d0 b();

    public abstract boolean c();

    public boolean d() {
        androidx.appcompat.view.menu.d0 d0VarB = b();
        if (d0VarB == null || !d0VarB.a()) {
            return true;
        }
        d0VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        r1 r1VarO;
        boolean z2 = this.f828g;
        View view2 = this.f825d;
        if (z2) {
            androidx.appcompat.view.menu.d0 d0VarB = b();
            if (d0VarB != null && d0VarB.a() && (r1VarO = d0VarB.o()) != null && r1VarO.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f830i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                r1VarO.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = r1VarO.b(motionEventObtainNoHistory, this.f829h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f829h = motionEvent.getPointerId(0);
                    if (this.f826e == null) {
                        this.f826e = new t1(this, 0);
                    }
                    view2.postDelayed(this.f826e, this.b);
                    if (this.f827f == null) {
                        this.f827f = new t1(this, 1);
                    }
                    view2.postDelayed(this.f827f, this.f824c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f829h);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f2 = this.f823a;
                        float f3 = -f2;
                        if (x < f3 || y < f3 || x >= (view2.getRight() - view2.getLeft()) + f2 || y >= (view2.getBottom() - view2.getTop()) + f2) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f828g = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f828g = false;
        this.f829h = -1;
        t1 t1Var = this.f826e;
        if (t1Var != null) {
            this.f825d.removeCallbacks(t1Var);
        }
    }
}
