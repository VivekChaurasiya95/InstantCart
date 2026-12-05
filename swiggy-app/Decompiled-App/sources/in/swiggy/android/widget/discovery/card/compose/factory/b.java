package in.swiggy.android.widget.discovery.card.compose.factory;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.gandalf.widgets.v2.GradientType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.f;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.AssetEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ContentBoxEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountDownTimerStyleEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountdownTimerEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.IconPosition;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconType;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.TitleRenderType;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CollectionDiscoveryCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.p;
import in.swiggy.android.widget.discovery.card.compose.kit.k;
import in.swiggy.android.widget.discovery.card.compose.kit.l;
import in.swiggy.android.widget.discovery.card.compose.kit.n;
import in.swiggy.android.widget.discovery.card.compose.kit.o;
import in.swiggy.android.widget.discovery.card.compose.kit.r;
import in.swiggy.android.widget.discovery.card.compose.kit.s;
import in.swiggy.android.widget.discovery.card.compose.kit.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f70358a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f70359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f70361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f70363g;

    public b(Context context, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, String str, in.swiggy.android.analytics.newrelic.b bVar) {
        context.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        b2Var.getClass();
        str.getClass();
        bVar.getClass();
        this.f70358a = context;
        this.b = cVar;
        this.f70359c = sharedPreferences;
        this.f70360d = aVar;
        this.f70361e = b2Var;
        this.f70362f = str;
        this.f70363g = bVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x0.b(q.a(GridCollectionDiscoveryCardSection.class));
    }

    /* JADX WARN: Code duplicated, block: B:243:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:320:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:342:0x0600  */
    /* JADX WARN: Code duplicated, block: B:407:0x0889  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a11  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.util.List] */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, m mVar) {
        t tVar;
        long jIntValue;
        Map<String, String> metaData;
        int i2;
        List listC;
        String strF;
        Object next;
        h hVar;
        String str;
        in.swiggy.android.commons.utils.contextservice.b bVar;
        int i3;
        String strM;
        int i4;
        r rVar;
        in.swiggy.android.widget.discovery.card.compose.kit.p pVar;
        in.swiggy.android.widget.discovery.card.compose.kit.p pVar2;
        in.swiggy.android.widget.discovery.card.compose.kit.q qVar;
        o oVar;
        in.swiggy.android.widget.discovery.card.compose.kit.p pVar3;
        n nVar;
        ContentBoxEntity second;
        TextInfoV2 subtext;
        ContentBoxEntity minute;
        TextInfoV2 subtext2;
        ContentBoxEntity hour;
        TextInfoV2 subtext3;
        ContentBoxEntity day;
        TextInfoV2 subtext4;
        GradientStyle gradientStyle;
        GradientStyle gradientStyle2;
        String strI;
        in.swiggy.android.tejas.commons.a aVarA;
        in.swiggy.android.tejas.commons.a aVarA2;
        gridWidgetItem.getClass();
        gridLayout.getClass();
        GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection = gridWidgetItem instanceof GridCollectionDiscoveryCardSection ? (GridCollectionDiscoveryCardSection) gridWidgetItem : null;
        if (gridCollectionDiscoveryCardSection == null) {
            return null;
        }
        if (gridCollectionDiscoveryCardSection.getInfo().isEmpty() && gridCollectionDiscoveryCardSection.getViewMoreCard() == null) {
            return EmptyList.f87280a;
        }
        float value = gridCollectionDiscoveryCardSection.getStyle().getWidth().getValue();
        Float fValueOf = Float.valueOf(value);
        if (value <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.4f;
        float value2 = gridCollectionDiscoveryCardSection.getStyle().getHeight().getValue();
        Float fValueOf2 = Float.valueOf(value2);
        if (value2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf2 = null;
        }
        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 1.55f;
        h hVar2 = mVar.f69926a;
        GridEntity gridEntity = mVar.b;
        String str2 = hVar2.f69878c;
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            str2 = this.f70362f;
        }
        String str3 = str2;
        BusinessLine businessLine = hVar2.f69886k;
        int i5 = (int) (1.0f / fFloatValue);
        Padding widgetPadding = gridLayout.getWidgetPadding();
        Padding containerPadding = gridLayout.getContainerStyle().getContainerPadding();
        float itemSpacing = gridLayout.getItemSpacing();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.b;
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        Context context = bVar2.f31949a;
        Context context2 = bVar2.f31949a;
        int iQ = com.google.android.play.core.appupdate.b.Q(itemSpacing, context);
        GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection2 = gridCollectionDiscoveryCardSection;
        float f2 = fFloatValue;
        int iD = ((bVar2.b.d() - com.google.android.play.core.appupdate.b.Q(widgetPadding.getLeft(), context2)) - com.google.android.play.core.appupdate.b.Q(containerPadding.getLeft(), context2)) - (i5 < gridLayout.getColumns() ? iQ * i5 : i5 == gridLayout.getColumns() ? com.google.android.play.core.appupdate.b.Q(containerPadding.getRight(), context2) + (com.google.android.play.core.appupdate.b.Q(widgetPadding.getRight(), context2) + ((i5 - 1) * iQ)) : 0);
        if (iD < 0) {
            iD = 0;
        }
        int i6 = (int) (iD * f2);
        int i7 = (int) (i6 * fFloatValue2);
        float fN = bVar2.N(i6);
        float fN2 = bVar2.N(i7);
        List<CollectionDiscoveryCard> info = gridCollectionDiscoveryCardSection2.getInfo();
        ArrayList arrayList = new ArrayList();
        Iterator it = info.iterator();
        int i8 = 0;
        while (true) {
            String str4 = "";
            if (!it.hasNext()) {
                h hVar3 = hVar2;
                GridEntity gridEntity2 = gridEntity;
                BusinessLine businessLine2 = businessLine;
                int i9 = i6;
                GridImageItem viewMoreCard = gridCollectionDiscoveryCardSection2.getViewMoreCard();
                if (viewMoreCard != null) {
                    CornerRadius cardCornerRadius = gridCollectionDiscoveryCardSection2.getCardCornerRadius();
                    in.swiggy.android.widget.discovery.card.compose.kit.m mVar2 = new in.swiggy.android.widget.discovery.card.compose.kit.m(cardCornerRadius.getTopLeft(), cardCornerRadius.getTopRight(), cardCornerRadius.getBottomLeft(), cardCornerRadius.getBottomRight());
                    String id = viewMoreCard.getId();
                    if (StringsKt.T(id)) {
                        id = "discovery-view-more";
                    }
                    String str5 = id;
                    String strF2 = in.swiggy.android.commons.utils.contextservice.c.f(this.b, i7, i9, viewMoreCard.getImageId(), businessLine2, p0.e(new Pair("bannerId", viewMoreCard.getId())), 96);
                    String type = viewMoreCard.getAction().getType();
                    String link = viewMoreCard.getAction().getLink();
                    String str6 = link == null ? "" : link;
                    String altText = viewMoreCard.getAltText();
                    if (altText == null) {
                        altText = "View more";
                    } else {
                        if (StringsKt.T(altText)) {
                            altText = null;
                        }
                        if (altText == null) {
                            altText = "View more";
                        }
                    }
                    String str7 = altText;
                    AnalyticsData analytics = viewMoreCard.getAnalytics();
                    String impressionObjectName = analytics != null ? analytics.getImpressionObjectName() : null;
                    AnalyticsData analytics2 = viewMoreCard.getAnalytics();
                    String value3 = analytics2 != null ? analytics2.getValue() : null;
                    AnalyticsData analytics3 = viewMoreCard.getAnalytics();
                    String context3 = analytics3 != null ? analytics3.getContext() : null;
                    AnalyticsData analytics4 = viewMoreCard.getAnalytics();
                    String clickObjectName = analytics4 != null ? analytics4.getClickObjectName() : null;
                    AnalyticsData analytics5 = viewMoreCard.getAnalytics();
                    String value4 = analytics5 != null ? analytics5.getValue() : null;
                    AnalyticsData analytics6 = viewMoreCard.getAnalytics();
                    tVar = new t(str5, strF2, type, str6, str7, impressionObjectName, value3, context3, clickObjectName, value4, analytics6 != null ? analytics6.getContext() : null, mVar2);
                } else {
                    tVar = null;
                }
                if (arrayList.isEmpty() && tVar == null) {
                    return EmptyList.f87280a;
                }
                l lVar = (l) CollectionsKt.firstOrNull(arrayList);
                s sVar = lVar != null ? (s) CollectionsKt.firstOrNull(lVar.f70436c) : null;
                q0 q0VarA = i.a(Boolean.valueOf((sVar == null || !sVar.f70478i) ? true : c.b ? ((Boolean) c.f70364a.getValue()).booleanValue() : sVar.f70477h));
                int rows = gridLayout.getRows();
                int i10 = rows < 1 ? 1 : rows;
                float lineSpacing = (gridLayout.getLineSpacing() * (i10 - 1)) + (i10 * fN2);
                MapBuilder mapBuilder = new MapBuilder();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = gridEntity2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = gridEntity2.getWidgetId();
                aVar.getClass();
                mapBuilder.putAll(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
                RequestContextMetadata contextMetadata2 = gridEntity2.getContextMetadata();
                if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
                    mapBuilder.putAll(metaData);
                }
                mapBuilder.putAll(mVar.f69927c);
                MapBuilder mapBuilderB = mapBuilder.b();
                String id2 = gridEntity2.getData().getId();
                if (StringsKt.T(id2)) {
                    id2 = gridEntity2.getWidgetId();
                    if (StringsKt.T(id2)) {
                        id2 = "discovery-card";
                    }
                }
                String str8 = id2;
                int columns = gridLayout.getColumns();
                int i11 = columns < 1 ? 1 : columns;
                boolean z = gridLayout.getItemOrdering() == GridItemOrdering.ROW_WISE;
                float itemSpacing2 = gridLayout.getItemSpacing();
                float lineSpacing2 = gridLayout.getLineSpacing();
                float left = gridLayout.getContainerStyle().getContainerPadding().getLeft();
                float right = gridLayout.getContainerStyle().getContainerPadding().getRight();
                AutoscrollConfig autoscrollConfig = gridLayout.getAutoscrollConfig();
                boolean z2 = autoscrollConfig != null && autoscrollConfig.isEnabled();
                AutoscrollConfig autoscrollConfig2 = gridLayout.getAutoscrollConfig();
                long jIntValue2 = 4000;
                if (autoscrollConfig2 != null) {
                    int durationInSec = autoscrollConfig2.getDurationInSec();
                    Integer numValueOf = Integer.valueOf(durationInSec);
                    if (durationInSec <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        jIntValue = ((long) numValueOf.intValue()) * 1000;
                    } else {
                        jIntValue = 4000;
                    }
                } else {
                    jIntValue = 4000;
                }
                AutoscrollConfig autoscrollConfig3 = gridLayout.getAutoscrollConfig();
                if (autoscrollConfig3 != null) {
                    int resetDurationInSec = autoscrollConfig3.getResetDurationInSec();
                    Integer numValueOf2 = resetDurationInSec > 0 ? Integer.valueOf(resetDurationInSec) : null;
                    if (numValueOf2 != null) {
                        jIntValue2 = ((long) numValueOf2.intValue()) * 1000;
                    }
                }
                k kVar = new k(str8, arrayList, tVar, i10, i11, z, fN, fN2, itemSpacing2, lineSpacing2, left, right, z2, jIntValue, jIntValue2, q0VarA, new f2(1.0f), new e2(lineSpacing));
                String widgetId2 = gridEntity2.getWidgetId();
                Function0 function0 = hVar3.f69882g;
                HashMap map = hVar3.f69881f;
                q0 q0Var = c.f70364a;
                return z.c(new a(kVar, str3, widgetId2, mapBuilderB, this.f70360d, this.f70361e, function0, map, q0VarA, this.f70363g, hVar3.f69887l, hVar3.f69888m));
            }
            Object next2 = it.next();
            Iterator it2 = it;
            int i12 = i8 + 1;
            if (i8 < 0) {
                a0.p();
                throw null;
            }
            CollectionDiscoveryCard collectionDiscoveryCard = (CollectionDiscoveryCard) next2;
            ArrayList<f> restaurantList = collectionDiscoveryCard.getRestaurantList();
            GridEntity gridEntity3 = gridEntity;
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = restaurantList.iterator();
            while (it3.hasNext()) {
                in.swiggy.android.tejas.commons.b bVarA = ((f) it3.next()).a();
                VideoCard videoCardA = (bVarA == null || (aVarA2 = bVarA.a()) == null) ? null : aVarA2.a();
                if (videoCardA != null) {
                    arrayList2.add(videoCardA);
                }
                businessLine = businessLine;
            }
            BusinessLine businessLine3 = businessLine;
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                ArrayList arrayList4 = arrayList2;
                VideoCard videoCard = (VideoCard) it4.next();
                Iterator it5 = collectionDiscoveryCard.getRestaurantList().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        it4 = it4;
                        next = null;
                        break;
                    }
                    next = it5.next();
                    in.swiggy.android.tejas.commons.b bVarA2 = ((f) next).a();
                    if (((bVarA2 == null || (aVarA = bVarA2.a()) == null) ? null : aVarA.a()) == videoCard) {
                        break;
                    }
                    it4 = it4;
                }
                f fVar = (f) next;
                String strB = fVar != null ? fVar.b() : null;
                String str9 = strB == null ? str4 : strB;
                String collectionListText = gridCollectionDiscoveryCardSection2.getCollectionListText();
                HashMap mapE = p0.e(new Pair("bannerId", videoCard.getId()));
                if (StringsKt.T(videoCard.getThumbnail())) {
                    str = str4;
                    hVar = hVar2;
                    strM = in.swiggy.android.commons.utils.contextservice.c.m(cVar, i7, i6, x.p(videoCard.getVideoId(), ".mp4", false) ? androidx.camera.camera2.internal.l.o(videoCard.getVideoId(), "/ik-thumbnail.jpg") : androidx.camera.camera2.internal.l.o(videoCard.getVideoId(), ".mp4/ik-thumbnail.jpg"), mapE);
                    bVar = bVar2;
                    i3 = i6;
                } else {
                    hVar = hVar2;
                    str = str4;
                    BusinessLine businessLine4 = businessLine3;
                    String strC = bVar2.C(i6, i7, businessLine4, videoCard.getThumbnail(), mapE, false, false);
                    bVar = bVar2;
                    businessLine3 = businessLine4;
                    i3 = i6;
                    strM = strC == null ? str : strC;
                }
                String strI2 = videoCard.getPlaybackTime() > 0 ? androidx.activity.a.i(videoCard.getPlaybackTime(), "du_", RemoteSettings.FORWARD_SLASH_STRING, videoCard.getVideoId()) : videoCard.getVideoId();
                boolean zT = v.t(this.f70359c, "append_collection_list", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                String id3 = videoCard.getId();
                String strS = g.s(strI2, this.f70358a, i7, i3, false, businessLine3, false, 64);
                int i13 = i3;
                CTA cta = videoCard.getCta();
                String type2 = cta != null ? cta.getType() : null;
                String str10 = type2 == null ? str : type2;
                CTA cta2 = videoCard.getCta();
                String link2 = cta2 != null ? cta2.getLink() : null;
                if (link2 == null) {
                    link2 = str;
                }
                String strO = androidx.camera.camera2.internal.l.o(link2, zT ? collectionListText : str);
                int playbackTime = videoCard.getPlaybackTime();
                boolean mute = videoCard.getMute();
                boolean showVideoMuteButton = videoCard.getShowVideoMuteButton();
                MuteIconEntity muteIconEntity = videoCard.getMuteIconEntity();
                if (muteIconEntity != null) {
                    AssetEntity assetEntity = muteIconEntity.getAssetEntity();
                    int width = assetEntity.getWidth();
                    Integer numValueOf3 = Integer.valueOf(width);
                    if (width <= 0) {
                        numValueOf3 = null;
                    }
                    int iIntValue = numValueOf3 != null ? numValueOf3.intValue() : bVar.b.d();
                    int height = assetEntity.getHeight();
                    Integer numValueOf4 = Integer.valueOf(height);
                    if (height <= 0) {
                        numValueOf4 = null;
                    }
                    int iIntValue2 = numValueOf4 != null ? numValueOf4.intValue() : -1;
                    String iconOverlayAssetId = assetEntity.getIconOverlayAssetId();
                    if (StringsKt.T(iconOverlayAssetId)) {
                        iconOverlayAssetId = null;
                    }
                    if (iconOverlayAssetId != null) {
                        i4 = i7;
                        BusinessLine businessLine5 = businessLine3;
                        businessLine3 = businessLine5;
                        strI = in.swiggy.android.commons.utils.contextservice.c.i(iIntValue, iIntValue2, 192, this.b, businessLine5, iconOverlayAssetId, false, false);
                    } else {
                        i4 = i7;
                        strI = null;
                    }
                    int width2 = assetEntity.getWidth();
                    Integer numValueOf5 = Integer.valueOf(width2);
                    if (width2 <= 0) {
                        numValueOf5 = null;
                    }
                    float fIntValue = numValueOf5 != null ? numValueOf5.intValue() : 28.0f;
                    int height2 = assetEntity.getHeight();
                    Integer numValueOf6 = Integer.valueOf(height2);
                    if (height2 <= 0) {
                        numValueOf6 = null;
                    }
                    float fIntValue2 = numValueOf6 != null ? numValueOf6.intValue() : 28.0f;
                    int top = muteIconEntity.getMargin().getTop();
                    Integer numValueOf7 = Integer.valueOf(top);
                    if (top < 0) {
                        numValueOf7 = null;
                    }
                    float fIntValue3 = numValueOf7 != null ? numValueOf7.intValue() : 10.0f;
                    int end = muteIconEntity.getMargin().getEnd();
                    Integer numValueOf8 = Integer.valueOf(end);
                    if (end < 0) {
                        numValueOf8 = null;
                    }
                    float fIntValue4 = numValueOf8 != null ? numValueOf8.intValue() : 10.0f;
                    int bottom = muteIconEntity.getMargin().getBottom();
                    Integer numValueOf9 = Integer.valueOf(bottom);
                    if (bottom < 0) {
                        numValueOf9 = null;
                    }
                    rVar = new r(strI, fIntValue, fIntValue2, fIntValue3, fIntValue4, numValueOf9 != null ? numValueOf9.intValue() : 10.0f, muteIconEntity.getMuteIconType() == MuteIconType.ICON_V2, muteIconEntity.getIconPosition() == IconPosition.POSITION_BOTTOM_RIGHT);
                } else {
                    i4 = i7;
                    rVar = null;
                }
                MediaInfoOverlayEntity mediaInfoOverlay = videoCard.getMediaInfoOverlay();
                TitleRenderType titleRenderType = mediaInfoOverlay != null ? mediaInfoOverlay.getTitleRenderType() : null;
                TitleRenderType titleRenderType2 = TitleRenderType.TITLE_RENDER_TYPE_BOTTOM;
                if (titleRenderType == titleRenderType2) {
                    mediaInfoOverlay = null;
                }
                if (mediaInfoOverlay != null) {
                    Map<Integer, GradientStyle> mapOfGradientStyle = videoCard.getMapOfGradientStyle();
                    pVar = (mapOfGradientStyle == null || (gradientStyle2 = mapOfGradientStyle.get(Integer.valueOf(GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a))) == null) ? null : new in.swiggy.android.widget.discovery.card.compose.kit.p(gradientStyle2.getHeight(), gradientStyle2.getAngle(), gradientStyle2.getColors());
                } else {
                    pVar = null;
                }
                MediaInfoOverlayEntity mediaInfoOverlay2 = videoCard.getMediaInfoOverlay();
                if ((mediaInfoOverlay2 != null ? mediaInfoOverlay2.getTitleRenderType() : null) == titleRenderType2) {
                    mediaInfoOverlay2 = null;
                }
                if (mediaInfoOverlay2 != null) {
                    Map<Integer, GradientStyle> mapOfGradientStyle2 = videoCard.getMapOfGradientStyle();
                    pVar2 = (mapOfGradientStyle2 == null || (gradientStyle = mapOfGradientStyle2.get(Integer.valueOf(GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a))) == null) ? null : new in.swiggy.android.widget.discovery.card.compose.kit.p(gradientStyle.getHeight(), gradientStyle.getAngle(), gradientStyle.getColors());
                } else {
                    pVar2 = null;
                }
                MediaInfoOverlayEntity mediaInfoOverlay3 = videoCard.getMediaInfoOverlay();
                if (mediaInfoOverlay3 != null) {
                    TextInfoV2 title = mediaInfoOverlay3.getTitle();
                    String title2 = title != null ? title.getTitle() : null;
                    String str11 = title2 == null ? str : title2;
                    TextInfoV2 subtitle = mediaInfoOverlay3.getSubtitle();
                    String title3 = subtitle != null ? subtitle.getTitle() : null;
                    String str12 = title3 == null ? str : title3;
                    boolean z3 = mediaInfoOverlay3.getTitleRenderType() == titleRenderType2;
                    in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle gradient = mediaInfoOverlay3.getGradient();
                    if (gradient == null) {
                        pVar3 = null;
                    } else {
                        if (gradient.getColours().isEmpty()) {
                            gradient = null;
                        }
                        if (gradient != null) {
                            pVar3 = new in.swiggy.android.widget.discovery.card.compose.kit.p(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gradient.getAngle(), gradient.getColours());
                        } else {
                            pVar3 = null;
                        }
                    }
                    CountdownTimerEntity countdown = mediaInfoOverlay3.getCountdown();
                    if (countdown != null) {
                        long startTime = countdown.getStartTime();
                        float itemSpacing3 = countdown.getItemSpacing();
                        CountDownTimerStyleEntity countdownBoxStyle = countdown.getCountdownBoxStyle();
                        String title4 = (countdownBoxStyle == null || (day = countdownBoxStyle.getDay()) == null || (subtext4 = day.getSubtext()) == null) ? null : subtext4.getTitle();
                        if (title4 == null) {
                            title4 = str;
                        }
                        if (StringsKt.T(title4)) {
                            title4 = "DAYS";
                        }
                        String str13 = title4;
                        CountDownTimerStyleEntity countdownBoxStyle2 = countdown.getCountdownBoxStyle();
                        String title5 = (countdownBoxStyle2 == null || (hour = countdownBoxStyle2.getHour()) == null || (subtext3 = hour.getSubtext()) == null) ? null : subtext3.getTitle();
                        if (title5 == null) {
                            title5 = str;
                        }
                        if (StringsKt.T(title5)) {
                            title5 = "HRS";
                        }
                        String str14 = title5;
                        CountDownTimerStyleEntity countdownBoxStyle3 = countdown.getCountdownBoxStyle();
                        String title6 = (countdownBoxStyle3 == null || (minute = countdownBoxStyle3.getMinute()) == null || (subtext2 = minute.getSubtext()) == null) ? null : subtext2.getTitle();
                        if (title6 == null) {
                            title6 = str;
                        }
                        if (StringsKt.T(title6)) {
                            title6 = "MIN";
                        }
                        String str15 = title6;
                        CountDownTimerStyleEntity countdownBoxStyle4 = countdown.getCountdownBoxStyle();
                        String title7 = (countdownBoxStyle4 == null || (second = countdownBoxStyle4.getSecond()) == null || (subtext = second.getSubtext()) == null) ? null : subtext.getTitle();
                        if (title7 == null) {
                            title7 = str;
                        }
                        if (StringsKt.T(title7)) {
                            title7 = "SEC";
                        }
                        nVar = new n(itemSpacing3, startTime, str13, str14, str15, title7);
                    } else {
                        nVar = null;
                    }
                    qVar = new in.swiggy.android.widget.discovery.card.compose.kit.q(str11, str12, z3, pVar3, nVar);
                } else {
                    qVar = null;
                }
                BottomOverlay bottomOverlay = videoCard.getBottomOverlay();
                if (bottomOverlay == null) {
                    oVar = null;
                } else {
                    String title8 = bottomOverlay.getTitle();
                    if (title8 == null) {
                        title8 = str;
                    }
                    if (StringsKt.T(title8)) {
                        bottomOverlay = null;
                    } else {
                        String text = bottomOverlay.getCta().getText();
                        if (text == null) {
                            text = str;
                        }
                        if (StringsKt.T(text)) {
                            bottomOverlay = null;
                        } else {
                            String link3 = bottomOverlay.getCta().getLink();
                            if (link3 == null) {
                                link3 = str;
                            }
                            if (StringsKt.T(link3)) {
                                bottomOverlay = null;
                            }
                        }
                    }
                    if (bottomOverlay != null) {
                        String title9 = bottomOverlay.getTitle();
                        String str16 = title9 == null ? str : title9;
                        String subtitle2 = bottomOverlay.getSubtitle();
                        String str17 = subtitle2 == null ? str : subtitle2;
                        String text2 = bottomOverlay.getCta().getText();
                        if (text2 == null) {
                            text2 = str;
                        }
                        String upperCase = text2.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        String link4 = bottomOverlay.getCta().getLink();
                        oVar = new o(str16, str17, upperCase, bottomOverlay.getThemeType() == ThemeType.THEME_TYPE_DARK, link4 == null ? str : link4);
                    } else {
                        oVar = null;
                    }
                }
                arrayList3.add(new s(id3, str9, strM, strS, str10, strO, playbackTime, mute, showVideoMuteButton, rVar, pVar, pVar2, qVar, oVar));
                i7 = i4;
                bVar2 = bVar;
                i6 = i13;
                arrayList2 = arrayList4;
                it4 = it4;
                str4 = str;
                hVar2 = hVar;
            }
            h hVar4 = hVar2;
            ArrayList arrayList5 = arrayList2;
            String str18 = str4;
            in.swiggy.android.commons.utils.contextservice.b bVar3 = bVar2;
            int i14 = i6;
            int i15 = i7;
            if (arrayList3.isEmpty()) {
                f fVar2 = (f) CollectionsKt.firstOrNull(collectionDiscoveryCard.getRestaurantList());
                String strB2 = fVar2 != null ? fVar2.b() : null;
                i7 = i15;
                i2 = i14;
                listC = z.c(new s("v1689156739/curation_stories/placeHolder2", strB2 == null ? str18 : strB2, in.swiggy.android.commons.utils.contextservice.c.m(cVar, i15, i14, "v1689156739/curation_stories/placeHolder2.mp4/ik-thumbnail.jpg", p0.e(new Pair("bannerId", "v1689156739/curation_stories/placeHolder2"))), g.s("du_1/v1689156739/curation_stories/placeHolder2", this.f70358a, i7, i2, false, businessLine3, false, 64), "", "", 1, true, false, null, null, null, null, null));
            } else {
                i7 = i15;
                i2 = i14;
                listC = arrayList3;
            }
            List list = listC;
            float value5 = collectionDiscoveryCard.getThumbnail().getImageStyle().getWidth().getValue();
            if (value5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                value5 = 0.0f;
            }
            float value6 = collectionDiscoveryCard.getThumbnail().getImageStyle().getHeight().getValue();
            if (value6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                value6 = 0.0f;
            }
            String imageId = collectionDiscoveryCard.getThumbnail().getImageId();
            String str19 = !StringsKt.T(imageId) ? imageId : null;
            if (str19 != null) {
                in.swiggy.android.commons.utils.contextservice.c cVar2 = this.b;
                strF = in.swiggy.android.commons.utils.contextservice.c.f(cVar2, com.google.android.play.core.appupdate.b.Q(value6, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a), com.google.android.play.core.appupdate.b.Q(value5, bVar3.f31949a), str19, null, p0.e(new Pair("collectionId", collectionDiscoveryCard.getCollectionId())), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            } else {
                strF = null;
            }
            boolean zK = StringsKt.K(str3, "ux4-home-page", true);
            String str20 = collectionDiscoveryCard.getCollectionId() + "-" + ((s) CollectionsKt.U(list)).f70471a + "-" + i8;
            String collectionId = collectionDiscoveryCard.getCollectionId();
            String title10 = collectionDiscoveryCard.getThumbnail().getTitle();
            float f3 = zK ? 20.0f : 12.0f;
            TextStyleV2 textStyleV2 = zK ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            CornerRadius cardCornerRadius2 = gridCollectionDiscoveryCardSection2.getCardCornerRadius();
            in.swiggy.android.widget.discovery.card.compose.kit.m mVar3 = new in.swiggy.android.widget.discovery.card.compose.kit.m(cardCornerRadius2.getTopLeft(), cardCornerRadius2.getTopRight(), cardCornerRadius2.getBottomLeft(), cardCornerRadius2.getBottomRight());
            List listJ = a0.j(collectionDiscoveryCard.getThumbnail().getTitle(), collectionDiscoveryCard.getThumbnail().getSubtitle());
            ?? arrayList6 = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList6.add(obj);
                }
            }
            if (arrayList6.isEmpty()) {
                arrayList6 = z.c("Discovery video " + i12);
            }
            arrayList.add(new l(str20, collectionId, list, strF, value5, value6, title10, f3, textStyleV2, mVar3, CollectionsKt.b0((Iterable) arrayList6, ", ", null, null, null, 62), !arrayList5.isEmpty()));
            i8 = i12;
            bVar2 = bVar3;
            i6 = i2;
            businessLine = businessLine3;
            it = it2;
            gridEntity = gridEntity3;
            hVar2 = hVar4;
        }
    }
}
