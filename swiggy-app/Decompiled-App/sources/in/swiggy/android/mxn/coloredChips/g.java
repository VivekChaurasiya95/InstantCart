package in.swiggy.android.mxn.coloredChips;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.retryfeedback.data.RetryFeedbackWidgetEntity;
import in.swiggy.android.tejas.im.retryfeedback.data.RetryFilterType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RetryFeedbackWidgetEntity f58398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f58399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f58400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f58402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f58403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.k f58404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.g f58405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f58406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f58407m;
    public final String n;
    public final Integer o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final ArrayList s;
    public final int t;
    public final ArrayList u;
    public final int v;

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    public g(RetryFeedbackWidgetEntity retryFeedbackWidgetEntity, k kVar, in.swiggy.android.mvvm.services.k kVar2, String str, BusinessLine businessLine) {
        retryFeedbackWidgetEntity.getClass();
        kVar.getClass();
        kVar2.getClass();
        str.getClass();
        businessLine.getClass();
        this.f58398d = retryFeedbackWidgetEntity;
        this.f58399e = kVar;
        this.f58400f = kVar2;
        this.f58401g = str;
        this.f58402h = businessLine;
        this.f58406l = LazyKt.lazy(new x(this, 3));
        this.f58407m = retryFeedbackWidgetEntity.getData().e();
        this.n = retryFeedbackWidgetEntity.getData().d();
        this.o = 2;
        this.p = new ObservableBoolean(false);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
        ?? r10 = retryFeedbackWidgetEntity.getData().c() == RetryFilterType.GRADIENT_FILTER ? 1 : 0;
        a aVar = new a(a0.j("#0050FF", "#F332F9", "#FF5200"), 8, a0.j("#336541E4", "#33C048C8", "#336541E4"));
        List<PreSearchQueryItem> listB = retryFeedbackWidgetEntity.getData().b();
        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
        for (PreSearchQueryItem preSearchQueryItem : listB) {
            arrayList.add(new c(preSearchQueryItem.getQuery(), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(5, this, preSearchQueryItem), new q(15), Integer.valueOf((int) r10), r10, aVar, null, null, null, null, 960));
        }
        this.s = arrayList;
        this.t = 5;
        ArrayList arrayList2 = new ArrayList(5);
        for (int i2 = 0; i2 < 5; i2++) {
            arrayList2.add(this.s);
        }
        this.u = b0.r(arrayList2);
        this.v = (this.t / 2) * this.s.size();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.p.f(true);
        this.q.f(true);
        this.r.f(true);
        in.swiggy.android.instamart.repository.g gVar = this.f58405k;
        if (gVar == null) {
            Intrinsics.l("searchDataRepository");
            throw null;
        }
        String str = gVar.a().f53999a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        in.swiggy.android.instamart.repository.k kVar = this.f58404j;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        LinkedHashMap linkedHashMapI = p0.i(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM"), new Pair("srp_load_latency_ms", String.valueOf(System.currentTimeMillis())));
        in.swiggy.android.analytics.interfaces.a aVar = this.f58403i;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        AnalyticsData analyticsDataA = this.f58398d.getData().a();
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(this.f58401g, "impression-ai-search-no-result-fallback", str2, 9999, analyticsDataA != null ? analyticsDataA.getContext() : null, linkedHashMapI);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f58403i;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }
}
