package in.swiggy.android.view.filtergroup;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public class e extends r implements in.swiggy.android.listingkit.interfaces.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.active.c f68217a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f68219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f68220e;

    public e(in.swiggy.android.dls.filterchip.active.c cVar, String str, String str2, Function0 function0, a aVar) {
        str.getClass();
        this.f68217a = cVar;
        this.b = str;
        this.f68218c = str2;
        this.f68219d = function0;
        this.f68220e = aVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        View view = this.f68217a.f45034d;
        LottieAnimationView lottieAnimationView = view instanceof LottieAnimationView ? (LottieAnimationView) view : null;
        if (lottieAnimationView != null) {
            LottieAnimationView lottieAnimationView2 = lottieAnimationView.isAttachedToWindow() ? lottieAnimationView : null;
            if (lottieAnimationView2 != null) {
                if (z) {
                    a aVar = this.f68220e;
                    if (aVar != null ? aVar.E3() : false) {
                        lottieAnimationView2.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        lottieAnimationView2.postDelayed(new in.swiggy.android.splashrevamped.helper.e(8, lottieAnimationView2, this), 50L);
                        return;
                    }
                }
                lottieAnimationView2.setProgress(1.0f);
                lottieAnimationView2.i();
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.view.filtergroup.r
    public String b() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }
}
