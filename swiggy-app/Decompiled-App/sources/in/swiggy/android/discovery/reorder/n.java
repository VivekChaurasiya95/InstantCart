package in.swiggy.android.discovery.reorder;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f42338a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.itemcollection.quicks.analytics.a f42339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f42340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f42341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f42342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f42343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f42344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f42345i;

    public n(IFeatureFlags iFeatureFlags, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.itemcollection.quicks.analytics.a aVar, p pVar) {
        iFeatureFlags.getClass();
        kVar.getClass();
        aVar.getClass();
        pVar.getClass();
        this.f42338a = iFeatureFlags;
        this.b = kVar;
        this.f42339c = aVar;
        this.f42340d = pVar;
        final int i2 = 0;
        this.f42341e = new ObservableBoolean(false);
        this.f42342f = in.swiggy.android.nux.loginlimit.h.E(iFeatureFlags);
        final int i3 = 1;
        this.f42343g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        n nVar2 = this.b;
                        return new in.swiggy.android.discovery.g((in.swiggy.dls.componentkit.searchbar.a) nVar2.f42344h.getF87262a(), new ReorderSearchBarHandler$searchBarViewModel$2$1(0, nVar2, n.class, "onSearchBarClick", "onSearchBarClick()V", 0));
                    case 1:
                        String value = nVar.f42338a.getValue("search_on_reorder");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        boolean z = false;
                        if (com.facebook.appevents.j.O(value, false) && nVar.f42342f.f42336a) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        boolean z2 = false;
                        return new in.swiggy.dls.componentkit.searchbar.a(new in.swiggy.android.discovery.fragment.c(14), in.swiggy.dls.componentkit.searchbar.f.b, new in.swiggy.android.dls.a("", ""), new in.swiggy.dls.componentkit.searchbar.hint.b(z2, new in.swiggy.dls.componentkit.searchbar.hint.a(false, nVar.f42342f.b, null, null, false, null, 61), null, null, 0L, 0L, 252), null, true, null, null, false, false, 1856);
                }
            }
        });
        final int i4 = 2;
        this.f42344h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        n nVar2 = this.b;
                        return new in.swiggy.android.discovery.g((in.swiggy.dls.componentkit.searchbar.a) nVar2.f42344h.getF87262a(), new ReorderSearchBarHandler$searchBarViewModel$2$1(0, nVar2, n.class, "onSearchBarClick", "onSearchBarClick()V", 0));
                    case 1:
                        String value = nVar.f42338a.getValue("search_on_reorder");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        boolean z = false;
                        if (com.facebook.appevents.j.O(value, false) && nVar.f42342f.f42336a) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        boolean z2 = false;
                        return new in.swiggy.dls.componentkit.searchbar.a(new in.swiggy.android.discovery.fragment.c(14), in.swiggy.dls.componentkit.searchbar.f.b, new in.swiggy.android.dls.a("", ""), new in.swiggy.dls.componentkit.searchbar.hint.b(z2, new in.swiggy.dls.componentkit.searchbar.hint.a(false, nVar.f42342f.b, null, null, false, null, 61), null, null, 0L, 0L, 252), null, true, null, null, false, false, 1856);
                }
            }
        });
        this.f42345i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        n nVar2 = this.b;
                        return new in.swiggy.android.discovery.g((in.swiggy.dls.componentkit.searchbar.a) nVar2.f42344h.getF87262a(), new ReorderSearchBarHandler$searchBarViewModel$2$1(0, nVar2, n.class, "onSearchBarClick", "onSearchBarClick()V", 0));
                    case 1:
                        String value = nVar.f42338a.getValue("search_on_reorder");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        boolean z = false;
                        if (com.facebook.appevents.j.O(value, false) && nVar.f42342f.f42336a) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        boolean z2 = false;
                        return new in.swiggy.dls.componentkit.searchbar.a(new in.swiggy.android.discovery.fragment.c(14), in.swiggy.dls.componentkit.searchbar.f.b, new in.swiggy.android.dls.a("", ""), new in.swiggy.dls.componentkit.searchbar.hint.b(z2, new in.swiggy.dls.componentkit.searchbar.hint.a(false, nVar.f42342f.b, null, null, false, null, 61), null, null, 0L, 0L, 252), null, true, null, null, false, false, 1856);
                }
            }
        });
    }

    public final boolean a() {
        return ((Boolean) this.f42343g.getF87262a()).booleanValue();
    }

    public final void b(String str) {
        boolean z = false;
        if (StringsKt.K(str, CollectionType.QUICKS.getValue(), false) && a() && !this.f42340d.f42350e.isEmpty()) {
            z = true;
        }
        this.f42341e.f(z);
    }

    public final void c() {
        in.swiggy.android.itemcollection.quicks.analytics.a aVar = this.f42339c;
        in.swiggy.android.analytics.gtm.c cVarV = aVar.a().v(9999, aVar.f55332a, "click-search-bar", "-", androidx.compose.ui.unit.a.q(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"));
        if (cVarV != null) {
            aVar.a().d(cVarV);
        }
        in.swiggy.android.listingkit.interfaces.k.v(this.b, "deeplink", "swiggy://reorderOnSearch", null, 4);
    }
}
