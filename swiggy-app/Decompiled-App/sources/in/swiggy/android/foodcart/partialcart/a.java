package in.swiggy.android.foodcart.partialcart;

import android.widget.ImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.commonsui.utils.v;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LottieAnimationView f51155a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f51156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f51157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f51158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f51159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f51160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f51161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f51162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f51163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f51164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f51165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f51166m;
    public final androidx.appcompat.widget.c n;
    public final in.swiggy.android.floatingcta.c o;
    public final in.swiggy.android.floatingcta.c p;
    public final in.swiggy.android.commonsui.swipeslider.e q;

    public a(DLSLottieAnimationView dLSLottieAnimationView, ImageView imageView, ObservableBoolean observableBoolean, ObservableField observableField, ObservableBoolean observableBoolean2, ObservableField observableField2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, Function0 function0, Function0 function1, Function0 function2) {
        dLSLottieAnimationView.getClass();
        imageView.getClass();
        observableBoolean.getClass();
        observableField.getClass();
        observableBoolean2.getClass();
        observableField2.getClass();
        iVar.getClass();
        jVar.getClass();
        this.f51155a = dLSLottieAnimationView;
        this.b = imageView;
        this.f51156c = observableBoolean;
        this.f51157d = observableField;
        this.f51158e = observableBoolean2;
        this.f51159f = observableField2;
        this.f51160g = iVar;
        this.f51161h = jVar;
        this.f51162i = function0;
        this.f51163j = function1;
        this.f51164k = function2;
        this.n = new androidx.appcompat.widget.c(this, 14);
        this.o = new in.swiggy.android.floatingcta.c(1, new AipSavingsReinforcementViewBinder$lottieVisibilityCallback$1(0, this, a.class, "renderLottie", "renderLottie()V", 0));
        this.p = new in.swiggy.android.floatingcta.c(1, new AipSavingsReinforcementViewBinder$fallbackVisibilityCallback$1(0, this, a.class, "renderFallback", "renderFallback()V", 0));
        this.q = new in.swiggy.android.commonsui.swipeslider.e(this, 24);
    }

    public final void a() {
        if (this.f51165l) {
            return;
        }
        this.f51165l = true;
        this.f51155a.c(this.n);
        this.f51156c.z(this.o);
        this.f51158e.z(this.p);
        c();
        b();
    }

    public final void b() {
        boolean z = this.f51158e.b;
        ImageView imageView = this.b;
        if (!z) {
            imageView.clearAnimation();
            imageView.animate().cancel();
            in.swiggy.android.commonsui.swipeslider.e eVar = this.q;
            imageView.removeCallbacks(eVar);
            if (imageView.getVisibility() != 0) {
                eVar.run();
                return;
            } else {
                imageView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(500L).withEndAction(eVar).start();
                return;
            }
        }
        String str = (String) this.f51159f.e();
        if (str == null) {
            str = "";
        }
        if (StringsKt.T(str)) {
            return;
        }
        in.swiggy.android.feature.home.b bVar = new in.swiggy.android.feature.home.b(17, this, str);
        if (imageView.getWidth() > 0 && imageView.getHeight() > 0) {
            bVar.invoke();
        } else {
            imageView.setVisibility(4);
            imageView.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(7, imageView, this, bVar));
        }
    }

    public final void c() {
        boolean z = this.f51156c.b;
        LottieAnimationView lottieAnimationView = this.f51155a;
        if (!z) {
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            this.f51166m = null;
            return;
        }
        String str = (String) this.f51157d.e();
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (StringsKt.T(str2)) {
            return;
        }
        if (str2.equals(this.f51166m) && (lottieAnimationView.f13953e.l() || lottieAnimationView.getVisibility() == 0)) {
            return;
        }
        this.f51166m = str2;
        lottieAnimationView.setVisibility(0);
        ConcurrentHashMap concurrentHashMap = v.f32681a;
        v.e(this.f51155a, str2, 0, 1, null, false, "AipDiscountLottie", true, null, null);
    }

    public final void d() {
        if (this.f51165l) {
            this.f51165l = false;
            androidx.appcompat.widget.c cVar = this.n;
            LottieAnimationView lottieAnimationView = this.f51155a;
            lottieAnimationView.l(cVar);
            this.f51156c.y3(this.o);
            this.f51158e.y3(this.p);
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            this.f51166m = null;
            in.swiggy.android.commonsui.swipeslider.e eVar = this.q;
            ImageView imageView = this.b;
            imageView.removeCallbacks(eVar);
            imageView.clearAnimation();
            imageView.animate().cancel();
            imageView.setImageDrawable(null);
            imageView.setVisibility(8);
            imageView.setAlpha(1.0f);
        }
    }
}
