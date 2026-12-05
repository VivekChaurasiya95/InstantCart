package in.swiggy.android.widget_grid_dinersone_restaurant;

import android.content.SharedPreferences;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {
    public final ArrayList A;
    public int B;
    public int C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f78991a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f78993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f78996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.exoplayer.b f78997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f78998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.apputils.configurablerating.b f78999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f79000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f79001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f79002m;
    public io.reactivex.internal.disposables.a n;
    public j o;
    public i p;
    public in.swiggy.android.mxn.feature.dineout.viewModels.services.c q;
    public in.swiggy.android.mvvm.services.k r;
    public in.swiggy.android.analytics.interfaces.a s;
    public in.swiggy.android.analytics.impl.a t;
    public SharedPreferences u;
    public p v;
    public Map w;
    public dagger.b x;
    public io.reactivex.processors.b y;
    public dagger.a z;

    public b(GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection, AnalyticsData analyticsData, int i2, GridLayout gridLayout, kotlin.jvm.functions.c cVar, String str, int i3, String str2, String str3) {
        gridGenericDinersoneRestaurantSection.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        this.f78991a = analyticsData;
        this.b = i2;
        this.f78992c = str;
        this.f78993d = i3;
        this.f78994e = str2;
        this.f78995f = str3;
        this.A = new ArrayList();
    }

    public final k a() {
        k kVar = this.f79001l;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c b() {
        in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar = this.q;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("dineoutFavouriteService");
        throw null;
    }

    public final io.reactivex.internal.disposables.a c() {
        io.reactivex.internal.disposables.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("disposableContainer");
        throw null;
    }

    public final i e() {
        i iVar = this.p;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final j f() {
        j jVar = this.o;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.B;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.C;
    }

    public final in.swiggy.android.analytics.interfaces.a i() {
        in.swiggy.android.analytics.interfaces.a aVar = this.s;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.A;
    }

    public final in.swiggy.android.exoplayer.b k() {
        in.swiggy.android.exoplayer.b bVar = this.f78997h;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("exoplayerErrorLogger");
        throw null;
    }

    public final IFeatureFlags l() {
        IFeatureFlags iFeatureFlags = this.f78998i;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return this.b == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    public final in.swiggy.android.mvvm.services.k n() {
        in.swiggy.android.mvvm.services.k kVar = this.r;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.D;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final void onRelease() {
        io.reactivex.internal.disposables.a aVarC = c();
        io.reactivex.disposables.a aVar = aVarC instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVarC : null;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    public final in.swiggy.android.repositories.interfaces.a p() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f79000k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }
}
