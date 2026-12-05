package in.swiggy.dls.im.componentkit.utils;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.n;
import in.swiggy.android.dls.h;
import in.swiggy.dls.componentkit.menuitem.d0;
import kotlin.jvm.functions.Function0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LottieAnimationView f84333a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.clusterwidget.b f84337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f84338g;

    public c(LottieAnimationView lottieAnimationView, boolean z, int i2) {
        boolean z2 = (i2 & 2) == 0;
        z = (i2 & 4) != 0 ? false : z;
        lottieAnimationView.getClass();
        this.f84333a = lottieAnimationView;
        this.b = z2;
        this.f84334c = z;
        this.f84335d = in.swiggy.dls.im.componentkit.f.add_wishlist_webp;
        this.f84336e = in.swiggy.dls.im.componentkit.f.remove_wishlist_webp;
    }

    public static final void a(c cVar, in.swiggy.android.dls.c cVar2) {
        Function0 function0;
        if (cVar2 != null && (function0 = cVar2.b) != null) {
            function0.invoke();
        }
        cVar.c();
        cVar.f84333a.setClickable(true);
    }

    public final void b() {
        c();
        LottieAnimationView lottieAnimationView = this.f84333a;
        lottieAnimationView.f();
        lottieAnimationView.setClickable(true);
    }

    public final void c() {
        in.swiggy.android.clusterwidget.b bVar = this.f84337f;
        LottieAnimationView lottieAnimationView = this.f84333a;
        if (bVar != null) {
            lottieAnimationView.l(bVar);
        }
        b bVar2 = this.f84338g;
        if (bVar2 != null) {
            lottieAnimationView.f13953e.b.removePauseListener(bVar2);
        }
    }

    public final void d(in.swiggy.android.dls.c cVar, boolean z) {
        Function0 function0;
        in.swiggy.android.dls.a aVar;
        Function0 function1;
        LottieAnimationView lottieAnimationView = this.f84333a;
        if (cVar != null && (function1 = cVar.f44038d) != null) {
            lottieAnimationView.announceForAccessibility((CharSequence) function1.invoke());
        }
        int i2 = z ? this.f84336e : this.f84335d;
        if (lottieAnimationView.f13953e.l()) {
            return;
        }
        n.h(lottieAnimationView.getContext(), i2).b(new com.swiggy.android.dw.renderer.view.ui.view.d(this, 8));
        lottieAnimationView.setClickable(true);
        if (cVar == null || (function0 = cVar.f44037c) == null || (aVar = (in.swiggy.android.dls.a) function0.invoke()) == null) {
            return;
        }
        lottieAnimationView.setContentDescription(aVar.f43904a);
        in.swiggy.android.widget.instamart.item.kit.marker.c.B(lottieAnimationView, aVar.b, CLConstants.DOT_SALT_DELIMETER, null, 124);
    }

    public final void e(float f2, in.swiggy.android.dls.c cVar) {
        c();
        LottieAnimationView lottieAnimationView = this.f84333a;
        Context context = lottieAnimationView.getContext();
        if (f2 > -1.0f) {
            lottieAnimationView.setElevation(f2 + context.getResources().getDimensionPixelSize(h.spacing_xx_small));
        }
        lottieAnimationView.setOnClickListener(new d0(17, this, cVar));
    }
}
