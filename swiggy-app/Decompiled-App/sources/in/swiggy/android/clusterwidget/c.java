package in.swiggy.android.clusterwidget;

import android.animation.Animator;
import android.content.Context;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31133a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31134c;

    public /* synthetic */ c(Object obj, int i2, int i3) {
        this.f31133a = i3;
        this.f31134c = obj;
        this.b = i2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f31133a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
            case 4:
                break;
            default:
                animator.getClass();
                ViewPager2 viewPager2 = (ViewPager2) this.f31134c;
                if (viewPager2.e()) {
                    viewPager2.b();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f31133a;
        int i3 = this.b;
        Object obj = this.f31134c;
        switch (i2) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                Context context = lottieAnimationView.getContext();
                com.airbnb.lottie.j jVar = com.airbnb.lottie.n.j(context, i3, com.airbnb.lottie.n.p(context, i3)).f14140a;
                if (jVar != null) {
                    lottieAnimationView.setComposition(jVar);
                }
                lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lottieAnimationView.setClickable(true);
                lottieAnimationView.l(this);
                break;
            case 3:
                in.swiggy.android.mvvm.home.services.j jVar2 = (in.swiggy.android.mvvm.home.services.j) obj;
                jVar2.B = i3;
                ((in.swiggy.android.discovery.contextualtrigger.triggers.d) jVar2.b.get()).f(i3);
                break;
            case 4:
                break;
            default:
                animator.getClass();
                ViewPager2 viewPager2 = (ViewPager2) obj;
                if (viewPager2.e()) {
                    viewPager2.b();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f31133a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
            case 4:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f31133a;
        int i3 = this.b;
        Object obj = this.f31134c;
        switch (i2) {
            case 0:
                ClusterWidget clusterWidget = (ClusterWidget) obj;
                clusterWidget.setVisibility(0);
                clusterWidget.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                com.bumptech.glide.f.n(100L, new com.example.widget_inline_filters.databinding.b(clusterWidget, 2));
                clusterWidget.setMaxHeight(i3);
                break;
            case 1:
                animator.getClass();
                ((in.swiggy.android.commonsui.view.storyView.utils.b) obj).f32982e.s(i3);
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                break;
            case 4:
                ((in.swiggy.android.track.v4.service.l) obj).f67267c.D1().o(i3);
                break;
            default:
                animator.getClass();
                ViewPager2 viewPager2 = (ViewPager2) obj;
                if (!viewPager2.a()) {
                    animator.cancel();
                    viewPager2.i(i3, true);
                }
                break;
        }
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
