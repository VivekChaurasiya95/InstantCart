package in.swiggy.android.feature.search.searchbar;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dodigitalmenu.navigator.b;
import in.swiggy.android.feature.menuv2.viewmodel.c;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import io.reactivex.d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchBarEntity f50489a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f50491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f50492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f50493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f50494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f50495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f50496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f50497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableInt f50498k;

    public a(SearchBarEntity searchBarEntity, AnalyticsData analyticsData) {
        searchBarEntity.getClass();
        this.f50489a = searchBarEntity;
        this.b = analyticsData;
        this.f50493f = new ObservableInt(in.swiggy.android.foodcommons.d.item_search_bar_border);
        this.f50494g = new ObservableField("");
        this.f50495h = "";
        this.f50498k = new ObservableInt(-1);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String link;
        SearchBarEntity searchBarEntity = this.f50489a;
        CTA cta = searchBarEntity.getData().getCta();
        if (cta != null && (link = cta.getLink()) != null) {
            this.f50495h = link;
        }
        this.f50494g.f(searchBarEntity.getData().getPlaceholder());
        d dVar = this.f50492e;
        if (dVar != null) {
            dVar.l(new in.swiggy.android.feature.collection.compose.d(new b(this, 25), 18), new in.swiggy.android.feature.collection.compose.d(new c(12), 19));
        } else {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50490c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        String strI = in.swiggy.android.searchutils.c.i(this.f50495h, this.f50489a.getData().getPlaceholder());
        k kVar = this.f50491d;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        k.v(kVar, "deeplink", strI, null, 4);
        this.f50496i = true;
    }
}
