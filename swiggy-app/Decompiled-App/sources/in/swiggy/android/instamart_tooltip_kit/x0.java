package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54459a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f54460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f54461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f54462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f54463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f54464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f54465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f54466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ToolTipTargetData f54467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f54468k;

    public x0(String str, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.a aVar, AnalyticsData analyticsData, Function1 function1, boolean z) {
        iFeatureFlags.getClass();
        this.f54459a = str;
        this.b = kVar;
        this.f54460c = iFeatureFlags;
        this.f54461d = sharedPreferences;
        this.f54462e = aVar;
        this.f54463f = analyticsData;
        this.f54464g = function1;
        this.f54465h = z;
        this.f54466i = new ArrayList();
        this.f54468k = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 25));
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        ToolTipTargetData toolTipTargetData = this.f54467j;
        if (toolTipTargetData != null) {
            q1 q1Var = (q1) this.f54468k.getF87262a();
            q1Var.c(toolTipTargetData.a(), toolTipTargetData, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 17));
            u.f54447g = false;
            if (u.f54446f) {
                return;
            }
            q1Var.b(true);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        if (this.f54467j != null) {
            ((q1) this.f54468k.getF87262a()).b(false);
            if (u.f54445e) {
                this.f54464g.invoke(u0.f54454a);
            }
        }
    }
}
