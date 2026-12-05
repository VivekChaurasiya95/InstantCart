package in.swiggy.android.widget.grid.rxcards.dependencies;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.usecase.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.listingkit.handlers.c;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.perfmetrics.l;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.smart_filters.f;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import in.swiggy.koordinates.compass.core.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a A;
    public final w B;
    public final p C;
    public final j D;
    public final b E;
    public final c F;
    public final in.swiggy.android.widget.commons.relevance.b G;
    public final l H;
    public final in.swiggy.dls.componentkit.menuitem.usecase.a I;
    public final in.swiggy.dls.componentkit.menuitem.usecase.b J;
    public final in.swiggy.android.repositories.interfaces.a K;
    public final f L;
    public final in.swiggy.android.differentialapps.b M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f72927a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f72928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f72929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f72931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f72932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f72933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f72934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f72935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f72936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ICartServiceProvider f72937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IFeatureFlags f72938m;
    public final in.swiggy.android.listingkit.handlers.a n;
    public final in.swiggy.android.dishkit.interfaces.a o;
    public final d p;
    public final in.swiggy.android.commons.utils.a q;
    public final c0 r;
    public final in.swiggy.android.repositories.interfaces.a s;
    public final in.swiggy.android.widget.restaurant.commons.services.i t;
    public final io.reactivex.internal.disposables.a u;
    public final in.swiggy.android.commonsui.view.fonts.d v;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j w;
    public final in.swiggy.dls.componentkit.restaurantlist.usecase.a x;
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a y;
    public final in.swiggy.android.mxn_common.helpers.b z;

    public a(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.j jVar, i iVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar3, ICartServiceProvider iCartServiceProvider, IFeatureFlags iFeatureFlags, in.swiggy.android.listingkit.handlers.a aVar3, in.swiggy.android.dishkit.interfaces.a aVar4, d dVar, in.swiggy.android.commons.utils.a aVar5, c0 c0Var, in.swiggy.android.repositories.interfaces.a aVar6, in.swiggy.android.widget.restaurant.commons.services.i iVar2, io.reactivex.internal.disposables.a aVar7, in.swiggy.android.commonsui.view.fonts.d dVar2, in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2, in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar8, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar9, in.swiggy.android.mxn_common.helpers.b bVar4, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar10, w wVar, p pVar, j jVar3, b bVar5, c cVar2, in.swiggy.android.widget.commons.relevance.b bVar6, l lVar, in.swiggy.dls.componentkit.menuitem.usecase.a aVar11, in.swiggy.dls.componentkit.menuitem.usecase.b bVar7, in.swiggy.android.repositories.interfaces.a aVar12, f fVar, in.swiggy.android.differentialapps.b bVar8) {
        kVar.getClass();
        cVar.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        iCartServiceProvider.getClass();
        iFeatureFlags.getClass();
        aVar5.getClass();
        c0Var.getClass();
        aVar6.getClass();
        iVar2.getClass();
        aVar7.getClass();
        dVar2.getClass();
        bVar5.getClass();
        bVar6.getClass();
        aVar12.getClass();
        fVar.getClass();
        bVar8.getClass();
        this.f72927a = kVar;
        this.b = cVar;
        this.f72928c = jVar;
        this.f72929d = iVar;
        this.f72930e = aVar;
        this.f72931f = aVar2;
        this.f72932g = kVar2;
        this.f72933h = bVar;
        this.f72934i = bVar2;
        this.f72935j = sharedPreferences;
        this.f72936k = bVar3;
        this.f72937l = iCartServiceProvider;
        this.f72938m = iFeatureFlags;
        this.n = aVar3;
        this.o = aVar4;
        this.p = dVar;
        this.q = aVar5;
        this.r = c0Var;
        this.s = aVar6;
        this.t = iVar2;
        this.u = aVar7;
        this.v = dVar2;
        this.w = jVar2;
        this.x = aVar8;
        this.y = aVar9;
        this.z = bVar4;
        this.A = aVar10;
        this.B = wVar;
        this.C = pVar;
        this.D = jVar3;
        this.E = bVar5;
        this.F = cVar2;
        this.G = bVar6;
        this.H = lVar;
        this.I = aVar11;
        this.J = bVar7;
        this.K = aVar12;
        this.L = fVar;
        this.M = bVar8;
    }
}
