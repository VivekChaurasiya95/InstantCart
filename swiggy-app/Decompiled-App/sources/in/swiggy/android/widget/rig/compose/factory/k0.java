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
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailChicletOfferType;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailCollectionPosition;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailNestedImpressionPolicy;
import in.swiggy.android.widget.rig.compose.kit.e1;
import in.swiggy.android.widget.rig.compose.kit.g1;
import in.swiggy.android.widget.rig.compose.kit.h1;
import in.swiggy.android.widget.rig.compose.kit.i1;
import in.swiggy.android.widget.rig.compose.kit.k1;
import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.m1;
import in.swiggy.android.widget.rig.compose.kit.n1;
import in.swiggy.android.widget.rig.compose.kit.q1;
import in.swiggy.android.widget.rig.compose.kit.r1;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends in.swiggy.android.widget.compose.kit.o {
    public final l1 A;
    public final RestaurantEntity B;
    public final com.google.android.gms.measurement.internal.v C;
    public final kotlinx.coroutines.flow.q0 D;
    public final kotlinx.coroutines.flow.e0 E;
    public boolean F;
    public final Function0 G;
    public LambdaSubscriber H;
    public boolean I;
    public boolean J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RIGEntity f77521a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.richnotification.internal.builder.d f77523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.compose.factory.m f77524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.m f77525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.compose.factory.a f77526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a f77527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.searchresults.guidedsearch.d f77528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f77531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f77532m;
    public final Map n;
    public final Map o;
    public final boolean p;
    public final boolean q;
    public final AppType r;
    public final Function0 s;
    public final Restaurant t;
    public final LinkedHashMap u;
    public final in.swiggy.android.listingkit.handlers.a v;
    public final boolean w;
    public final ArrayList x;
    public final Integer y;
    public final l1 z;

    /* JADX WARN: Code duplicated, block: B:131:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:133:0x05da  */
    /* JADX WARN: Code duplicated, block: B:134:0x05df  */
    /* JADX WARN: Code duplicated, block: B:142:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:148:0x0607  */
    /* JADX WARN: Code duplicated, block: B:150:0x061e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0628  */
    /* JADX WARN: Code duplicated, block: B:154:0x062b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0633  */
    /* JADX WARN: Code duplicated, block: B:158:0x0636  */
    /* JADX WARN: Code duplicated, block: B:161:0x063c  */
    /* JADX WARN: Code duplicated, block: B:162:0x063f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0645  */
    /* JADX WARN: Code duplicated, block: B:168:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:173:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:175:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:176:0x06da  */
    /* JADX WARN: Code duplicated, block: B:180:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:197:0x0711  */
    /* JADX WARN: Code duplicated, block: B:199:0x0714  */
    /* JADX WARN: Code duplicated, block: B:200:0x071d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0725  */
    /* JADX WARN: Code duplicated, block: B:205:0x0735  */
    /* JADX WARN: Code duplicated, block: B:206:0x0738  */
    /* JADX WARN: Code duplicated, block: B:213:0x0745  */
    /* JADX WARN: Code duplicated, block: B:216:0x0750  */
    /* JADX WARN: Code duplicated, block: B:218:0x0755  */
    /* JADX WARN: Code duplicated, block: B:221:0x075a  */
    /* JADX WARN: Code duplicated, block: B:222:0x075c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0766  */
    /* JADX WARN: Code duplicated, block: B:226:0x0769  */
    /* JADX WARN: Code duplicated, block: B:228:0x076c  */
    /* JADX WARN: Code duplicated, block: B:230:0x076f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0772  */
    /* JADX WARN: Code duplicated, block: B:235:0x0777  */
    /* JADX WARN: Code duplicated, block: B:237:0x077c  */
    /* JADX WARN: Code duplicated, block: B:239:0x0787  */
    /* JADX WARN: Code duplicated, block: B:240:0x078c  */
    /* JADX WARN: Code duplicated, block: B:241:0x0791  */
    /* JADX WARN: Code duplicated, block: B:242:0x0796  */
    /* JADX WARN: Code duplicated, block: B:245:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:248:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:249:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:251:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:252:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:255:0x07be  */
    /* JADX WARN: Code duplicated, block: B:256:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:262:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:268:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:271:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:272:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:276:0x0806  */
    /* JADX WARN: Code duplicated, block: B:284:0x083f  */
    /* JADX WARN: Code duplicated, block: B:285:0x084c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0850  */
    /* JADX WARN: Code duplicated, block: B:288:0x085d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0882  */
    /* JADX WARN: Code duplicated, block: B:294:0x088e  */
    /* JADX WARN: Code duplicated, block: B:297:0x0896  */
    /* JADX WARN: Code duplicated, block: B:300:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:301:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:304:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:305:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:308:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:309:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:312:0x0911  */
    /* JADX WARN: Code duplicated, block: B:313:0x0913  */
    /* JADX WARN: Code duplicated, block: B:316:0x091a  */
    /* JADX WARN: Code duplicated, block: B:317:0x091d  */
    /* JADX WARN: Code duplicated, block: B:321:0x0947  */
    /* JADX WARN: Code duplicated, block: B:329:0x0991  */
    /* JADX WARN: Code duplicated, block: B:333:0x09b3 A[Catch: all -> 0x09c1, TryCatch #0 {, blocks: (B:331:0x09af, B:333:0x09b3, B:335:0x09b7, B:337:0x09bd, B:343:0x09cb, B:344:0x09d2, B:345:0x09d3, B:346:0x09da), top: B:352:0x09af }] */
    /* JADX WARN: Code duplicated, block: B:335:0x09b7 A[Catch: all -> 0x09c1, TryCatch #0 {, blocks: (B:331:0x09af, B:333:0x09b3, B:335:0x09b7, B:337:0x09bd, B:343:0x09cb, B:344:0x09d2, B:345:0x09d3, B:346:0x09da), top: B:352:0x09af }] */
    /* JADX WARN: Code duplicated, block: B:337:0x09bd A[Catch: all -> 0x09c1, TRY_LEAVE, TryCatch #0 {, blocks: (B:331:0x09af, B:333:0x09b3, B:335:0x09b7, B:337:0x09bd, B:343:0x09cb, B:344:0x09d2, B:345:0x09d3, B:346:0x09da), top: B:352:0x09af }] */
    /* JADX WARN: Code duplicated, block: B:343:0x09cb A[Catch: all -> 0x09c1, TRY_ENTER, TryCatch #0 {, blocks: (B:331:0x09af, B:333:0x09b3, B:335:0x09b7, B:337:0x09bd, B:343:0x09cb, B:344:0x09d2, B:345:0x09d3, B:346:0x09da), top: B:352:0x09af }] */
    /* JADX WARN: Code duplicated, block: B:345:0x09d3 A[Catch: all -> 0x09c1, TryCatch #0 {, blocks: (B:331:0x09af, B:333:0x09b3, B:335:0x09b7, B:337:0x09bd, B:343:0x09cb, B:344:0x09d2, B:345:0x09d3, B:346:0x09da), top: B:352:0x09af }] */
    /* JADX WARN: Code duplicated, block: B:349:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:352:0x09af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0317  */
    /* JADX WARN: Code duplicated, block: B:78:0x03a5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v9, types: [in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [in.swiggy.android.widget.rig.compose.kit.f] */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r35v2, types: [in.swiggy.android.widget.rig.compose.kit.i] */
    /* JADX WARN: Type inference failed for: r35v4 */
    /* JADX WARN: Type inference failed for: r36v1 */
    /* JADX WARN: Type inference failed for: r36v2, types: [in.swiggy.android.widget.rig.compose.kit.k1] */
    /* JADX WARN: Type inference failed for: r36v3 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [in.swiggy.android.widget.rig.compose.kit.l1] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r4v28, types: [in.swiggy.android.widget.rig.compose.kit.l1] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v48, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63, types: [in.swiggy.android.widget.rig.compose.factory.t] */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r76v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51, types: [in.swiggy.android.widget.rig.compose.factory.s] */
    /* JADX WARN: Type inference failed for: r7v58 */
    public k0(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, com.moengage.richnotification.internal.builder.d dVar, in.swiggy.android.widget.compact.item.compose.factory.m mVar, in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar2, in.swiggy.android.widget.explore.full.menu.compose.factory.a aVar, in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a aVar2, in.swiggy.android.searchresults.guidedsearch.d dVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, k kVar2, Optional optional, boolean z, Map map, Map map2, boolean z2, boolean z3, AppType appType, n nVar, Function0 function0) {
        Map<String, String> mapC;
        ExploreEntity explore;
        ?? l1Var;
        ExploreEntity explore2;
        ?? l1Var2;
        String str;
        ?? fVar;
        ?? iVar;
        String str2;
        String str3;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB;
        String str4;
        String str5;
        String str6;
        String str7;
        in.swiggy.android.widget.rig.compose.kit.e eVarG;
        RigBaseSlaIcon rigBaseSlaIcon;
        String str8;
        in.swiggy.android.widget.rig.compose.kit.e eVarG2;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC;
        String str9;
        e1 e1Var;
        k1 k1Var;
        String str10;
        String str11;
        ?? r36;
        String strB;
        String str12;
        String strH;
        String str13;
        String str14;
        String strD;
        String strD2;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        Integer num3;
        int iIntValue3;
        boolean z4;
        RigThumbnailCollectionPosition rigThumbnailCollectionPosition;
        Function0 iVar2;
        RigThumbnailComposeViewModel$releaseGroupPosition$1 rigThumbnailComposeViewModel$releaseGroupPosition$1;
        RigGroupPosition rigGroupPosition;
        String str15;
        String str16;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar;
        String str17;
        OfferType offerType;
        int i2;
        RigThumbnailChicletOfferType rigThumbnailChicletOfferType;
        TextStyleV2 textStyleV2;
        SwiggyOneInfo swiggyOneInfo;
        ?? badgeType;
        RigBaseOneType rigBaseOneType;
        j0 j0Var;
        String screenName;
        Map<String, String> metaData;
        aVar3.getClass();
        kVar.getClass();
        optional.getClass();
        appType.getClass();
        this.f77521a = rIGEntity;
        this.b = analyticsData;
        this.f77522c = bVar;
        this.f77523d = dVar;
        this.f77524e = mVar;
        this.f77525f = mVar2;
        this.f77526g = aVar;
        this.f77527h = aVar2;
        this.f77528i = dVar2;
        this.f77529j = aVar3;
        this.f77530k = kVar;
        this.f77531l = kVar2;
        this.f77532m = z;
        this.n = map;
        this.o = map2;
        this.p = z2;
        this.q = z3;
        this.r = appType;
        this.s = function0;
        this.t = rIGEntity.getData().getRestaurant();
        String str18 = null;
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
        this.u = linkedHashMap;
        this.v = (in.swiggy.android.listingkit.handlers.a) optional.orElse(null);
        this.w = rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(rIGEntity.getData().getMenuItems(), 10));
        int i3 = 0;
        for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                ?? r76 = str18;
                kotlin.collections.a0.p();
                throw r76;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) next;
            String strI = androidx.compose.ui.unit.a.i(i3, o(), "_dish_");
            AnalyticsData analyticsData2 = this.b;
            AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
            if (itemAnalyticsData == null) {
                itemAnalyticsData = new AnalyticsData((analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? "explore" : screenName, defpackage.w.m(listingMenuItem.getRestaurant().mId, "~", listingMenuItem.getMenuItem().mId), "{}", "impression_horizontal_end", "click-item", null, null, null, 224, null);
            }
            ?? CopyWithExtraParams = itemAnalyticsData.copyWithExtraParams(this.u);
            CopyWithExtraParams.setPosition(analyticsData2 != null ? analyticsData2.getPosition() : str18);
            CopyWithExtraParams.setContext(g(CopyWithExtraParams.getContext()));
            if (this.w) {
                in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar3 = this.f77525f;
                Restaurant restaurant = this.t;
                in.swiggy.android.analytics.attribution.b bVar2 = this.f77522c;
                String strH2 = h();
                Map map3 = this.n;
                RequestContextMetadata contextMetadata3 = this.f77521a.getContextMetadata();
                String dishGroupTitle = this.f77521a.getData().getDishGroupTitle();
                boolean z5 = this.p;
                boolean z6 = this.f77532m;
                boolean z7 = this.q;
                AppType appType2 = this.r;
                i0 i0Var = new i0(this, 2);
                i0 i0Var2 = new i0(this, 3);
                in.swiggy.android.listingkit.handlers.a aVar5 = this.v;
                in.swiggy.android.widget.compact.item.v2.compose.factory.h hVar = new in.swiggy.android.widget.compact.item.v2.compose.factory.h(strI, listingMenuItem, restaurant, CopyWithExtraParams, bVar2, i4, "", "", strH2, map3, contextMetadata3, null, dishGroupTitle, z5, z6, z7, appType2, new in.swiggy.android.widget.compact.item.v2.compose.factory.f(i0Var, i0Var2, aVar5 != null ? new t(aVar5, 1) : str18));
                i3 = i4;
                in.swiggy.android.widget.compact.item.v2.compose.factory.a aVarA = mVar3.a(hVar);
                in.swiggy.android.widget.compose.kit.h0 h0VarQ = in.swiggy.android.nux.loginlimit.h.Q(aVarA.f69748a, this.s);
                Function0 function1 = aVarA.b;
                int i5 = aVarA.f69749c;
                j0Var = new j0(strI, h0VarQ, function1, new m1(i5), Integer.valueOf(i5));
            } else {
                in.swiggy.android.widget.compact.item.compose.factory.m mVar4 = this.f77524e;
                Restaurant restaurant2 = this.t;
                in.swiggy.android.analytics.attribution.b bVar3 = this.f77522c;
                String strH3 = h();
                Map map4 = this.n;
                RequestContextMetadata contextMetadata4 = this.f77521a.getContextMetadata();
                String dishGroupTitle2 = this.f77521a.getData().getDishGroupTitle();
                boolean z8 = this.p;
                boolean z9 = this.f77532m;
                i0 i0Var3 = new i0(this, 0);
                i0 i0Var4 = new i0(this, 1);
                in.swiggy.android.listingkit.handlers.a aVar6 = this.v;
                in.swiggy.android.widget.compact.item.compose.factory.h hVar2 = new in.swiggy.android.widget.compact.item.compose.factory.h(strI, listingMenuItem, restaurant2, CopyWithExtraParams, bVar3, i4, "", "", strH3, map4, contextMetadata4, null, dishGroupTitle2, z8, z9, new in.swiggy.android.widget.compact.item.compose.factory.e(i0Var3, i0Var4, aVar6 != null ? new s(aVar6, 1) : str18));
                i3 = i4;
                in.swiggy.android.widget.compact.item.compose.factory.a aVarA2 = mVar4.a(hVar2);
                j0Var = new j0(strI, in.swiggy.android.nux.loginlimit.h.Q(aVarA2.f69656a, this.s), aVarA2.b, new n1(), null);
            }
            arrayList.add(j0Var);
            str18 = str18;
        }
        String str19 = str18;
        this.x = arrayList;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Integer num4 = ((j0) it2.next()).f77519e;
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
        this.y = num5;
        int iIntValue4 = num5 != null ? num5.intValue() : 213;
        if (this.f77521a.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL && (explore = this.f77521a.getData().getExplore()) != null) {
            final int i6 = 0;
            in.swiggy.android.widget.compose.kit.h0 h0VarA = this.f77526g.a(new in.swiggy.android.widget.explore.full.menu.compose.kit.b(o().concat("_explore"), explore.getText(), explore.getImageIds(), new e2(110.0f), new e2(174.0f), new in.swiggy.android.widget.explore.full.menu.compose.kit.a(), new in.swiggy.android.mvvm.p(11), new Function0(this) { // from class: in.swiggy.android.widget.rig.compose.factory.h0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i6;
                    q1 q1Var = q1.f77785a;
                    k0 k0Var = this.b;
                    switch (i7) {
                        case 0:
                            k0Var.c(q1Var);
                            break;
                        default:
                            k0Var.c(q1Var);
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
            if (h0VarA != null) {
                l1Var = new l1(o().concat("_explore"), in.swiggy.android.nux.loginlimit.h.Q(h0VarA, this.s), null, RigThumbnailNestedImpressionPolicy.SUPPRESS, 4);
            } else {
                l1Var = str19;
            }
        } else {
            l1Var = str19;
        }
        this.z = l1Var;
        if (this.w && (explore2 = this.f77521a.getData().getExplore()) != null) {
            final int i7 = 1;
            in.swiggy.android.widget.compose.kit.h0 h0VarA2 = this.f77527h.a(new in.swiggy.android.widget.explore.full.menu.v2.compose.kit.b(o().concat("_explore"), explore2.getText(), explore2.getImageIds(), new e2(150.0f), new e2(iIntValue4), new in.swiggy.android.widget.explore.full.menu.v2.compose.kit.a(), new in.swiggy.android.mvvm.p(11), new Function0(this) { // from class: in.swiggy.android.widget.rig.compose.factory.h0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = i7;
                    q1 q1Var = q1.f77785a;
                    k0 k0Var = this.b;
                    switch (i8) {
                        case 0:
                            k0Var.c(q1Var);
                            break;
                        default:
                            k0Var.c(q1Var);
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
            if (h0VarA2 != null) {
                l1Var2 = new l1(o().concat("_explore"), in.swiggy.android.nux.loginlimit.h.Q(h0VarA2, this.s), new m1(iIntValue4), RigThumbnailNestedImpressionPolicy.SUPPRESS);
            } else {
                l1Var2 = str19;
            }
        } else {
            l1Var2 = str19;
        }
        this.A = l1Var2;
        RestaurantEntity restaurantEntity = new RestaurantEntity(this.t, null, this.f77521a.getData().getCta(), null, null, null, false, null, null, 506, null);
        restaurantEntity.setContextMetadata(this.f77521a.getContextMetadata());
        this.B = restaurantEntity;
        this.C = new com.google.android.gms.measurement.internal.v(28);
        com.moengage.richnotification.internal.builder.d dVar3 = this.f77523d;
        RIGEntity rIGEntity2 = this.f77521a;
        AnalyticsData analyticsData3 = this.b;
        String screenName2 = analyticsData3 != null ? analyticsData3.getScreenName() : str19;
        screenName2 = screenName2 == null ? "" : screenName2;
        RigThumbnailComposeViewModel$_itemFlow$1 rigThumbnailComposeViewModel$_itemFlow$1 = new RigThumbnailComposeViewModel$_itemFlow$1(1, this, k0.class, "onNestedImpression", "onNestedImpression(Lin/swiggy/android/widget/rig/compose/kit/RigImpressionAction;)V", 0);
        ListBuilder listBuilderB = kotlin.collections.z.b();
        for (j0 j0Var2 : this.x) {
            listBuilderB.add(new l1(j0Var2.f77516a, j0Var2.b, j0Var2.f77518d, null, 8));
        }
        l1 l1Var3 = this.z;
        if (l1Var3 != null) {
            listBuilderB.add(l1Var3);
        }
        l1 l1Var4 = this.A;
        if (l1Var4 != null) {
            listBuilderB.add(l1Var4);
        }
        ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
        Integer num6 = this.y;
        listBuilderA.getClass();
        Restaurant restaurant3 = rIGEntity2.getData().getRestaurant();
        in.swiggy.android.widget.restaurant.commons.k kVar3 = new in.swiggy.android.widget.restaurant.commons.k(restaurant3, null, (in.swiggy.android.commons.utils.contextservice.c) dVar3.f24781a, (in.swiggy.android.mvvm.services.k) dVar3.b, (in.swiggy.android.discovery.pageskeleton.datamanager.b) dVar3.f24789j, (in.swiggy.android.repositories.interfaces.b) dVar3.f24782c, (SharedPreferences) dVar3.f24783d, (in.swiggy.android.apputils.configurablerating.b) dVar3.f24784e, false, rIGEntity2.getData().getDishSrpOfferVariantType(), (IFeatureFlags) dVar3.f24785f, (in.swiggy.android.commonsui.utils.dls.j) dVar3.f24787h, (in.swiggy.android.commonsui.utils.dls.i) dVar3.f24786g, true, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, rIGEntity2.getData().getHeaderAction(), null, new m0(restaurant3, dVar3, screenName2, rIGEntity2, 0), null, 655874);
        String strI2 = com.moengage.richnotification.internal.builder.d.i(rIGEntity2);
        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) dVar3.b;
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) dVar3.f24781a;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar4 = kVar3.T;
        String str20 = kVar3.f77218m;
        Restaurant restaurant4 = kVar3.f77207a;
        String strA = bVar4.a();
        boolean z10 = bVar4.v;
        String str21 = bVar4.A;
        String str22 = bVar4.u;
        String str23 = bVar4.E;
        String str24 = (!z10 || StringsKt.T(strA)) ? str19 : strA;
        String str25 = (str23 == null || !bVar4.F || StringsKt.T(str23)) ? str19 : str23;
        RxPersonalisationMarker rxPersonalisationMarker = restaurant4.rxPersonalisationMarker;
        if (rxPersonalisationMarker != null) {
            RxPersonalisationMarker rxPersonalisationMarker2 = rxPersonalisationMarker;
            str = "";
            ?? r21 = o.f77555a.contains(rxPersonalisationMarker2.getMarkerType()) ? rxPersonalisationMarker2 : str19;
            fVar = r21 != 0 ? new in.swiggy.android.widget.rig.compose.kit.f(r21.getText(), r21.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED ? RigBaseMarkerType.HIGHLY_RATED : RigBaseMarkerType.PERSONALISED) : fVar;
            if (kVar3.d() != null) {
                swiggyOneInfo = restaurant4.swiggyOneInfo;
                if (swiggyOneInfo != null) {
                    badgeType = swiggyOneInfo.getBadgeType();
                } else {
                    badgeType = str19;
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
                iVar = new in.swiggy.android.widget.rig.compose.kit.i(null, rigBaseOneType, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else {
                iVar = str19;
            }
            str2 = kVar3.d0;
            if (StringsKt.T(str2)) {
                str3 = str19;
            } else {
                str3 = str2;
            }
            fVarB = kVar3.b();
            if (str20 == null) {
                str4 = str;
            } else {
                str4 = str20;
            }
            str5 = restaurant4.mId;
            if (str5 == null) {
                str6 = str;
            } else {
                str6 = str5;
            }
            String str26 = restaurant4.mImagePath;
            in.swiggy.android.commons.utils.contextservice.b bVar5 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            in.swiggy.android.widget.rig.compose.kit.e eVar = new in.swiggy.android.widget.rig.compose.kit.e(str26 == null ? str : str26, new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) dVar3.f24787h, false, Integer.valueOf(kotlin.math.c.b(bVar5.t() * 88.0f)), Integer.valueOf(kotlin.math.c.b(bVar5.t() * 96.0f)), true, false, 480), new com.mixpanel.android.util.b(dVar3, false, Integer.valueOf(in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color), BucketKey$BucketKeyValue.MODERATE_HIGH, true)), str19);
            str7 = (String) kVar3.m0.b;
            if (str7 == null) {
                eVarG = null;
            } else {
                str7 = (kVar3.n0.b || StringsKt.T(str7)) ? null : str7;
                if (str7 != null) {
                    eVarG = com.moengage.richnotification.internal.builder.d.g(dVar3, str7, BucketKey$BucketKeyValue.PASSIVE);
                } else {
                    eVarG = null;
                }
            }
            boolean z11 = kVar3.U;
            String str27 = bVar4.u;
            if (!bVar4.y && z10) {
                RestaurantSla restaurantSla = restaurant4.sla;
                rigBaseSlaIcon = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS ? RigBaseSlaIcon.ONE_BLACK_EXPRESS : RigBaseSlaIcon.BOLT;
            }
            str8 = kVar3.t;
            str8 = (kVar3.x.b || StringsKt.T(str8)) ? null : str8;
            if (str8 != null) {
                eVarG2 = com.moengage.richnotification.internal.builder.d.g(dVar3, str8, BucketKey$BucketKeyValue.PASSIVE);
            } else {
                eVarG2 = null;
            }
            cVarC = kVar3.c();
            if (cVarC != null) {
                gVar = cVarC.f81215e;
                String str28 = cVarC.f81212a;
                String str29 = cVarC.b;
                String str30 = cVarC.f81213c;
                if (gVar != null) {
                    str17 = gVar.f81230a;
                } else {
                    str17 = null;
                }
                String str31 = str17;
                TextStyleV2 textStyleV3 = (gVar != null || (textStyleV2 = gVar.b) == null) ? TextStyleV2.CAPTION_NEUTRAL_BLACK : textStyleV2;
                boolean zF = in.swiggy.android.apputils.g0.f(kVar3.f77212g);
                if (gVar != null) {
                    offerType = gVar.f81231c;
                } else {
                    offerType = null;
                }
                if (offerType == null) {
                    i2 = -1;
                } else {
                    i2 = n0.f77554a[offerType.ordinal()];
                }
                if (i2 == -1) {
                    if (i2 != 1) {
                        str9 = null;
                        rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.POCKET_HERO;
                    } else if (i2 != 2) {
                        str9 = null;
                        rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.CRAZY_DEAL;
                    } else if (i2 != 3) {
                        str9 = null;
                        rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.NEXT_ORDER_BENEFIT;
                    } else if (i2 != 4) {
                        str9 = null;
                        rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.EO;
                    } else if (i2 != 5) {
                        androidx.work.impl.model.p.j();
                        throw null;
                    }
                    e1Var = new e1(str28, str29, str30, str31, textStyleV3, zF, rigThumbnailChicletOfferType);
                }
                str9 = null;
                rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.INVALID;
                e1Var = new e1(str28, str29, str30, str31, textStyleV3, zF, rigThumbnailChicletOfferType);
            } else {
                str9 = null;
                e1Var = null;
            }
            if (fVarB != null) {
                str10 = fVarB.f81229a;
            } else {
                str10 = str9;
            }
            if (fVarB != null) {
                str11 = fVarB.b;
            } else {
                str11 = str9;
            }
            k1Var = new k1(str10, str11);
            if (restaurant4.q()) {
                r36 = str9;
            } else {
                r36 = k1Var;
            }
            strB = restaurant4.b();
            if (strB != null || strB.length() <= 0) {
                str12 = str9;
            } else {
                str12 = strB;
            }
            strH = restaurant4.h();
            if (strH != null || strH.length() <= 0) {
                str13 = str9;
            } else {
                str13 = strH;
            }
            boolean z12 = kVar3.c0;
            if (z10) {
                str14 = str21;
            } else {
                str14 = str9;
            }
            List listJ = kotlin.collections.a0.j(str20, str22, str14);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listJ) {
                str16 = (String) obj2;
                if (str16 == null && !StringsKt.T(str16)) {
                    arrayList4.add(obj2);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList4, ", ", null, null, null, 62);
            String strD3 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.rating_content_description, str22);
            if (str24 != null) {
                strD = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.sla_content_description, str21);
            } else {
                strD = str9;
            }
            if (str25 != null) {
                strD2 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.cuisine_content_description, str23);
            } else {
                strD2 = str9;
            }
            in.swiggy.dls.componentkit.rating.b bVar6 = bVar4.H;
            String str32 = bVar6.f81566d;
            in.swiggy.android.widget.rig.compose.kit.l lVar = new in.swiggy.android.widget.rig.compose.kit.l(bVar6.f81564a, bVar6.b, bVar6.f81565c, bVar5.N(kVar4.n(bVar6.f81567e)));
            TextStyleV2 textStyleV4 = bVar4.s;
            TextColor textColor = (TextColor) bVar4.r.b;
            TextColor textColor2 = textColor == null ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColor;
            TextColor textColor3 = (TextColor) bVar4.f77199j.b;
            TextColor textColor4 = textColor3 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor3;
            IconColor iconColor = kVar3.I;
            IconColor iconColor2 = iconColor == null ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : iconColor;
            int iB = kotlin.math.c.b(bVar5.N(kotlin.math.c.b(kVar3.Y)));
            num = bVar4.t;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int iB2 = kotlin.math.c.b(bVar5.N(iIntValue));
            num2 = (Integer) bVar4.p.getF87262a();
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            int iB3 = kotlin.math.c.b(bVar5.N(iIntValue2));
            num3 = (Integer) bVar4.q.getF87262a();
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            i1 i1Var = new i1(str4, str6, eVar, eVarG, z11, fVar, str27, str24, str25, rigBaseSlaIcon, eVarG2, e1Var, iVar, r36, str12, str13, z12, str3, strB0, strD3, strD, strD2, str32, lVar, textStyleV4, textColor2, textColor4, iconColor2, iB, iB2, iB3, kotlin.math.c.b(bVar5.N(iIntValue3)));
            String dishGroupTitle3 = rIGEntity2.getData().getDishGroupTitle();
            if (rIGEntity2.getData().getDishGroupTitle().length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (rIGEntity2.getIsPartOfRdgCollection()) {
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.UNRESOLVED;
            } else {
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.DIRECT;
            }
            g1 g1Var = new g1(rigThumbnailCollectionPosition);
            List listJ2 = kotlin.collections.a0.j(restaurant3.mName, bVar4.u);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : listJ2) {
                str15 = (String) obj3;
                if (str15 == null && !StringsKt.T(str15)) {
                    arrayList5.add(obj3);
                }
            }
            kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new r1(strI2, i1Var, dishGroupTitle3, z4, listBuilderA, g1Var, num6, 0, CollectionsKt.b0(arrayList5, ", ", null, null, null, 62), rigThumbnailComposeViewModel$_itemFlow$1));
            this.D = q0VarA;
            this.E = kotlinx.coroutines.flow.i.d(q0VarA);
            if (nVar != null) {
                rigThumbnailComposeViewModel$releaseGroupPosition$1 = new RigThumbnailComposeViewModel$releaseGroupPosition$1(1, this, k0.class, "updateGroupPosition", "updateGroupPosition(Lin/swiggy/android/widget/rig/compose/factory/RigGroupPosition;)V", 0);
                synchronized (nVar.f77551a) {
                    if (!nVar.f77553d) {
                        throw new IllegalStateException("A released RIG group-position handle cannot be reused");
                    }
                    if (nVar.f77552c == null) {
                        throw new IllegalStateException("A RIG group-position handle belongs to one occurrence");
                    }
                    nVar.f77552c = rigThumbnailComposeViewModel$releaseGroupPosition$1;
                    rigGroupPosition = nVar.b;
                    if (rigGroupPosition != null) {
                        rigThumbnailComposeViewModel$releaseGroupPosition$1.invoke(rigGroupPosition);
                    }
                }
                iVar2 = new c(nVar, 1);
            } else {
                iVar2 = new in.swiggy.android.widget.restaurant.commons.i(5);
            }
            this.G = iVar2;
        }
        str = "";
        fVar = str19;
        if (kVar3.d() != null) {
            swiggyOneInfo = restaurant4.swiggyOneInfo;
            if (swiggyOneInfo != null) {
                badgeType = swiggyOneInfo.getBadgeType();
            } else {
                badgeType = str19;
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
            iVar = new in.swiggy.android.widget.rig.compose.kit.i(null, rigBaseOneType, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            iVar = str19;
        }
        str2 = kVar3.d0;
        if (StringsKt.T(str2)) {
            str3 = str2;
        } else {
            str3 = str19;
        }
        fVarB = kVar3.b();
        if (str20 == null) {
            str4 = str;
        } else {
            str4 = str20;
        }
        str5 = restaurant4.mId;
        if (str5 == null) {
            str6 = str;
        } else {
            str6 = str5;
        }
        String str210 = restaurant4.mImagePath;
        in.swiggy.android.commons.utils.contextservice.b bVar7 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        in.swiggy.android.widget.rig.compose.kit.e eVar2 = new in.swiggy.android.widget.rig.compose.kit.e(str210 == null ? str : str210, new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) dVar3.f24787h, false, Integer.valueOf(kotlin.math.c.b(bVar7.t() * 88.0f)), Integer.valueOf(kotlin.math.c.b(bVar7.t() * 96.0f)), true, false, 480), new com.mixpanel.android.util.b(dVar3, false, Integer.valueOf(in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color), BucketKey$BucketKeyValue.MODERATE_HIGH, true)), str19);
        str7 = (String) kVar3.m0.b;
        if (str7 == null) {
            eVarG = null;
        } else {
            if (kVar3.n0.b) {
            }
            if (str7 != null) {
                eVarG = com.moengage.richnotification.internal.builder.d.g(dVar3, str7, BucketKey$BucketKeyValue.PASSIVE);
            } else {
                eVarG = null;
            }
        }
        boolean z13 = kVar3.U;
        String str211 = bVar4.u;
        rigBaseSlaIcon = !bVar4.y ? null : null;
        str8 = kVar3.t;
        if (kVar3.x.b) {
        }
        if (str8 != null) {
            eVarG2 = com.moengage.richnotification.internal.builder.d.g(dVar3, str8, BucketKey$BucketKeyValue.PASSIVE);
        } else {
            eVarG2 = null;
        }
        cVarC = kVar3.c();
        if (cVarC != null) {
            gVar = cVarC.f81215e;
            String str212 = cVarC.f81212a;
            String str213 = cVarC.b;
            String str33 = cVarC.f81213c;
            if (gVar != null) {
                str17 = gVar.f81230a;
            } else {
                str17 = null;
            }
            String str34 = str17;
            TextStyleV2 textStyleV5 = (gVar != null || (textStyleV2 = gVar.b) == null) ? TextStyleV2.CAPTION_NEUTRAL_BLACK : textStyleV2;
            boolean zF2 = in.swiggy.android.apputils.g0.f(kVar3.f77212g);
            if (gVar != null) {
                offerType = gVar.f81231c;
            } else {
                offerType = null;
            }
            if (offerType == null) {
                i2 = -1;
            } else {
                i2 = n0.f77554a[offerType.ordinal()];
            }
            if (i2 == -1) {
                if (i2 != 1) {
                    str9 = null;
                    rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.POCKET_HERO;
                } else if (i2 != 2) {
                    str9 = null;
                    rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.CRAZY_DEAL;
                } else if (i2 != 3) {
                    str9 = null;
                    rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.NEXT_ORDER_BENEFIT;
                } else if (i2 != 4) {
                    str9 = null;
                    rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.EO;
                } else if (i2 != 5) {
                    androidx.work.impl.model.p.j();
                    throw null;
                }
                e1Var = new e1(str212, str213, str33, str34, textStyleV5, zF2, rigThumbnailChicletOfferType);
            }
            str9 = null;
            rigThumbnailChicletOfferType = RigThumbnailChicletOfferType.INVALID;
            e1Var = new e1(str212, str213, str33, str34, textStyleV5, zF2, rigThumbnailChicletOfferType);
        } else {
            str9 = null;
            e1Var = null;
        }
        if (fVarB != null) {
            str10 = fVarB.f81229a;
        } else {
            str10 = str9;
        }
        if (fVarB != null) {
            str11 = fVarB.b;
        } else {
            str11 = str9;
        }
        k1Var = new k1(str10, str11);
        if (restaurant4.q()) {
            r36 = k1Var;
        } else {
            r36 = str9;
        }
        strB = restaurant4.b();
        if (strB != null) {
            str12 = str9;
        } else {
            str12 = str9;
        }
        strH = restaurant4.h();
        if (strH != null) {
            str13 = str9;
        } else {
            str13 = str9;
        }
        boolean z14 = kVar3.c0;
        if (z10) {
            str14 = str21;
        } else {
            str14 = str9;
        }
        List listJ3 = kotlin.collections.a0.j(str20, str22, str14);
        ArrayList arrayList6 = new ArrayList();
        while (r6.hasNext()) {
            str16 = (String) obj2;
            if (str16 == null) {
            }
        }
        String strB1 = CollectionsKt.b0(arrayList6, ", ", null, null, null, 62);
        String strD4 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.rating_content_description, str22);
        if (str24 != null) {
            strD = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.sla_content_description, str21);
        } else {
            strD = str9;
        }
        if (str25 != null) {
            strD2 = kVar4.d(in.swiggy.android.widget.restaurant.commons.g.cuisine_content_description, str23);
        } else {
            strD2 = str9;
        }
        in.swiggy.dls.componentkit.rating.b bVar8 = bVar4.H;
        String str35 = bVar8.f81566d;
        in.swiggy.android.widget.rig.compose.kit.l lVar2 = new in.swiggy.android.widget.rig.compose.kit.l(bVar8.f81564a, bVar8.b, bVar8.f81565c, bVar7.N(kVar4.n(bVar8.f81567e)));
        TextStyleV2 textStyleV6 = bVar4.s;
        TextColor textColor5 = (TextColor) bVar4.r.b;
        TextColor textColor6 = textColor5 == null ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColor5;
        TextColor textColor7 = (TextColor) bVar4.f77199j.b;
        TextColor textColor8 = textColor7 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor7;
        IconColor iconColor3 = kVar3.I;
        IconColor iconColor4 = iconColor3 == null ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : iconColor3;
        int iB4 = kotlin.math.c.b(bVar7.N(kotlin.math.c.b(kVar3.Y)));
        num = bVar4.t;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int iB5 = kotlin.math.c.b(bVar7.N(iIntValue));
        num2 = (Integer) bVar4.p.getF87262a();
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int iB6 = kotlin.math.c.b(bVar7.N(iIntValue2));
        num3 = (Integer) bVar4.q.getF87262a();
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        i1 i1Var2 = new i1(str4, str6, eVar2, eVarG, z13, fVar, str211, str24, str25, rigBaseSlaIcon, eVarG2, e1Var, iVar, r36, str12, str13, z14, str3, strB1, strD4, strD, strD2, str35, lVar2, textStyleV6, textColor6, textColor8, iconColor4, iB4, iB5, iB6, kotlin.math.c.b(bVar7.N(iIntValue3)));
        String dishGroupTitle4 = rIGEntity2.getData().getDishGroupTitle();
        if (rIGEntity2.getData().getDishGroupTitle().length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (rIGEntity2.getIsPartOfRdgCollection()) {
            rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.UNRESOLVED;
        } else {
            rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.DIRECT;
        }
        g1 g1Var2 = new g1(rigThumbnailCollectionPosition);
        List listJ4 = kotlin.collections.a0.j(restaurant3.mName, bVar4.u);
        ArrayList arrayList7 = new ArrayList();
        while (r1.hasNext()) {
            str15 = (String) obj3;
            if (str15 == null) {
            }
        }
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new r1(strI2, i1Var2, dishGroupTitle4, z4, listBuilderA, g1Var2, num6, 0, CollectionsKt.b0(arrayList7, ", ", null, null, null, 62), rigThumbnailComposeViewModel$_itemFlow$1));
        this.D = q0VarA2;
        this.E = kotlinx.coroutines.flow.i.d(q0VarA2);
        if (nVar != null) {
            rigThumbnailComposeViewModel$releaseGroupPosition$1 = new RigThumbnailComposeViewModel$releaseGroupPosition$1(1, this, k0.class, "updateGroupPosition", "updateGroupPosition(Lin/swiggy/android/widget/rig/compose/factory/RigGroupPosition;)V", 0);
            synchronized (nVar.f77551a) {
                if (!nVar.f77553d) {
                    throw new IllegalStateException("A released RIG group-position handle cannot be reused");
                }
                if (nVar.f77552c == null) {
                    throw new IllegalStateException("A RIG group-position handle belongs to one occurrence");
                }
                nVar.f77552c = rigThumbnailComposeViewModel$releaseGroupPosition$1;
                rigGroupPosition = nVar.b;
                if (rigGroupPosition != null) {
                    rigThumbnailComposeViewModel$releaseGroupPosition$1.invoke(rigGroupPosition);
                }
                iVar2 = new c(nVar, 1);
            }
        } else {
            iVar2 = new in.swiggy.android.widget.restaurant.commons.i(5);
        }
        this.G = iVar2;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.E;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.analytics.attribution.b bVar2;
        String clickObjectName;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        bVar.getClass();
        if (this.F || !((Boolean) this.s.invoke()).booleanValue()) {
            return;
        }
        if (bVar.equals(q1.f77785a) || bVar.equals(h1.f77707a)) {
            Restaurant restaurant = this.t;
            boolean zQ = restaurant.q();
            AnalyticsData analyticsData = this.b;
            if (zQ && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && (title = orderabilityCommunication.getTitle()) != null) {
                String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                String str = restaurant.mId;
                String text = title.getText();
                Map mapQ = androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()));
                in.swiggy.android.analytics.interfaces.a aVar = this.f77529j;
                aVar.d(aVar.i(screenName, "click-dish-preorder-comm", str, null, text, mapQ));
            }
            new d(this).onClick();
            if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                i(analyticsData, clickObjectName, false, this.f77532m);
            }
            if (this.f77521a.getData().getCta() != null || (bVar2 = this.f77522c) == null) {
                return;
            }
            this.f77529j.k(bVar2);
        }
    }

    public final String g(String str) {
        String str2;
        if (str == null) {
            str = "{}";
        }
        String strJ = in.swiggy.android.searchutils.c.j(in.swiggy.android.searchutils.c.b(str, "adFlag", String.valueOf(this.t.isPromoted)));
        RIGEntity rIGEntity = this.f77521a;
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        String strB = in.swiggy.android.searchutils.c.b(strJ, "widget_name", id);
        Map map = this.n;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strB = in.swiggy.android.searchutils.c.d(strB, "tab_name", str2);
        }
        return in.swiggy.android.searchutils.c.d(strB, "rig_title", rIGEntity.getData().getDishGroupTitle());
    }

    public final String h() {
        String requestId;
        RequestContextMetadata contextMetadata = this.f77521a.getContextMetadata();
        if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
            if (StringsKt.T(requestId)) {
                requestId = null;
            }
            if (requestId != null) {
                return requestId;
            }
        }
        return (String) this.u.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
    }

    public final void i(AnalyticsData analyticsData, String str, boolean z, boolean z2) {
        HighPriorityMetaData highPriorityMetaData;
        String screenName = analyticsData.getScreenName();
        if (screenName == null) {
            return;
        }
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        in.swiggy.android.analytics.gtm.c cVarS = this.f77529j.s(screenName, str, value, position != null ? position.intValue() : 0, g(analyticsData.getContext()), analyticsData.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar = this.f77529j;
        if (z2) {
            Restaurant restaurant = this.t;
            RIGEntity rIGEntity = this.f77521a;
            com.google.android.gms.measurement.internal.v vVar = this.C;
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
        if (this.F || this.H != null) {
            return;
        }
        this.H = this.f77528i.f(this.t, new in.swiggy.android.widget.restaurant.commons.i(6));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        AnalyticsData analyticsData;
        String impressionObjectName;
        if (this.F || !((Boolean) this.s.invoke()).booleanValue() || (analyticsData = this.b) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        i(analyticsData, impressionObjectName, true, this.f77532m);
    }

    public final String o() {
        RIGEntity rIGEntity = this.f77521a;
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
        return str == null ? defpackage.w.k("rig_", this.t.mId) : str;
    }
}
