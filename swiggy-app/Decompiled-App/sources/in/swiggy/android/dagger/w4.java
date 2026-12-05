package in.swiggy.android.dagger;

import in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentV3;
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

/* JADX INFO: loaded from: classes.dex */
public final class w4 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PhoneNumberFragmentV3 f40493a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e4 f40494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l3 f40503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l3 f40504m;
    public final l3 n;
    public final l3 o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;

    public w4(w1 w1Var, e4 e4Var, PhoneNumberFragmentV3 phoneNumberFragmentV3) {
        this.b = w1Var;
        this.f40494c = e4Var;
        this.f40493a = phoneNumberFragmentV3;
        this.f40495d = dagger.internal.b.b(new l3(w1Var, this, 1, 2));
        this.f40496e = dagger.internal.b.b(new l3(w1Var, this, 2, 2));
        this.f40497f = dagger.internal.b.b(new l3(w1Var, this, 3, 2));
        this.f40498g = dagger.internal.b.b(new l3(w1Var, this, 4, 2));
        this.f40499h = dagger.internal.f.a(new l3(w1Var, this, 7, 2));
        this.f40500i = dagger.internal.f.a(new l3(w1Var, this, 8, 2));
        this.f40501j = dagger.internal.f.a(new l3(w1Var, this, 9, 2));
        this.f40502k = dagger.internal.f.a(new l3(w1Var, this, 10, 2));
        this.f40503l = new l3(w1Var, this, 6, 2);
        this.f40504m = new l3(w1Var, this, 11, 2);
        this.n = new l3(w1Var, this, 5, 2);
        this.o = new l3(w1Var, this, 12, 2);
        this.p = dagger.internal.b.b(new l3(w1Var, this, 0, 2));
        this.q = dagger.internal.b.b(new l3(w1Var, this, 15, 2));
        this.r = dagger.internal.b.b(new l3(w1Var, this, 14, 2));
        this.s = dagger.internal.b.b(new l3(w1Var, this, 13, 2));
        this.t = dagger.internal.b.b(new l3(w1Var, this, 16, 2));
    }

    public final CtaTransformer a() {
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40500i.get(), new DimensionTransformer());
    }

    public final in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k b() {
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) this.f40494c.f39546k.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40499h.get()), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) this.f40500i.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f40501j.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f40502k.get())), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(a())), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.f(new in.swiggy.android.tejas.feature.home.transformers.b(a())), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        PhoneNumberFragmentV3 phoneNumberFragmentV3 = (PhoneNumberFragmentV3) obj;
        phoneNumberFragmentV3.O = (dagger.android.c) this.f40494c.f39544i.get();
        phoneNumberFragmentV3.Q = this.p;
        w1 w1Var = this.b;
        phoneNumberFragmentV3.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        phoneNumberFragmentV3.Y = dagger.internal.b.a(w1Var.E2);
        phoneNumberFragmentV3.p0 = (in.swiggy.android.nux.onboarding.services.c) this.s.get();
        phoneNumberFragmentV3.A0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) this.t.get();
        phoneNumberFragmentV3.C0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        phoneNumberFragmentV3.c1 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
    }
}
