package in.swiggy.dls.componentkit.util;

import android.animation.Animator;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.n;
import in.swiggy.android.commonsui.utils.r;
import in.swiggy.android.commonsui.utils.s;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.o;
import in.swiggy.android.dls.p;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.menuitem.d0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LottieAnimationView f82233a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f82235d;

    public b(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.getClass();
        this.f82233a = lottieAnimationView;
        this.b = o.imagecard_like_animation;
        this.f82234c = o.imagecard_unlike_animation;
    }

    public final void a() {
        this.f82235d++;
        this.f82233a.f();
    }

    public final void b(in.swiggy.android.dls.c cVar, Animator.AnimatorListener animatorListener) {
        Function0 function0;
        LottieAnimationView lottieAnimationView = this.f82233a;
        lottieAnimationView.setClickable(true);
        if (cVar != null && (function0 = cVar.b) != null) {
            function0.invoke();
        }
        lottieAnimationView.l(animatorListener);
    }

    public final void c(boolean z, float f2, in.swiggy.android.dls.c cVar, Function0 function0, Function0 function1) {
        LottieAnimationView lottieAnimationView = this.f82233a;
        lottieAnimationView.setElevation(lottieAnimationView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small) + f2);
        lottieAnimationView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.android.widget.grid.meals.view.di.a.C(lottieAnimationView, Haptic.Weak);
        long j2 = this.f82235d + 1;
        this.f82235d = j2;
        n.h(lottieAnimationView.getContext(), z ? this.b : this.f82234c).b(new r(j2, this, function0, cVar, function1));
    }

    public final void d(in.swiggy.android.dls.c cVar, boolean z) {
        int i2 = z ? this.f82234c : this.b;
        LottieAnimationView lottieAnimationView = this.f82233a;
        if (lottieAnimationView.f13953e.l()) {
            return;
        }
        long j2 = this.f82235d + 1;
        this.f82235d = j2;
        n.h(lottieAnimationView.getContext(), i2).b(new s(j2, this, 1));
        lottieAnimationView.setClickable(true);
        String string = lottieAnimationView.getResources().getString(z ? l.dls_ck_added_as_favourite_description : l.dls_ck_favorite_button_description);
        string.getClass();
        String string2 = lottieAnimationView.getResources().getString(z ? l.dls_ck_remove_from_favorites_action : l.dls_ck_add_as_favourite_action);
        string2.getClass();
        if (cVar != null) {
            Function0 function0 = cVar.f44037c;
            in.swiggy.android.dls.a aVar = function0 != null ? (in.swiggy.android.dls.a) function0.invoke() : null;
            if (aVar != null) {
                lottieAnimationView.setContentDescription(aVar.f43904a);
                in.swiggy.android.discovery.b.O(lottieAnimationView, aVar.b, null, null, null, null, 126);
            } else {
                lottieAnimationView.setContentDescription(string);
                in.swiggy.android.discovery.b.O(lottieAnimationView, string2, null, null, null, null, 126);
            }
        }
    }

    public final void e(in.swiggy.android.dls.c cVar, boolean z) {
        if (cVar != null) {
            LottieAnimationView lottieAnimationView = this.f82233a;
            String string = lottieAnimationView.getResources().getString(z ? p.added_as_favorite_announcement : p.removed_from_favorites_announcement);
            string.getClass();
            Function0 function0 = cVar.f44038d;
            if (function0 != null) {
                lottieAnimationView.announceForAccessibility((CharSequence) function0.invoke());
            } else {
                lottieAnimationView.announceForAccessibility(string);
            }
        }
        d(cVar, z);
    }

    public final void f(float f2, in.swiggy.android.dls.c cVar) {
        LottieAnimationView lottieAnimationView = this.f82233a;
        lottieAnimationView.setElevation(f2 + lottieAnimationView.getContext().getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small));
        lottieAnimationView.setOnClickListener(new d0(8, this, cVar));
    }
}
