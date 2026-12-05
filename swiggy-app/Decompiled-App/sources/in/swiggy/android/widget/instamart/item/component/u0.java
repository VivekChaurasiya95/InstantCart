package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LottieAnimationView f74104a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f74105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f74107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function0 f74109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f74110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f74111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f74112j;

    public u0(LottieAnimationView lottieAnimationView, Function1 function1) {
        SwitchItemAnimationController$1 switchItemAnimationController$1 = SwitchItemAnimationController$1.b;
        androidx.compose.animation.graphics.res.e eVar = new androidx.compose.animation.graphics.res.e(13);
        this.f74104a = lottieAnimationView;
        this.b = function1;
        this.f74105c = switchItemAnimationController$1;
        this.f74106d = eVar;
        lottieAnimationView.c(new androidx.recyclerview.widget.v(this, 4));
        lottieAnimationView.setFailureListener(new com.swiggy.android.dw.renderer.view.ui.view.d(this, 4));
    }

    public final void a(boolean z) {
        Function0 function0 = this.f74109g;
        Function0 function1 = this.f74110h;
        if (!z) {
            function1 = null;
        }
        Function0 function2 = this.f74111i;
        if (z) {
            function2 = null;
        }
        this.f74109g = null;
        this.f74110h = null;
        this.f74111i = null;
        if (function1 != null) {
            function1.invoke();
        }
        if (function2 != null) {
            function2.invoke();
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void b() {
        LottieAnimationView lottieAnimationView = this.f74104a;
        lottieAnimationView.animate().cancel();
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.setAlpha(1.0f);
        if (this.f74108f) {
            this.f74108f = false;
            this.b.invoke(Boolean.FALSE);
        }
        a(false);
    }

    public final boolean c(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        str.getClass();
        long jLongValue = ((Number) this.f74105c.invoke()).longValue();
        Long l2 = this.f74107e;
        if (l2 != null && jLongValue - l2.longValue() < 3000) {
            return false;
        }
        this.f74107e = Long.valueOf(jLongValue);
        long j2 = this.f74112j + 1;
        this.f74112j = j2;
        LottieAnimationView lottieAnimationView = this.f74104a;
        lottieAnimationView.animate().cancel();
        lottieAnimationView.f();
        a(false);
        this.f74109g = function1;
        this.f74110h = function2;
        this.f74111i = function3;
        String str2 = !StringsKt.T(str) ? str : null;
        if (str2 == null) {
            str2 = "Great Choice!";
        }
        String str3 = str2;
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        try {
            kotlin.jvm.functions.d dVar = this.f74106d;
            Context context = lottieAnimationView.getContext();
            context.getClass();
            dVar.invoke(context, "https://instamart-media-assets.swiggy.com/IM-PD-Assets/Switch/Final%20%20Lottie/switch_item_add.lottie", new androidx.compose.foundation.z(j2, this, function0, str3, 3), new androidx.compose.foundation.lazy.layout.c0(j2, this, 7));
            return true;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("SwitchItemAnimationController", e2);
            b();
            return true;
        }
    }

    public final void d() {
        this.f74107e = null;
        this.f74112j++;
        LottieAnimationView lottieAnimationView = this.f74104a;
        lottieAnimationView.animate().cancel();
        lottieAnimationView.f();
        lottieAnimationView.setAlpha(1.0f);
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (this.f74108f) {
            this.f74108f = false;
            this.b.invoke(Boolean.FALSE);
        }
        a(false);
    }
}
