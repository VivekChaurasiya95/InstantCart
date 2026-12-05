package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54365a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f54366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FinalPriceTooltipConfig f54367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.animated.carousel.compose.factory.a f54368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f54369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ToolTipTargetData f54370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f54371h;

    public k(String str, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, FinalPriceTooltipConfig finalPriceTooltipConfig, in.swiggy.android.widget.animated.carousel.compose.factory.a aVar, boolean z) {
        str.getClass();
        sharedPreferences.getClass();
        this.f54365a = str;
        this.b = iFeatureFlags;
        this.f54366c = sharedPreferences;
        this.f54367d = finalPriceTooltipConfig;
        this.f54368e = aVar;
        this.f54369f = z;
        this.f54371h = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 22));
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        ToolTipTargetData toolTipTargetData = this.f54370g;
        if (toolTipTargetData != null) {
            q1 q1Var = (q1) this.f54371h.getF87262a();
            q1Var.c(toolTipTargetData.a(), toolTipTargetData, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 14));
            q1Var.b(true);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        if (this.f54370g != null) {
            ((q1) this.f54371h.getF87262a()).b(false);
            if (u.f54445e) {
                this.f54368e.invoke(h.f54357a);
            }
        }
    }
}
