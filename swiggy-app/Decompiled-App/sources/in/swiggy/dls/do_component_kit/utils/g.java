package in.swiggy.dls.do_component_kit.utils;

import android.view.MotionEvent;
import android.view.View;
import androidx.concurrent.futures.q;
import androidx.viewpager2.widget.ViewPager2;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager2 f83268a;
    public final in.swiggy.dls.do_component_kit.view.recyclerview.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f83270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u1 f83271e;

    public g(ViewPager2 viewPager2, in.swiggy.dls.do_component_kit.view.recyclerview.a aVar, boolean z) {
        viewPager2.getClass();
        aVar.getClass();
        this.f83268a = viewPager2;
        this.b = aVar;
        this.f83269c = z;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f83270d = n.a(m.f88127a);
        if (viewPager2.getChildCount() > 0) {
            viewPager2.getChildAt(0).setOnTouchListener(this);
        }
        viewPager2.addOnAttachStateChangeListener(this);
    }

    public final void a() {
        ViewPager2 viewPager2 = this.f83268a;
        viewPager2.removeOnAttachStateChangeListener(this);
        if (viewPager2.getChildCount() > 0) {
            viewPager2.getChildAt(0).setOnTouchListener(null);
        }
        u1 u1Var = this.f83271e;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f83271e = null;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if ((numValueOf == null || numValueOf.intValue() != 0) && (numValueOf == null || numValueOf.intValue() != 2)) {
            return false;
        }
        u1 u1Var = this.f83271e;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f83271e = null;
        this.f83271e = n.w(this.f83270d, null, null, new ViewPagerAutoScroller$resetAutoScroll$1(this, null), 3);
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        u1 u1Var = this.f83271e;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f83271e = null;
        this.f83271e = n.w(this.f83270d, null, null, new ViewPagerAutoScroller$startAutoScroll$1(this, null), 3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        u1 u1Var = this.f83271e;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f83271e = null;
    }
}
