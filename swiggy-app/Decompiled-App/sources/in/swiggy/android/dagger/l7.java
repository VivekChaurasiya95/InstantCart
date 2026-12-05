package in.swiggy.android.dagger;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l7 implements in.swiggy.android.listingkit.interfaces.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39908a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39909c;

    public l7(String str, in.swiggy.android.menupage.factories.providers.a aVar, in.swiggy.android.menucommons.datamodel.h1 h1Var) {
        str.getClass();
        aVar.getClass();
        h1Var.getClass();
        this.b = str;
        this.f39909c = h1Var;
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        AnalyticsData analyticsData;
        String strC;
        String requestId;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        int i3 = this.f39908a;
        Object obj = this.f39909c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                listingCardEntity.getClass();
                in.swiggy.android.analytics.attribution.b bVar = (in.swiggy.android.analytics.attribution.b) ((in.swiggy.android.feature.landing.analytics.a) obj2).a(i2, listingCardEntity);
                if (bVar == null) {
                    return null;
                }
                if (listingCardEntity instanceof RestaurantEntity) {
                    in.swiggy.android.compose.screen.host.u uVar = ((in.swiggy.android.compose.screen.host.v) obj).f35759d;
                    in.swiggy.android.analytics.attribution.a additionalEventDetails = bVar.getAdditionalEventDetails();
                    if (additionalEventDetails != null) {
                        Boolean boolValueOf = Boolean.valueOf(!uVar.b.isEmpty());
                        String str = uVar.f35665a;
                        return in.swiggy.android.analytics.attribution.b.a(bVar, new in.swiggy.android.analytics.attribution.a(boolValueOf, str == null ? "" : str, additionalEventDetails.getVPos(), additionalEventDetails.getHPos(), additionalEventDetails.getAdType(), additionalEventDetails.getExtras(), additionalEventDetails.getExtraContext(), additionalEventDetails.getParentSrw(), additionalEventDetails.getExtras2(), additionalEventDetails.getWidgetId(), additionalEventDetails.getRequestId(), additionalEventDetails.getAdsCid(), additionalEventDetails.getSubSection(), additionalEventDetails.getWidgetAttributes()), 47);
                    }
                }
                return bVar;
            default:
                in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                    if (Intrinsics.e((String) obj2, "DoDigitalMenu")) {
                        return ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).b();
                    }
                    String str2 = (String) obj2;
                    Restaurant restaurantA = h1Var.a();
                    String str3 = restaurantA != null ? restaurantA.mId : null;
                    in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar.c().g();
                    String strJ = (dVarG == null || (cVarA2 = dVarG.a()) == null) ? null : cVarA2.j();
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata = dVar.getContextMetadata();
                    requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    String widgetId = dVar.getWidgetId();
                    aVar.getClass();
                    return new AnalyticsData(str2, str3, strJ, null, null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId), 120, null);
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                    String str4 = (String) obj2;
                    Restaurant restaurantA2 = h1Var.a();
                    String str5 = restaurantA2 != null ? restaurantA2.mId : null;
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity;
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = aVar2.b().g();
                    String strJ2 = (dVarG2 == null || (cVarA = dVarG2.a()) == null) ? null : cVarA.j();
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata2 = aVar2.getContextMetadata();
                    requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                    String widgetId2 = aVar2.getWidgetId();
                    aVar3.getClass();
                    analyticsData = new AnalyticsData(str4, str5, strJ2, null, null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2), 120, null);
                } else {
                    if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a)) {
                        return null;
                    }
                    String str6 = (String) obj2;
                    Restaurant restaurantA3 = h1Var.a();
                    String str7 = restaurantA3 != null ? restaurantA3.mId : null;
                    ArrayList arrayList = new ArrayList();
                    for (ListingCardEntity listingCardEntity2 : ((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity).d()) {
                        if (listingCardEntity2 instanceof MenuComboEntity) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = ((MenuComboEntity) listingCardEntity2).getData().getItems().iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((ListingMenuItem) it.next()).getMenuItem().mId);
                            }
                            try {
                                strC = kotlin.jvm.internal.m.t().c(arrayList2);
                                strC.getClass();
                            } catch (Exception unused) {
                                strC = "";
                            }
                            arrayList.add(strC);
                            break;
                        }
                    }
                    analyticsData = new AnalyticsData(str6, str7, arrayList.toString(), "impression-virtual-combo", null, Integer.valueOf(i2), null, null, 208, null);
                }
                return analyticsData;
        }
    }

    public l7(in.swiggy.android.feature.landing.analytics.a aVar, in.swiggy.android.compose.screen.host.v vVar) {
        this.b = aVar;
        this.f39909c = vVar;
    }
}
