package in.swiggy.android.feature.home.stackedwidget;

import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f49082a;
    public final /* synthetic */ StackedItemViewPager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f49083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f49084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f49085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f49086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f49087g;

    public /* synthetic */ e(boolean z, StackedItemViewPager stackedItemViewPager, FrameLayout frameLayout, FrameLayout frameLayout2, boolean z2, float f2, float f3) {
        this.f49082a = z;
        this.b = stackedItemViewPager;
        this.f49083c = frameLayout;
        this.f49084d = frameLayout2;
        this.f49085e = z2;
        this.f49086f = f2;
        this.f49087g = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = StackedItemViewPager.f49067j;
        boolean z = this.f49082a;
        FrameLayout frameLayout = this.f49083c;
        FrameLayout frameLayout2 = this.f49084d;
        if (z) {
            StackedItemViewPager stackedItemViewPager = this.b;
            if (this.f49085e) {
                DecelerateInterpolator decelerateInterpolator = stackedItemViewPager.f49068a;
                frameLayout.animate().cancel();
                frameLayout.bringToFront();
                frameLayout.setAlpha(1.0f);
                frameLayout.setVisibility(0);
                frameLayout.setTranslationX(this.f49086f);
                frameLayout.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(stackedItemViewPager.f49069c).setInterpolator(decelerateInterpolator).setListener(null).start();
                if (frameLayout2 != null) {
                    frameLayout2.animate().cancel();
                    frameLayout2.setVisibility(0);
                    frameLayout2.setAlpha(1.0f);
                    frameLayout2.animate().translationX(this.f49087g).setInterpolator(decelerateInterpolator).setListener(new f(1, frameLayout2)).setDuration(stackedItemViewPager.f49069c).start();
                }
            } else {
                frameLayout.bringToFront();
                frameLayout.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.animate().alpha(1.0f).setDuration(stackedItemViewPager.b).setListener(null).start();
                if (frameLayout2 != null) {
                    frameLayout2.animate().cancel();
                    frameLayout2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    frameLayout2.setAlpha(1.0f);
                    frameLayout2.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new f(0, frameLayout2)).setDuration(stackedItemViewPager.b).start();
                }
            }
        } else {
            frameLayout.bringToFront();
            frameLayout.setAlpha(1.0f);
            frameLayout.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            frameLayout.setVisibility(0);
            if (frameLayout2 != null) {
                frameLayout2.animate().cancel();
                frameLayout2.setAlpha(1.0f);
                frameLayout2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout2.setVisibility(8);
            }
        }
        return Unit.f87273a;
    }
}
