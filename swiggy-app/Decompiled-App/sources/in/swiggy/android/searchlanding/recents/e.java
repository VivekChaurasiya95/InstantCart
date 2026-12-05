package in.swiggy.android.searchlanding.recents;

import androidx.databinding.ObservableArrayList;
import com.google.android.gms.ads.y;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchlanding.q;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f63741a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableArrayList f63743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.recentsearch.model.a f63744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.c f63745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.searchlandingkit.repository.a f63746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f63747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f63748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.b f63749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public q f63750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f63751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AnalyticsData f63752m;
    public boolean n;
    public HashMap o;
    public final Lazy p;

    public e(Function1 function1, SearchEntryPoint searchEntryPoint) {
        function1.getClass();
        searchEntryPoint.getClass();
        this.f63741a = function1;
        this.b = searchEntryPoint;
        this.f63743d = new ObservableArrayList();
        this.f63745f = new in.swiggy.android.listingkit.c();
        this.f63751l = new ArrayList();
        this.f63752m = new AnalyticsData("explore", null, String.valueOf(this.n), "impression-recent-search-widget", null, 1, null, this.o, 82, null);
        this.p = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 24));
    }

    public static void f(e eVar, String str, String str2, String str3, BusinessLine businessLine, String str4, d0 d0Var, int i2) {
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            d0Var = null;
        }
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        if (d0Var == null) {
            d0Var = b1.f87717a;
        }
        n.w(d0Var, null, null, new SearchRecentViewModel$insertOrUpdateQuery$2(businessLine, eVar, str, str2, str3, str4, null), 3);
    }

    public final void a(ArrayList arrayList) {
        ObservableArrayList observableArrayList = this.f63743d;
        observableArrayList.clear();
        ArrayList arrayList2 = this.f63751l;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        c cVar = (c) this.p.getF87262a();
        cVar.a(arrayList2.size() > b().d() ? RecentsHeaderViewModel$HeaderType.SHOW_MORE : RecentsHeaderViewModel$HeaderType.EMPTY);
        observableArrayList.add(cVar);
        observableArrayList.addAll(CollectionsKt.w0(arrayList2, b().d()));
    }

    public final in.swiggy.android.tejas.feature.listing.recentsearch.model.a b() {
        in.swiggy.android.tejas.feature.listing.recentsearch.model.a aVar = this.f63744e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("recentCardData");
        throw null;
    }

    public final a c(in.swiggy.android.tejas.feature.listing.recentsearch.model.b bVar, int i2, HashMap map) {
        bVar.getClass();
        a aVar = new a(bVar, this.f63741a, this.n, i2 + 1, map);
        dagger.b bVar2 = this.f63749j;
        if (bVar2 != null) {
            bVar2.injectMembers(aVar);
            return aVar;
        }
        Intrinsics.l("recentItemViewModelMembersInjector");
        throw null;
    }

    public final void d() {
        this.n = false;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(b1.f87717a, m.f88127a, null, new SearchRecentViewModel$initFetchRecentFromDB$1(this, null), 2);
    }

    public final void e(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        n.w(b1.f87717a, null, null, new SearchRecentViewModel$insertOrUpdateQuery$1(this, str, str2, str3, null), 3);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f63744e == null) {
            IFeatureFlags iFeatureFlags = this.f63747h;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = iFeatureFlags.getValue("recent_searches_title");
            if (value == null) {
                value = "RECENTLY SEARCHED RESTAURANTS";
            }
            String str = value;
            IFeatureFlags iFeatureFlags2 = this.f63747h;
            if (iFeatureFlags2 != null) {
                this.f63744e = new in.swiggy.android.tejas.feature.listing.recentsearch.model.a(y.H(iFeatureFlags2).b, 3, "search_recent", str, EmptyList.f87280a);
            } else {
                Intrinsics.l("featureFlags");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63742c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f63752m;
    }
}
