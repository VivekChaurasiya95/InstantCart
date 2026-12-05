package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.SharedPreferences;
import android.view.View;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56420a;
    public final /* synthetic */ AnimatorSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f56421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f56423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56426h;

    public /* synthetic */ o(AnimatorSet animatorSet, View view, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, int i2) {
        this.f56420a = i2;
        this.b = animatorSet;
        this.f56421c = view;
        this.f56422d = menuFragmentV4;
        this.f56423e = str;
        this.f56424f = kVar;
        this.f56425g = aVar;
        this.f56426h = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f56420a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f56420a;
        View view = this.f56421c;
        AnimatorSet animatorSet = this.b;
        switch (i2) {
            case 0:
                animatorSet.removeAllListeners();
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) view;
                dLSLottieAnimationView.setVisibility(8);
                dLSLottieAnimationView.k();
                u.f56471a.o(this.f56422d, this.f56423e, this.f56424f, this.f56425g, this.f56426h);
                break;
            case 1:
                animatorSet.removeAllListeners();
                ((DLSLottieAnimationView) view).setVisibility(8);
                u.f56471a.o(this.f56422d, this.f56423e, this.f56424f, this.f56425g, this.f56426h);
                break;
            default:
                animatorSet.removeAllListeners();
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) view;
                circularProgressIndicator.setProgress(100);
                circularProgressIndicator.setVisibility(0);
                u.f56471a.o(this.f56422d, this.f56423e, this.f56424f, this.f56425g, this.f56426h);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f56420a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f56420a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }
}
