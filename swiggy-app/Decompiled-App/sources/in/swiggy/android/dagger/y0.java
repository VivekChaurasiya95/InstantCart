package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsJsonApi;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsProtoApi;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsJsonApi;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsProtobufAPI;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsJsonApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsProtobufApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsJsonApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsProtobufAPI;
import java.util.Optional;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.e B;
    public final Object C;
    public final Object D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;
    public final dagger.internal.e J;
    public final dagger.internal.e K;
    public final dagger.internal.e L;
    public final dagger.internal.e M;
    public final dagger.internal.e N;
    public final dagger.internal.e O;
    public final dagger.internal.e P;
    public final dagger.internal.e Q;
    public final dagger.internal.e R;
    public final dagger.internal.e S;
    public final dagger.internal.e T;
    public final dagger.internal.e U;
    public final dagger.internal.e V;
    public final dagger.internal.e W;
    public final dagger.internal.e X;
    public final dagger.internal.e Y;
    public final dagger.internal.e Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40584a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40585c;
    public final dagger.internal.e c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40595m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e p0;
    public final dagger.internal.e q;
    public final dagger.internal.c r;
    public final dagger.internal.c s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.c x;
    public final dagger.internal.c y;
    public final dagger.internal.c z;

    public y0(w1 w1Var, j1 j1Var, RestaurantListingFragment restaurantListingFragment) {
        this.f40584a = 0;
        this.b = w1Var;
        this.D = j1Var;
        this.C = restaurantListingFragment;
        this.f40585c = dagger.internal.b.b(new o0(w1Var, j1Var, this, 2, 7));
        this.f40586d = n0.g(w1Var, j1Var, this, 1);
        this.f40587e = n0.g(w1Var, j1Var, this, 5);
        this.f40588f = n0.g(w1Var, j1Var, this, 6);
        this.r = dagger.internal.c.a(dagger.internal.d.a());
        this.s = dagger.internal.c.a(dagger.internal.d.a());
        this.x = dagger.internal.c.a(dagger.internal.d.a());
        this.f40589g = n0.g(w1Var, j1Var, this, 8);
        this.f40590h = n0.g(w1Var, j1Var, this, 7);
        dagger.internal.e eVarG = n0.g(w1Var, j1Var, this, 9);
        this.f40591i = eVarG;
        this.y = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, this.f40590h, w1Var.f40463h, eVarG, 17));
        this.z = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        this.f40592j = n0.g(w1Var, j1Var, this, 10);
        this.f40593k = n0.g(w1Var, j1Var, this, 12);
        this.f40594l = n0.g(w1Var, j1Var, this, 11);
        dagger.internal.e eVarG2 = n0.g(w1Var, j1Var, this, 13);
        this.f40595m = eVarG2;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.c cVar = this.z;
        dagger.internal.e eVar2 = this.f40592j;
        dagger.internal.e eVar3 = this.f40590h;
        v1 v1Var = w1Var.r;
        this.A = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVar, eVar2, eVar3, v1Var, this.f40594l, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.f40591i, eVarG2, 0));
        this.n = n0.g(w1Var, j1Var, this, 14);
        dagger.internal.e eVarG3 = n0.g(w1Var, j1Var, this, 15);
        this.o = eVarG3;
        this.E = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, eVarG3, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.F = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, j1Var.F, 8));
        int i2 = 7;
        this.L = new o0(w1Var, j1Var, this, 16, i2);
        this.M = new o0(w1Var, j1Var, this, 17, i2);
        this.N = new o0(w1Var, j1Var, this, 19, i2);
        this.O = new o0(w1Var, j1Var, this, 20, i2);
        this.P = new o0(w1Var, j1Var, this, 21, i2);
        this.Q = new o0(w1Var, j1Var, this, 22, i2);
        this.R = new o0(w1Var, j1Var, this, 23, i2);
        this.S = new o0(w1Var, j1Var, this, 18, i2);
        dagger.internal.e eVarG4 = n0.g(w1Var, j1Var, this, 24);
        this.p = eVarG4;
        this.G = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.f40590h, j1Var.F, (o0) this.L, (o0) this.M, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, (o0) this.S, w1Var.s3, this.f40591i, eVarG4, this.f40595m, 0));
        this.T = new o0(w1Var, j1Var, this, 25, 7);
        this.q = n0.g(w1Var, j1Var, this, 26);
        this.H = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.o, (o0) this.T, this.q, this.f40591i, n0.g(w1Var, j1Var, this, 27), 0));
        this.t = n0.g(w1Var, j1Var, this, 28);
        int i3 = 7;
        this.u = dagger.internal.b.b(new o0(w1Var, j1Var, this, 4, i3));
        this.v = n0.g(w1Var, j1Var, this, 29);
        this.w = n0.g(w1Var, j1Var, this, 30);
        this.B = n0.g(w1Var, j1Var, this, 31);
        this.U = new o0(w1Var, j1Var, this, 32, i3);
        this.V = new o0(w1Var, j1Var, this, 33, i3);
        this.W = new o0(w1Var, j1Var, this, 3, i3);
        this.I = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, w1Var.r, w1Var.t, this.f40594l, w1Var.K7, w1Var.L7, w1Var.f40466k, w1Var.f40463h, w1Var.Z, this.f40592j, this.f40590h, w1Var.f40459d, this.f40591i, this.f40595m, 2));
        this.J = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, this.f40594l, w1Var.N, w1Var.f40467l, this.f40590h, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, this.f40592j, w1Var.f40463h, n0.g(w1Var, j1Var, this, 34), w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        int i4 = 7;
        this.X = new o0(w1Var, j1Var, this, 36, i4);
        this.Y = new o0(w1Var, j1Var, this, 37, i4);
        this.Z = new o0(w1Var, j1Var, this, 35, i4);
        this.c0 = new o0(w1Var, j1Var, this, 0, i4);
        this.K = dagger.internal.c.a(dagger.internal.d.a());
        this.p0 = new o0(w1Var, j1Var, this, 38, i4);
    }

    public in.swiggy.android.tejas.feature.search.api.e a() {
        w1 w1Var = this.b;
        Retrofit retrofit = (Retrofit) w1Var.Z2.get();
        in.swiggy.android.tejas.feature.search.api.c cVar = in.swiggy.android.tejas.feature.search.api.c.INSTANCE;
        return new in.swiggy.android.tejas.feature.search.api.e((ISearchResultsProtobufAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ISearchResultsProtobufAPI.class), (ISearchResultsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchResultsJsonApi.class), (ISearchMoreOptionsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchMoreOptionsJsonApi.class), (ISearchMoreOptionsProtoApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchMoreOptionsProtoApi.class), (ISearchSuggestionsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchSuggestionsJsonApi.class), (ISearchSuggestionsProtobufAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchSuggestionsProtobufAPI.class), (ISearchInlineAdsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchInlineAdsJsonApi.class), (ISearchInlineAdsProtobufApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchInlineAdsProtobufApi.class), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40584a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                RestaurantListingFragment restaurantListingFragment = (RestaurantListingFragment) obj;
                restaurantListingFragment.O = (dagger.android.c) ((j1) this.D).B.get();
                restaurantListingFragment.Q = (o0) this.c0;
                restaurantListingFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                restaurantListingFragment.Y = dagger.internal.b.a(w1Var.E2);
                restaurantListingFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                restaurantListingFragment.A0 = new in.swiggy.android.customisationsheets.cart.b();
                restaurantListingFragment.C0 = (ICartServiceProvider) this.f40594l.get();
                restaurantListingFragment.e1 = (dagger.b) ((dagger.internal.c) this.K).f27364a;
                restaurantListingFragment.g1 = (in.swiggy.android.tejas.feature.relevance.b) ((o0) this.p0).get();
                restaurantListingFragment.p1 = Optional.of(new in.swiggy.android.commonapp.navigator.g());
                break;
            default:
                SearchActivity searchActivity = (SearchActivity) obj;
                dagger.internal.e eVar = this.Y;
                searchActivity.f27359i = (dagger.android.c) ((q4) eVar).get();
                searchActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                searchActivity.n = dagger.internal.b.a(w1Var.N);
                searchActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                searchActivity.p = (SharedPreferences) w1Var.f40459d.get();
                searchActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                searchActivity.r = w1Var.M0();
                searchActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                searchActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                searchActivity.u = dagger.internal.b.a(w1Var.t);
                searchActivity.v = (dagger.b) w1Var.x7.f27364a;
                searchActivity.A = (in.swiggy.android.commonsui.rv.b) this.f40585c.get();
                searchActivity.B = (in.swiggy.android.commonsui.rv.c) this.f40586d.get();
                searchActivity.C = dagger.internal.b.a(this.f40589g);
                searchActivity.D = dagger.internal.b.a((q4) this.Z);
                searchActivity.G = dagger.internal.b.a((q4) eVar);
                searchActivity.H = dagger.internal.b.a(w1Var.oa);
                break;
        }
    }

    public y0(w1 w1Var, com.moengage.core.internal.repository.e eVar, SearchActivity searchActivity) {
        this.f40584a = 1;
        this.b = w1Var;
        this.C = eVar;
        this.D = searchActivity;
        int i2 = 21;
        this.E = new q4(w1Var, this, 1, i2);
        this.F = new q4(w1Var, this, 2, i2);
        this.G = new q4(w1Var, this, 3, i2);
        this.H = new q4(w1Var, this, 4, i2);
        this.I = new q4(w1Var, this, 5, i2);
        this.J = new q4(w1Var, this, 6, i2);
        this.K = new q4(w1Var, this, 7, i2);
        this.L = new q4(w1Var, this, 8, i2);
        this.M = new q4(w1Var, this, 9, i2);
        this.N = new q4(w1Var, this, 10, i2);
        this.O = new q4(w1Var, this, 11, i2);
        this.P = new q4(w1Var, this, 12, i2);
        this.Q = new q4(w1Var, this, 13, i2);
        this.R = new q4(w1Var, this, 14, i2);
        this.S = new q4(w1Var, this, 15, i2);
        this.T = new q4(w1Var, this, 16, i2);
        this.U = new q4(w1Var, this, 17, i2);
        this.V = new q4(w1Var, this, 18, i2);
        this.W = new q4(w1Var, this, 19, i2);
        this.X = new q4(w1Var, this, 20, i2);
        int i3 = 0;
        this.Y = new q4(w1Var, this, i3, i2);
        this.f40585c = j4.e(w1Var, this, 21);
        this.f40586d = j4.e(w1Var, this, 22);
        this.f40587e = j4.e(w1Var, this, 25);
        this.f40588f = j4.e(w1Var, this, 24);
        this.f40589g = j4.e(w1Var, this, 23);
        this.Z = new q4(w1Var, this, 26, i2);
        this.f40590h = j4.e(w1Var, this, 27);
        this.f40591i = j4.e(w1Var, this, 30);
        this.f40592j = j4.e(w1Var, this, 29);
        this.f40593k = j4.e(w1Var, this, 28);
        this.f40594l = j4.e(w1Var, this, 31);
        this.f40595m = j4.e(w1Var, this, 32);
        this.n = j4.e(w1Var, this, 33);
        this.o = j4.e(w1Var, this, 35);
        this.p = j4.e(w1Var, this, 36);
        this.q = j4.e(w1Var, this, 34);
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        this.r = cVarA;
        this.s = dagger.internal.c.a(new in.swiggy.android.discovery.gifting.g(w1Var.r, w1Var.B9, w1Var.f40461f, w1Var.f40465j, cVarA, w1Var.v9));
        this.t = j4.e(w1Var, this, 37);
        this.u = j4.e(w1Var, this, 38);
        this.v = j4.e(w1Var, this, 39);
        this.w = j4.e(w1Var, this, 40);
        this.x = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g((q4) this.Y, w1Var.p5, w1Var.N, w1Var.r, 1));
        this.y = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((q4) this.Y, w1Var.s5, w1Var.t, w1Var.j3, w1Var.N, 0));
        this.z = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((q4) this.Y, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.A = dagger.internal.c.a(new in.swiggy.android.fragments.d((q4) this.Y, w1Var.M7, w1Var.J6, i3));
        this.B = j4.e(w1Var, this, 41);
        this.c0 = j4.e(w1Var, this, 42);
        this.p0 = j4.e(w1Var, this, 43);
    }
}
