package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.tracking.ExpandedMapFragment;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.feature.listing.cta.transformer.ToolTipInfoTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.CreativePositionTransformer;
import in.swiggy.android.tejas.commons.widgets.transformers.ChevronTypeTransformer;
import in.swiggy.android.tejas.commons.widgets.transformers.NudgeChevronTransformer;
import in.swiggy.android.tejas.feature.google.directions.IDirectionsAPI;
import in.swiggy.android.tejas.feature.google.directions.IDirectionsSwiggyApi;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40165a = 2;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Fragment f40175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.android.b f40176m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;

    public q0(w1 w1Var, g1 g1Var, CollectionViewPagerFragment collectionViewPagerFragment) {
        this.b = w1Var;
        this.f40176m = g1Var;
        this.f40175l = collectionViewPagerFragment;
        this.n = new o0(w1Var, g1Var, this, 1, 1);
        this.t = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, g1Var.T, w1Var.N, w1Var.f40467l, g1Var.X, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, g1Var.e1, w1Var.f40463h, g1Var.c1, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        this.u = dagger.internal.c.a(new in.swiggy.android.feature.collection.o0(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.N, w1Var.r, w1Var.f40459d, w1Var.f40466k, 26)), w1Var.Z, w1Var.r, w1Var.L7, w1Var.K7));
        int i2 = 1;
        this.o = new o0(w1Var, g1Var, this, 3, i2);
        this.p = new o0(w1Var, g1Var, this, 2, i2);
        this.q = new o0(w1Var, g1Var, this, 0, i2);
        this.f40166c = dagger.internal.b.b(new o0(w1Var, g1Var, this, 5, i2));
        this.r = new o0(w1Var, g1Var, this, 6, i2);
        this.f40167d = dagger.internal.b.b(new o0(w1Var, g1Var, this, 4, i2));
        this.f40168e = dagger.internal.b.b(new o0(w1Var, g1Var, this, 7, i2));
        this.f40169f = dagger.internal.b.b(new o0(w1Var, g1Var, this, 9, i2));
        this.f40170g = dagger.internal.b.b(new o0(w1Var, g1Var, this, 10, i2));
        this.f40171h = dagger.internal.b.b(new o0(w1Var, g1Var, this, 11, i2));
        this.f40172i = dagger.internal.b.b(new o0(w1Var, g1Var, this, 12, i2));
        this.f40173j = dagger.internal.b.b(new o0(w1Var, g1Var, this, 8, i2));
        this.f40174k = dagger.internal.b.b(new o0(w1Var, g1Var, this, 13, i2));
        this.s = new o0(w1Var, g1Var, this, 14, i2);
    }

    public CtaTransformer a() {
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40169f.get(), new DimensionTransformer());
    }

    public in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k b() {
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) ((e4) this.f40176m).f39546k.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40168e.get()), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) this.f40169f.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f40170g.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f40171h.get())), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(a())), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.f(new in.swiggy.android.tejas.feature.home.transformers.b(a())), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
    }

    public in.swiggy.android.discovery.tabs.a c() {
        w1 w1Var = this.b;
        DiscoveryScreenResolver discoveryScreenResolverR = w1Var.r();
        dagger.internal.e eVar = this.f40166c;
        in.swiggy.android.discovery.tabs.a aVar = new in.swiggy.android.discovery.tabs.a(new in.swiggy.android.accounts.fragmentservices.impl.e(new in.swiggy.android.discovery.tabs.transformers.a(discoveryScreenResolverR, (in.swiggy.android.discovery.tabs.c) eVar.get()), new in.swiggy.android.discovery.tabs.transformers.a(w1Var.l(), (in.swiggy.android.discovery.tabs.c) eVar.get()), dagger.internal.b.a((o0) this.r)), new in.swiggy.android.discovery.tabs.mapper.b((in.swiggy.android.instamart.deeplink.a) w1Var.S2.get(), w1Var.r()), new in.swiggy.android.discovery.tabs.mapper.c((DashWebLinkProcessor) w1Var.t3.get(), w1Var.l()), new in.swiggy.android.discovery.tabs.mapper.a(w1Var.j(), (CollectionLinkResolver) w1Var.x3.get()), (in.swiggy.android.discovery.tabs.c) eVar.get());
        return aVar;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40165a;
        dagger.internal.e eVar = this.q;
        dagger.internal.e eVar2 = this.f40173j;
        dagger.internal.e eVar3 = this.f40167d;
        dagger.internal.e eVar4 = this.u;
        dagger.internal.e eVar5 = this.r;
        dagger.internal.e eVar6 = this.f40172i;
        dagger.internal.e eVar7 = this.f40170g;
        dagger.internal.e eVar8 = this.s;
        w1 w1Var = this.b;
        dagger.android.b bVar = this.f40176m;
        switch (i2) {
            case 0:
                CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) obj;
                collectionViewPagerFragment.O = (dagger.android.c) ((g1) bVar).K.get();
                collectionViewPagerFragment.Q = (o0) eVar;
                collectionViewPagerFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                collectionViewPagerFragment.Y = dagger.internal.b.a(w1Var.E2);
                collectionViewPagerFragment.c0 = (in.swiggy.android.discovery.tabs.a) eVar3.get();
                collectionViewPagerFragment.p0 = (in.swiggy.android.discovery.tabs.b) this.f40168e.get();
                collectionViewPagerFragment.A0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                collectionViewPagerFragment.C0 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                collectionViewPagerFragment.c1 = (in.swiggy.android.feature.landing.service.g) eVar2.get();
                collectionViewPagerFragment.e1 = (in.swiggy.android.discovery.services.a) this.f40174k.get();
                collectionViewPagerFragment.g1 = dagger.internal.b.a(w1Var.f40465j);
                collectionViewPagerFragment.p1 = dagger.internal.b.a(w1Var.N);
                collectionViewPagerFragment.x1 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                collectionViewPagerFragment.C1 = dagger.internal.b.a((o0) eVar8);
                break;
            case 1:
                ExpandedMapFragment expandedMapFragment = (ExpandedMapFragment) obj;
                y1 y1Var = (y1) bVar;
                expandedMapFragment.N = (dagger.android.c) y1Var.p.get();
                String str = (String) this.f40166c.get();
                TimelineState timelineState = (TimelineState) eVar3.get();
                in.swiggy.android.dash.tracking.b bVar2 = (in.swiggy.android.dash.tracking.b) eVar7.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.tejas.feature.google.directions.c cVar = new in.swiggy.android.tejas.feature.google.directions.c((String) this.f40171h.get(), (IDirectionsAPI) eVar6.get(), (IDirectionsSwiggyApi) eVar2.get(), new in.swiggy.android.tejas.feature.google.signers.a(), (in.swiggy.android.tejas.commons.transformers.c) this.n.get(), (in.swiggy.android.tejas.commons.transformers.c) this.p.get());
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.dash.tracking.map.a aVar2 = (in.swiggy.android.dash.tracking.map.a) eVar.get();
                dagger.internal.e eVar9 = this.f40169f;
                expandedMapFragment.S = new in.swiggy.android.dash.tracking.f(str, timelineState, bVar2, aVar, new MapViewModel(cVar, kVar, aVar2, (io.reactivex.disposables.a) eVar9.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), new in.swiggy.android.tejas.feature.tracking.b(w1Var.C(), (in.swiggy.android.tejas.commons.transformers.c) eVar5.get()), new in.swiggy.android.tejas.feature.orderdetails.a(new in.swiggy.android.tejas.feature.order.b(w1Var.C(), (in.swiggy.android.tejas.commons.transformers.c) this.t.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar4.get()), (io.reactivex.disposables.a) eVar9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.tejas.feature.timeline.b(w1Var.C(), new in.swiggy.android.tejas.feature.timeline.c()), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (String) y1Var.C.get(), (String) y1Var.y.get(), (in.swiggy.android.tejas.network.providers.d) y1Var.F.get());
                expandedMapFragment.T = (io.reactivex.disposables.a) eVar9.get();
                break;
            case 2:
                GiftRevealFragment giftRevealFragment = (GiftRevealFragment) obj;
                giftRevealFragment.O = (dagger.android.c) ((e4) bVar).f39544i.get();
                giftRevealFragment.Q = eVar6;
                giftRevealFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                giftRevealFragment.Y = dagger.internal.b.a(w1Var.E2);
                giftRevealFragment.p0 = (in.swiggy.android.nux.onboarding.services.c) eVar5.get();
                giftRevealFragment.A0 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                giftRevealFragment.C0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) eVar8.get();
                break;
            default:
                ReelsFragment reelsFragment = (ReelsFragment) obj;
                m3 m3Var = (m3) bVar;
                reelsFragment.O = (dagger.android.c) m3Var.C0.get();
                reelsFragment.Q = (f3) eVar8;
                reelsFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                reelsFragment.Y = dagger.internal.b.a(w1Var.E2);
                reelsFragment.c0 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                reelsFragment.C0 = new in.swiggy.android.reels.player.impl.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (Context) w1Var.f40460e.f27364a, in.swiggy.android.dagger.appanalytics.b.n((ReelsFragment) this.f40175l), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get());
                reelsFragment.c1 = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
                reelsFragment.e1 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
                reelsFragment.g1 = (SharedPreferences) w1Var.f40459d.get();
                reelsFragment.x1 = (ObservableBoolean) eVar7.get();
                reelsFragment.T1 = (in.swiggy.android.dynamicwidget.a) m3Var.Q3.get();
                break;
        }
    }

    public q0(w1 w1Var, e4 e4Var, GiftRevealFragment giftRevealFragment) {
        this.b = w1Var;
        this.f40176m = e4Var;
        this.f40175l = giftRevealFragment;
        this.f40166c = dagger.internal.b.b(new a2(w1Var, this, 1, 17));
        this.f40167d = dagger.internal.b.b(new a2(w1Var, this, 2, 17));
        this.f40168e = dagger.internal.f.a(new a2(w1Var, this, 5, 17));
        this.f40169f = dagger.internal.f.a(new a2(w1Var, this, 6, 17));
        this.f40170g = dagger.internal.f.a(new a2(w1Var, this, 7, 17));
        this.f40171h = dagger.internal.f.a(new a2(w1Var, this, 8, 17));
        this.n = new a2(w1Var, this, 4, 17);
        this.o = new a2(w1Var, this, 9, 17);
        this.p = new a2(w1Var, this, 3, 17);
        this.t = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.q = new a2(w1Var, this, 10, 17);
        this.f40172i = dagger.internal.b.b(new a2(w1Var, this, 0, 17));
        this.f40173j = dagger.internal.b.b(new a2(w1Var, this, 13, 17));
        this.f40174k = dagger.internal.b.b(new a2(w1Var, this, 12, 17));
        this.r = dagger.internal.b.b(new a2(w1Var, this, 11, 17));
        this.s = dagger.internal.b.b(new a2(w1Var, this, 14, 17));
        this.u = dagger.internal.b.b(new a2(w1Var, this, 15, 17));
    }

    public q0(w1 w1Var, m3 m3Var, ReelsFragment reelsFragment) {
        this.b = w1Var;
        this.f40176m = m3Var;
        this.f40175l = reelsFragment;
        int i2 = 22;
        this.n = new f3(w1Var, m3Var, this, 1, i2);
        this.f40166c = dagger.internal.b.b(new f3(w1Var, m3Var, this, 2, i2));
        this.f40167d = dagger.internal.b.b(new f3(w1Var, m3Var, this, 3, i2));
        this.o = new f3(w1Var, m3Var, this, 4, i2);
        this.t = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.u = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.L7, w1Var.K7, w1Var.o, w1Var.r, 25));
        this.p = l0.t(w1Var.L7, w1Var.K7, m3Var.w2);
        int i3 = 22;
        this.f40168e = dagger.internal.b.b(new f3(w1Var, m3Var, this, 8, i3));
        this.f40169f = dagger.internal.b.b(new f3(w1Var, m3Var, this, 7, i3));
        this.f40170g = dagger.internal.b.b(new f3(w1Var, m3Var, this, 9, i3));
        this.f40171h = dagger.internal.b.b(new f3(w1Var, m3Var, this, 10, i3));
        this.f40172i = dagger.internal.b.b(new f3(w1Var, m3Var, this, 11, i3));
        this.f40173j = dagger.internal.b.b(new f3(w1Var, m3Var, this, 12, i3));
        this.f40174k = dagger.internal.b.b(new f3(w1Var, m3Var, this, 6, i3));
        this.q = new f3(w1Var, m3Var, this, 5, i3);
        v1 v1Var = w1Var.r;
        this.r = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        this.s = new f3(w1Var, m3Var, this, 0, 22);
    }

    public q0(w1 w1Var, y1 y1Var, ExpandedMapFragment expandedMapFragment) {
        this.b = w1Var;
        this.f40176m = y1Var;
        this.f40175l = expandedMapFragment;
        this.f40166c = dagger.internal.b.b(new a2(w1Var, this, 0, 8));
        this.f40167d = dagger.internal.b.b(new a2(w1Var, this, 1, 8));
        this.f40168e = dagger.internal.b.b(new a2(w1Var, this, 3, 8));
        this.f40169f = dagger.internal.b.b(new a2(w1Var, this, 4, 8));
        this.f40170g = dagger.internal.b.b(new a2(w1Var, this, 2, 8));
        this.f40171h = dagger.internal.b.b(new a2(w1Var, this, 5, 8));
        this.f40172i = dagger.internal.b.b(new a2(w1Var, this, 6, 8));
        this.f40173j = dagger.internal.b.b(new a2(w1Var, this, 7, 8));
        this.f40174k = dagger.internal.b.b(new a2(w1Var, this, 9, 8));
        this.n = dagger.internal.b.b(new a2(w1Var, this, 8, 8));
        this.o = dagger.internal.b.b(new a2(w1Var, this, 11, 8));
        this.p = dagger.internal.b.b(new a2(w1Var, this, 10, 8));
        this.q = dagger.internal.b.b(new a2(w1Var, this, 12, 8));
        this.r = dagger.internal.b.b(new a2(w1Var, this, 13, 8));
        this.s = dagger.internal.b.b(new a2(w1Var, this, 15, 8));
        this.t = dagger.internal.b.b(new a2(w1Var, this, 14, 8));
        this.u = dagger.internal.b.b(new a2(w1Var, this, 16, 8));
    }
}
