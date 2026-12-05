package in.swiggy.android.widget.rig.compose.factory;

import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarkerType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.rig.compose.kit.RigBaseMarkerType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.RigOptimisedHeaderPresentation;
import in.swiggy.android.widget.rig.compose.kit.RigOptimisedOfferIcon;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailNestedImpressionPolicy;
import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.m1;
import in.swiggy.android.widget.rig.compose.kit.n1;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends in.swiggy.android.widget.compose.kit.o {
    public final l1 A;
    public final l1 B;
    public final RestaurantEntity C;
    public final kotlinx.coroutines.flow.e0 D;
    public boolean E;
    public LambdaSubscriber F;
    public boolean G;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RIGEntity f77578a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.richnotification.internal.builder.d f77580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.compose.factory.m f77581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.m f77582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.compose.factory.a f77583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a f77584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.searchresults.guidedsearch.d f77585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.v f77587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f77589m;
    public final boolean n;
    public final Map o;
    public final Map p;
    public final boolean q;
    public final boolean r;
    public final AppType s;
    public final Function0 t;
    public final Restaurant u;
    public final LinkedHashMap v;
    public final in.swiggy.android.listingkit.handlers.a w;
    public final boolean x;
    public final ArrayList y;
    public final Integer z;

    /* JADX WARN: Code duplicated, block: B:134:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:139:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:141:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:142:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:149:0x060c  */
    /* JADX WARN: Code duplicated, block: B:155:0x061e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0629  */
    /* JADX WARN: Code duplicated, block: B:161:0x0633  */
    /* JADX WARN: Code duplicated, block: B:164:0x063d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0640  */
    /* JADX WARN: Code duplicated, block: B:172:0x065b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0662  */
    /* JADX WARN: Code duplicated, block: B:176:0x0665  */
    /* JADX WARN: Code duplicated, block: B:179:0x066b  */
    /* JADX WARN: Code duplicated, block: B:180:0x066e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0678  */
    /* JADX WARN: Code duplicated, block: B:185:0x067e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0685  */
    /* JADX WARN: Code duplicated, block: B:190:0x0689  */
    /* JADX WARN: Code duplicated, block: B:191:0x0692  */
    /* JADX WARN: Code duplicated, block: B:205:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:208:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:211:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:213:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:214:0x06de  */
    /* JADX WARN: Code duplicated, block: B:218:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:220:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:224:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:226:0x0706  */
    /* JADX WARN: Code duplicated, block: B:228:0x070a  */
    /* JADX WARN: Code duplicated, block: B:229:0x070d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0728  */
    /* JADX WARN: Code duplicated, block: B:241:0x075f  */
    /* JADX WARN: Code duplicated, block: B:242:0x076c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0770  */
    /* JADX WARN: Code duplicated, block: B:245:0x077d  */
    /* JADX WARN: Code duplicated, block: B:248:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:251:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:254:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:257:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:258:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:261:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:262:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:265:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:266:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:269:0x0831  */
    /* JADX WARN: Code duplicated, block: B:270:0x0833  */
    /* JADX WARN: Code duplicated, block: B:274:0x0853  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2, types: [in.swiggy.android.widget.rig.compose.kit.e] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3, types: [in.swiggy.android.widget.rig.compose.kit.f] */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r2v61, types: [in.swiggy.android.widget.restaurant.commons.m] */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r34v2, types: [in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon] */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r35v2, types: [in.swiggy.android.widget.rig.compose.kit.e] */
    /* JADX WARN: Type inference failed for: r35v3 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [in.swiggy.android.widget.rig.compose.kit.s] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r39v0 */
    /* JADX WARN: Type inference failed for: r39v1, types: [in.swiggy.android.widget.rig.compose.kit.t] */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r55v8, types: [in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker] */
    /* JADX WARN: Type inference failed for: r57v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48, types: [in.swiggy.android.widget.rig.compose.factory.t] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64, types: [in.swiggy.android.widget.rig.compose.factory.s] */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r73v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v24 */
    public u(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, com.moengage.richnotification.internal.builder.d dVar, in.swiggy.android.widget.compact.item.compose.factory.m mVar, in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar2, in.swiggy.android.widget.explore.full.menu.compose.factory.a aVar, in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a aVar2, in.swiggy.android.searchresults.guidedsearch.d dVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, k kVar2, Optional optional, boolean z, Map map, Map map2, boolean z2, boolean z3, AppType appType, Function0 function0) {
        Map<String, String> mapC;
        l1 l1Var;
        l1 l1Var2;
        String str;
        ?? fVar;
        in.swiggy.android.widget.restaurant.commons.m mVar3;
        ?? tVar;
        String str2;
        ?? r36;
        RigOptimisedHeaderPresentation rigOptimisedHeaderPresentation;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ?? G;
        ?? r34;
        String str8;
        ?? r5;
        ?? G2;
        ?? r1;
        ?? sVar;
        ?? r2;
        ?? D;
        ?? D2;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        Integer num3;
        int iIntValue3;
        boolean z4;
        String str9;
        String str10;
        RigOptimisedOfferIcon rigOptimisedOfferIcon;
        ?? r4;
        ?? r3;
        SwiggyOneInfo swiggyOneInfo;
        ?? badgeType;
        RigBaseOneType rigBaseOneType;
        l1 l1Var3;
        r rVar;
        String screenName;
        Map<String, String> metaData;
        com.google.android.gms.measurement.internal.v vVar = new com.google.android.gms.measurement.internal.v(28);
        aVar3.getClass();
        kVar.getClass();
        optional.getClass();
        appType.getClass();
        this.f77578a = rIGEntity;
        this.b = analyticsData;
        this.f77579c = bVar;
        this.f77580d = dVar;
        this.f77581e = mVar;
        this.f77582f = mVar2;
        this.f77583g = aVar;
        this.f77584h = aVar2;
        this.f77585i = dVar2;
        this.f77586j = aVar3;
        this.f77587k = vVar;
        this.f77588l = kVar;
        this.f77589m = kVar2;
        this.n = z;
        this.o = map;
        this.p = map2;
        this.q = z2;
        this.r = z3;
        this.s = appType;
        this.t = function0;
        this.u = rIGEntity.getData().getRestaurant();
        l1 l1Var4 = null;
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = rIGEntity.getWidgetId();
            aVar4.getClass();
            mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapC);
        RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            linkedHashMap.putAll(metaData);
        }
        this.v = linkedHashMap;
        this.w = (in.swiggy.android.listingkit.handlers.a) optional.orElse(null);
        this.x = rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(rIGEntity.getData().getMenuItems(), 10));
        int i2 = 0;
        for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                ?? r73 = l1Var4;
                kotlin.collections.a0.p();
                throw r73;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) next;
            String strI = androidx.compose.ui.unit.a.i(i2, o(), "_dish_");
            AnalyticsData analyticsData2 = this.b;
            AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
            ?? CopyWithExtraParams = (itemAnalyticsData == null ? new AnalyticsData((analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? "explore" : screenName, defpackage.w.m(listingMenuItem.getRestaurant().mId, "~", listingMenuItem.getMenuItem().mId), "{}", "impression_horizontal_end", "click-item", null, null, null, 224, null) : itemAnalyticsData).copyWithExtraParams(this.v);
            CopyWithExtraParams.setPosition(analyticsData2 != null ? analyticsData2.getPosition() : l1Var4);
            CopyWithExtraParams.setContext(g(CopyWithExtraParams.getContext()));
            if (this.x) {
                in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar4 = this.f77582f;
                Restaurant restaurant = this.u;
                in.swiggy.android.analytics.attribution.b bVar2 = this.f77579c;
                String strH = h();
                Map map3 = this.o;
                l1Var3 = l1Var4;
                RequestContextMetadata contextMetadata3 = this.f77578a.getContextMetadata();
                String dishGroupTitle = this.f77578a.getData().getDishGroupTitle();
                boolean z5 = this.q;
                boolean z6 = this.n;
                boolean z7 = this.r;
                AppType appType2 = this.s;
                q qVar = new q(this, 0);
                q qVar2 = new q(this, 1);
                in.swiggy.android.listingkit.handlers.a aVar5 = this.w;
                in.swiggy.android.widget.compact.item.v2.compose.factory.h hVar = new in.swiggy.android.widget.compact.item.v2.compose.factory.h(strI, listingMenuItem, restaurant, CopyWithExtraParams, bVar2, i3, "", "", strH, map3, contextMetadata3, null, dishGroupTitle, z5, z6, z7, appType2, new in.swiggy.android.widget.compact.item.v2.compose.factory.f(qVar, qVar2, aVar5 != null ? new t(aVar5, 0) : l1Var3));
                i2 = i3;
                in.swiggy.android.widget.compact.item.v2.compose.factory.a aVarA = mVar4.a(hVar);
                in.swiggy.android.widget.compose.kit.h0 h0VarQ = in.swiggy.android.nux.loginlimit.h.Q(aVarA.f69748a, this.t);
                Function0 function1 = aVarA.b;
                int i4 = aVarA.f69749c;
                rVar = new r(strI, h0VarQ, function1, new m1(i4), Integer.valueOf(i4));
            } else {
                l1Var3 = l1Var4;
                in.swiggy.android.widget.compact.item.compose.factory.m mVar5 = this.f77581e;
                Restaurant restaurant2 = this.u;
                in.swiggy.android.analytics.attribution.b bVar3 = this.f77579c;
                String strH2 = h();
                Map map4 = this.o;
                RequestContextMetadata contextMetadata4 = this.f77578a.getContextMetadata();
                String dishGroupTitle2 = this.f77578a.getData().getDishGroupTitle();
                boolean z8 = this.q;
                boolean z9 = this.n;
                q qVar3 = new q(this, 2);
                q qVar4 = new q(this, 3);
                in.swiggy.android.listingkit.handlers.a aVar6 = this.w;
                in.swiggy.android.widget.compact.item.compose.factory.h hVar2 = new in.swiggy.android.widget.compact.item.compose.factory.h(strI, listingMenuItem, restaurant2, CopyWithExtraParams, bVar3, i3, "", "", strH2, map4, contextMetadata4, null, dishGroupTitle2, z8, z9, new in.swiggy.android.widget.compact.item.compose.factory.e(qVar3, qVar4, aVar6 != null ? new s(aVar6, 0) : l1Var3));
                i2 = i3;
                in.swiggy.android.widget.compact.item.compose.factory.a aVarA2 = mVar5.a(hVar2);
                rVar = new r(strI, in.swiggy.android.nux.loginlimit.h.Q(aVarA2.f69656a, this.t), aVarA2.b, new n1(), null);
            }
            arrayList.add(rVar);
            l1Var4 = l1Var3;
        }
        l1 l1Var5 = l1Var4;
        this.y = arrayList;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Integer num4 = ((r) it2.next()).f77575e;
            if (num4 != null) {
                arrayList2.add(num4);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Number) obj).intValue() > 0) {
                arrayList3.add(obj);
            }
        }
        Integer num5 = (Integer) CollectionsKt.e0(arrayList3);
        this.z = num5;
        int iIntValue4 = num5 != null ? num5.intValue() : 213;
        if (this.f77578a.getData().getDishGroupViewType() != DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL) {
            l1Var = l1Var5;
        } else {
            ExploreEntity explore = this.f77578a.getData().getExplore();
            if (explore != null) {
                final int i5 = 0;
                in.swiggy.android.widget.compose.kit.h0 h0VarA = this.f77583g.a(new in.swiggy.android.widget.explore.full.menu.compose.kit.b(o().concat("_explore"), explore.getText(), explore.getImageIds(), new e2(110.0f), new e2(174.0f), new in.swiggy.android.widget.explore.full.menu.compose.kit.a(), new in.swiggy.android.mvvm.p(11), new Function0(this) { // from class: in.swiggy.android.widget.rig.compose.factory.p
                    public final /* synthetic */ u b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        in.swiggy.android.widget.rig.compose.kit.v vVar2 = in.swiggy.android.widget.rig.compose.kit.v.f77825a;
                        u uVar = this.b;
                        switch (i6) {
                            case 0:
                                uVar.c(vVar2);
                                break;
                            default:
                                uVar.c(vVar2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }));
                if (h0VarA != null) {
                    l1Var = new l1(o().concat("_explore"), in.swiggy.android.nux.loginlimit.h.Q(h0VarA, this.t), null, RigThumbnailNestedImpressionPolicy.SUPPRESS, 4);
                }
            }
            l1Var = l1Var5;
        }
        this.A = l1Var;
        if (this.x) {
            ExploreEntity explore2 = this.f77578a.getData().getExplore();
            if (explore2 != null) {
                final int i6 = 1;
                in.swiggy.android.widget.compose.kit.h0 h0VarA2 = this.f77584h.a(new in.swiggy.android.widget.explore.full.menu.v2.compose.kit.b(o().concat("_explore"), explore2.getText(), explore2.getImageIds(), new e2(150.0f), new e2(iIntValue4), new in.swiggy.android.widget.explore.full.menu.v2.compose.kit.a(), new in.swiggy.android.mvvm.p(11), new Function0(this) { // from class: in.swiggy.android.widget.rig.compose.factory.p
                    public final /* synthetic */ u b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i6;
                        in.swiggy.android.widget.rig.compose.kit.v vVar2 = in.swiggy.android.widget.rig.compose.kit.v.f77825a;
                        u uVar = this.b;
                        switch (i7) {
                            case 0:
                                uVar.c(vVar2);
                                break;
                            default:
                                uVar.c(vVar2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }));
                if (h0VarA2 != null) {
                    l1Var2 = new l1(o().concat("_explore"), in.swiggy.android.nux.loginlimit.h.Q(h0VarA2, this.t), new m1(iIntValue4), RigThumbnailNestedImpressionPolicy.SUPPRESS);
                }
            }
            l1Var2 = l1Var5;
        } else {
            l1Var2 = l1Var5;
        }
        this.B = l1Var2;
        RestaurantEntity restaurantEntity = new RestaurantEntity(this.u, null, this.f77578a.getData().getCta(), null, null, null, false, null, null, 506, null);
        restaurantEntity.setContextMetadata(this.f77578a.getContextMetadata());
        this.C = restaurantEntity;
        com.moengage.richnotification.internal.builder.d dVar3 = this.f77580d;
        RIGEntity rIGEntity2 = this.f77578a;
        AnalyticsData analyticsData3 = this.b;
        String screenName2 = analyticsData3 != null ? analyticsData3.getScreenName() : l1Var5;
        screenName2 = screenName2 == null ? "" : screenName2;
        RigOptimisedComposeViewModel$_itemFlow$1 rigOptimisedComposeViewModel$_itemFlow$1 = new RigOptimisedComposeViewModel$_itemFlow$1(1, this, u.class, "onNestedImpression", "onNestedImpression(Lin/swiggy/android/widget/rig/compose/kit/RigImpressionAction;)V", 0);
        ListBuilder listBuilderB = kotlin.collections.z.b();
        for (r rVar2 : this.y) {
            listBuilderB.add(new l1(rVar2.f77572a, rVar2.b, rVar2.f77574d, null, 8));
        }
        l1 l1Var6 = this.A;
        if (l1Var6 != null) {
            listBuilderB.add(l1Var6);
        }
        l1 l1Var7 = this.B;
        if (l1Var7 != null) {
            listBuilderB.add(l1Var7);
        }
        ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
        Integer num6 = this.z;
        dVar3.getClass();
        rIGEntity2.getClass();
        listBuilderA.getClass();
        Restaurant restaurant3 = rIGEntity2.getData().getRestaurant();
        in.swiggy.android.widget.restaurant.commons.k kVar3 = new in.swiggy.android.widget.restaurant.commons.k(restaurant3, null, (in.swiggy.android.commons.utils.contextservice.c) dVar3.f24781a, (in.swiggy.android.mvvm.services.k) dVar3.b, (in.swiggy.android.discovery.pageskeleton.datamanager.b) dVar3.f24789j, (in.swiggy.android.repositories.interfaces.b) dVar3.f24782c, (SharedPreferences) dVar3.f24783d, (in.swiggy.android.apputils.configurablerating.b) dVar3.f24784e, false, rIGEntity2.getData().getDishSrpOfferVariantType(), (IFeatureFlags) dVar3.f24785f, (in.swiggy.android.commonsui.utils.dls.j) dVar3.f24787h, (in.swiggy.android.commonsui.utils.dls.i) dVar3.f24786g, true, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, rIGEntity2.getData().getHeaderAction(), null, new m0(restaurant3, dVar3, screenName2, rIGEntity2, 1), null, 655874);
        String strI2 = com.moengage.richnotification.internal.builder.d.i(rIGEntity2);
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) dVar3.f24781a;
        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) dVar3.b;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar4 = kVar3.T;
        String strA = bVar4.a();
        String str11 = bVar4.u;
        boolean z10 = bVar4.v;
        String str12 = bVar4.A;
        String str13 = bVar4.E;
        ?? r32 = (!z10 || StringsKt.T(strA)) ? l1Var5 : strA;
        ?? r33 = (str13 == null || !bVar4.F || StringsKt.T(str13)) ? l1Var5 : str13;
        Restaurant restaurant4 = kVar3.f77207a;
        RxPersonalisationMarker rxPersonalisationMarker = restaurant4.rxPersonalisationMarker;
        if (rxPersonalisationMarker != null) {
            str = "";
            Object obj2 = o.f77555a.contains(rxPersonalisationMarker.getMarkerType()) ? rxPersonalisationMarker : l1Var5;
            if (obj2 != null) {
                ?? r55 = obj2;
                fVar = new in.swiggy.android.widget.rig.compose.kit.f(r55.getText(), r55.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED ? RigBaseMarkerType.HIGHLY_RATED : RigBaseMarkerType.PERSONALISED);
            }
            mVar3 = kVar3.u;
            if (mVar3 != null) {
                r3 = mVar3.f77228j ? mVar3 : l1Var5;
                if (r3 != 0) {
                    swiggyOneInfo = restaurant4.swiggyOneInfo;
                    if (swiggyOneInfo != null) {
                        badgeType = swiggyOneInfo.getBadgeType();
                    } else {
                        badgeType = l1Var5;
                    }
                    int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
                    if (badgeType == 0 && badgeType.intValue() == badgeType2) {
                        rigBaseOneType = RigBaseOneType.ONE_LITE;
                    } else {
                        int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                        if (badgeType == 0 && badgeType.intValue() == badgeType3) {
                            rigBaseOneType = RigBaseOneType.ONE_BLACK;
                        } else {
                            rigBaseOneType = RigBaseOneType.ONE;
                        }
                    }
                    String str14 = r3.f77223e;
                    tVar = new in.swiggy.android.widget.rig.compose.kit.t(rigBaseOneType, str14.length() <= 0 ? l1Var5 : str14);
                } else {
                    tVar = l1Var5;
                }
            } else {
                tVar = l1Var5;
            }
            str2 = kVar3.d0;
            if (StringsKt.T(str2)) {
                r36 = l1Var5;
            } else {
                r36 = str2;
            }
            if (Intrinsics.e(kVar3.f77212g.getValue("search_restaurant_card_variant"), "updated_add_button_with_header") || com.facebook.appevents.f.b) {
                rigOptimisedHeaderPresentation = RigOptimisedHeaderPresentation.LEGACY;
            } else {
                rigOptimisedHeaderPresentation = RigOptimisedHeaderPresentation.V1;
            }
            RigOptimisedHeaderPresentation rigOptimisedHeaderPresentation2 = rigOptimisedHeaderPresentation;
            str3 = kVar3.f77218m;
            if (str3 == null) {
                str4 = str;
            } else {
                str4 = str3;
            }
            str5 = restaurant4.mId;
            if (str5 == null) {
                str6 = str;
            } else {
                str6 = str5;
            }
            str7 = (String) kVar3.m0.b;
            if (str7 == null) {
                G = l1Var5;
            } else {
                if (kVar3.n0.b) {
                    r4 = StringsKt.T(str7) ? l1Var5 : str7;
                }
                if (r4 != 0) {
                    G = com.moengage.richnotification.internal.builder.d.g(dVar3, r4, BucketKey$BucketKeyValue.PASSIVE);
                } else {
                    G = l1Var5;
                }
            }
            String str15 = bVar4.u;
            float fR = com.facebook.appevents.j.R(-1.0f, restaurant4.l());
            String strL = restaurant4.l();
            if (bVar4.y || !z10) {
                r34 = l1Var5;
            } else {
                RestaurantSla restaurantSla = restaurant4.sla;
                r34 = (restaurantSla != null ? restaurantSla.iconType : l1Var5) == IconType.ICON_TYPE_EXPRESS ? RigBaseSlaIcon.ONE_BLACK_EXPRESS : RigBaseSlaIcon.BOLT;
            }
            str8 = kVar3.t;
            if (kVar3.x.b) {
                r5 = StringsKt.T(str8) ? l1Var5 : str8;
            }
            if (r5 != 0) {
                G2 = com.moengage.richnotification.internal.builder.d.g(dVar3, r5, BucketKey$BucketKeyValue.PASSIVE);
            } else {
                G2 = l1Var5;
            }
            String str16 = kVar3.o;
            r1 = str16.length() <= 0 ? l1Var5 : str16;
            if (r1 != 0) {
                if (StringsKt.T(com.bumptech.glide.f.u(restaurant4)) && r36 == 0) {
                    rigOptimisedOfferIcon = RigOptimisedOfferIcon.FLASH_DEAL;
                } else {
                    rigOptimisedOfferIcon = RigOptimisedOfferIcon.STANDARD;
                }
                sVar = new in.swiggy.android.widget.rig.compose.kit.s(r1, rigOptimisedOfferIcon);
            } else {
                sVar = l1Var5;
            }
            if (z10) {
                r2 = str12;
            } else {
                r2 = l1Var5;
            }
            List listJ = kotlin.collections.a0.j(str3, str11, r2);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listJ) {
                str10 = (String) obj3;
                if (str10 == null && !StringsKt.T(str10)) {
                    arrayList4.add(obj3);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList4, ", ", null, null, null, 62);
            String strD = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.rating_content_description, str11);
            if (r32 != 0) {
                D = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.sla_content_description, str12);
            } else {
                D = l1Var5;
            }
            if (r33 != 0) {
                D2 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.cuisine_content_description, str13);
            } else {
                D2 = l1Var5;
            }
            in.swiggy.dls.componentkit.rating.b bVar5 = bVar4.H;
            String str17 = bVar5.f81566d;
            in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            in.swiggy.android.widget.rig.compose.kit.l lVar = new in.swiggy.android.widget.rig.compose.kit.l(bVar5.f81564a, bVar5.b, bVar5.f81565c, bVar6.N(kVar4.n(bVar5.f81567e)));
            TextStyleV2 textStyleV2 = bVar4.s;
            TextColor textColor = (TextColor) bVar4.r.b;
            TextColor textColor2 = textColor == null ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColor;
            TextColor textColor3 = (TextColor) bVar4.f77199j.b;
            TextColor textColor4 = textColor3 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor3;
            IconColor iconColor = kVar3.I;
            IconColor iconColor2 = iconColor == null ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : iconColor;
            num = bVar4.t;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int iB = kotlin.math.c.b(bVar6.N(iIntValue));
            num2 = (Integer) bVar4.p.getF87262a();
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            int iB2 = kotlin.math.c.b(bVar6.N(iIntValue2));
            num3 = (Integer) bVar4.q.getF87262a();
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            in.swiggy.android.widget.rig.compose.kit.q qVar5 = new in.swiggy.android.widget.rig.compose.kit.q(rigOptimisedHeaderPresentation2, str4, str6, G, kVar3.U, kVar3.W, fVar, str15, fR, strL, kVar3.A, r32, r33, r34, G2, r36, kVar3.e0, sVar, tVar, strB0, strD, D, D2, str17, lVar, textStyleV2, textColor2, textColor4, iconColor2, iB, iB2, kotlin.math.c.b(bVar6.N(iIntValue3)));
            String dishGroupTitle3 = rIGEntity2.getData().getDishGroupTitle();
            if (rIGEntity2.getData().getDishGroupTitle().length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean isPartOfRdgCollection = rIGEntity2.getIsPartOfRdgCollection();
            List listJ2 = kotlin.collections.a0.j(restaurant3.mName, str11);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : listJ2) {
                str9 = (String) obj4;
                if (str9 == null && !StringsKt.T(str9)) {
                    arrayList5.add(obj4);
                }
            }
            this.D = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.rig.compose.kit.w(strI2, qVar5, dishGroupTitle3, z4, listBuilderA, isPartOfRdgCollection, num6, CollectionsKt.b0(arrayList5, ", ", null, null, null, 62), rigOptimisedComposeViewModel$_itemFlow$1)));
        }
        str = "";
        fVar = l1Var5;
        mVar3 = kVar3.u;
        if (mVar3 != null) {
            if (mVar3.f77228j) {
            }
            if (r3 != 0) {
                swiggyOneInfo = restaurant4.swiggyOneInfo;
                if (swiggyOneInfo != null) {
                    badgeType = swiggyOneInfo.getBadgeType();
                } else {
                    badgeType = l1Var5;
                }
                int badgeType4 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
                if (badgeType == 0) {
                    int badgeType5 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                    if (badgeType == 0) {
                        rigBaseOneType = RigBaseOneType.ONE;
                    } else {
                        rigBaseOneType = RigBaseOneType.ONE_BLACK;
                    }
                } else {
                    rigBaseOneType = RigBaseOneType.ONE_LITE;
                }
                String str18 = r3.f77223e;
                tVar = new in.swiggy.android.widget.rig.compose.kit.t(rigBaseOneType, str18.length() <= 0 ? l1Var5 : str18);
            } else {
                tVar = l1Var5;
            }
        } else {
            tVar = l1Var5;
        }
        str2 = kVar3.d0;
        if (StringsKt.T(str2)) {
            r36 = str2;
        } else {
            r36 = l1Var5;
        }
        if (Intrinsics.e(kVar3.f77212g.getValue("search_restaurant_card_variant"), "updated_add_button_with_header")) {
            rigOptimisedHeaderPresentation = RigOptimisedHeaderPresentation.LEGACY;
        } else {
            rigOptimisedHeaderPresentation = RigOptimisedHeaderPresentation.LEGACY;
        }
        RigOptimisedHeaderPresentation rigOptimisedHeaderPresentation3 = rigOptimisedHeaderPresentation;
        str3 = kVar3.f77218m;
        if (str3 == null) {
            str4 = str;
        } else {
            str4 = str3;
        }
        str5 = restaurant4.mId;
        if (str5 == null) {
            str6 = str;
        } else {
            str6 = str5;
        }
        str7 = (String) kVar3.m0.b;
        if (str7 == null) {
            G = l1Var5;
        } else {
            if (kVar3.n0.b) {
                if (StringsKt.T(str7)) {
                }
            }
            if (r4 != 0) {
                G = com.moengage.richnotification.internal.builder.d.g(dVar3, r4, BucketKey$BucketKeyValue.PASSIVE);
            } else {
                G = l1Var5;
            }
        }
        String str19 = bVar4.u;
        float fR2 = com.facebook.appevents.j.R(-1.0f, restaurant4.l());
        String strL2 = restaurant4.l();
        if (bVar4.y) {
            r34 = l1Var5;
        } else {
            r34 = l1Var5;
        }
        str8 = kVar3.t;
        if (kVar3.x.b) {
            if (StringsKt.T(str8)) {
            }
        }
        if (r5 != 0) {
            G2 = com.moengage.richnotification.internal.builder.d.g(dVar3, r5, BucketKey$BucketKeyValue.PASSIVE);
        } else {
            G2 = l1Var5;
        }
        String str110 = kVar3.o;
        if (str110.length() <= 0) {
        }
        if (r1 != 0) {
            if (StringsKt.T(com.bumptech.glide.f.u(restaurant4))) {
                rigOptimisedOfferIcon = RigOptimisedOfferIcon.STANDARD;
            } else {
                rigOptimisedOfferIcon = RigOptimisedOfferIcon.STANDARD;
            }
            sVar = new in.swiggy.android.widget.rig.compose.kit.s(r1, rigOptimisedOfferIcon);
        } else {
            sVar = l1Var5;
        }
        if (z10) {
            r2 = str12;
        } else {
            r2 = l1Var5;
        }
        List listJ3 = kotlin.collections.a0.j(str3, str11, r2);
        ArrayList arrayList6 = new ArrayList();
        while (r1.hasNext()) {
            str10 = (String) obj3;
            if (str10 == null) {
            }
        }
        String strB1 = CollectionsKt.b0(arrayList6, ", ", null, null, null, 62);
        String strD2 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.rating_content_description, str11);
        if (r32 != 0) {
            D = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.sla_content_description, str12);
        } else {
            D = l1Var5;
        }
        if (r33 != 0) {
            D2 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.cuisine_content_description, str13);
        } else {
            D2 = l1Var5;
        }
        in.swiggy.dls.componentkit.rating.b bVar7 = bVar4.H;
        String str111 = bVar7.f81566d;
        in.swiggy.android.commons.utils.contextservice.b bVar8 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        in.swiggy.android.widget.rig.compose.kit.l lVar2 = new in.swiggy.android.widget.rig.compose.kit.l(bVar7.f81564a, bVar7.b, bVar7.f81565c, bVar8.N(kVar4.n(bVar7.f81567e)));
        TextStyleV2 textStyleV3 = bVar4.s;
        TextColor textColor5 = (TextColor) bVar4.r.b;
        TextColor textColor6 = textColor5 == null ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColor5;
        TextColor textColor7 = (TextColor) bVar4.f77199j.b;
        TextColor textColor8 = textColor7 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor7;
        IconColor iconColor3 = kVar3.I;
        IconColor iconColor4 = iconColor3 == null ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : iconColor3;
        num = bVar4.t;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int iB3 = kotlin.math.c.b(bVar8.N(iIntValue));
        num2 = (Integer) bVar4.p.getF87262a();
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int iB4 = kotlin.math.c.b(bVar8.N(iIntValue2));
        num3 = (Integer) bVar4.q.getF87262a();
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        in.swiggy.android.widget.rig.compose.kit.q qVar6 = new in.swiggy.android.widget.rig.compose.kit.q(rigOptimisedHeaderPresentation3, str4, str6, G, kVar3.U, kVar3.W, fVar, str19, fR2, strL2, kVar3.A, r32, r33, r34, G2, r36, kVar3.e0, sVar, tVar, strB1, strD2, D, D2, str111, lVar2, textStyleV3, textColor6, textColor8, iconColor4, iB3, iB4, kotlin.math.c.b(bVar8.N(iIntValue3)));
        String dishGroupTitle4 = rIGEntity2.getData().getDishGroupTitle();
        if (rIGEntity2.getData().getDishGroupTitle().length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean isPartOfRdgCollection2 = rIGEntity2.getIsPartOfRdgCollection();
        List listJ4 = kotlin.collections.a0.j(restaurant3.mName, str11);
        ArrayList arrayList7 = new ArrayList();
        while (r3.hasNext()) {
            str9 = (String) obj4;
            if (str9 == null) {
            }
        }
        this.D = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.rig.compose.kit.w(strI2, qVar6, dishGroupTitle4, z4, listBuilderA, isPartOfRdgCollection2, num6, CollectionsKt.b0(arrayList7, ", ", null, null, null, 62), rigOptimisedComposeViewModel$_itemFlow$1)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.D;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.analytics.attribution.b bVar2;
        String clickObjectName;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        bVar.getClass();
        if (this.E || !((Boolean) this.t.invoke()).booleanValue()) {
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.rig.compose.kit.v.f77825a) || bVar.equals(in.swiggy.android.widget.rig.compose.kit.o.f77766a)) {
            Restaurant restaurant = this.u;
            boolean zQ = restaurant.q();
            AnalyticsData analyticsData = this.b;
            if (zQ && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && (title = orderabilityCommunication.getTitle()) != null) {
                String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                String str = restaurant.mId;
                String text = title.getText();
                Map mapQ = androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()));
                in.swiggy.android.analytics.interfaces.a aVar = this.f77586j;
                aVar.d(aVar.i(screenName, "click-dish-preorder-comm", str, null, text, mapQ));
            }
            new d(this).onClick();
            if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                i(analyticsData, clickObjectName, false, this.n);
            }
            if (this.f77578a.getData().getCta() != null || (bVar2 = this.f77579c) == null) {
                return;
            }
            this.f77586j.k(bVar2);
        }
    }

    public final String g(String str) {
        String str2;
        if (str == null) {
            str = "{}";
        }
        String strJ = in.swiggy.android.searchutils.c.j(in.swiggy.android.searchutils.c.b(str, "adFlag", String.valueOf(this.u.isPromoted)));
        RIGEntity rIGEntity = this.f77578a;
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        String strB = in.swiggy.android.searchutils.c.b(strJ, "widget_name", id);
        Map map = this.o;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strB = in.swiggy.android.searchutils.c.d(strB, "tab_name", str2);
        }
        return in.swiggy.android.searchutils.c.d(strB, "rig_title", rIGEntity.getData().getDishGroupTitle());
    }

    public final String h() {
        String requestId;
        RequestContextMetadata contextMetadata = this.f77578a.getContextMetadata();
        if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
            if (StringsKt.T(requestId)) {
                requestId = null;
            }
            if (requestId != null) {
                return requestId;
            }
        }
        return (String) this.v.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
    }

    public final void i(AnalyticsData analyticsData, String str, boolean z, boolean z2) {
        HighPriorityMetaData highPriorityMetaData;
        String screenName = analyticsData.getScreenName();
        if (screenName == null) {
            return;
        }
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        in.swiggy.android.analytics.gtm.c cVarS = this.f77586j.s(screenName, str, value, position != null ? position.intValue() : 0, g(analyticsData.getContext()), analyticsData.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar = this.f77586j;
        if (z2) {
            Restaurant restaurant = this.u;
            RIGEntity rIGEntity = this.f77578a;
            com.google.android.gms.measurement.internal.v vVar = this.f77587k;
            if (z) {
                cVarS.getClass();
                RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
                highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
                vVar.getClass();
                aVar.r(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
            } else {
                cVarS.getClass();
                RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
                highPriorityMetaData = contextMetadata2 != null ? contextMetadata2.getHighPriorityMetaData() : null;
                vVar.getClass();
                aVar.b(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
            }
        }
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.E || this.F != null) {
            return;
        }
        this.F = this.f77585i.f(this.u, new in.swiggy.android.widget.restaurant.commons.i(3));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        AnalyticsData analyticsData;
        String impressionObjectName;
        if (this.E || !((Boolean) this.t.invoke()).booleanValue() || (analyticsData = this.b) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        i(analyticsData, impressionObjectName, true, this.n);
    }

    public final String o() {
        RIGEntity rIGEntity = this.f77578a;
        String id = rIGEntity.getData().getId();
        if (id != null) {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id != null) {
                return id;
            }
        }
        String widgetId = rIGEntity.getWidgetId();
        String str = StringsKt.T(widgetId) ? null : widgetId;
        return str == null ? defpackage.w.k("rig_", this.u.mId) : str;
    }
}
