package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.transformers.staggeredgrid.StaggeredMediaLayoutItem;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u0006\u0010Q\u001a\u00020\tJ\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0006HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\tHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010\\\u001a\u00020\tHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010`\u001a\u00020\u0019HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u0017\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010!HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010)HÆ\u0003J\u009d\u0002\u0010i\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)HÆ\u0001J\u0013\u0010j\u001a\u00020\t2\b\u0010k\u001a\u0004\u0018\u00010lHÖ\u0003J\t\u0010m\u001a\u00020\"HÖ\u0001J\t\u0010n\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010-R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u00103R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001f\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010-R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bO\u0010P¨\u0006o"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridImageItem;", "Lin/swiggy/android/tejas/commons/feature/home/transformers/staggeredgrid/StaggeredMediaLayoutItem;", "id", "", "imageId", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "entityType", "frequencyCappingEnabled", "", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "altText", "altCTAText", "slaDetails", "Lin/swiggy/android/tejas/commons/listing/grid/model/SlaDetails;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "isManualAds", "thirdPartyAdsTracker", "Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "textStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;", "adDataProviderType", "Lin/swiggy/android/tejas/commons/listing/grid/model/AdProviderType;", "clusterThemeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;", "overlayIcon", "Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;", "mediaInfoOverlay", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "mapOfGradientStyle", "", "", "Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "scaleTypeEntity", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ScaleTypeEntity;", "entityId", "adUnitId", "bottomOverlay", "Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/SlaDetails;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;ZLin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/AdProviderType;Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;Ljava/util/Map;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ScaleTypeEntity;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;)V", "getId", "()Ljava/lang/String;", "getImageId", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getEntityType", "getFrequencyCappingEnabled", "()Z", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAltText", "getAltCTAText", "getSlaDetails", "()Lin/swiggy/android/tejas/commons/listing/grid/model/SlaDetails;", "getFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getThirdPartyAdsTracker", "()Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "getDescription", "getTextStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;", "getAdDataProviderType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/AdProviderType;", "getClusterThemeType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;", "getOverlayIcon", "()Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;", "getMediaInfoOverlay", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "getMapOfGradientStyle", "()Ljava/util/Map;", "getScaleTypeEntity", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ScaleTypeEntity;", "getEntityId", "getAdUnitId", "getBottomOverlay", "()Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "isValidGoogleAd", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridImageItem extends StaggeredMediaLayoutItem {

    @NotNull
    private final CTA action;

    @NotNull
    private final AdProviderType adDataProviderType;
    private final String adUnitId;
    private final String altCTAText;
    private final String altText;
    private final AnalyticsData analytics;
    private final BottomOverlay bottomOverlay;
    private final ClusterThemeType clusterThemeType;
    private final String description;
    private final String entityId;
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final boolean frequencyCappingEnabled;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;
    private final boolean isManualAds;
    private final Map<Integer, GradientStyle> mapOfGradientStyle;
    private final MediaInfoOverlayEntity mediaInfoOverlay;
    private final OverlayIcon overlayIcon;
    private final ScaleTypeEntity scaleTypeEntity;
    private final SlaDetails slaDetails;
    private final TextStyle textStyle;
    private final ThirdPartyAdsTracker thirdPartyAdsTracker;

    public /* synthetic */ GridImageItem(String str, String str2, CTA cta, String str3, boolean z, AnalyticsData analyticsData, String str4, String str5, SlaDetails slaDetails, FrequencyCapping frequencyCapping, boolean z2, ThirdPartyAdsTracker thirdPartyAdsTracker, String str6, TextStyle textStyle, AdProviderType adProviderType, ClusterThemeType clusterThemeType, OverlayIcon overlayIcon, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map map, ScaleTypeEntity scaleTypeEntity, String str7, String str8, BottomOverlay bottomOverlay, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, cta, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? false : z, analyticsData, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : slaDetails, (i2 & 512) != 0 ? null : frequencyCapping, (i2 & 1024) != 0 ? false : z2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : thirdPartyAdsTracker, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? null : textStyle, (i2 & 16384) != 0 ? AdProviderType.None : adProviderType, (32768 & i2) != 0 ? ClusterThemeType.THEME_TYPE_INVALID : clusterThemeType, (65536 & i2) != 0 ? null : overlayIcon, (131072 & i2) != 0 ? null : mediaInfoOverlayEntity, (262144 & i2) != 0 ? null : map, (524288 & i2) != 0 ? ScaleTypeEntity.SCALE_TYPE_CENTER_CROP : scaleTypeEntity, (1048576 & i2) != 0 ? null : str7, (2097152 & i2) != 0 ? null : str8, (i2 & 4194304) != 0 ? null : bottomOverlay);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridImageItem copy$default(GridImageItem gridImageItem, String str, String str2, CTA cta, String str3, boolean z, AnalyticsData analyticsData, String str4, String str5, SlaDetails slaDetails, FrequencyCapping frequencyCapping, boolean z2, ThirdPartyAdsTracker thirdPartyAdsTracker, String str6, TextStyle textStyle, AdProviderType adProviderType, ClusterThemeType clusterThemeType, OverlayIcon overlayIcon, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map map, ScaleTypeEntity scaleTypeEntity, String str7, String str8, BottomOverlay bottomOverlay, int i2, Object obj) {
        BottomOverlay bottomOverlay2;
        String str9;
        String str10 = (i2 & 1) != 0 ? gridImageItem.id : str;
        String str11 = (i2 & 2) != 0 ? gridImageItem.imageId : str2;
        CTA cta2 = (i2 & 4) != 0 ? gridImageItem.action : cta;
        String str12 = (i2 & 8) != 0 ? gridImageItem.entityType : str3;
        boolean z3 = (i2 & 16) != 0 ? gridImageItem.frequencyCappingEnabled : z;
        AnalyticsData analyticsData2 = (i2 & 32) != 0 ? gridImageItem.analytics : analyticsData;
        String str13 = (i2 & 64) != 0 ? gridImageItem.altText : str4;
        String str14 = (i2 & 128) != 0 ? gridImageItem.altCTAText : str5;
        SlaDetails slaDetails2 = (i2 & 256) != 0 ? gridImageItem.slaDetails : slaDetails;
        FrequencyCapping frequencyCapping2 = (i2 & 512) != 0 ? gridImageItem.frequencyCapping : frequencyCapping;
        boolean z4 = (i2 & 1024) != 0 ? gridImageItem.isManualAds : z2;
        ThirdPartyAdsTracker thirdPartyAdsTracker2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? gridImageItem.thirdPartyAdsTracker : thirdPartyAdsTracker;
        String str15 = (i2 & 4096) != 0 ? gridImageItem.description : str6;
        TextStyle textStyle2 = (i2 & 8192) != 0 ? gridImageItem.textStyle : textStyle;
        String str16 = str10;
        AdProviderType adProviderType2 = (i2 & 16384) != 0 ? gridImageItem.adDataProviderType : adProviderType;
        ClusterThemeType clusterThemeType2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? gridImageItem.clusterThemeType : clusterThemeType;
        OverlayIcon overlayIcon2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? gridImageItem.overlayIcon : overlayIcon;
        MediaInfoOverlayEntity mediaInfoOverlayEntity2 = (i2 & 131072) != 0 ? gridImageItem.mediaInfoOverlay : mediaInfoOverlayEntity;
        Map map2 = (i2 & 262144) != 0 ? gridImageItem.mapOfGradientStyle : map;
        ScaleTypeEntity scaleTypeEntity2 = (i2 & 524288) != 0 ? gridImageItem.scaleTypeEntity : scaleTypeEntity;
        String str17 = (i2 & 1048576) != 0 ? gridImageItem.entityId : str7;
        String str18 = (i2 & 2097152) != 0 ? gridImageItem.adUnitId : str8;
        if ((i2 & 4194304) != 0) {
            str9 = str18;
            bottomOverlay2 = gridImageItem.bottomOverlay;
        } else {
            bottomOverlay2 = bottomOverlay;
            str9 = str18;
        }
        return gridImageItem.copy(str16, str11, cta2, str12, z3, analyticsData2, str13, str14, slaDetails2, frequencyCapping2, z4, thirdPartyAdsTracker2, str15, textStyle2, adProviderType2, clusterThemeType2, overlayIcon2, mediaInfoOverlayEntity2, map2, scaleTypeEntity2, str17, str9, bottomOverlay2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsManualAds() {
        return this.isManualAds;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ThirdPartyAdsTracker getThirdPartyAdsTracker() {
        return this.thirdPartyAdsTracker;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final AdProviderType getAdDataProviderType() {
        return this.adDataProviderType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ClusterThemeType getClusterThemeType() {
        return this.clusterThemeType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final OverlayIcon getOverlayIcon() {
        return this.overlayIcon;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final MediaInfoOverlayEntity getMediaInfoOverlay() {
        return this.mediaInfoOverlay;
    }

    public final Map<Integer, GradientStyle> component19() {
        return this.mapOfGradientStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final ScaleTypeEntity getScaleTypeEntity() {
        return this.scaleTypeEntity;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final BottomOverlay getBottomOverlay() {
        return this.bottomOverlay;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFrequencyCappingEnabled() {
        return this.frequencyCappingEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAltText() {
        return this.altText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAltCTAText() {
        return this.altCTAText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SlaDetails getSlaDetails() {
        return this.slaDetails;
    }

    @NotNull
    public final GridImageItem copy(@NotNull String id, @NotNull String imageId, @NotNull CTA action, String entityType, boolean frequencyCappingEnabled, AnalyticsData analytics, String altText, String altCTAText, SlaDetails slaDetails, FrequencyCapping frequencyCapping, boolean isManualAds, ThirdPartyAdsTracker thirdPartyAdsTracker, String description, TextStyle textStyle, @NotNull AdProviderType adDataProviderType, ClusterThemeType clusterThemeType, OverlayIcon overlayIcon, MediaInfoOverlayEntity mediaInfoOverlay, Map<Integer, GradientStyle> mapOfGradientStyle, ScaleTypeEntity scaleTypeEntity, String entityId, String adUnitId, BottomOverlay bottomOverlay) {
        id.getClass();
        imageId.getClass();
        action.getClass();
        adDataProviderType.getClass();
        return new GridImageItem(id, imageId, action, entityType, frequencyCappingEnabled, analytics, altText, altCTAText, slaDetails, frequencyCapping, isManualAds, thirdPartyAdsTracker, description, textStyle, adDataProviderType, clusterThemeType, overlayIcon, mediaInfoOverlay, mapOfGradientStyle, scaleTypeEntity, entityId, adUnitId, bottomOverlay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridImageItem)) {
            return false;
        }
        GridImageItem gridImageItem = (GridImageItem) other;
        return Intrinsics.e(this.id, gridImageItem.id) && Intrinsics.e(this.imageId, gridImageItem.imageId) && Intrinsics.e(this.action, gridImageItem.action) && Intrinsics.e(this.entityType, gridImageItem.entityType) && this.frequencyCappingEnabled == gridImageItem.frequencyCappingEnabled && Intrinsics.e(this.analytics, gridImageItem.analytics) && Intrinsics.e(this.altText, gridImageItem.altText) && Intrinsics.e(this.altCTAText, gridImageItem.altCTAText) && Intrinsics.e(this.slaDetails, gridImageItem.slaDetails) && Intrinsics.e(this.frequencyCapping, gridImageItem.frequencyCapping) && this.isManualAds == gridImageItem.isManualAds && Intrinsics.e(this.thirdPartyAdsTracker, gridImageItem.thirdPartyAdsTracker) && Intrinsics.e(this.description, gridImageItem.description) && Intrinsics.e(this.textStyle, gridImageItem.textStyle) && this.adDataProviderType == gridImageItem.adDataProviderType && this.clusterThemeType == gridImageItem.clusterThemeType && Intrinsics.e(this.overlayIcon, gridImageItem.overlayIcon) && Intrinsics.e(this.mediaInfoOverlay, gridImageItem.mediaInfoOverlay) && Intrinsics.e(this.mapOfGradientStyle, gridImageItem.mapOfGradientStyle) && this.scaleTypeEntity == gridImageItem.scaleTypeEntity && Intrinsics.e(this.entityId, gridImageItem.entityId) && Intrinsics.e(this.adUnitId, gridImageItem.adUnitId) && Intrinsics.e(this.bottomOverlay, gridImageItem.bottomOverlay);
    }

    @NotNull
    public final CTA getAction() {
        return this.action;
    }

    @NotNull
    public final AdProviderType getAdDataProviderType() {
        return this.adDataProviderType;
    }

    public final String getAdUnitId() {
        return this.adUnitId;
    }

    public final String getAltCTAText() {
        return this.altCTAText;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final BottomOverlay getBottomOverlay() {
        return this.bottomOverlay;
    }

    public final ClusterThemeType getClusterThemeType() {
        return this.clusterThemeType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final boolean getFrequencyCappingEnabled() {
        return this.frequencyCappingEnabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public final Map<Integer, GradientStyle> getMapOfGradientStyle() {
        return this.mapOfGradientStyle;
    }

    public final MediaInfoOverlayEntity getMediaInfoOverlay() {
        return this.mediaInfoOverlay;
    }

    public final OverlayIcon getOverlayIcon() {
        return this.overlayIcon;
    }

    public final ScaleTypeEntity getScaleTypeEntity() {
        return this.scaleTypeEntity;
    }

    public final SlaDetails getSlaDetails() {
        return this.slaDetails;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    public final ThirdPartyAdsTracker getThirdPartyAdsTracker() {
        return this.thirdPartyAdsTracker;
    }

    public int hashCode() {
        int iHashCode = (this.action.hashCode() + w.b(this.id.hashCode() * 31, 31, this.imageId)) * 31;
        String str = this.entityType;
        int iC = w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.frequencyCappingEnabled);
        AnalyticsData analyticsData = this.analytics;
        int iHashCode2 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str2 = this.altText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.altCTAText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SlaDetails slaDetails = this.slaDetails;
        int iHashCode5 = (iHashCode4 + (slaDetails == null ? 0 : slaDetails.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iC2 = w.c((iHashCode5 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31, 31, this.isManualAds);
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        int iHashCode6 = (iC2 + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TextStyle textStyle = this.textStyle;
        int iHashCode8 = (this.adDataProviderType.hashCode() + ((iHashCode7 + (textStyle == null ? 0 : textStyle.hashCode())) * 31)) * 31;
        ClusterThemeType clusterThemeType = this.clusterThemeType;
        int iHashCode9 = (iHashCode8 + (clusterThemeType == null ? 0 : clusterThemeType.hashCode())) * 31;
        OverlayIcon overlayIcon = this.overlayIcon;
        int iHashCode10 = (iHashCode9 + (overlayIcon == null ? 0 : overlayIcon.hashCode())) * 31;
        MediaInfoOverlayEntity mediaInfoOverlayEntity = this.mediaInfoOverlay;
        int iHashCode11 = (iHashCode10 + (mediaInfoOverlayEntity == null ? 0 : mediaInfoOverlayEntity.hashCode())) * 31;
        Map<Integer, GradientStyle> map = this.mapOfGradientStyle;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        ScaleTypeEntity scaleTypeEntity = this.scaleTypeEntity;
        int iHashCode13 = (iHashCode12 + (scaleTypeEntity == null ? 0 : scaleTypeEntity.hashCode())) * 31;
        String str5 = this.entityId;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.adUnitId;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        BottomOverlay bottomOverlay = this.bottomOverlay;
        return iHashCode15 + (bottomOverlay != null ? bottomOverlay.hashCode() : 0);
    }

    public final boolean isManualAds() {
        return this.isManualAds;
    }

    public final boolean isValidGoogleAd() {
        return this.adUnitId != null && this.adDataProviderType == AdProviderType.GoogleAdMob;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.imageId;
        CTA cta = this.action;
        String str3 = this.entityType;
        boolean z = this.frequencyCappingEnabled;
        AnalyticsData analyticsData = this.analytics;
        String str4 = this.altText;
        String str5 = this.altCTAText;
        SlaDetails slaDetails = this.slaDetails;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        boolean z2 = this.isManualAds;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        String str6 = this.description;
        TextStyle textStyle = this.textStyle;
        AdProviderType adProviderType = this.adDataProviderType;
        ClusterThemeType clusterThemeType = this.clusterThemeType;
        OverlayIcon overlayIcon = this.overlayIcon;
        MediaInfoOverlayEntity mediaInfoOverlayEntity = this.mediaInfoOverlay;
        Map<Integer, GradientStyle> map = this.mapOfGradientStyle;
        ScaleTypeEntity scaleTypeEntity = this.scaleTypeEntity;
        String str7 = this.entityId;
        String str8 = this.adUnitId;
        BottomOverlay bottomOverlay = this.bottomOverlay;
        StringBuilder sbW = w.w("GridImageItem(id=", str, ", imageId=", str2, ", action=");
        sbW.append(cta);
        sbW.append(", entityType=");
        sbW.append(str3);
        sbW.append(", frequencyCappingEnabled=");
        sbW.append(z);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", altText=");
        a.z(sbW, str4, ", altCTAText=", str5, ", slaDetails=");
        sbW.append(slaDetails);
        sbW.append(", frequencyCapping=");
        sbW.append(frequencyCapping);
        sbW.append(", isManualAds=");
        sbW.append(z2);
        sbW.append(", thirdPartyAdsTracker=");
        sbW.append(thirdPartyAdsTracker);
        sbW.append(", description=");
        sbW.append(str6);
        sbW.append(", textStyle=");
        sbW.append(textStyle);
        sbW.append(", adDataProviderType=");
        sbW.append(adProviderType);
        sbW.append(", clusterThemeType=");
        sbW.append(clusterThemeType);
        sbW.append(", overlayIcon=");
        sbW.append(overlayIcon);
        sbW.append(", mediaInfoOverlay=");
        sbW.append(mediaInfoOverlayEntity);
        sbW.append(", mapOfGradientStyle=");
        sbW.append(map);
        sbW.append(", scaleTypeEntity=");
        sbW.append(scaleTypeEntity);
        sbW.append(", entityId=");
        a.z(sbW, str7, ", adUnitId=", str8, ", bottomOverlay=");
        sbW.append(bottomOverlay);
        sbW.append(")");
        return sbW.toString();
    }

    public GridImageItem(@NotNull String str, @NotNull String str2, @NotNull CTA cta, String str3, boolean z, AnalyticsData analyticsData, String str4, String str5, SlaDetails slaDetails, FrequencyCapping frequencyCapping, boolean z2, ThirdPartyAdsTracker thirdPartyAdsTracker, String str6, TextStyle textStyle, @NotNull AdProviderType adProviderType, ClusterThemeType clusterThemeType, OverlayIcon overlayIcon, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map<Integer, GradientStyle> map, ScaleTypeEntity scaleTypeEntity, String str7, String str8, BottomOverlay bottomOverlay) {
        str.getClass();
        str2.getClass();
        cta.getClass();
        adProviderType.getClass();
        this.id = str;
        this.imageId = str2;
        this.action = cta;
        this.entityType = str3;
        this.frequencyCappingEnabled = z;
        this.analytics = analyticsData;
        this.altText = str4;
        this.altCTAText = str5;
        this.slaDetails = slaDetails;
        this.frequencyCapping = frequencyCapping;
        this.isManualAds = z2;
        this.thirdPartyAdsTracker = thirdPartyAdsTracker;
        this.description = str6;
        this.textStyle = textStyle;
        this.adDataProviderType = adProviderType;
        this.clusterThemeType = clusterThemeType;
        this.overlayIcon = overlayIcon;
        this.mediaInfoOverlay = mediaInfoOverlayEntity;
        this.mapOfGradientStyle = map;
        this.scaleTypeEntity = scaleTypeEntity;
        this.entityId = str7;
        this.adUnitId = str8;
        this.bottomOverlay = bottomOverlay;
    }
}
