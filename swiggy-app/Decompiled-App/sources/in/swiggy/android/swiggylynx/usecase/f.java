package in.swiggy.android.swiggylynx.usecase;

import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LynxActivity f66043a;
    public final Lazy b;

    public f(LynxActivity lynxActivity) {
        LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
        this.f66043a = lynxActivity;
        this.b = LazyKt.lazy(new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(27));
    }

    public final void a() {
        if (e() && in.swiggy.android.swiggylynx.utils.e.b()) {
            ImageView imageView = (ImageView) this.f66043a.findViewById(in.swiggy.android.swiggylynx.e.botdOnboardingImage);
            imageView.getViewTreeObserver().addOnPreDrawListener(new androidx.core.splashscreen.b(4, this, imageView));
        }
    }

    public final FrameLayout b() {
        return (FrameLayout) this.f66043a.findViewById(in.swiggy.android.swiggylynx.e.botdOnboardingContainer);
    }

    public final void c() {
        if (e() && in.swiggy.android.swiggylynx.utils.e.b()) {
            LynxActivity lynxActivity = this.f66043a;
            lynxActivity.getWindow().setBackgroundDrawable(null);
            Window window = lynxActivity.getWindow();
            if (window != null) {
                com.facebook.appevents.c.b0(window, false);
                window.setStatusBarColor(0);
            }
        }
    }

    public final void d() {
        n.w(LifecycleOwnerKt.getLifecycleScope(this.f66043a), null, null, new LynxBrandOfTheDayUseCase$hideBotdOnboardingContainer$1(this, null), 3);
    }

    public final boolean e() {
        String stringExtra = this.f66043a.getIntent().getStringExtra("is_botd_flow");
        if (stringExtra != null) {
            return j.O(stringExtra, false);
        }
        return false;
    }

    public final boolean f() {
        FrameLayout frameLayoutB = b();
        if (frameLayoutB != null && frameLayoutB.getVisibility() == 8) {
            return false;
        }
        FrameLayout frameLayoutB2 = b();
        return (frameLayoutB2 != null ? frameLayoutB2.getAlpha() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void g() {
        if (e() && in.swiggy.android.swiggylynx.utils.e.b()) {
            this.f66043a.postponeEnterTransition();
        }
    }

    public final boolean h() {
        return in.swiggy.android.swiggylynx.utils.e.b() && e();
    }

    public final void i() {
        FrameLayout frameLayoutB = b();
        if (frameLayoutB != null) {
            frameLayoutB.setVisibility(0);
        }
        FrameLayout frameLayoutB2 = b();
        if (frameLayoutB2 != null) {
            frameLayoutB2.setAlpha(1.0f);
        }
        FrameLayout frameLayout = (FrameLayout) this.f66043a.findViewById(in.swiggy.android.swiggylynx.e.webContainer);
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }
}
