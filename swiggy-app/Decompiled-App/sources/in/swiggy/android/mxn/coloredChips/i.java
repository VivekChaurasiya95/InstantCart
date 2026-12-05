package in.swiggy.android.mxn.coloredChips;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.dls.common_component_kit.model.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.presearchquery.model.b f58409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f58410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f58411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f58412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f58414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f58416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f58417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f58418m;
    public final int n;
    public final ArrayList o;

    public i(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, k kVar, in.swiggy.android.mvvm.services.k kVar2, String str, BusinessLine businessLine, int i2, in.swiggy.android.instamart.repository.k kVar3, in.swiggy.android.analytics.interfaces.a aVar) {
        bVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        str.getClass();
        businessLine.getClass();
        kVar3.getClass();
        aVar.getClass();
        this.f58409d = bVar;
        this.f58410e = kVar;
        this.f58411f = str;
        this.f58412g = businessLine;
        this.f58413h = i2;
        this.f58414i = kVar3;
        this.f58415j = aVar;
        this.f58416k = bVar.a().k();
        bVar.a().getClass();
        String strC = bVar.a().c();
        this.f58417l = strC;
        this.f58418m = strC != null;
        this.n = bVar.a().a() == LayoutAlignment.LAYOUT_ALIGNMENT_CENTER ? 17 : 8388611;
        kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_7dp);
        kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        a aVar2 = new a(a0.j("#0050FF", "#F332F9", "#FF5200"), 40, EmptyList.f87280a);
        List<PreSearchQueryItem> listE = bVar.a().e();
        ArrayList arrayList = new ArrayList(b0.q(listE, 10));
        for (PreSearchQueryItem preSearchQueryItem : listE) {
            arrayList.add(new c(preSearchQueryItem.getQuery(), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(6, this, preSearchQueryItem), new q(16), 1, false, aVar2, preSearchQueryItem.getIconId(), null, new l(4.0f, 5.0f, 12.0f, 7.0f), null, 640));
        }
        this.o = arrayList;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String impressionObjectName;
        LinkedHashMap linkedHashMapI = p0.i(new Pair("storeId", String.valueOf(this.f58414i.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = this.f58409d;
        AnalyticsData analyticsDataB = bVar.a().b();
        if (analyticsDataB == null || (impressionObjectName = analyticsDataB.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-menu-widget";
        }
        String str = impressionObjectName;
        AnalyticsData analyticsDataB2 = bVar.a().b();
        String value = analyticsDataB2 != null ? analyticsDataB2.getValue() : null;
        AnalyticsData analyticsDataB3 = bVar.a().b();
        this.f58415j.a(this.f58415j.s(this.f58411f, str, value, this.f58413h, analyticsDataB3 != null ? analyticsDataB3.getContext() : null, linkedHashMapI));
    }
}
