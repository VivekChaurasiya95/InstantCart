package in.swiggy.android.instamartcommons.pathways;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import dagger.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.splitpage.f;
import in.swiggy.android.discovery.splitpage.s;
import in.swiggy.android.discovery.utils.g;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.reflect.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f55242a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f55243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f55244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f55245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f55246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f55247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f55248h;

    public a(b bVar, b bVar2, b bVar3, b bVar4, k kVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f55242a = bVar;
        this.b = bVar2;
        this.f55243c = bVar3;
        this.f55244d = bVar4;
        this.f55245e = kVar;
        this.f55246f = sharedPreferences;
        this.f55247g = iFeatureFlags;
        this.f55248h = LazyKt.lazy(new d(this, 8));
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new c[]{q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.d.class), q.a(in.swiggy.android.tejas.feature.instamart.pathways.model.d.class)});
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        Map<String, String> mapC;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.b) {
            in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar = (in.swiggy.android.tejas.feature.listing.splitcard.model.b) listingCardEntity;
            s sVar = new s(bVar, bVar.getAnalyticsData(), map, businessLine, function0, map2, this.f55247g);
            this.f55242a.injectMembers(sVar);
            return sVar;
        }
        int i3 = 0;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.d) {
            f fVar = new f((in.swiggy.android.tejas.feature.listing.splitcard.model.d) listingCardEntity, (map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.d.class)) : null) == WidgetVariant.VARIANT_SPLIT_CARD_ITEM);
            this.b.injectMembers(fVar);
            fVar.init();
            return fVar;
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.instamart.pathways.model.d)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        IFeatureFlags iFeatureFlags = this.f55247g;
        iFeatureFlags.getClass();
        boolean zO = j.O(iFeatureFlags.getValue("pathways_onboarding_default"), false);
        boolean zB = g.b(this.f55246f, iFeatureFlags);
        in.swiggy.android.mxn.instamart.pathways.g gVar = new in.swiggy.android.mxn.instamart.pathways.g(arrayList, zO, !zB);
        in.swiggy.android.mxn.instamart.model.a aVar = new in.swiggy.android.mxn.instamart.model.a(zO, zB);
        in.swiggy.android.tejas.feature.instamart.pathways.model.d dVar = (in.swiggy.android.tejas.feature.instamart.pathways.model.d) listingCardEntity;
        for (Object obj : dVar.a().getInfo()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar2 = (in.swiggy.android.tejas.feature.instamart.pathways.model.a) obj;
            int size = dVar.a().getInfo().size();
            AnalyticsData analyticsData = aVar2.getAnalyticsData();
            if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                mapC = p0.c();
            }
            if (analyticsData != null) {
                analyticsData.setPosition(Integer.valueOf(i2));
            }
            HashMap map3 = new HashMap();
            map3.putAll(mapC);
            map3.put("bl", "IM");
            String strF = this.f55245e.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "";
            }
            map3.put("storeId", strF);
            map3.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i3));
            in.swiggy.android.mxn.instamart.pathways.d dVar2 = new in.swiggy.android.mxn.instamart.pathways.d(aVar2, i3, size, gVar.f59919l, analyticsData != null ? analyticsData.copyWithExtraParams(map3) : null, businessLine, aVar);
            this.f55244d.injectMembers(dVar2);
            arrayList.add(dVar2);
            i3 = i4;
        }
        this.f55243c.injectMembers(gVar);
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = gVar.f59917j;
        if (bVar2 == null) {
            Intrinsics.l("pageSkeletonManager");
            throw null;
        }
        gVar.G = !((in.swiggy.android.discovery.datamanager.c) bVar2).D();
        int iN = gVar.R3().n(in.swiggy.android.commonsui.ui.g.dimen_64dp);
        gVar.t = iN;
        gVar.s.f(iN);
        gVar.f59918k.addAll(gVar.f59911d);
        return gVar;
    }
}
