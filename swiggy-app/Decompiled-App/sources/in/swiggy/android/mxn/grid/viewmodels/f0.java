package in.swiggy.android.mxn.grid.viewmodels;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.viewpager2.widget.ViewPager2;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements androidx.viewpager2.widget.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager2 f59578a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f59579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f59580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SwipeDirection f59583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f59584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f59585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59586j;

    public f0(ViewPager2 viewPager2, int i2, float f2, float f3, boolean z) {
        viewPager2.getClass();
        this.f59578a = viewPager2;
        this.b = i2;
        this.f59579c = f2;
        this.f59580d = f3;
        this.f59581e = z;
        this.f59582f = 1;
        this.f59583g = SwipeDirection.NO_SWIPE;
        this.f59585i = 20.0f;
        int i3 = 3;
        viewPager2.setOffscreenPageLimit(3);
        viewPager2.post(new d0(this, 0));
        View childAt = viewPager2.getChildAt(0);
        if (childAt != null) {
            childAt.setOnTouchListener(new View.OnTouchListener() { // from class: in.swiggy.android.mxn.grid.viewmodels.e0
                /* JADX WARN: Code duplicated, block: B:10:0x0013  */
                /* JADX WARN: Code duplicated, block: B:12:0x0017  */
                /* JADX WARN: Code duplicated, block: B:14:0x0024  */
                /* JADX WARN: Code duplicated, block: B:15:0x0027  */
                /* JADX WARN: Code duplicated, block: B:17:0x002c  */
                /* JADX WARN: Code duplicated, block: B:18:0x002f  */
                /* JADX WARN: Code duplicated, block: B:21:0x0039 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:22:0x003a  */
                /* JADX WARN: Code duplicated, block: B:24:0x003e  */
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    float x;
                    float f4;
                    SwipeDirection swipeDirection;
                    int actionMasked = motionEvent.getActionMasked();
                    f0 f0Var = this.f59568a;
                    if (actionMasked == 0) {
                        if (!f0Var.f59586j) {
                            f0Var.f59584h = motionEvent.getX();
                            f0Var.f59586j = true;
                        }
                    } else if (actionMasked == 1) {
                        if (f0Var.f59586j) {
                            x = motionEvent.getX() - f0Var.f59584h;
                            f4 = f0Var.f59585i;
                            if (x > f4) {
                                swipeDirection = SwipeDirection.RIGHT;
                            } else if (x < (-f4)) {
                                swipeDirection = SwipeDirection.LEFT;
                            } else {
                                swipeDirection = SwipeDirection.NO_SWIPE;
                            }
                            f0Var.f59583g = swipeDirection;
                            f0Var.f59586j = false;
                            if (swipeDirection == SwipeDirection.NO_SWIPE) {
                                return true;
                            }
                        }
                    } else if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            if (f0Var.f59586j) {
                                x = motionEvent.getX() - f0Var.f59584h;
                                f4 = f0Var.f59585i;
                                if (x > f4) {
                                    swipeDirection = SwipeDirection.RIGHT;
                                } else if (x < (-f4)) {
                                    swipeDirection = SwipeDirection.LEFT;
                                } else {
                                    swipeDirection = SwipeDirection.NO_SWIPE;
                                }
                                f0Var.f59583g = swipeDirection;
                                f0Var.f59586j = false;
                                if (swipeDirection == SwipeDirection.NO_SWIPE) {
                                    return true;
                                }
                            }
                        }
                    } else if (!f0Var.f59586j) {
                        f0Var.f59584h = motionEvent.getX();
                        f0Var.f59586j = true;
                    }
                    return false;
                }
            });
        }
        viewPager2.f(new androidx.viewpager2.adapter.e(this, i3));
    }

    @Override // androidx.viewpager2.widget.k
    public final void c(View view, float f2) {
        float f3 = -Math.abs(f2);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.k(view, f3);
        float fA = ((-0.14f) * f2) + 1.0f;
        float fA2 = ((-0.2f) * f2) + 1.0f;
        float fA3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = this.f59581e;
        float fJ = z ? 0.0f : in.swiggy.android.menupage.fragment.g.j(-20.0f, view.getContext());
        if (f2 <= -1.0f) {
            view.setAlpha(z ? 0.0f : 1.0f);
            if (!z) {
                fA3 = fJ;
            }
            view.setTranslationX(fA3);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            return;
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f4 = f2 + 1.0f;
            if (!z) {
                fA3 = a1.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, f4, fJ);
            }
            view.setTranslationX(fA3);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setAlpha(1.0f);
            o0.k(view, Math.abs(f2));
            return;
        }
        if (f2 > 2.0f) {
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setAlpha(1.0f);
            return;
        }
        view.setScaleX(fA);
        if (!z && f2 > 1.0f) {
            fA = a1.a(f2, 1.0f, (((-0.11f) * f2) + 1.0f) - fA, fA);
        }
        view.setScaleY(fA);
        float fA4 = this.f59579c;
        if (!z && f2 > 1.0f) {
            fA4 = a1.a(f2, 1.0f, this.f59580d - fA4, fA4);
        }
        view.setTranslationX((-(view.getWidth() / fA4)) * f2);
        if (!z && f2 > 1.0f) {
            fA2 = a1.a(f2, 1.0f, (((-0.35f) * f2) + 1.0f) - fA2, fA2);
        }
        view.setAlpha(fA2);
    }
}
