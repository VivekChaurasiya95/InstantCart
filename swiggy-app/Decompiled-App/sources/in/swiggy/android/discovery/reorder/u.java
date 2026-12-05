package in.swiggy.android.discovery.reorder;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.landing.viewmodel.k0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.dishkit.interfaces.a {
    public final MutableLiveData A;
    public final MutableLiveData B;
    public final s C;
    public final i D;
    public final in.swiggy.android.listingkit.f E;
    public final ObservableField F;
    public final ObservableBoolean G;
    public final ObservableInt H;
    public final androidx.databinding.b I;
    public final Lazy J;
    public final ObservableField K;
    public final Lazy L;
    public final t M;
    public final s N;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f42355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f42358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.viewmodelfactoryutils.l f42359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f42360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f42361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SharedPreferences f42362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.searchkit.f f42363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42364m;
    public in.swiggy.android.dish.impl.a n;
    public dagger.b o;
    public in.swiggy.android.itemcollection.quicks.analytics.a p;
    public dagger.b q;
    public dagger.a r;
    public final ObservableArrayList s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public final ArrayList v;
    public final ObservableBoolean w;
    public final s x;
    public final in.swiggy.android.pagination.d y;
    public final in.swiggy.android.mxn.grid.helpers.f z;

    /* JADX WARN: Type inference failed for: r11v21, types: [in.swiggy.android.discovery.reorder.t] */
    /* JADX WARN: Type inference failed for: r11v22, types: [in.swiggy.android.discovery.reorder.s] */
    /* JADX WARN: Type inference failed for: r11v5, types: [in.swiggy.android.discovery.reorder.s] */
    /* JADX WARN: Type inference failed for: r11v9, types: [in.swiggy.android.discovery.reorder.s] */
    public u(p pVar, String str, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags) {
        pVar.getClass();
        str.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f42355d = pVar;
        this.f42356e = str;
        this.f42357f = kVar;
        this.f42358g = iFeatureFlags;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.s = observableArrayList;
        final int i2 = 0;
        this.t = new ObservableBoolean(false);
        this.u = new ObservableField("");
        this.v = new ArrayList();
        this.w = new ObservableBoolean(false);
        this.x = new Function0(this) { // from class: in.swiggy.android.discovery.reorder.s
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                u uVar = this.b;
                switch (i3) {
                    case 0:
                        ObservableField observableField = uVar.F;
                        String str2 = (String) observableField.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str2.length() > 0) {
                            in.swiggy.android.itemcollection.quicks.analytics.a aVar = uVar.p;
                            if (aVar == null) {
                                Intrinsics.l("quicksAnalyticsHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarV = aVar.a().v(9999, aVar.f55332a, "click-cross-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str2)));
                            if (cVarV != null) {
                                aVar.a().d(cVarV);
                            }
                            observableField.f("");
                            uVar.A.setValue(new in.swiggy.android.commons.utils.l(e.f42330a));
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.android.itemcollection.quicks.analytics.a aVar2 = uVar.p;
                        if (aVar2 == null) {
                            Intrinsics.l("quicksAnalyticsHandler");
                            throw null;
                        }
                        String str3 = (String) uVar.F.b;
                        in.swiggy.android.analytics.gtm.c cVarV2 = aVar2.a().v(9999, aVar2.f55332a, "click-back-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str3 != null ? str3 : "")));
                        if (cVarV2 != null) {
                            aVar2.a().d(cVarV2);
                        }
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(c.f42328a));
                        return Unit.f87273a;
                    case 2:
                        return in.swiggy.android.nux.loginlimit.h.E(uVar.f42358g);
                    case 3:
                        return new k0(false, uVar.f42356e, false, uVar.M, uVar.N, null, 288);
                    default:
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(g.f42333a));
                        return Unit.f87273a;
                }
            }
        };
        this.y = new in.swiggy.android.pagination.d(observableArrayList, BusinessLine.Food, new in.swiggy.android.discovery.fragment.c(15), new in.swiggy.android.discovery.fragment.c(16), null);
        this.z = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.A = mutableLiveData;
        this.B = mutableLiveData;
        final int i3 = 1;
        this.C = new Function0(this) { // from class: in.swiggy.android.discovery.reorder.s
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                u uVar = this.b;
                switch (i4) {
                    case 0:
                        ObservableField observableField = uVar.F;
                        String str2 = (String) observableField.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str2.length() > 0) {
                            in.swiggy.android.itemcollection.quicks.analytics.a aVar = uVar.p;
                            if (aVar == null) {
                                Intrinsics.l("quicksAnalyticsHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarV = aVar.a().v(9999, aVar.f55332a, "click-cross-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str2)));
                            if (cVarV != null) {
                                aVar.a().d(cVarV);
                            }
                            observableField.f("");
                            uVar.A.setValue(new in.swiggy.android.commons.utils.l(e.f42330a));
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.android.itemcollection.quicks.analytics.a aVar2 = uVar.p;
                        if (aVar2 == null) {
                            Intrinsics.l("quicksAnalyticsHandler");
                            throw null;
                        }
                        String str3 = (String) uVar.F.b;
                        in.swiggy.android.analytics.gtm.c cVarV2 = aVar2.a().v(9999, aVar2.f55332a, "click-back-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str3 != null ? str3 : "")));
                        if (cVarV2 != null) {
                            aVar2.a().d(cVarV2);
                        }
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(c.f42328a));
                        return Unit.f87273a;
                    case 2:
                        return in.swiggy.android.nux.loginlimit.h.E(uVar.f42358g);
                    case 3:
                        return new k0(false, uVar.f42356e, false, uVar.M, uVar.N, null, 288);
                    default:
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(g.f42333a));
                        return Unit.f87273a;
                }
            }
        };
        this.D = new i(this, i3);
        this.E = new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.F = new ObservableField("");
        this.G = new ObservableBoolean(false);
        this.H = new ObservableInt(0);
        this.I = new androidx.databinding.b(this, 7);
        final int i4 = 2;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.s
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                u uVar = this.b;
                switch (i5) {
                    case 0:
                        ObservableField observableField = uVar.F;
                        String str2 = (String) observableField.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str2.length() > 0) {
                            in.swiggy.android.itemcollection.quicks.analytics.a aVar = uVar.p;
                            if (aVar == null) {
                                Intrinsics.l("quicksAnalyticsHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarV = aVar.a().v(9999, aVar.f55332a, "click-cross-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str2)));
                            if (cVarV != null) {
                                aVar.a().d(cVarV);
                            }
                            observableField.f("");
                            uVar.A.setValue(new in.swiggy.android.commons.utils.l(e.f42330a));
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.android.itemcollection.quicks.analytics.a aVar2 = uVar.p;
                        if (aVar2 == null) {
                            Intrinsics.l("quicksAnalyticsHandler");
                            throw null;
                        }
                        String str3 = (String) uVar.F.b;
                        in.swiggy.android.analytics.gtm.c cVarV2 = aVar2.a().v(9999, aVar2.f55332a, "click-back-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str3 != null ? str3 : "")));
                        if (cVarV2 != null) {
                            aVar2.a().d(cVarV2);
                        }
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(c.f42328a));
                        return Unit.f87273a;
                    case 2:
                        return in.swiggy.android.nux.loginlimit.h.E(uVar.f42358g);
                    case 3:
                        return new k0(false, uVar.f42356e, false, uVar.M, uVar.N, null, 288);
                    default:
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(g.f42333a));
                        return Unit.f87273a;
                }
            }
        });
        this.J = lazy;
        boolean z = false;
        this.K = new ObservableField(new in.swiggy.dls.componentkit.searchbar.hint.b(z, new in.swiggy.dls.componentkit.searchbar.hint.a(false, null, ((l) lazy.getF87262a()).b, null, false, null, 59), null, null, 0L, 0L, 252));
        final int i5 = 3;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.s
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                u uVar = this.b;
                switch (i6) {
                    case 0:
                        ObservableField observableField = uVar.F;
                        String str2 = (String) observableField.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str2.length() > 0) {
                            in.swiggy.android.itemcollection.quicks.analytics.a aVar = uVar.p;
                            if (aVar == null) {
                                Intrinsics.l("quicksAnalyticsHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarV = aVar.a().v(9999, aVar.f55332a, "click-cross-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str2)));
                            if (cVarV != null) {
                                aVar.a().d(cVarV);
                            }
                            observableField.f("");
                            uVar.A.setValue(new in.swiggy.android.commons.utils.l(e.f42330a));
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.android.itemcollection.quicks.analytics.a aVar2 = uVar.p;
                        if (aVar2 == null) {
                            Intrinsics.l("quicksAnalyticsHandler");
                            throw null;
                        }
                        String str3 = (String) uVar.F.b;
                        in.swiggy.android.analytics.gtm.c cVarV2 = aVar2.a().v(9999, aVar2.f55332a, "click-back-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str3 != null ? str3 : "")));
                        if (cVarV2 != null) {
                            aVar2.a().d(cVarV2);
                        }
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(c.f42328a));
                        return Unit.f87273a;
                    case 2:
                        return in.swiggy.android.nux.loginlimit.h.E(uVar.f42358g);
                    case 3:
                        return new k0(false, uVar.f42356e, false, uVar.M, uVar.N, null, 288);
                    default:
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(g.f42333a));
                        return Unit.f87273a;
                }
            }
        });
        this.M = new Function2() { // from class: in.swiggy.android.discovery.reorder.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Boolean) obj2).getClass();
                u uVar = this.f42354a;
                uVar.A.setValue(new in.swiggy.android.commons.utils.l(new d((String) obj, uVar.f42356e)));
                return Unit.f87273a;
            }
        };
        final int i6 = 4;
        this.N = new Function0(this) { // from class: in.swiggy.android.discovery.reorder.s
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                u uVar = this.b;
                switch (i7) {
                    case 0:
                        ObservableField observableField = uVar.F;
                        String str2 = (String) observableField.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str2.length() > 0) {
                            in.swiggy.android.itemcollection.quicks.analytics.a aVar = uVar.p;
                            if (aVar == null) {
                                Intrinsics.l("quicksAnalyticsHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarV = aVar.a().v(9999, aVar.f55332a, "click-cross-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str2)));
                            if (cVarV != null) {
                                aVar.a().d(cVarV);
                            }
                            observableField.f("");
                            uVar.A.setValue(new in.swiggy.android.commons.utils.l(e.f42330a));
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.android.itemcollection.quicks.analytics.a aVar2 = uVar.p;
                        if (aVar2 == null) {
                            Intrinsics.l("quicksAnalyticsHandler");
                            throw null;
                        }
                        String str3 = (String) uVar.F.b;
                        in.swiggy.android.analytics.gtm.c cVarV2 = aVar2.a().v(9999, aVar2.f55332a, "click-back-button", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str3 != null ? str3 : "")));
                        if (cVarV2 != null) {
                            aVar2.a().d(cVarV2);
                        }
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(c.f42328a));
                        return Unit.f87273a;
                    case 2:
                        return in.swiggy.android.nux.loginlimit.h.E(uVar.f42358g);
                    case 3:
                        return new k0(false, uVar.f42356e, false, uVar.M, uVar.N, null, 288);
                    default:
                        uVar.A.setValue(new in.swiggy.android.commons.utils.l(g.f42333a));
                        return Unit.f87273a;
                }
            }
        };
    }

    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.f42360i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.D;
    }

    public final in.swiggy.android.dish.impl.a R3() {
        in.swiggy.android.dish.impl.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dishClickNavigationService");
        throw null;
    }

    public final k0 S3() {
        return (k0) this.L.getF87262a();
    }

    public final MutableLiveData T3() {
        return this.B;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        dagger.b bVar = this.o;
        if (bVar == null) {
            Intrinsics.l("viewCartViewModelInjector");
            throw null;
        }
        bVar.injectMembers(S3());
        S3().c1.f(true);
        S3().b0(true, false);
        S3().L();
        dagger.b bVar2 = this.q;
        if (bVar2 == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw null;
        }
        bVar2.injectMembers(this.y);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new SearchOnReorderViewModel$filterItems$$inlined$ioScope$1(null, this), 2);
        ObservableBoolean observableBoolean = this.G;
        observableBoolean.f(true);
        observableBoolean.b();
        this.F.z(this.I);
        SharedPreferences sharedPreferences = this.f42362k;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f42364m;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.searchkit.f fVar = this.f42363l;
        if (fVar == null) {
            Intrinsics.l("emojiService");
            throw null;
        }
        in.swiggy.android.searchcommons.emoji.a aVar2 = new in.swiggy.android.searchcommons.emoji.a(this.f42356e, sharedPreferences, aVar, fVar);
        if (aVar2.f63494e) {
            this.v.add(aVar2);
        }
    }

    public final String j() {
        return this.f42356e;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        io.reactivex.internal.disposables.a aVar = this.f42361j;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar2 = aVar instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
    }
}
