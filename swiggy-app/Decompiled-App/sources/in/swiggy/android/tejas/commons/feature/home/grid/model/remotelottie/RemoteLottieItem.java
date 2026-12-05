package in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.multicreative.LottieBehaviour;
import in.swiggy.android.tejas.commons.feature.home.transformers.staggeredgrid.StaggeredMediaLayoutItem;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.SLAText;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001d¢\u0006\u0004\b)\u0010*J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0006HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010Z\u001a\u00020\u000fHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010 HÆ\u0003J\u0017\u0010d\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010&HÆ\u0003J\u000f\u0010f\u001a\b\u0012\u0004\u0012\u00020(0\u001dHÆ\u0003J\u0085\u0002\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001dHÆ\u0001J\u0013\u0010h\u001a\u00020\u000f2\b\u0010i\u001a\u0004\u0018\u00010jHÖ\u0003J\t\u0010k\u001a\u00020#HÖ\u0001J\t\u0010l\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010,\"\u0004\b5\u00106R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u00109R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u001f\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001d¢\u0006\b\n\u0000\u001a\u0004\bN\u0010GR\u001a\u0010O\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u00109\"\u0004\bQ\u0010R¨\u0006m"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieItem;", "Lin/swiggy/android/tejas/commons/feature/home/transformers/staggeredgrid/StaggeredMediaLayoutItem;", "id", "", "lottieUrl", "remoteLottieProperties", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieProperties;", "ctaAction", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "entityType", "slaDetails", "Lin/swiggy/android/tejas/commons/listing/grid/model/SLAText;", "isFrequencyCappingEnabled", "", "thumbnail", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "fallbackImage", "thirdPartyAdsTracker", "Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "lottieBehaviour", "Lin/swiggy/android/tejas/commons/feature/home/model/multicreative/LottieBehaviour;", "clusterThemeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;", "dynamicInfoV2", "", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicInfoV2;", "overlay", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "mapOfGradientStyle", "", "", "Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "bottomOverlay", "Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "riveEventActions", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/remoterive/RiveEventAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieProperties;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/SLAText;ZLjava/lang/String;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;Lin/swiggy/android/tejas/commons/feature/home/model/multicreative/LottieBehaviour;Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;Ljava/util/Map;Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLottieUrl", "getRemoteLottieProperties", "()Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieProperties;", "getCtaAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getEntityType", "setEntityType", "(Ljava/lang/String;)V", "getSlaDetails", "()Lin/swiggy/android/tejas/commons/listing/grid/model/SLAText;", "()Z", "getThumbnail", "getAccessibility", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getFallbackImage", "getThirdPartyAdsTracker", "()Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "getLottieBehaviour", "()Lin/swiggy/android/tejas/commons/feature/home/model/multicreative/LottieBehaviour;", "getClusterThemeType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;", "getDynamicInfoV2", "()Ljava/util/List;", "getOverlay", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "getMapOfGradientStyle", "()Ljava/util/Map;", "getBottomOverlay", "()Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "getRiveEventActions", "shouldShowThumbnail", "getShouldShowThumbnail", "setShouldShowThumbnail", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RemoteLottieItem extends StaggeredMediaLayoutItem {
    private final AccessibilityData accessibility;
    private final AnalyticsData analytics;
    private final BottomOverlay bottomOverlay;
    private final ClusterThemeType clusterThemeType;
    private final CTA ctaAction;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;
    private String entityType;
    private final String fallbackImage;
    private final FrequencyCapping frequencyCapping;

    @NotNull
    private final String id;
    private final boolean isFrequencyCappingEnabled;
    private final LottieBehaviour lottieBehaviour;

    @NotNull
    private final String lottieUrl;
    private final Map<Integer, GradientStyle> mapOfGradientStyle;
    private final MediaInfoOverlayEntity overlay;

    @NotNull
    private final RemoteLottieProperties remoteLottieProperties;

    @NotNull
    private final List<RiveEventAction> riveEventActions;
    private boolean shouldShowThumbnail;
    private final SLAText slaDetails;
    private final ThirdPartyAdsTracker thirdPartyAdsTracker;
    private final String thumbnail;

    public RemoteLottieItem(String str, String str2, RemoteLottieProperties remoteLottieProperties, CTA cta, AnalyticsData analyticsData, String str3, SLAText sLAText, boolean z, String str4, AccessibilityData accessibilityData, FrequencyCapping frequencyCapping, String str5, ThirdPartyAdsTracker thirdPartyAdsTracker, LottieBehaviour lottieBehaviour, ClusterThemeType clusterThemeType, List list, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map map, BottomOverlay bottomOverlay, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, remoteLottieProperties, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : analyticsData, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : sLAText, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? null : accessibilityData, (i2 & 1024) != 0 ? null : frequencyCapping, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str5, (i2 & 4096) != 0 ? null : thirdPartyAdsTracker, (i2 & 8192) != 0 ? null : lottieBehaviour, (i2 & 16384) != 0 ? ClusterThemeType.THEME_TYPE_INVALID : clusterThemeType, (32768 & i2) != 0 ? EmptyList.f87280a : list, (65536 & i2) != 0 ? null : mediaInfoOverlayEntity, (131072 & i2) != 0 ? null : map, (262144 & i2) != 0 ? null : bottomOverlay, (i2 & 524288) != 0 ? EmptyList.f87280a : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteLottieItem copy$default(RemoteLottieItem remoteLottieItem, String str, String str2, RemoteLottieProperties remoteLottieProperties, CTA cta, AnalyticsData analyticsData, String str3, SLAText sLAText, boolean z, String str4, AccessibilityData accessibilityData, FrequencyCapping frequencyCapping, String str5, ThirdPartyAdsTracker thirdPartyAdsTracker, LottieBehaviour lottieBehaviour, ClusterThemeType clusterThemeType, List list, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map map, BottomOverlay bottomOverlay, List list2, int i2, Object obj) {
        List list3;
        BottomOverlay bottomOverlay2;
        String str6 = (i2 & 1) != 0 ? remoteLottieItem.id : str;
        String str7 = (i2 & 2) != 0 ? remoteLottieItem.lottieUrl : str2;
        RemoteLottieProperties remoteLottieProperties2 = (i2 & 4) != 0 ? remoteLottieItem.remoteLottieProperties : remoteLottieProperties;
        CTA cta2 = (i2 & 8) != 0 ? remoteLottieItem.ctaAction : cta;
        AnalyticsData analyticsData2 = (i2 & 16) != 0 ? remoteLottieItem.analytics : analyticsData;
        String str8 = (i2 & 32) != 0 ? remoteLottieItem.entityType : str3;
        SLAText sLAText2 = (i2 & 64) != 0 ? remoteLottieItem.slaDetails : sLAText;
        boolean z2 = (i2 & 128) != 0 ? remoteLottieItem.isFrequencyCappingEnabled : z;
        String str9 = (i2 & 256) != 0 ? remoteLottieItem.thumbnail : str4;
        AccessibilityData accessibilityData2 = (i2 & 512) != 0 ? remoteLottieItem.accessibility : accessibilityData;
        FrequencyCapping frequencyCapping2 = (i2 & 1024) != 0 ? remoteLottieItem.frequencyCapping : frequencyCapping;
        String str10 = (i2 & Barcode.FORMAT_PDF417) != 0 ? remoteLottieItem.fallbackImage : str5;
        ThirdPartyAdsTracker thirdPartyAdsTracker2 = (i2 & 4096) != 0 ? remoteLottieItem.thirdPartyAdsTracker : thirdPartyAdsTracker;
        LottieBehaviour lottieBehaviour2 = (i2 & 8192) != 0 ? remoteLottieItem.lottieBehaviour : lottieBehaviour;
        String str11 = str6;
        ClusterThemeType clusterThemeType2 = (i2 & 16384) != 0 ? remoteLottieItem.clusterThemeType : clusterThemeType;
        List list4 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? remoteLottieItem.dynamicInfoV2 : list;
        MediaInfoOverlayEntity mediaInfoOverlayEntity2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? remoteLottieItem.overlay : mediaInfoOverlayEntity;
        Map map2 = (i2 & 131072) != 0 ? remoteLottieItem.mapOfGradientStyle : map;
        BottomOverlay bottomOverlay3 = (i2 & 262144) != 0 ? remoteLottieItem.bottomOverlay : bottomOverlay;
        if ((i2 & 524288) != 0) {
            bottomOverlay2 = bottomOverlay3;
            list3 = remoteLottieItem.riveEventActions;
        } else {
            list3 = list2;
            bottomOverlay2 = bottomOverlay3;
        }
        return remoteLottieItem.copy(str11, str7, remoteLottieProperties2, cta2, analyticsData2, str8, sLAText2, z2, str9, accessibilityData2, frequencyCapping2, str10, thirdPartyAdsTracker2, lottieBehaviour2, clusterThemeType2, list4, mediaInfoOverlayEntity2, map2, bottomOverlay2, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFallbackImage() {
        return this.fallbackImage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ThirdPartyAdsTracker getThirdPartyAdsTracker() {
        return this.thirdPartyAdsTracker;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LottieBehaviour getLottieBehaviour() {
        return this.lottieBehaviour;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ClusterThemeType getClusterThemeType() {
        return this.clusterThemeType;
    }

    @NotNull
    public final List<DynamicInfoV2> component16() {
        return this.dynamicInfoV2;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final MediaInfoOverlayEntity getOverlay() {
        return this.overlay;
    }

    public final Map<Integer, GradientStyle> component18() {
        return this.mapOfGradientStyle;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final BottomOverlay getBottomOverlay() {
        return this.bottomOverlay;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final List<RiveEventAction> component20() {
        return this.riveEventActions;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RemoteLottieProperties getRemoteLottieProperties() {
        return this.remoteLottieProperties;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCtaAction() {
        return this.ctaAction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SLAText getSlaDetails() {
        return this.slaDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    public final RemoteLottieItem copy(@NotNull String id, @NotNull String lottieUrl, @NotNull RemoteLottieProperties remoteLottieProperties, CTA ctaAction, AnalyticsData analytics, String entityType, SLAText slaDetails, boolean isFrequencyCappingEnabled, String thumbnail, AccessibilityData accessibility, FrequencyCapping frequencyCapping, String fallbackImage, ThirdPartyAdsTracker thirdPartyAdsTracker, LottieBehaviour lottieBehaviour, ClusterThemeType clusterThemeType, @NotNull List<DynamicInfoV2> dynamicInfoV2, MediaInfoOverlayEntity overlay, Map<Integer, GradientStyle> mapOfGradientStyle, BottomOverlay bottomOverlay, @NotNull List<RiveEventAction> riveEventActions) {
        id.getClass();
        lottieUrl.getClass();
        remoteLottieProperties.getClass();
        dynamicInfoV2.getClass();
        riveEventActions.getClass();
        return new RemoteLottieItem(id, lottieUrl, remoteLottieProperties, ctaAction, analytics, entityType, slaDetails, isFrequencyCappingEnabled, thumbnail, accessibility, frequencyCapping, fallbackImage, thirdPartyAdsTracker, lottieBehaviour, clusterThemeType, dynamicInfoV2, overlay, mapOfGradientStyle, bottomOverlay, riveEventActions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteLottieItem)) {
            return false;
        }
        RemoteLottieItem remoteLottieItem = (RemoteLottieItem) other;
        return Intrinsics.e(this.id, remoteLottieItem.id) && Intrinsics.e(this.lottieUrl, remoteLottieItem.lottieUrl) && Intrinsics.e(this.remoteLottieProperties, remoteLottieItem.remoteLottieProperties) && Intrinsics.e(this.ctaAction, remoteLottieItem.ctaAction) && Intrinsics.e(this.analytics, remoteLottieItem.analytics) && Intrinsics.e(this.entityType, remoteLottieItem.entityType) && Intrinsics.e(this.slaDetails, remoteLottieItem.slaDetails) && this.isFrequencyCappingEnabled == remoteLottieItem.isFrequencyCappingEnabled && Intrinsics.e(this.thumbnail, remoteLottieItem.thumbnail) && Intrinsics.e(this.accessibility, remoteLottieItem.accessibility) && Intrinsics.e(this.frequencyCapping, remoteLottieItem.frequencyCapping) && Intrinsics.e(this.fallbackImage, remoteLottieItem.fallbackImage) && Intrinsics.e(this.thirdPartyAdsTracker, remoteLottieItem.thirdPartyAdsTracker) && this.lottieBehaviour == remoteLottieItem.lottieBehaviour && this.clusterThemeType == remoteLottieItem.clusterThemeType && Intrinsics.e(this.dynamicInfoV2, remoteLottieItem.dynamicInfoV2) && Intrinsics.e(this.overlay, remoteLottieItem.overlay) && Intrinsics.e(this.mapOfGradientStyle, remoteLottieItem.mapOfGradientStyle) && Intrinsics.e(this.bottomOverlay, remoteLottieItem.bottomOverlay) && Intrinsics.e(this.riveEventActions, remoteLottieItem.riveEventActions);
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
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

    public final CTA getCtaAction() {
        return this.ctaAction;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamicInfoV2() {
        return this.dynamicInfoV2;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final String getFallbackImage() {
        return this.fallbackImage;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final LottieBehaviour getLottieBehaviour() {
        return this.lottieBehaviour;
    }

    @NotNull
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final Map<Integer, GradientStyle> getMapOfGradientStyle() {
        return this.mapOfGradientStyle;
    }

    public final MediaInfoOverlayEntity getOverlay() {
        return this.overlay;
    }

    @NotNull
    public final RemoteLottieProperties getRemoteLottieProperties() {
        return this.remoteLottieProperties;
    }

    @NotNull
    public final List<RiveEventAction> getRiveEventActions() {
        return this.riveEventActions;
    }

    public final boolean getShouldShowThumbnail() {
        return this.shouldShowThumbnail;
    }

    public final SLAText getSlaDetails() {
        return this.slaDetails;
    }

    public final ThirdPartyAdsTracker getThirdPartyAdsTracker() {
        return this.thirdPartyAdsTracker;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        int iHashCode = (this.remoteLottieProperties.hashCode() + w.b(this.id.hashCode() * 31, 31, this.lottieUrl)) * 31;
        CTA cta = this.ctaAction;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode3 = (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.entityType;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        SLAText sLAText = this.slaDetails;
        int iC = w.c((iHashCode4 + (sLAText == null ? 0 : sLAText.hashCode())) * 31, 31, this.isFrequencyCappingEnabled);
        String str2 = this.thumbnail;
        int iHashCode5 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode6 = (iHashCode5 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode7 = (iHashCode6 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        String str3 = this.fallbackImage;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        int iHashCode9 = (iHashCode8 + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31;
        LottieBehaviour lottieBehaviour = this.lottieBehaviour;
        int iHashCode10 = (iHashCode9 + (lottieBehaviour == null ? 0 : lottieBehaviour.hashCode())) * 31;
        ClusterThemeType clusterThemeType = this.clusterThemeType;
        int iD = l.d((iHashCode10 + (clusterThemeType == null ? 0 : clusterThemeType.hashCode())) * 31, 31, this.dynamicInfoV2);
        MediaInfoOverlayEntity mediaInfoOverlayEntity = this.overlay;
        int iHashCode11 = (iD + (mediaInfoOverlayEntity == null ? 0 : mediaInfoOverlayEntity.hashCode())) * 31;
        Map<Integer, GradientStyle> map = this.mapOfGradientStyle;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        BottomOverlay bottomOverlay = this.bottomOverlay;
        return this.riveEventActions.hashCode() + ((iHashCode12 + (bottomOverlay != null ? bottomOverlay.hashCode() : 0)) * 31);
    }

    public final boolean isFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    public final void setEntityType(String str) {
        this.entityType = str;
    }

    public final void setShouldShowThumbnail(boolean z) {
        this.shouldShowThumbnail = z;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.lottieUrl;
        RemoteLottieProperties remoteLottieProperties = this.remoteLottieProperties;
        CTA cta = this.ctaAction;
        AnalyticsData analyticsData = this.analytics;
        String str3 = this.entityType;
        SLAText sLAText = this.slaDetails;
        boolean z = this.isFrequencyCappingEnabled;
        String str4 = this.thumbnail;
        AccessibilityData accessibilityData = this.accessibility;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        String str5 = this.fallbackImage;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        LottieBehaviour lottieBehaviour = this.lottieBehaviour;
        ClusterThemeType clusterThemeType = this.clusterThemeType;
        List<DynamicInfoV2> list = this.dynamicInfoV2;
        MediaInfoOverlayEntity mediaInfoOverlayEntity = this.overlay;
        Map<Integer, GradientStyle> map = this.mapOfGradientStyle;
        BottomOverlay bottomOverlay = this.bottomOverlay;
        List<RiveEventAction> list2 = this.riveEventActions;
        StringBuilder sbW = w.w("RemoteLottieItem(id=", str, ", lottieUrl=", str2, ", remoteLottieProperties=");
        sbW.append(remoteLottieProperties);
        sbW.append(", ctaAction=");
        sbW.append(cta);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", entityType=");
        sbW.append(str3);
        sbW.append(", slaDetails=");
        sbW.append(sLAText);
        sbW.append(", isFrequencyCappingEnabled=");
        sbW.append(z);
        sbW.append(", thumbnail=");
        sbW.append(str4);
        sbW.append(", accessibility=");
        sbW.append(accessibilityData);
        sbW.append(", frequencyCapping=");
        sbW.append(frequencyCapping);
        sbW.append(", fallbackImage=");
        sbW.append(str5);
        sbW.append(", thirdPartyAdsTracker=");
        sbW.append(thirdPartyAdsTracker);
        sbW.append(", lottieBehaviour=");
        sbW.append(lottieBehaviour);
        sbW.append(", clusterThemeType=");
        sbW.append(clusterThemeType);
        sbW.append(", dynamicInfoV2=");
        sbW.append(list);
        sbW.append(", overlay=");
        sbW.append(mediaInfoOverlayEntity);
        sbW.append(", mapOfGradientStyle=");
        sbW.append(map);
        sbW.append(", bottomOverlay=");
        sbW.append(bottomOverlay);
        sbW.append(", riveEventActions=");
        sbW.append(list2);
        sbW.append(")");
        return sbW.toString();
    }

    public RemoteLottieItem(@NotNull String str, @NotNull String str2, @NotNull RemoteLottieProperties remoteLottieProperties, CTA cta, AnalyticsData analyticsData, String str3, SLAText sLAText, boolean z, String str4, AccessibilityData accessibilityData, FrequencyCapping frequencyCapping, String str5, ThirdPartyAdsTracker thirdPartyAdsTracker, LottieBehaviour lottieBehaviour, ClusterThemeType clusterThemeType, @NotNull List<DynamicInfoV2> list, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map<Integer, GradientStyle> map, BottomOverlay bottomOverlay, @NotNull List<RiveEventAction> list2) {
        str.getClass();
        str2.getClass();
        remoteLottieProperties.getClass();
        list.getClass();
        list2.getClass();
        this.id = str;
        this.lottieUrl = str2;
        this.remoteLottieProperties = remoteLottieProperties;
        this.ctaAction = cta;
        this.analytics = analyticsData;
        this.entityType = str3;
        this.slaDetails = sLAText;
        this.isFrequencyCappingEnabled = z;
        this.thumbnail = str4;
        this.accessibility = accessibilityData;
        this.frequencyCapping = frequencyCapping;
        this.fallbackImage = str5;
        this.thirdPartyAdsTracker = thirdPartyAdsTracker;
        this.lottieBehaviour = lottieBehaviour;
        this.clusterThemeType = clusterThemeType;
        this.dynamicInfoV2 = list;
        this.overlay = mediaInfoOverlayEntity;
        this.mapOfGradientStyle = map;
        this.bottomOverlay = bottomOverlay;
        this.riveEventActions = list2;
    }
}
