package in.swiggy.android.widget.griddishfirst;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.view.filtergroup.s;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a, in.swiggy.android.widget.commons.relevance.a {
    public SharedPreferences A;
    public in.swiggy.android.commonsui.view.fonts.d B;
    public in.swiggy.android.listingkit.handlers.c C;
    public in.swiggy.android.listingkit.handlers.a D;
    public in.swiggy.android.commons.utils.a E;
    public in.swiggy.android.differentialapps.b F;
    public c0 G;
    public dagger.b H;
    public Map I;
    public in.swiggy.android.widgetitem.dishfirst.kit.c J;
    public in.swiggy.dls.componentkit.menuitem.usecase.b K;
    public in.swiggy.android.apputils.usecase.d L;
    public dagger.a M;
    public dagger.a N;
    public dagger.a O;
    public dagger.a P;
    public dagger.a Q;
    public dagger.a R;
    public dagger.a S;
    public dagger.a T;
    public final Lazy U;
    public in.swiggy.android.apputils.f V;
    public int W;
    public int X;
    public in.swiggy.swiggy.mxn_kit.common.d Y;
    public final ArrayList Z;
    public int c0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridDishFirstSection f73062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GridLayout f73066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f73067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widgetitem.dishfirst.analytics.a f73068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f73069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f73070m;
    public boolean n;
    public dagger.a o;
    public k p;
    public AppType p0;
    public IFeatureFlags q;
    public i r;
    public j s;
    public in.swiggy.android.cartkit.interfaces.a t;
    public in.swiggy.android.dishkit.interfaces.a u;
    public ICartServiceProvider v;
    public in.swiggy.android.repositories.interfaces.a w;
    public in.swiggy.android.listingkit.interfaces.k x;
    public io.reactivex.internal.disposables.a y;
    public in.swiggy.android.repositories.interfaces.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(GridDishFirstSection gridDishFirstSection, in.swiggy.android.analytics.interfaces.a aVar, String str, int i2, GridLayout gridLayout, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar2, String str2, String str3) {
        super(gridLayout, gridLayout.getRows(), gridLayout.getColumns(), cVar);
        gridDishFirstSection.getClass();
        aVar.getClass();
        str.getClass();
        gridLayout.getClass();
        cVar.getClass();
        str3.getClass();
        this.f73062e = gridDishFirstSection;
        this.f73063f = aVar;
        this.f73064g = str;
        this.f73065h = i2;
        this.f73066i = gridLayout;
        this.f73067j = cVar;
        this.f73068k = aVar2;
        this.f73069l = str2;
        this.f73070m = str3;
        this.U = LazyKt.lazy(new s(this, 19));
        this.Z = new ArrayList();
        this.p0 = AppType.Swiggy;
    }

    public final in.swiggy.android.commons.utils.a b() {
        in.swiggy.android.commons.utils.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final ICartServiceProvider c() {
        ICartServiceProvider iCartServiceProvider = this.v;
        if (iCartServiceProvider != null) {
            return iCartServiceProvider;
        }
        Intrinsics.l("cartServiceProvider");
        throw null;
    }

    public final in.swiggy.android.listingkit.interfaces.k e() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.x;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionsDelegate");
        throw null;
    }

    public final in.swiggy.android.differentialapps.b f() {
        in.swiggy.android.differentialapps.b bVar = this.F;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("differentiatedAppExperienceProvider");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return 0;
    }

    public final in.swiggy.swiggy.mxn_kit.common.d i() {
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.Y;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("dimensionHelper");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.Z;
    }

    public final i k() {
        i iVar = this.r;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final j l() {
        j jVar = this.s;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final IFeatureFlags n() {
        IFeatureFlags iFeatureFlags = this.q;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.c0;
    }

    public final in.swiggy.android.commonsui.view.fonts.d p() {
        in.swiggy.android.commonsui.view.fonts.d dVar = this.B;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("fontService");
        throw null;
    }

    public final in.swiggy.android.apputils.usecase.d q() {
        in.swiggy.android.apputils.usecase.d dVar = this.L;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("offerVisibilityMismatchAlertUseCase");
        throw null;
    }

    public final in.swiggy.dls.componentkit.menuitem.usecase.b r() {
        in.swiggy.dls.componentkit.menuitem.usecase.b bVar = this.K;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("recommendedMenuItemOfferVisibilityUseCase");
        throw null;
    }

    public final k s() {
        k kVar = this.p;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final SharedPreferences t() {
        SharedPreferences sharedPreferences = this.A;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final io.reactivex.internal.disposables.a u() {
        io.reactivex.internal.disposables.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("subscriptions");
        throw null;
    }

    public final c0 v() {
        c0 c0Var = this.G;
        if (c0Var != null) {
            return c0Var;
        }
        Intrinsics.l("swiggyDataSourceHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.b w() {
        in.swiggy.android.repositories.interfaces.b bVar = this.z;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    public final void x(boolean z) {
        this.n = z;
    }
}
