package in.swiggy.android.docombinedinventory.factories;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import androidx.transition.o;
import dagger.b;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryOffers;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketDetail;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketListings;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateAndGuestEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketDetailEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.dls.common_component_kit.model.DealNoteType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {
    public IFeatureFlags A;
    public d0 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f45701a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f45702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f45706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f45707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f45708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f45709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f45710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f45711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p f45712m;
    public final io.reactivex.internal.disposables.a n;
    public final MutableLiveData o;
    public final b p;
    public final b q;
    public final b r;
    public final b s;
    public final b t;
    public final b u;
    public final b v;
    public final in.swiggy.android.differentialapps.b w;
    public final b x;
    public final in.swiggy.android.viewmodelfactoryutils.b y;
    public final b z;

    public a(in.swiggy.android.listingkit.interfaces.e eVar, String str, Map map, String str2, String str3, String str4, in.swiggy.android.mvvm.e eVar2, k kVar, d dVar, in.swiggy.android.analytics.interfaces.a aVar, c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, io.reactivex.internal.disposables.a aVar2, MutableLiveData mutableLiveData, b bVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, b bVar7, in.swiggy.android.differentialapps.b bVar8, b bVar9, in.swiggy.android.viewmodelfactoryutils.b bVar10, b bVar11) {
        eVar.getClass();
        str.getClass();
        map.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        eVar2.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        pVar.getClass();
        aVar2.getClass();
        mutableLiveData.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        bVar9.getClass();
        bVar11.getClass();
        this.f45701a = eVar;
        this.b = str;
        this.f45702c = map;
        this.f45703d = str2;
        this.f45704e = str3;
        this.f45705f = str4;
        this.f45706g = eVar2;
        this.f45707h = kVar;
        this.f45708i = dVar;
        this.f45709j = aVar;
        this.f45710k = cVar;
        this.f45711l = kVar2;
        this.f45712m = pVar;
        this.n = aVar2;
        this.o = mutableLiveData;
        this.p = bVar;
        this.q = bVar2;
        this.r = bVar3;
        this.s = bVar4;
        this.t = bVar5;
        this.u = bVar6;
        this.v = bVar7;
        this.w = bVar8;
        this.x = bVar9;
        this.y = bVar10;
        this.z = bVar11;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(TicketDetailEntity.class), q.a(CombinedInventoryEntity.class), q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class), q.a(DateAndGuestEntity.class)});
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f45701a.a(i2, listingCardEntity);
        d0 d0Var = this.B;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        String str = this.b;
        ThemeType themeTypeE = d0Var.e(businessLine, null, str);
        if (!(listingCardEntity instanceof GridEntity)) {
            if (listingCardEntity instanceof TicketDetailEntity) {
                TicketDetailEntity ticketDetailEntity = (TicketDetailEntity) listingCardEntity;
                j jVar = new j(ticketDetailEntity, this.f45704e, this.f45705f, analyticsData, e(ticketDetailEntity.getData().getDefaultSelection()));
                this.r.injectMembers(jVar);
                return jVar;
            }
            if (listingCardEntity instanceof DateAndGuestEntity) {
                DateAndGuestEntity dateAndGuestEntity = (DateAndGuestEntity) listingCardEntity;
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d dVar = new in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d(dateAndGuestEntity, this.f45704e, this.f45705f, analyticsData, e(dateAndGuestEntity.getData().getTicketDetail().getDefaultSelection()));
                this.z.injectMembers(dVar);
                return dVar;
            }
            if (listingCardEntity instanceof CombinedInventoryEntity) {
                f fVar = new f((CombinedInventoryEntity) listingCardEntity, analyticsData, this.f45704e, this.f45705f);
                this.t.injectMembers(fVar);
                return fVar;
            }
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a)) {
                return null;
            }
            l lVar = new l((in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity, analyticsData, false, null, 28);
            this.s.injectMembers(lVar);
            return lVar;
        }
        GridEntity gridEntity = (GridEntity) listingCardEntity;
        AnalyticsData analyticsDataG = o.G(analyticsData, listingCardEntity, str, null);
        IFeatureFlags iFeatureFlags = this.A;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        u uVar = new u(gridEntity, this.f45706g, analyticsDataG, this.f45707h, this.f45708i, this.f45709j, this.f45710k, iFeatureFlags, this.p, this.q, this.f45711l, this.f45712m, this.n, this.w, this.o, (in.swiggy.android.mxn.utils.extras.a) null, businessLine, themeTypeE, (Function0) null, (HashMap) null, map2, this.y, 9961472);
        this.x.injectMembers(uVar);
        return uVar;
    }

    public final Map d() {
        Map mapL;
        Map map = this.f45702c;
        String str = this.f45703d;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null && (mapL = p0.l(map, new Pair("eid", str))) != null) {
                return mapL;
            }
        }
        return map;
    }

    public final int e(Integer num) {
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return num.intValue();
            }
        }
        IFeatureFlags iFeatureFlags = this.A;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("dineout_combined_inventory");
        if (value == null) {
            value = "Combined-Inv-RN-Default";
        }
        return value.equals("Combined-Inv-N-Min-GuestCount") ? 2 : 0;
    }

    public final ArrayList f(int i2, CombinedInventoryOffers combinedInventoryOffers, ObservableArrayList observableArrayList) {
        List<TicketDetail> ticketDetail;
        observableArrayList.getClass();
        TicketListings ticketListings = (TicketListings) CollectionsKt.firstOrNull(combinedInventoryOffers.getTicketListings());
        TicketDetail ticketDetail2 = (ticketListings == null || (ticketDetail = ticketListings.getTicketDetail()) == null) ? null : (TicketDetail) CollectionsKt.firstOrNull(ticketDetail);
        ArrayList arrayList = new ArrayList();
        AnalyticsData analyticsData = new AnalyticsData(this.b, "buy-deal", null, "buy-deal", "buy-deal", Integer.valueOf(i2), null, d(), 68, null);
        if (ticketDetail2 != null) {
            in.swiggy.dls.common_component_kit.model.f fVar = new in.swiggy.dls.common_component_kit.model.f("", "", DealNoteType.THINGSTOREMEMBER, false, null, null, false, false, null, null, null, null, null, 8176);
            String str = this.f45704e;
            i iVar = new i(fVar, analyticsData, str);
            b bVar = this.v;
            bVar.injectMembers(iVar);
            arrayList.add(iVar);
            i iVar2 = new i(new in.swiggy.dls.common_component_kit.model.f("", "", DealNoteType.TNC, false, null, null, false, false, null, null, null, null, null, 8176), analyticsData, str);
            bVar.injectMembers(iVar2);
            arrayList.add(iVar2);
        }
        return arrayList;
    }

    public final g g(int i2, CombinedInventoryOffers combinedInventoryOffers, ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        g gVar = new g(combinedInventoryOffers, new AnalyticsData(this.b, "select-offer", null, "select-offer-view", "select-offer-click", Integer.valueOf(i2), null, d(), 68, null), this.f45704e, this.f45705f);
        this.u.injectMembers(gVar);
        return gVar;
    }
}
