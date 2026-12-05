package in.swiggy.android.dagger;

import in.swiggy.android.accounts.fragment.AccountFragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.tejas.feature.order.history.IOrderHistoryJsonAPI;
import in.swiggy.android.tejas.feature.order.history.IOrderHistoryProtoAPI;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40008a = 0;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f40015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f40016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40019m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;

    public n(w1 w1Var, l lVar, AccountFragment accountFragment) {
        this.b = w1Var;
        this.f40016j = lVar;
        this.f40015i = accountFragment;
        int i2 = 1;
        this.f40009c = dagger.internal.b.b(new k(w1Var, this, i2, i2));
        this.f40010d = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f40011e = dagger.internal.f.a(new k(w1Var, this, 3, i2));
        this.f40012f = dagger.internal.f.a(new k(w1Var, this, 4, i2));
        this.f40017k = new k(w1Var, this, 5, i2);
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        this.o = dagger.internal.c.a(new in.swiggy.android.base.i(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, 0));
        this.f40013g = dagger.internal.b.b(new k(w1Var, this, 6, 1));
        dagger.internal.e eVar7 = w1Var.v;
        v1 v1Var4 = w1Var.w7;
        dagger.internal.e eVar8 = w1Var.x1;
        v1 v1Var5 = w1Var.m3;
        dagger.internal.e eVar9 = w1Var.I5;
        dagger.internal.e eVar10 = w1Var.o;
        dagger.internal.e eVar11 = w1Var.f40459d;
        v1 v1Var6 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar12 = w1Var.t;
        this.p = dagger.internal.c.a(new in.swiggy.android.base.i(eVar7, v1Var4, eVar8, v1Var5, eVar9, eVar10, eVar11, v1Var6, v1Var6, aVar2, eVar12, eVar12, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, 0));
        dagger.internal.e eVar13 = w1Var.v;
        v1 v1Var7 = w1Var.w7;
        dagger.internal.e eVar14 = w1Var.x1;
        v1 v1Var8 = w1Var.m3;
        dagger.internal.e eVar15 = w1Var.I5;
        dagger.internal.e eVar16 = w1Var.o;
        dagger.internal.e eVar17 = w1Var.f40459d;
        v1 v1Var9 = w1Var.r;
        dagger.internal.a aVar3 = w1Var.N;
        dagger.internal.e eVar18 = w1Var.t;
        this.q = dagger.internal.c.a(new in.swiggy.android.base.i(eVar13, v1Var7, eVar14, v1Var8, eVar15, eVar16, eVar17, v1Var9, v1Var9, aVar3, eVar18, eVar18, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, 0));
        dagger.internal.e eVar19 = w1Var.v;
        v1 v1Var10 = w1Var.w7;
        dagger.internal.e eVar20 = w1Var.x1;
        v1 v1Var11 = w1Var.m3;
        dagger.internal.e eVar21 = w1Var.I5;
        dagger.internal.e eVar22 = w1Var.o;
        dagger.internal.e eVar23 = w1Var.f40459d;
        v1 v1Var12 = w1Var.r;
        dagger.internal.a aVar4 = w1Var.N;
        dagger.internal.e eVar24 = w1Var.t;
        this.r = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t((dagger.internal.c) this.o, (dagger.internal.c) this.q, dagger.internal.c.a(new in.swiggy.android.base.i(eVar19, v1Var10, eVar20, v1Var11, eVar21, eVar22, eVar23, v1Var12, v1Var12, aVar4, eVar24, eVar24, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, 0)), w1Var.N, (k) this.f40017k, w1Var.f40463h, w1Var.s, 0));
        int i3 = 1;
        this.f40018l = new k(w1Var, this, 7, i3);
        this.f40019m = new k(w1Var, this, 8, i3);
        this.f40014h = dagger.internal.b.b(new k(w1Var, this, 0, i3));
        dagger.internal.e eVar25 = w1Var.v;
        v1 v1Var13 = w1Var.w7;
        dagger.internal.e eVar26 = w1Var.x1;
        v1 v1Var14 = w1Var.m3;
        dagger.internal.e eVar27 = w1Var.I5;
        dagger.internal.e eVar28 = w1Var.o;
        dagger.internal.e eVar29 = w1Var.f40459d;
        v1 v1Var15 = w1Var.r;
        dagger.internal.a aVar5 = w1Var.N;
        dagger.internal.e eVar30 = w1Var.t;
        this.s = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(eVar25, v1Var13, eVar26, v1Var14, eVar27, eVar28, eVar29, v1Var15, v1Var15, aVar5, eVar30, eVar30, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, (dagger.internal.c) this.p, (dagger.internal.c) this.r, lVar.f39854i, w1Var.p0, 0));
        int i4 = 1;
        this.n = new k(w1Var, this, 9, i4);
        k kVar = new k(w1Var, this, 10, i4);
        dagger.internal.e eVar31 = w1Var.f40465j;
        dagger.internal.e eVar32 = w1Var.f40463h;
        v1 v1Var16 = w1Var.f40467l;
        dagger.internal.e eVar33 = w1Var.f40459d;
        v1 v1Var17 = w1Var.r;
        v1 v1Var18 = w1Var.j8;
        this.t = dagger.internal.c.a(new in.swiggy.android.accounts.fragmentservices.impl.g(eVar31, eVar32, v1Var16, eVar33, v1Var17, v1Var18, lVar.f39855j, w1Var.M5, w1Var.X, w1Var.P, w1Var.o, v1Var17, w1Var.Q, v1Var18, w1Var.U1, v1Var16, w1Var.K8, w1Var.F, w1Var.u, w1Var.L8, w1Var.e1, w1Var.f40464i, w1Var.K, w1Var.F3, lVar.f39853h, w1Var.f40466k, w1Var.f40461f, w1Var.A8, w1Var.M8, eVar33, w1Var.u3, (k) this.f40017k, eVar31, eVar32, w1Var.s, kVar));
    }

    public androidx.camera.core.imagecapture.k a() {
        w1 w1Var = this.b;
        Retrofit retrofit = (Retrofit) w1Var.Z2.get();
        in.swiggy.android.tejas.feature.order.history.c cVar = in.swiggy.android.tejas.feature.order.history.c.INSTANCE;
        cVar.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IOrderHistoryJsonAPI.class);
        objCreate.getClass();
        Retrofit retrofit3 = (Retrofit) w1Var.Z2.get();
        cVar.getClass();
        retrofit3.getClass();
        Object objCreate2 = retrofit3.create(IOrderHistoryProtoAPI.class);
        objCreate2.getClass();
        in.swiggy.android.tejas.feature.order.history.b bVar = new in.swiggy.android.tejas.feature.order.history.b((IOrderHistoryJsonAPI) objCreate, (IOrderHistoryProtoAPI) objCreate2, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
        in.swiggy.android.tejas.feature.order.history.transformer.a aVar = new in.swiggy.android.tejas.feature.order.history.transformer.a(new in.swiggy.android.tejas.feature.order.history.transformer.b());
        in.swiggy.android.tejas.feature.order.history.transformer.e.INSTANCE.getClass();
        return new androidx.camera.core.imagecapture.k(bVar, new in.swiggy.android.accounts.order.b(new in.swiggy.android.accounts.order.c(aVar, new in.swiggy.android.tejas.feature.order.history.transformer.c(new in.swiggy.android.tejas.feature.order.history.transformer.d(new in.swiggy.android.tejas.feature.order.history.transformer.f())), 0), new in.swiggy.android.tejas.feature.listing.metadata.transformers.a(), new in.swiggy.android.tejas.feature.listing.pagination.transformer.a()), (in.swiggy.android.tejas.api.c) this.f40011e.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40012f.get(), new in.swiggy.android.tejas.e());
    }

    public in.swiggy.android.tejas.feature.referral.a b() {
        return new in.swiggy.android.tejas.feature.referral.a(new in.swiggy.android.tejas.feature.referral.repository.c(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) ((l) this.f40016j).b.G3.get())));
    }

    public in.swiggy.android.discovery.tabs.a c() {
        w1 w1Var = this.b;
        DiscoveryScreenResolver discoveryScreenResolverR = w1Var.r();
        dagger.internal.e eVar = this.f40009c;
        in.swiggy.android.discovery.tabs.a aVar = new in.swiggy.android.discovery.tabs.a(new in.swiggy.android.accounts.fragmentservices.impl.e(new in.swiggy.android.discovery.tabs.transformers.a(discoveryScreenResolverR, (in.swiggy.android.discovery.tabs.c) eVar.get()), new in.swiggy.android.discovery.tabs.transformers.a(w1Var.l(), (in.swiggy.android.discovery.tabs.c) eVar.get()), dagger.internal.b.a((o0) this.p)), new in.swiggy.android.discovery.tabs.mapper.b((in.swiggy.android.instamart.deeplink.a) w1Var.S2.get(), w1Var.r()), new in.swiggy.android.discovery.tabs.mapper.c((DashWebLinkProcessor) w1Var.t3.get(), w1Var.l()), new in.swiggy.android.discovery.tabs.mapper.a(w1Var.j(), (CollectionLinkResolver) w1Var.x3.get()), (in.swiggy.android.discovery.tabs.c) eVar.get());
        return aVar;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40008a;
        dagger.internal.e eVar = this.t;
        dagger.internal.e eVar2 = this.s;
        dagger.internal.e eVar3 = this.n;
        Object obj2 = this.f40016j;
        dagger.internal.e eVar4 = this.p;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                AccountFragment accountFragment = (AccountFragment) obj;
                accountFragment.O = (dagger.android.c) ((k) ((l) obj2).f39852g).get();
                accountFragment.Q = this.f40014h;
                accountFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                accountFragment.Y = dagger.internal.b.a(w1Var.E2);
                accountFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                accountFragment.C0 = (in.swiggy.android.apputils.appUpdate.e) w1Var.K5.get();
                accountFragment.c1 = (in.swiggy.android.ratingkit.a) ((k) eVar3).get();
                accountFragment.e1 = (in.swiggy.android.ratingkit.interfaces.a) w1Var.K8.get();
                accountFragment.g1 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                accountFragment.p1 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                accountFragment.x1 = (IFeatureFlags) w1Var.f40463h.get();
                break;
            case 1:
                DineoutRestaurantDetailActivity dineoutRestaurantDetailActivity = (DineoutRestaurantDetailActivity) obj;
                dineoutRestaurantDetailActivity.f27359i = (dagger.android.c) ((a2) eVar4).get();
                dineoutRestaurantDetailActivity.f47236m = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 2:
                CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) obj;
                collectionViewPagerFragment.O = (dagger.android.c) ((m3) obj2).C0.get();
                collectionViewPagerFragment.Q = (o0) eVar3;
                collectionViewPagerFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                collectionViewPagerFragment.Y = dagger.internal.b.a(w1Var.E2);
                collectionViewPagerFragment.c0 = (in.swiggy.android.discovery.tabs.a) this.f40010d.get();
                collectionViewPagerFragment.p0 = (in.swiggy.android.discovery.tabs.b) this.f40011e.get();
                collectionViewPagerFragment.A0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                collectionViewPagerFragment.C0 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                collectionViewPagerFragment.c1 = (in.swiggy.android.feature.landing.service.g) this.r.get();
                collectionViewPagerFragment.e1 = (in.swiggy.android.discovery.services.a) eVar2.get();
                collectionViewPagerFragment.g1 = dagger.internal.b.a(w1Var.f40465j);
                collectionViewPagerFragment.p1 = dagger.internal.b.a(w1Var.N);
                collectionViewPagerFragment.x1 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                collectionViewPagerFragment.C1 = dagger.internal.b.a((o0) eVar);
                break;
            default:
                ReelsActivity reelsActivity = (ReelsActivity) obj;
                reelsActivity.f27359i = (dagger.android.c) ((q4) eVar4).get();
                reelsActivity.f57505k = (q4) this.q;
                reelsActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) this.f40009c.get();
                reelsActivity.r = dagger.internal.b.a(w1Var.f40463h);
                reelsActivity.s = dagger.internal.b.a(w1Var.E2);
                reelsActivity.t = dagger.internal.b.a(w1Var.t);
                break;
        }
    }

    public n(w1 w1Var, DineoutRestaurantDetailActivity dineoutRestaurantDetailActivity) {
        this.b = w1Var;
        this.f40015i = new a2(w1Var, this, 1, 1);
        this.f40016j = new a2(w1Var, this, 2, 1);
        this.f40017k = new a2(w1Var, this, 3, 1);
        this.f40018l = new a2(w1Var, this, 4, 1);
        this.f40019m = new a2(w1Var, this, 5, 1);
        this.n = new a2(w1Var, this, 6, 1);
        this.o = new a2(w1Var, this, 7, 1);
        this.p = new a2(w1Var, this, 0, 1);
        this.f40009c = dagger.internal.b.b(new a2(w1Var, this, 8, 1));
        this.f40010d = dagger.internal.b.b(new a2(w1Var, this, 9, 1));
        this.f40011e = dagger.internal.b.b(dagger.internal.c.a(dineoutRestaurantDetailActivity));
        this.f40012f = dagger.internal.b.b(new a2(w1Var, this, 11, 1));
        this.f40013g = dagger.internal.b.b(new a2(w1Var, this, 12, 1));
        this.f40014h = dagger.internal.b.b(new a2(w1Var, this, 10, 1));
        this.q = dagger.internal.b.b(new a2(w1Var, this, 13, 1));
        this.r = dagger.internal.b.b(new a2(w1Var, this, 14, 1));
        this.s = dagger.internal.b.b(new a2(w1Var, this, 15, 1));
        this.t = dagger.internal.b.b(new a2(w1Var, this, 16, 1));
    }

    public n(w1 w1Var, ReelsActivity reelsActivity) {
        this.b = w1Var;
        this.f40015i = reelsActivity;
        int i2 = 6;
        this.f40016j = new q4(w1Var, this, 1, i2);
        this.f40017k = new q4(w1Var, this, 2, i2);
        this.f40018l = new q4(w1Var, this, 3, i2);
        this.f40019m = new q4(w1Var, this, 4, i2);
        this.n = new q4(w1Var, this, 5, i2);
        this.o = new q4(w1Var, this, i2, i2);
        this.p = new q4(w1Var, this, 0, i2);
        this.q = new q4(w1Var, this, 7, i2);
        this.f40009c = dagger.internal.b.b(new q4(w1Var, this, 8, i2));
        this.f40010d = dagger.internal.b.b(new q4(w1Var, this, 11, i2));
        this.f40011e = dagger.internal.b.b(new q4(w1Var, this, 10, i2));
        this.f40012f = dagger.internal.b.b(new q4(w1Var, this, 9, i2));
        this.f40013g = dagger.internal.b.b(new q4(w1Var, this, 12, i2));
        this.f40014h = dagger.internal.b.b(new q4(w1Var, this, 14, i2));
        this.r = dagger.internal.b.b(new q4(w1Var, this, 15, i2));
        this.s = dagger.internal.b.b(new q4(w1Var, this, 13, i2));
        this.t = dagger.internal.b.b(new q4(w1Var, this, 16, i2));
    }

    public n(w1 w1Var, m3 m3Var, CollectionViewPagerFragment collectionViewPagerFragment) {
        this.b = w1Var;
        this.f40016j = m3Var;
        this.f40015i = collectionViewPagerFragment;
        this.f40017k = new o0(w1Var, m3Var, this, 1, 27);
        this.o = dagger.internal.c.a(new in.swiggy.android.feature.collection.o0(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.N, w1Var.r, w1Var.f40459d, w1Var.f40466k, 26)), w1Var.Z, w1Var.r, w1Var.L7, w1Var.K7));
        int i2 = 27;
        this.f40018l = new o0(w1Var, m3Var, this, 3, i2);
        this.f40019m = new o0(w1Var, m3Var, this, 2, i2);
        this.n = new o0(w1Var, m3Var, this, 0, i2);
        this.f40009c = dagger.internal.b.b(new o0(w1Var, m3Var, this, 5, i2));
        this.p = new o0(w1Var, m3Var, this, 6, i2);
        this.f40010d = dagger.internal.b.b(new o0(w1Var, m3Var, this, 4, i2));
        this.f40011e = dagger.internal.b.b(new o0(w1Var, m3Var, this, 7, i2));
        this.f40012f = dagger.internal.b.b(new o0(w1Var, m3Var, this, 9, i2));
        this.f40013g = dagger.internal.b.b(new o0(w1Var, m3Var, this, 10, i2));
        this.f40014h = dagger.internal.b.b(new o0(w1Var, m3Var, this, 11, i2));
        this.q = dagger.internal.b.b(new o0(w1Var, m3Var, this, 12, i2));
        this.r = dagger.internal.b.b(new o0(w1Var, m3Var, this, 8, i2));
        this.s = dagger.internal.b.b(new o0(w1Var, m3Var, this, 13, i2));
        this.t = new o0(w1Var, m3Var, this, 14, i2);
    }
}
