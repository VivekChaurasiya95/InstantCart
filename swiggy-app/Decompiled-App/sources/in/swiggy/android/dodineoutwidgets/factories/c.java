package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46564a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46565c;

    public /* synthetic */ c(l lVar, in.swiggy.android.gridsectionfactory.models.a aVar) {
        this.f46564a = 2;
        this.b = lVar;
        this.f46565c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[PHI: r3
  0x0047: PHI (r3v7 java.lang.String) = (r3v3 java.lang.String), (r3v8 java.lang.String) binds: [B:20:0x0051, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:8:0x0032  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String clickObjectName;
        String str;
        String id;
        String context;
        Integer position;
        String screenName;
        int i2 = this.f46564a;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                DineoutRestaurantBigTileEntity dineoutRestaurantBigTileEntity = (DineoutRestaurantBigTileEntity) obj;
                int iIntValue = ((Integer) obj2).intValue();
                BusinessLine businessLine = (BusinessLine) obj3;
                dineoutRestaurantBigTileEntity.getClass();
                businessLine.getClass();
                return ((d) obj4).f46568d.b(dineoutRestaurantBigTileEntity, iIntValue, businessLine);
            case 1:
                DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity = (DineoutRestaurantSmallTileEntity) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                BusinessLine businessLine2 = (BusinessLine) obj3;
                dineoutRestaurantSmallTileEntity.getClass();
                businessLine2.getClass();
                in.swiggy.android.widget.commons.d dVarB = ((d) obj4).f46569e.b(dineoutRestaurantSmallTileEntity, iIntValue2, businessLine2);
                if (dVarB instanceof t) {
                    return (t) dVarB;
                }
                return null;
            default:
                l lVar = (l) obj4;
                in.swiggy.android.gridsectionfactory.models.a aVar = (in.swiggy.android.gridsectionfactory.models.a) this.f46565c;
                DineoutContentBannerEntity dineoutContentBannerEntity = (DineoutContentBannerEntity) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                dineoutContentBannerEntity.getClass();
                String str2 = aVar.f51713f;
                AnalyticsData analyticsData = dineoutContentBannerEntity.getAnalyticsData();
                DineoutContentBannerData data = dineoutContentBannerEntity.getData();
                if (zBooleanValue) {
                    if (analyticsData != null) {
                        clickObjectName = analyticsData.getImpressionObjectName();
                    } else {
                        clickObjectName = null;
                    }
                } else if (analyticsData != null) {
                    clickObjectName = analyticsData.getClickObjectName();
                } else {
                    clickObjectName = null;
                }
                if (clickObjectName == null) {
                    clickObjectName = data.getType();
                    if (StringsKt.T(clickObjectName)) {
                        str = null;
                    } else {
                        str = clickObjectName;
                    }
                } else {
                    if (StringsKt.T(clickObjectName)) {
                        clickObjectName = null;
                    }
                    if (clickObjectName == null) {
                        clickObjectName = data.getType();
                        if (StringsKt.T(clickObjectName)) {
                            str = clickObjectName;
                        } else {
                            str = null;
                        }
                    } else {
                        str = clickObjectName;
                    }
                }
                if (str != null && !StringsKt.T(str)) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = lVar.f46587g;
                    String str3 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? str2 : screenName;
                    if (analyticsData == null || (id = analyticsData.getValue()) == null) {
                        id = data.getId();
                    } else {
                        if (StringsKt.T(id)) {
                            id = null;
                        }
                        if (id == null) {
                            id = data.getId();
                        }
                    }
                    String str4 = id;
                    if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
                        if (position.intValue() <= 0) {
                            position = null;
                        }
                        if (position != null) {
                            iIntValue3 = position.intValue();
                        }
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(str3, str, str4, iIntValue3, (analyticsData == null || (context = analyticsData.getContext()) == null || StringsKt.T(context)) ? null : context, analyticsData != null ? analyticsData.getExtraData() : null);
                    in.swiggy.android.analytics.interfaces.a aVar3 = lVar.f46587g;
                    if (zBooleanValue) {
                        aVar3.a(cVarS);
                    } else {
                        aVar3.d(cVarS);
                    }
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(d dVar, HashMap map, Function0 function0, HashMap map2, int i2) {
        this.f46564a = i2;
        this.b = dVar;
        this.f46565c = function0;
    }
}
