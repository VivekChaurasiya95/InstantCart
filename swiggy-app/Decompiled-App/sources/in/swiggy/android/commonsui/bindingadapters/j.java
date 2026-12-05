package in.swiggy.android.commonsui.bindingadapters;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.mxn.databinding.c2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements com.airbnb.lottie.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32184a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f32187e;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f32184a = i2;
        this.b = obj;
        this.f32185c = obj2;
        this.f32186d = obj3;
        this.f32187e = obj4;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f32184a;
        final int i3 = 0;
        Object obj2 = this.f32187e;
        Object obj3 = this.f32186d;
        Object obj4 = this.f32185c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) obj5;
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(8);
                ((DLSLottieAnimationView) obj4).setVisibility(8);
                ((AppCompatImageView) obj3).setVisibility(0);
                in.swiggy.android.commons.utils.w.l((String) obj2, (Throwable) obj);
                break;
            default:
                com.airbnb.lottie.d0 d0Var = (com.airbnb.lottie.d0) obj5;
                final Function1 function1 = (Function1) obj4;
                final c2 c2Var = (c2) obj3;
                final androidx.compose.runtime.internal.b bVar = (androidx.compose.runtime.internal.b) obj2;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                if (jVar != null) {
                    function1.invoke(Boolean.TRUE);
                    DLSLottieAnimationView dLSLottieAnimationView = c2Var.x;
                    FrameLayout frameLayout = c2Var.z;
                    dLSLottieAnimationView.setComposition(jVar);
                    dLSLottieAnimationView.setImageAssetsFolder("remote_lottie_images/");
                    dLSLottieAnimationView.j();
                    frameLayout.postDelayed(new Runnable() { // from class: in.swiggy.android.discovery.services.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            c2 c2Var2 = c2Var;
                            switch (i4) {
                                case 0:
                                    c2Var2.z.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(800L).start();
                                    c2Var2.z.animate().alpha(1.0f).setDuration(800L).start();
                                    break;
                                default:
                                    ViewPropertyAnimator viewPropertyAnimatorAnimate = c2Var2.z.animate();
                                    FrameLayout frameLayout2 = c2Var2.z;
                                    viewPropertyAnimatorAnimate.translationY(-frameLayout2.getResources().getDimensionPixelSize(in.swiggy.android.mxn.i.dimen_40dp)).setDuration(300L).start();
                                    frameLayout2.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                                    break;
                            }
                        }
                    }, 0L);
                    final int i4 = 1;
                    frameLayout.postDelayed(new Runnable() { // from class: in.swiggy.android.discovery.services.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            c2 c2Var2 = c2Var;
                            switch (i5) {
                                case 0:
                                    c2Var2.z.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(800L).start();
                                    c2Var2.z.animate().alpha(1.0f).setDuration(800L).start();
                                    break;
                                default:
                                    ViewPropertyAnimator viewPropertyAnimatorAnimate = c2Var2.z.animate();
                                    FrameLayout frameLayout2 = c2Var2.z;
                                    viewPropertyAnimatorAnimate.translationY(-frameLayout2.getResources().getDimensionPixelSize(in.swiggy.android.mxn.i.dimen_40dp)).setDuration(300L).start();
                                    frameLayout2.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                                    break;
                            }
                        }
                    }, 3700L);
                }
                d0Var.a(new com.airbnb.lottie.z() { // from class: in.swiggy.android.discovery.services.r
                    @Override // com.airbnb.lottie.z
                    public final void onResult(Object obj6) {
                        View view;
                        Throwable th = (Throwable) obj6;
                        function1.invoke(Boolean.FALSE);
                        androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
                        if (zVar != null && (view = zVar.f10142e) != null) {
                            view.setVisibility(8);
                        }
                        in.swiggy.android.commons.utils.w.l("LottieBindingAdapter", th);
                    }
                });
                break;
        }
    }
}
