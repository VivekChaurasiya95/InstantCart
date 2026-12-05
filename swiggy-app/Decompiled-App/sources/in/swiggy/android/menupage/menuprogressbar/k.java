package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.SharedPreferences;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56398a;
    public final /* synthetic */ AnimatorSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f56400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56403g;

    public /* synthetic */ k(AnimatorSet animatorSet, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, int i2) {
        this.f56398a = i2;
        this.b = animatorSet;
        this.f56399c = menuFragmentV4;
        this.f56400d = str;
        this.f56401e = kVar;
        this.f56402f = aVar;
        this.f56403g = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f56398a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f56398a;
        AnimatorSet animatorSet = this.b;
        switch (i2) {
            case 0:
                animatorSet.removeAllListeners();
                u.f56471a.o(this.f56399c, this.f56400d, this.f56401e, this.f56402f, this.f56403g);
                break;
            case 1:
                animatorSet.removeAllListeners();
                u.f56471a.o(this.f56399c, this.f56400d, this.f56401e, this.f56402f, this.f56403g);
                break;
            case 2:
                animatorSet.removeAllListeners();
                u.f56471a.o(this.f56399c, this.f56400d, this.f56401e, this.f56402f, this.f56403g);
                break;
            case 3:
                animatorSet.removeAllListeners();
                u.f56471a.o(this.f56399c, this.f56400d, this.f56401e, this.f56402f, this.f56403g);
                break;
            default:
                animatorSet.removeAllListeners();
                u.f56471a.o(this.f56399c, this.f56400d, this.f56401e, this.f56402f, this.f56403g);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f56398a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f56398a;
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

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }
}
