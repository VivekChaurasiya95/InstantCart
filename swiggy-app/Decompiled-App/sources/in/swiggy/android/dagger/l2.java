package in.swiggy.android.dagger;

import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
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

/* JADX INFO: loaded from: classes4.dex */
public final class l2 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39868a = 1;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39879m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;

    public l2(w1 w1Var, EventsDetailActivity eventsDetailActivity) {
        this.b = w1Var;
        this.f39874h = new a2(w1Var, this, 1, 7);
        this.f39875i = new a2(w1Var, this, 2, 7);
        this.f39876j = new a2(w1Var, this, 3, 7);
        this.f39877k = new a2(w1Var, this, 4, 7);
        this.f39878l = new a2(w1Var, this, 5, 7);
        this.f39879m = new a2(w1Var, this, 0, 7);
        this.f39869c = dagger.internal.b.b(new a2(w1Var, this, 6, 7));
        this.f39870d = dagger.internal.b.b(dagger.internal.c.a(eventsDetailActivity));
        this.f39871e = dagger.internal.b.b(new a2(w1Var, this, 8, 7));
        this.f39872f = dagger.internal.b.b(new a2(w1Var, this, 9, 7));
        this.f39873g = dagger.internal.b.b(new a2(w1Var, this, 7, 7));
        this.n = dagger.internal.b.b(new a2(w1Var, this, 10, 7));
        this.o = dagger.internal.b.b(new a2(w1Var, this, 11, 7));
    }

    public CtaTransformer a() {
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f39871e.get(), new DimensionTransformer());
    }

    public in.swiggy.address.searchLocation.service.nuxService.a b() {
        dagger.a aVarA = dagger.internal.b.a((q4) this.f39875i);
        dagger.a aVarA2 = dagger.internal.b.a((q4) this.f39878l);
        w1 w1Var = this.b;
        return new in.swiggy.address.searchLocation.service.nuxService.a(aVarA, aVarA2, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), w1Var.B(), (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.o));
    }

    public in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k c() {
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) this.f39869c.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f39870d.get()), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) this.f39871e.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f39872f.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f39873g.get())), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(a())), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.f(new in.swiggy.android.tejas.feature.home.transformers.b(a())), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        switch (this.f39868a) {
            case 0:
                ((EventsDetailActivity) obj).f27359i = (dagger.android.c) ((a2) this.f39879m).get();
                break;
            default:
                SearchLocationActivityV3 searchLocationActivityV3 = (SearchLocationActivityV3) obj;
                w1 w1Var = this.b;
                searchLocationActivityV3.f27359i = (dagger.android.c) w1Var.o5.get();
                searchLocationActivityV3.f29819k = dagger.internal.b.a(w1Var.V2);
                searchLocationActivityV3.f29820l = dagger.internal.b.a(w1Var.M);
                searchLocationActivityV3.f29821m = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                searchLocationActivityV3.n = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                searchLocationActivityV3.o = dagger.internal.b.a(w1Var.s8);
                searchLocationActivityV3.p = dagger.internal.b.a(w1Var.j3);
                searchLocationActivityV3.q = dagger.internal.b.a(w1Var.f40459d);
                searchLocationActivityV3.r = (IFeatureFlags) w1Var.f40463h.get();
                searchLocationActivityV3.s = (q4) this.o;
                break;
        }
    }

    public l2(w1 w1Var) {
        this.b = w1Var;
        int i2 = 22;
        this.f39874h = new q4(w1Var, this, 2, i2);
        this.f39875i = new q4(w1Var, this, 1, i2);
        this.f39869c = dagger.internal.f.a(new q4(w1Var, this, 5, i2));
        this.f39870d = dagger.internal.f.a(new q4(w1Var, this, 6, i2));
        this.f39871e = dagger.internal.f.a(new q4(w1Var, this, 7, i2));
        this.f39872f = dagger.internal.f.a(new q4(w1Var, this, 8, i2));
        this.f39873g = dagger.internal.f.a(new q4(w1Var, this, 9, i2));
        this.f39876j = new q4(w1Var, this, 4, i2);
        this.f39877k = new q4(w1Var, this, 10, i2);
        this.f39878l = new q4(w1Var, this, 3, i2);
        this.f39879m = new q4(w1Var, this, 11, i2);
        this.n = new q4(w1Var, this, 12, i2);
        this.o = new q4(w1Var, this, 0, i2);
    }
}
