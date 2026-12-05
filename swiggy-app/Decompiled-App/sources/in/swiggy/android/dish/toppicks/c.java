package in.swiggy.android.dish.toppicks;

import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends c0 {
    public final MenuItemV2Entity o3;
    public final io.reactivex.internal.disposables.a p3;
    public final in.swiggy.android.tejas.feature.menu.carousel.model.b q3;
    public final AnalyticsData r3;
    public final int s3;
    public int t3;
    public int u3;
    public String v3;
    public final Lazy w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MenuItemV2Entity menuItemV2Entity, io.reactivex.internal.disposables.a aVar, in.swiggy.android.tejas.feature.menu.carousel.model.b bVar, AnalyticsData analyticsData, int i2, String str, d0 d0Var) {
        super(menuItemV2Entity, d0Var, analyticsData, null, aVar, false, null, 232);
        aVar.getClass();
        this.o3 = menuItemV2Entity;
        this.p3 = aVar;
        this.q3 = bVar;
        this.r3 = analyticsData;
        this.s3 = i2;
        this.v3 = str;
        this.w3 = LazyKt.lazy(new l(19, d0Var, this));
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final String T3() {
        return this.v3;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final void Z3(String str) {
        this.v3 = str;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0
    public final String f4() {
        return null;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        d0 d0Var = this.M;
        this.t3 = d0Var.f43522a.d().n(g.dimen_290dp);
        this.u3 = d0Var.f43522a.d().n(g.dimen_300dp);
        this.A.f(true);
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.r3;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String context;
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        AnalyticsData analyticsData = this.r3;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String str = this.o3.getData().getMenuItem().mId;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        k().a(aVarK.s(screenName, "impression-item", str, this.s3, U3(context), analyticsData != null ? analyticsData.getExtraData() : null));
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0
    public final io.reactivex.internal.disposables.a n4() {
        return this.p3;
    }
}
