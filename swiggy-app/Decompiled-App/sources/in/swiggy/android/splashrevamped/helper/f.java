package in.swiggy.android.splashrevamped.helper;

import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.x;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.splashrevamped.view.CorneredIconView;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SplashLocationFragmentRevamped f64641a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CorneredIconView f64642c;

    public f(SplashLocationFragmentRevamped splashLocationFragmentRevamped, g gVar, CorneredIconView corneredIconView) {
        this.f64641a = splashLocationFragmentRevamped;
        this.b = gVar;
        this.f64642c = corneredIconView;
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public final void a(MotionLayout motionLayout, int i2, int i3, float f2) {
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public final void b(MotionLayout motionLayout) {
        ((in.swiggy.android.splash_revamped.databinding.d) this.f64641a.t1()).A.setBackground(null);
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public final void h(int i2, MotionLayout motionLayout) {
        int i3 = in.swiggy.android.splash_revamped.c.middle;
        g gVar = this.b;
        SplashLocationFragmentRevamped splashLocationFragmentRevamped = this.f64641a;
        if (i2 == i3) {
            n.w(LifecycleOwnerKt.getLifecycleScope(gVar.f64643a), null, null, new SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$1(splashLocationFragmentRevamped, null), 3);
        } else if (i2 == in.swiggy.android.splash_revamped.c.shimmer) {
            ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).m4();
        } else if (i2 == in.swiggy.android.splash_revamped.c.end) {
            n.w(LifecycleOwnerKt.getLifecycleScope(gVar.f64643a), null, null, new SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$2(this.f64642c, splashLocationFragmentRevamped, null), 3);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public final void j(MotionLayout motionLayout) {
    }
}
