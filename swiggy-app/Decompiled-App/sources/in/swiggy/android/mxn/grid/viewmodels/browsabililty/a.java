package in.swiggy.android.mxn.grid.viewmodels.browsabililty;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b f59520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridLayout f59521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f59522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f59523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f59524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f59525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f59526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f59528m;
    public in.swiggy.android.listingkit.handlers.c n;
    public int o;
    public int p;
    public int q;
    public final ArrayList r;
    public d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b bVar, GridLayout gridLayout, e eVar, c cVar, k kVar, j jVar, i iVar, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        super(gridLayout, gridLayout.getRows(), gridLayout.getColumns(), cVar);
        gridLayout.getClass();
        eVar.getClass();
        cVar.getClass();
        kVar.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        str.getClass();
        this.f59520e = bVar;
        this.f59521f = gridLayout;
        this.f59522g = eVar;
        this.f59523h = cVar;
        this.f59524i = kVar;
        this.f59525j = jVar;
        this.f59526k = iVar;
        this.f59527l = aVar;
        this.f59528m = str;
        this.r = new ArrayList();
    }

    public final d b() {
        d dVar = this.s;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("dimensionHelper");
        throw null;
    }

    public final void c() {
        in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b bVar = this.f59520e;
        FavouriteItemStyle favouriteItemStyle = bVar.b;
        String str = bVar.f59538d;
        if (favouriteItemStyle != null) {
            this.s = new d(this.f59521f, favouriteItemStyle.getWidth(), favouriteItemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
            this.f59522g.g(b());
            this.p = b().e();
            this.q = b().d();
            favouriteItemStyle.getLayoutAlignment();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = bVar.f59536a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a aVar = (in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a) next;
            aVar.getClass();
            String str2 = aVar.b;
            Iterator it2 = it;
            String strC = m.r().c(p0.g(new Pair("page", this.f59528m), new Pair("entity_type", "BANNER"), new Pair("collection_id", str), new Pair("entity_id", str2), new Pair("is_capping_enabled", Boolean.FALSE), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, bVar.f59537c)));
            HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, null, str, 1);
            aVar.f59535e = new AnalyticsData(this.f59528m, str2, strC, "impression-image-card-item", "click-image-card-item", Integer.valueOf(i2), null, mapF, 64, null);
            int i4 = this.p;
            int i5 = this.q;
            arrayList.add(new b(aVar, Integer.valueOf(i4), Integer.valueOf(i5), this.f59524i, this.f59523h, this.f59526k, this.f59525j, this.n, bVar.f59537c, this.f59528m, this.f59527l));
            i2 = i3;
            bVar = bVar;
            it = it2;
        }
        this.r.addAll(a(arrayList, this.q, this.p));
        this.o = this.f59521f.getRows() * this.q;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.r;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.o;
    }
}
