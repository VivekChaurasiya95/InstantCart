package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends b1 implements h1 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final androidx.appcompat.app.y B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11589a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f11590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f11591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f11594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f11595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f11597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11600m;
    public int n;
    public int o;
    public float p;
    public final RecyclerView s;
    public final ValueAnimator z;
    public int q = 0;
    public int r = 0;
    public boolean t = false;
    public boolean u = false;
    public int v = 0;
    public int w = 0;
    public final int[] x = new int[2];
    public final int[] y = new int[2];

    public x(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i2, int i3, int i4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        this.z = valueAnimatorOfFloat;
        this.A = 0;
        androidx.appcompat.app.y yVar = new androidx.appcompat.app.y(this, 12);
        this.B = yVar;
        u uVar = new u(this, 0);
        this.f11590c = stateListDrawable;
        this.f11591d = drawable;
        this.f11594g = stateListDrawable2;
        this.f11595h = drawable2;
        this.f11592e = Math.max(i2, stateListDrawable.getIntrinsicWidth());
        this.f11593f = Math.max(i2, drawable.getIntrinsicWidth());
        this.f11596i = Math.max(i2, stateListDrawable2.getIntrinsicWidth());
        this.f11597j = Math.max(i2, drawable2.getIntrinsicWidth());
        this.f11589a = i3;
        this.b = i4;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new v(this));
        valueAnimatorOfFloat.addUpdateListener(new w(this, 0));
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.l0(this);
            this.s.o0(this);
            this.s.p0(uVar);
            this.s.removeCallbacks(yVar);
        }
        this.s = recyclerView;
        recyclerView.h(this);
        this.s.k(this);
        this.s.l(uVar);
    }

    public static int h(float f2, float f3, int[] iArr, int i2, int i3, int i4) {
        int i5 = iArr[1] - iArr[0];
        if (i5 != 0) {
            int i6 = i2 - i4;
            int i7 = (int) (((f3 - f2) / i5) * i6);
            int i8 = i3 + i7;
            if (i8 < i6 && i8 >= 0) {
                return i7;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.h1
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            boolean zF = f(motionEvent.getX(), motionEvent.getY());
            if (zG || zF) {
                if (zF) {
                    this.w = 1;
                    this.p = (int) motionEvent.getX();
                } else if (zG) {
                    this.w = 2;
                    this.f11600m = (int) motionEvent.getY();
                }
                i(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.v == 2) {
            this.f11600m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i(1);
            this.w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.v == 2) {
            j();
            int i2 = this.w;
            RecyclerView recyclerView2 = this.s;
            int i3 = this.b;
            if (i2 == 1) {
                float x = motionEvent.getX();
                int[] iArr = this.y;
                iArr[0] = i3;
                int i4 = this.q - i3;
                iArr[1] = i4;
                float fMax = Math.max(i3, Math.min(i4, x));
                if (Math.abs(this.o - fMax) >= 2.0f) {
                    int iH = h(this.p, fMax, iArr, recyclerView2.computeHorizontalScrollRange(), recyclerView2.computeHorizontalScrollOffset(), this.q);
                    if (iH != 0) {
                        recyclerView2.scrollBy(iH, 0);
                    }
                    this.p = fMax;
                }
            }
            if (this.w == 2) {
                float y = motionEvent.getY();
                int[] iArr2 = this.x;
                iArr2[0] = i3;
                int i5 = this.r - i3;
                iArr2[1] = i5;
                float fMax2 = Math.max(i3, Math.min(i5, y));
                if (Math.abs(this.f11599l - fMax2) < 2.0f) {
                    return;
                }
                int iH2 = h(this.f11600m, fMax2, iArr2, recyclerView2.computeVerticalScrollRange(), recyclerView2.computeVerticalScrollOffset(), this.r);
                if (iH2 != 0) {
                    recyclerView2.scrollBy(0, iH2);
                }
                this.f11600m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.h1
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i2 = this.v;
        if (i2 != 1) {
            return i2 == 2;
        }
        boolean zG = g(motionEvent.getX(), motionEvent.getY());
        boolean zF = f(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zG && !zF) {
            return false;
        }
        if (zF) {
            this.w = 1;
            this.p = (int) motionEvent.getX();
        } else if (zG) {
            this.w = 2;
            this.f11600m = (int) motionEvent.getY();
        }
        i(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void e(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        int i2 = this.q;
        RecyclerView recyclerView2 = this.s;
        if (i2 != recyclerView2.getWidth() || this.r != recyclerView2.getHeight()) {
            this.q = recyclerView2.getWidth();
            this.r = recyclerView2.getHeight();
            i(0);
            return;
        }
        if (this.A != 0) {
            if (this.t) {
                int i3 = this.q;
                int i4 = this.f11592e;
                int i5 = i3 - i4;
                int i6 = this.f11599l;
                int i7 = this.f11598k;
                int i8 = i6 - (i7 / 2);
                StateListDrawable stateListDrawable = this.f11590c;
                stateListDrawable.setBounds(0, 0, i4, i7);
                int i9 = this.f11593f;
                int i10 = this.r;
                Drawable drawable = this.f11591d;
                drawable.setBounds(0, 0, i9, i10);
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i4, i8);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i4, -i8);
                } else {
                    canvas.translate(i5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    drawable.draw(canvas);
                    canvas.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i8);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i5, -i8);
                }
            }
            if (this.u) {
                int i11 = this.r;
                int i12 = this.f11596i;
                int i13 = i11 - i12;
                int i14 = this.o;
                int i15 = this.n;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable2 = this.f11594g;
                stateListDrawable2.setBounds(0, 0, i15, i12);
                int i17 = this.q;
                int i18 = this.f11597j;
                Drawable drawable2 = this.f11595h;
                drawable2.setBounds(0, 0, i17, i18);
                canvas.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i13);
                drawable2.draw(canvas);
                canvas.translate(i16, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i16, -i13);
            }
        }
    }

    public final boolean f(float f2, float f3) {
        if (f3 < this.r - this.f11596i) {
            return false;
        }
        int i2 = this.o;
        int i3 = this.n;
        return f2 >= ((float) (i2 - (i3 / 2))) && f2 <= ((float) ((i3 / 2) + i2));
    }

    public final boolean g(float f2, float f3) {
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        int layoutDirection = this.s.getLayoutDirection();
        int i2 = this.f11592e;
        if (layoutDirection == 1) {
            if (f2 > i2) {
                return false;
            }
        } else if (f2 < this.q - i2) {
            return false;
        }
        int i3 = this.f11599l;
        int i4 = this.f11598k / 2;
        return f3 >= ((float) (i3 - i4)) && f3 <= ((float) (i4 + i3));
    }

    public final void i(int i2) {
        RecyclerView recyclerView = this.s;
        androidx.appcompat.app.y yVar = this.B;
        StateListDrawable stateListDrawable = this.f11590c;
        if (i2 == 2 && this.v != 2) {
            stateListDrawable.setState(C);
            recyclerView.removeCallbacks(yVar);
        }
        if (i2 == 0) {
            recyclerView.invalidate();
        } else {
            j();
        }
        if (this.v == 2 && i2 != 2) {
            stateListDrawable.setState(D);
            recyclerView.removeCallbacks(yVar);
            recyclerView.postDelayed(yVar, 1200L);
        } else if (i2 == 1) {
            recyclerView.removeCallbacks(yVar);
            recyclerView.postDelayed(yVar, 1500L);
        }
        this.v = i2;
    }

    public final void j() {
        int i2 = this.A;
        ValueAnimator valueAnimator = this.z;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
