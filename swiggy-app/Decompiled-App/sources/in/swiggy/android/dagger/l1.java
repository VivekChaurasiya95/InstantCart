package in.swiggy.android.dagger;

import android.location.LocationManager;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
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
public final class l1 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39856a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f39860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f39861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39867m;

    public l1(w1 w1Var, int i2) {
        this.f39856a = i2;
        int i3 = 10;
        int i4 = 9;
        int i5 = 1;
        int i6 = 8;
        int i7 = 2;
        int i8 = 7;
        int i9 = 6;
        int i10 = 5;
        int i11 = 4;
        int i12 = 3;
        int i13 = 0;
        switch (i2) {
            case 3:
                this.b = w1Var;
                this.f39857c = dagger.internal.f.a(new a2(w1Var, this, 3, 28));
                this.f39858d = dagger.internal.f.a(new a2(w1Var, this, 4, 28));
                this.f39859e = dagger.internal.f.a(new a2(w1Var, this, 5, 28));
                this.f39860f = dagger.internal.f.a(new a2(w1Var, this, 6, 28));
                this.f39861g = dagger.internal.f.a(new a2(w1Var, this, 7, 28));
                this.f39862h = new a2(w1Var, this, 2, 28);
                this.f39863i = new a2(w1Var, this, 8, 28);
                this.f39864j = new a2(w1Var, this, 1, 28);
                this.f39865k = new a2(w1Var, this, 9, 28);
                this.f39866l = dagger.internal.b.b(new a2(w1Var, this, 0, 28));
                this.f39867m = dagger.internal.b.b(new a2(w1Var, this, 10, 28));
                break;
            default:
                this.b = w1Var;
                int i14 = 26;
                this.f39857c = dagger.internal.f.a(new k(w1Var, this, i12, i14));
                this.f39858d = dagger.internal.f.a(new k(w1Var, this, i11, i14));
                this.f39859e = dagger.internal.f.a(new k(w1Var, this, i10, i14));
                this.f39860f = dagger.internal.f.a(new k(w1Var, this, i9, i14));
                this.f39861g = dagger.internal.f.a(new k(w1Var, this, i8, i14));
                this.f39862h = new k(w1Var, this, i7, i14);
                this.f39863i = new k(w1Var, this, i6, i14);
                this.f39864j = new k(w1Var, this, i5, i14);
                this.f39865k = new k(w1Var, this, i4, i14);
                this.f39866l = dagger.internal.b.b(new k(w1Var, this, i13, i14));
                this.f39867m = dagger.internal.b.b(new k(w1Var, this, i3, i14));
                break;
        }
    }

    public CtaTransformer a() {
        switch (this.f39856a) {
            case 1:
                break;
        }
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f39859e.get(), new DimensionTransformer());
    }

    public in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k b() {
        int i2 = this.f39856a;
        Object obj = this.f39861g;
        Object obj2 = this.f39860f;
        dagger.internal.e eVar = this.f39859e;
        dagger.internal.e eVar2 = this.f39858d;
        dagger.internal.e eVar3 = this.f39857c;
        switch (i2) {
            case 1:
                break;
        }
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) eVar3.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) obj2).get()), (in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) obj).get())), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(a())), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.f(new in.swiggy.android.tejas.feature.home.transformers.b(a())), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39856a;
        Object obj2 = this.f39861g;
        dagger.internal.e eVar = this.f39866l;
        dagger.internal.e eVar2 = this.f39867m;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.x1 = (dagger.android.c) ((e2) obj2).f39522k.get();
                menuItemDetailsBottomSheetV4Fragment.A1 = (k) eVar2;
                menuItemDetailsBottomSheetV4Fragment.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment.h2 = (in.swiggy.android.menupage.menuclickservice.a) this.f39859e.get();
                break;
            case 1:
                DeepLinkActivity deepLinkActivity = (DeepLinkActivity) obj;
                deepLinkActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                deepLinkActivity.f57505k = eVar;
                deepLinkActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar2.get();
                deepLinkActivity.r = dagger.internal.b.a(w1Var.f40463h);
                deepLinkActivity.s = dagger.internal.b.a(w1Var.E2);
                deepLinkActivity.t = dagger.internal.b.a(w1Var.t);
                deepLinkActivity.v = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                deepLinkActivity.w = dagger.internal.b.a(w1Var.x1);
                deepLinkActivity.x = dagger.internal.b.a(w1Var.f40459d);
                deepLinkActivity.y = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                deepLinkActivity.z = new in.swiggy.android.apps.swiggy.a(8);
                deepLinkActivity.A = dagger.internal.b.a(w1Var.b6);
                deepLinkActivity.B = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                deepLinkActivity.C = (LocationManager) w1Var.g1.get();
                deepLinkActivity.D = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                deepLinkActivity.E = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                deepLinkActivity.F = dagger.internal.b.a(w1Var.j3);
                deepLinkActivity.G = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get();
                deepLinkActivity.H = dagger.internal.b.a(w1Var.f40465j);
                deepLinkActivity.I = dagger.internal.b.a(w1Var.Q);
                deepLinkActivity.L = dagger.internal.b.a(w1Var.M);
                deepLinkActivity.N = dagger.internal.b.a(w1Var.p1);
                deepLinkActivity.O = dagger.internal.b.a(w1Var.E2);
                break;
            case 2:
                DineoutGalleryFragment dineoutGalleryFragment = (DineoutGalleryFragment) obj;
                f0 f0Var = (f0) obj2;
                dineoutGalleryFragment.O = (dagger.android.c) ((k) f0Var.f39574e).get();
                dineoutGalleryFragment.Q = (k) eVar;
                dineoutGalleryFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                dineoutGalleryFragment.Y = dagger.internal.b.a(w1Var.E2);
                dineoutGalleryFragment.p0 = (in.swiggy.android.discovery.services.a) eVar2.get();
                dineoutGalleryFragment.A0 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                dineoutGalleryFragment.C0 = (in.swiggy.android.navigation.a) f0Var.f39575f.get();
                break;
            default:
                IMLauncherActivity iMLauncherActivity = (IMLauncherActivity) obj;
                iMLauncherActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                iMLauncherActivity.f57505k = eVar;
                iMLauncherActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar2.get();
                iMLauncherActivity.r = dagger.internal.b.a(w1Var.f40463h);
                iMLauncherActivity.s = dagger.internal.b.a(w1Var.E2);
                iMLauncherActivity.t = dagger.internal.b.a(w1Var.t);
                iMLauncherActivity.v = dagger.internal.b.a(w1Var.O2);
                iMLauncherActivity.w = dagger.internal.b.a(w1Var.V2);
                iMLauncherActivity.x = dagger.internal.b.a(w1Var.f40459d);
                iMLauncherActivity.y = dagger.internal.b.a(w1Var.f40465j);
                iMLauncherActivity.z = (in.swiggy.android.utils.launcher.a) w1Var.U9.get();
                iMLauncherActivity.A = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                dagger.internal.b.a(w1Var.o);
                iMLauncherActivity.B = (io.reactivex.processors.a) w1Var.M.get();
                iMLauncherActivity.C = dagger.internal.b.a(w1Var.N);
                iMLauncherActivity.D = dagger.internal.b.a(w1Var.g1);
                iMLauncherActivity.E = dagger.internal.b.a(w1Var.m3);
                dagger.internal.b.a(w1Var.Z);
                dagger.internal.b.a(w1Var.j3);
                iMLauncherActivity.F = dagger.internal.b.a(w1Var.y1);
                iMLauncherActivity.G = dagger.internal.b.a(w1Var.p1);
                iMLauncherActivity.I = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                iMLauncherActivity.J = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
                break;
        }
    }

    public l1(w1 w1Var, e2 e2Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f39856a = 0;
        this.b = w1Var;
        this.f39861g = e2Var;
        this.f39860f = menuItemDetailsBottomSheetV4Fragment;
        int i2 = 17;
        this.f39857c = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f39858d = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f39862h = new k(w1Var, this, 3, i2);
        this.f39863i = new k(w1Var, this, 4, i2);
        this.f39864j = new k(w1Var, this, 5, i2);
        this.f39865k = new k(w1Var, this, 6, i2);
        this.f39866l = new k(w1Var, this, 7, i2);
        this.f39867m = new k(w1Var, this, 0, i2);
        this.f39859e = dagger.internal.b.b(new k(w1Var, this, 8, i2));
    }

    public l1(w1 w1Var, f0 f0Var, DineoutGalleryFragment dineoutGalleryFragment) {
        this.f39856a = 2;
        this.b = w1Var;
        this.f39861g = f0Var;
        this.f39860f = dineoutGalleryFragment;
        int i2 = 28;
        this.f39857c = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f39858d = dagger.internal.f.a(new k(w1Var, this, 2, i2));
        this.f39859e = dagger.internal.f.a(new k(w1Var, this, 3, i2));
        this.f39862h = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 8));
        this.f39863i = dagger.internal.b.b(new k(w1Var, this, 5, i2));
        this.f39864j = dagger.internal.b.b(new k(w1Var, this, 4, i2));
        this.f39865k = dagger.internal.b.b(new k(w1Var, this, 6, i2));
        this.f39866l = new k(w1Var, this, 0, i2);
        this.f39867m = dagger.internal.b.b(new k(w1Var, this, 7, i2));
    }
}
