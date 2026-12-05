package in.swiggy.android.dagger;

import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.nux.loginsignup.sharedlogin.SharedLoginOnboardingFragment;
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
public final class v4 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40428a = 1;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BaseFragment f40438l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.android.b f40439m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;

    public v4(w1 w1Var, f0 f0Var, PayBillDineoutFragment payBillDineoutFragment) {
        this.b = w1Var;
        this.f40439m = f0Var;
        this.f40438l = payBillDineoutFragment;
        int i2 = 20;
        this.f40429c = dagger.internal.b.b(new f3(w1Var, f0Var, this, 1, i2));
        this.f40430d = dagger.internal.b.b(new f3(w1Var, f0Var, this, 2, i2));
        this.f40431e = dagger.internal.f.a(new f3(w1Var, f0Var, this, 3, i2));
        this.f40432f = dagger.internal.f.a(new f3(w1Var, f0Var, this, 4, i2));
        this.n = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.N, w1Var.f40465j, 3));
        int i3 = 20;
        this.f40433g = dagger.internal.b.b(new f3(w1Var, f0Var, this, 6, i3));
        dagger.internal.e eVarB = dagger.internal.b.b(new f3(w1Var, f0Var, this, 5, i3));
        this.f40434h = eVarB;
        this.o = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, eVarB, w1Var.U7, 2));
        this.p = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, w1Var.L7, w1Var.N, w1Var.Tb, 3));
        this.q = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(this.f40434h, w1Var.N, 2));
        this.r = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.N, 1));
        int i4 = 20;
        this.f40435i = dagger.internal.b.b(new f3(w1Var, f0Var, this, 7, i4));
        this.f40436j = dagger.internal.b.b(new f3(w1Var, f0Var, this, 8, i4));
        this.s = new f3(w1Var, f0Var, this, 0, i4);
        this.f40437k = dagger.internal.b.b(new f3(w1Var, f0Var, this, 9, i4));
    }

    public CtaTransformer a() {
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40432f.get(), new DimensionTransformer());
    }

    public in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k b() {
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) ((e4) this.f40439m).f39546k.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40431e.get()), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) this.f40432f.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f40433g.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f40434h.get())), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(a())), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.f(new in.swiggy.android.tejas.feature.home.transformers.b(a())), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40428a;
        dagger.internal.e eVar = this.s;
        dagger.internal.e eVar2 = this.f40437k;
        w1 w1Var = this.b;
        dagger.android.b bVar = this.f40439m;
        switch (i2) {
            case 0:
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) obj;
                f0 f0Var = (f0) bVar;
                payBillDineoutFragment.O = (dagger.android.c) ((q4) f0Var.f39574e).get();
                payBillDineoutFragment.Q = (f3) eVar;
                payBillDineoutFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                payBillDineoutFragment.Y = dagger.internal.b.a(w1Var.E2);
                payBillDineoutFragment.p0 = (in.swiggy.android.dinersone.navigation.d) eVar2.get();
                payBillDineoutFragment.A0 = (in.swiggy.android.navigation.a) f0Var.f39575f.get();
                break;
            default:
                SharedLoginOnboardingFragment sharedLoginOnboardingFragment = (SharedLoginOnboardingFragment) obj;
                sharedLoginOnboardingFragment.O = (dagger.android.c) ((e4) bVar).f39544i.get();
                sharedLoginOnboardingFragment.Q = (q4) this.r;
                sharedLoginOnboardingFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                sharedLoginOnboardingFragment.Y = dagger.internal.b.a(w1Var.E2);
                sharedLoginOnboardingFragment.c0 = (in.swiggy.android.nux.onboarding.services.c) eVar2.get();
                sharedLoginOnboardingFragment.p0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) eVar.get();
                break;
        }
    }

    public v4(w1 w1Var, e4 e4Var, SharedLoginOnboardingFragment sharedLoginOnboardingFragment) {
        this.b = w1Var;
        this.f40439m = e4Var;
        this.f40438l = sharedLoginOnboardingFragment;
        int i2 = 24;
        this.f40429c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
        this.f40430d = dagger.internal.b.b(new q4(w1Var, this, 2, i2));
        this.f40431e = dagger.internal.f.a(new q4(w1Var, this, 5, i2));
        this.f40432f = dagger.internal.f.a(new q4(w1Var, this, 6, i2));
        this.f40433g = dagger.internal.f.a(new q4(w1Var, this, 7, i2));
        this.f40434h = dagger.internal.f.a(new q4(w1Var, this, 8, i2));
        this.n = new q4(w1Var, this, 4, i2);
        this.o = new q4(w1Var, this, 9, i2);
        this.p = new q4(w1Var, this, 3, i2);
        this.q = new q4(w1Var, this, 10, i2);
        this.r = new q4(w1Var, this, 0, i2);
        this.f40435i = dagger.internal.b.b(new q4(w1Var, this, 13, i2));
        this.f40436j = dagger.internal.b.b(new q4(w1Var, this, 12, i2));
        this.f40437k = dagger.internal.b.b(new q4(w1Var, this, 11, i2));
        this.s = dagger.internal.b.b(new q4(w1Var, this, 14, i2));
    }
}
