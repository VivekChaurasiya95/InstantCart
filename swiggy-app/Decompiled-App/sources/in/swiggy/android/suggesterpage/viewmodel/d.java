package in.swiggy.android.suggesterpage.viewmodel;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i;
import in.swiggy.android.partialcart.m;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.searchcommons.SearchBarSource;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchcommons.tabs.j;
import in.swiggy.android.searchcommons.tabs.n;
import in.swiggy.android.searchpagecommons.o;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.searchsuggestion.y;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.v;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {
    public final Lazy A;
    public boolean B;
    public final io.reactivex.disposables.a C;
    public final ObservableArrayList D;
    public final ObservableBoolean E;
    public final ObservableInt F;
    public final in.swiggy.android.listingkit.c G;
    public final f H;
    public c I;
    public final SearchEntryPoint J;
    public final ObservableField K;
    public final o L;
    public g0 M;
    public final j N;
    public final n O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public final Lazy T;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.suggesterpage.services.a f64693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.searchsuggestion.usecases.a f64694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f64696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f64698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.b f64699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.b f64700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.b f64701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f64702m;
    public dagger.b n;
    public dagger.a o;
    public dagger.a p;
    public ICartServiceProvider q;
    public IMroCartService r;
    public in.swiggy.android.repositories.cart.interfaces.f s;
    public SharedPreferences t;
    public k u;
    public dagger.a v;
    public dagger.a w;
    public boolean x;
    public boolean y;
    public final io.reactivex.android.schedulers.e z;

    public d(in.swiggy.android.suggesterpage.services.a aVar, in.swiggy.android.searchsuggestion.usecases.a aVar2, in.swiggy.android.commons.utils.a aVar3, c0 c0Var) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        c0Var.getClass();
        this.f64693d = aVar;
        this.f64694e = aVar2;
        this.f64695f = aVar3;
        this.z = io.reactivex.android.schedulers.b.a();
        this.A = LazyKt.lazy(new a(this, 0));
        io.reactivex.disposables.a aVar4 = new io.reactivex.disposables.a();
        this.C = aVar4;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.D = observableArrayList;
        this.E = new ObservableBoolean();
        this.F = new ObservableInt(0);
        this.G = new in.swiggy.android.listingkit.c();
        this.H = new f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = new in.swiggy.android.accounts.fragmentservices.impl.e(new SuggesterFragmentViewModel$searchBarActionsManager$1(2, this, d.class, "onSearchQueryChanged", "onSearchQueryChanged(Ljava/lang/String;Ljava/lang/String;)V", 0), new SuggesterFragmentViewModel$searchBarActionsManager$2(0, this, d.class, "queryBackAction", "queryBackAction()V", 0), new SuggesterFragmentViewModel$searchBarActionsManager$3(0, this, d.class, "queryCrossClickAction", "queryCrossClickAction()V", 0), new SuggesterFragmentViewModel$searchBarActionsManager$4(2, this, d.class, "keyboardSearchClicked", "keyboardSearchClicked(Ljava/lang/String;Ljava/lang/String;)V", 0));
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.FOOD;
        this.J = searchEntryPoint;
        ObservableField observableField = new ObservableField(searchEntryPoint);
        this.K = observableField;
        this.L = new o(eVar, aVar, aVar4, searchEntryPoint, SearchBarSource.SUGGESTER, new in.swiggy.android.referral.c(25), new ObservableBoolean(false), new ObservableBoolean(false), false, null, SearchStackBehaviour.Default, new in.swiggy.android.pageconfigs.d(null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, null, c0Var.c(), DeobfuscatorHelper.MAX_CHUNK_LENGTH), ((in.swiggy.android.dependencyconfig.d) aVar3).a(), new in.swiggy.android.searchresults.aisearchloader.b(7), observableField, null);
        j jVar = new j(new in.swiggy.android.dosplitbill.presentation.ui.c(23), new a(this, 1));
        this.N = jVar;
        this.O = new n(new SuggesterFragmentViewModel$searchTabViewModel$1(2, this, d.class, "onNavigationTabItemClick", "onNavigationTabItemClick(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;)V", 0), aVar4, searchEntryPoint, jVar, new a(this, 2));
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = LazyKt.lazy(new a(this, 3));
    }

    public static String T3(String str) {
        return w.k("&randomTrackingId=", str);
    }

    public final String R3() {
        return com.google.android.play.core.appupdate.b.v0(this.Q) ? w.k("&autoSuggestLimit=", this.Q) : "";
    }

    public final String S3() {
        return w.k("&category=", this.P);
    }

    public final m U3() {
        return (m) this.A.getF87262a();
    }

    public final e V3() {
        e eVar = this.f64696g;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("deepLinkUtils");
        throw null;
    }

    public final IFeatureFlags W3() {
        IFeatureFlags iFeatureFlags = this.f64698i;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final boolean X3() {
        SearchEntryPoint searchEntryPoint = (SearchEntryPoint) this.K.b;
        if (searchEntryPoint == null) {
            searchEntryPoint = SearchEntryPoint.FOOD;
        }
        return searchEntryPoint == SearchEntryPoint.AIP_SEARCH;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    public final void Y3(String str, String str2) {
        in.swiggy.android.mvvm.base.a aVar;
        CTA ctaC;
        String link;
        str.getClass();
        str2.getClass();
        if (X3()) {
            return;
        }
        boolean zO = com.facebook.appevents.j.O(W3().getValue("xp_food_ai_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        if (zO && str.length() >= ((Number) this.T.getF87262a()).intValue()) {
            g0 g0Var = this.M;
            if (!Intrinsics.e(g0Var != null ? g0Var.A1 : null, str)) {
                Z3(str, str2);
            }
            g0 g0Var2 = this.M;
            if (g0Var2 != null && g0Var2.U) {
                this.I = new c(str, str2);
                this.L.z();
                return;
            }
        }
        String value = W3().getValue("use_first_suggestion_on_hit_enter");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO2 = com.facebook.appevents.j.O(value, false);
        g0 g0Var3 = this.M;
        if (g0Var3 == null || !com.facebook.appevents.j.O(W3().getValue("search_autosuggest_remove_hit_enter"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) || zO2 || zO) {
            if (g0Var3 != null) {
                g0Var3.R3();
            }
            String strConcat = "query=".concat(str);
            String strS3 = S3();
            String strT3 = T3(str2);
            String strR3 = R3();
            StringBuilder sbW = w.w("swiggy://explore?", strConcat, strS3, "&screenSource=FOOD", strT3);
            sbW.append(strR3);
            String string = sbW.toString();
            if (zO && g0Var3 != null && g0Var3.Y1) {
                string = string.concat("&ai_search=true&submitAction=ENTER");
            } else if (zO2 && g0Var3 != null && (aVar = g0Var3.W1) != null) {
                if (aVar instanceof i) {
                    CTA ctaP = ((i) aVar).f58703a.a().p();
                    if (ctaP != null) {
                        link = ctaP.getLink();
                    } else {
                        link = null;
                    }
                } else if (!(aVar instanceof y) || (ctaC = ((y) aVar).f64218a.a().c()) == null) {
                    link = null;
                } else {
                    link = ctaC.getLink();
                }
                if (link != null) {
                    string = com.airbnb.lottie.compose.a.n(link, S3(), "&screenSource=FOOD", T3(str2), R3());
                }
            }
            this.f64693d.a(V3(), string);
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f64697h;
            if (aVar2 == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(-1, "explore", "click-auto-suggest-result", str, str2);
            in.swiggy.android.analytics.interfaces.a aVar3 = this.f64697h;
            if (aVar3 != null) {
                aVar3.d(cVarF);
            } else {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
        }
    }

    public final void Z3(String str, String str2) {
        String str3;
        str.getClass();
        str2.getClass();
        c cVar = this.I;
        o oVar = this.L;
        if (cVar == null) {
            str3 = str;
        } else {
            str3 = str;
            if (!Intrinsics.e(cVar.f64692a, str3)) {
                this.I = null;
                oVar.A();
            }
        }
        in.swiggy.android.logging.error.a aVar = new in.swiggy.android.logging.error.a("contextual-search", this.S);
        if (str3.length() < ((Number) this.T.getF87262a()).intValue()) {
            if (str.length() == 0) {
                oVar.b();
                return;
            }
            return;
        }
        g0 g0Var = this.M;
        if (g0Var != null) {
            g0.n4(g0Var, str, str2, aVar, null, 24);
            return;
        }
        g gVar = new g((Object) null, 7);
        dagger.b bVar = this.f64701l;
        if (bVar == null) {
            Intrinsics.l("searchSuggestionChildVMHelperMembersInjector");
            throw null;
        }
        bVar.injectMembers(gVar);
        SuggesterFragmentViewModel$onSearchQueryChanged$1 suggesterFragmentViewModel$onSearchQueryChanged$1 = new SuggesterFragmentViewModel$onSearchQueryChanged$1(1, this, d.class, "onRecyclerDataSetChanged", "onRecyclerDataSetChanged(Lin/swiggy/android/searchcommons/SearchRecyclerData;)V", 0);
        SuggesterFragmentViewModel$onSearchQueryChanged$2 suggesterFragmentViewModel$onSearchQueryChanged$2 = new SuggesterFragmentViewModel$onSearchQueryChanged$2(4, this, d.class, "suggestionItemClickAction", "suggestionItemClickAction(Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/SearchSuggestion;Ljava/lang/String;ZLjava/lang/String;)V", 0);
        SuggesterFragmentViewModel$onSearchQueryChanged$3 suggesterFragmentViewModel$onSearchQueryChanged$3 = new SuggesterFragmentViewModel$onSearchQueryChanged$3(4, this, d.class, "suggestionItemClickActionNew", "suggestionItemClickActionNew(Lin/swiggy/android/tejas/feature/search/suggestions/model/GlobalSearchSuggestion;Ljava/lang/String;Ljava/util/HashMap;Lin/swiggy/android/searchutils/SRPSourceScreen;)V", 0);
        SuggesterFragmentViewModel$onSearchQueryChanged$4 suggesterFragmentViewModel$onSearchQueryChanged$4 = new SuggesterFragmentViewModel$onSearchQueryChanged$4(1, this, d.class, "showAllSuggestionClickAction", "showAllSuggestionClickAction(Ljava/lang/String;)V", 0);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        ObservableField observableField = new ObservableField("");
        SearchEntryPoint searchEntryPoint = (SearchEntryPoint) this.K.b;
        if (searchEntryPoint == null) {
            searchEntryPoint = SearchEntryPoint.FOOD;
        }
        g0 g0Var2 = new g0(suggesterFragmentViewModel$onSearchQueryChanged$1, null, suggesterFragmentViewModel$onSearchQueryChanged$2, suggesterFragmentViewModel$onSearchQueryChanged$3, gVar, this.J, this.O, observableField, observableBoolean, "", null, null, null, null, suggesterFragmentViewModel$onSearchQueryChanged$4, null, null, this.f64694e, searchEntryPoint, new b(this, 1), null, 2258944);
        this.M = g0Var2;
        String str4 = this.Q;
        str4.getClass();
        g0Var2.O = str4;
        String str5 = this.P;
        str5.getClass();
        g0Var2.P = str5;
        dagger.b bVar2 = this.f64699j;
        if (bVar2 == null) {
            Intrinsics.l("searchSuggestionsViewModelInjector");
            throw null;
        }
        bVar2.injectMembers(g0Var2);
        g0 g0Var3 = this.M;
        if (g0Var3 != null) {
            g0Var3.init();
        }
        g0 g0Var4 = this.M;
        if (g0Var4 != null) {
            g0.n4(g0Var4, str3, str2, aVar, null, 24);
        }
    }

    public final void a4(String str) {
        k kVar = this.u;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        Drawable drawableMutate = kVar.f(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp).mutate();
        drawableMutate.getClass();
        k kVar2 = this.u;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        drawableMutate.setTint(kVar2.a(in.swiggy.android.dls.g.red1));
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableMutate, null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 84);
        in.swiggy.android.suggesterpage.services.a aVar = this.f64693d;
        aVar.getClass();
        SuggesterFragment suggesterFragment = aVar.f64682a;
        View view = suggesterFragment.getView();
        if (view == null) {
            return;
        }
        View view2 = ((in.swiggy.android.suggesterpage.databinding.b) suggesterFragment.t1()).x;
        view2.getClass();
        View view3 = view2.getVisibility() == 0 ? view2 : null;
        (view3 != null ? in.swiggy.dls.componentkit.snackbar.helpers.c.d(view, gVar, view3, view.getResources().getDisplayMetrics().density * 10.0f, false) : in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28)).c();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        String string2;
        String string3;
        String string4;
        in.swiggy.android.searchutils.a aVar = SearchEntryPoint.Companion;
        Bundle bundle = this.f57508a;
        String string5 = bundle != null ? bundle.getString("entryPoint") : null;
        String str = "";
        if (string5 == null) {
            string5 = "";
        }
        aVar.getClass();
        this.K.f(in.swiggy.android.searchutils.a.a(string5));
        dagger.b bVar = this.f64700k;
        if (bVar == null) {
            Intrinsics.l("searchQueryViewModelMembersInjector");
            throw null;
        }
        o oVar = this.L;
        bVar.injectMembers(oVar);
        oVar.p();
        if (com.facebook.appevents.j.O(W3().getValue("xp_food_ai_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            dagger.a aVar2 = this.w;
            if (aVar2 == null) {
                Intrinsics.l("aiSearchLoaderImagePreloader");
                throw null;
            }
            ((in.swiggy.android.searchresults.aisearchloader.g) aVar2.get()).a();
        }
        dagger.b bVar2 = this.f64702m;
        if (bVar2 == null) {
            Intrinsics.l("searchTabViewModelMembersInjector");
            throw null;
        }
        n nVar = this.O;
        bVar2.injectMembers(nVar);
        dagger.b bVar3 = this.n;
        if (bVar3 == null) {
            Intrinsics.l("searchTabAnimationHandlerInjector");
            throw null;
        }
        bVar3.injectMembers(this.N);
        nVar.e();
        oVar.u();
        in.swiggy.android.suggesterpage.services.a aVar3 = this.f64693d;
        SwiggyEditTextView swiggyEditTextView = ((in.swiggy.android.suggesterpage.databinding.b) aVar3.f64688h.getF87262a()).D.w;
        swiggyEditTextView.getClass();
        com.facebook.appevents.c.t0(swiggyEditTextView, true);
        ((in.swiggy.android.suggesterpage.databinding.b) aVar3.f64688h.getF87262a()).C.setY(-1000.0f);
        ((in.swiggy.android.suggesterpage.databinding.b) aVar3.f64688h.getF87262a()).C.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Bundle bundle2 = this.f57508a;
        if (bundle2 == null || (string = bundle2.getString("category", "")) == null) {
            string = "";
        }
        this.P = string;
        Bundle bundle3 = this.f57508a;
        if (bundle3 == null || (string2 = bundle3.getString("autoSuggestLimit", "")) == null) {
            string2 = "";
        }
        this.Q = string2;
        Bundle bundle4 = this.f57508a;
        if (bundle4 == null || (string3 = bundle4.getString(ComposeSessionReplayConstants.CSS.PLACEHOLDER, "")) == null) {
            string3 = "";
        }
        this.R = string3;
        Bundle bundle5 = this.f57508a;
        if (bundle5 != null && (string4 = bundle5.getString("launchReferrer", "")) != null) {
            str = string4;
        }
        this.S = str;
        if (com.google.android.play.core.appupdate.b.v0(this.R)) {
            oVar.q0.f(this.R);
        }
        String str2 = this.P;
        aVar3.getClass();
        str2.getClass();
        aVar3.f64687g = str2;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (this.A.isInitialized()) {
            U3().m();
        }
        this.C.e();
        this.L.q();
        super.onCleared();
    }
}
