package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u000b¢\u0006\u0004\b,\u0010-J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010:J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010$HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010&HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\u000b\u0010n\u001a\u0004\u0018\u00010)HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010p\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u000bHÆ\u0003Jà\u0002\u0010q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010rJ\u0013\u0010s\u001a\u00020\u001a2\b\u0010t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010u\u001a\u00020vHÖ\u0001J\t\u0010w\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010;\u001a\u0004\b9\u0010:R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b<\u00107R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010/R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\b\u001c\u0010ER\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010/R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\bK\u00107R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0015\u0010'\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\bR\u0010ER\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010/R\u001b\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bV\u00107¨\u0006x"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "", "id", "", "name", "badge", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "rating", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "costForTwo", "cuisines", "", "mediaFiles", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "aspectRatio", "", "restaurantHighlightsV2", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalRestaurantHighlightsV2;", "locationInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", b.LOCALITY, "restaurantRibbon", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;", "offerInfoV3", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "promoted", "", "adTrackingId", "isFavourite", "vegClassifier", "serviceability", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Serviceability;", "restaurantTags", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "ticketInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;", "displayType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantDisplayType;", "showBottomArc", "entityTileTextContainer", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "markerCommsText", "restaurantRibbonV2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Float;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Serviceability;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantDisplayType;Ljava/lang/Boolean;Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getBadge", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "getRating", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "getCostForTwo", "getCuisines", "()Ljava/util/List;", "getMediaFiles", "getAspectRatio", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRestaurantHighlightsV2", "getLocationInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "getLocality", "getRestaurantRibbon", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;", "getOfferInfoV3", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "getPromoted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAdTrackingId", "getVegClassifier", "getServiceability", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Serviceability;", "getRestaurantTags", "getAccessibility", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getTicketInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;", "getDisplayType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantDisplayType;", "getShowBottomArc", "getEntityTileTextContainer", "()Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "getMarkerCommsText", "getRestaurantRibbonV2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Float;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Serviceability;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantDisplayType;Ljava/lang/Boolean;Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;Ljava/lang/String;Ljava/util/List;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DinersoneRestaurant {
    private final AccessibilityData accessibility;
    private final String adTrackingId;
    private final Float aspectRatio;
    private final ImageBadge badge;
    private final String costForTwo;

    @NotNull
    private final List<String> cuisines;
    private final RestaurantDisplayType displayType;
    private final EntityTileTextContainer entityTileTextContainer;
    private final String id;
    private final Boolean isFavourite;
    private final String locality;
    private final in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo;
    private final String markerCommsText;

    @NotNull
    private final List<Media> mediaFiles;
    private final String name;
    private final LocalOfferInfoV3 offerInfoV3;
    private final Boolean promoted;
    private final Rating rating;
    private final List<LocalRestaurantHighlightsV2> restaurantHighlightsV2;
    private final RestaurantRibbon restaurantRibbon;
    private final List<RestaurantRibbon> restaurantRibbonV2;

    @NotNull
    private final List<String> restaurantTags;
    private final Serviceability serviceability;
    private final Boolean showBottomArc;
    private final TicketInfo ticketInfo;
    private final String vegClassifier;

    public DinersoneRestaurant(String str, String str2, ImageBadge imageBadge, Rating rating, String str3, List list, List list2, Float f2, List list3, in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo, String str4, RestaurantRibbon restaurantRibbon, LocalOfferInfoV3 localOfferInfoV3, Boolean bool, String str5, Boolean bool2, String str6, Serviceability serviceability, List list4, AccessibilityData accessibilityData, TicketInfo ticketInfo, RestaurantDisplayType restaurantDisplayType, Boolean bool3, EntityTileTextContainer entityTileTextContainer, String str7, List list5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : imageBadge, (i2 & 8) != 0 ? null : rating, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? EmptyList.f87280a : list2, (i2 & 128) != 0 ? null : f2, (i2 & 256) != 0 ? null : list3, (i2 & 512) != 0 ? null : locationInfo, (i2 & 1024) != 0 ? null : str4, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : restaurantRibbon, (i2 & 4096) != 0 ? null : localOfferInfoV3, (i2 & 8192) != 0 ? null : bool, (i2 & 16384) != 0 ? null : str5, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : bool2, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str6, (i2 & 131072) != 0 ? null : serviceability, (i2 & 262144) != 0 ? EmptyList.f87280a : list4, (i2 & 524288) != 0 ? null : accessibilityData, (i2 & 1048576) != 0 ? null : ticketInfo, (i2 & 2097152) != 0 ? null : restaurantDisplayType, (i2 & 4194304) != 0 ? Boolean.FALSE : bool3, (i2 & 8388608) != 0 ? null : entityTileTextContainer, (i2 & 16777216) != 0 ? null : str7, (i2 & 33554432) != 0 ? null : list5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinersoneRestaurant copy$default(DinersoneRestaurant dinersoneRestaurant, String str, String str2, ImageBadge imageBadge, Rating rating, String str3, List list, List list2, Float f2, List list3, in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo, String str4, RestaurantRibbon restaurantRibbon, LocalOfferInfoV3 localOfferInfoV3, Boolean bool, String str5, Boolean bool2, String str6, Serviceability serviceability, List list4, AccessibilityData accessibilityData, TicketInfo ticketInfo, RestaurantDisplayType restaurantDisplayType, Boolean bool3, EntityTileTextContainer entityTileTextContainer, String str7, List list5, int i2, Object obj) {
        List list6;
        String str8;
        String str9 = (i2 & 1) != 0 ? dinersoneRestaurant.id : str;
        String str10 = (i2 & 2) != 0 ? dinersoneRestaurant.name : str2;
        ImageBadge imageBadge2 = (i2 & 4) != 0 ? dinersoneRestaurant.badge : imageBadge;
        Rating rating2 = (i2 & 8) != 0 ? dinersoneRestaurant.rating : rating;
        String str11 = (i2 & 16) != 0 ? dinersoneRestaurant.costForTwo : str3;
        List list7 = (i2 & 32) != 0 ? dinersoneRestaurant.cuisines : list;
        List list8 = (i2 & 64) != 0 ? dinersoneRestaurant.mediaFiles : list2;
        Float f3 = (i2 & 128) != 0 ? dinersoneRestaurant.aspectRatio : f2;
        List list9 = (i2 & 256) != 0 ? dinersoneRestaurant.restaurantHighlightsV2 : list3;
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo2 = (i2 & 512) != 0 ? dinersoneRestaurant.locationInfo : locationInfo;
        String str12 = (i2 & 1024) != 0 ? dinersoneRestaurant.locality : str4;
        RestaurantRibbon restaurantRibbon2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? dinersoneRestaurant.restaurantRibbon : restaurantRibbon;
        LocalOfferInfoV3 localOfferInfoV4 = (i2 & 4096) != 0 ? dinersoneRestaurant.offerInfoV3 : localOfferInfoV3;
        Boolean bool4 = (i2 & 8192) != 0 ? dinersoneRestaurant.promoted : bool;
        String str13 = str9;
        String str14 = (i2 & 16384) != 0 ? dinersoneRestaurant.adTrackingId : str5;
        Boolean bool5 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? dinersoneRestaurant.isFavourite : bool2;
        String str15 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? dinersoneRestaurant.vegClassifier : str6;
        Serviceability serviceability2 = (i2 & 131072) != 0 ? dinersoneRestaurant.serviceability : serviceability;
        List list10 = (i2 & 262144) != 0 ? dinersoneRestaurant.restaurantTags : list4;
        AccessibilityData accessibilityData2 = (i2 & 524288) != 0 ? dinersoneRestaurant.accessibility : accessibilityData;
        TicketInfo ticketInfo2 = (i2 & 1048576) != 0 ? dinersoneRestaurant.ticketInfo : ticketInfo;
        RestaurantDisplayType restaurantDisplayType2 = (i2 & 2097152) != 0 ? dinersoneRestaurant.displayType : restaurantDisplayType;
        Boolean bool6 = (i2 & 4194304) != 0 ? dinersoneRestaurant.showBottomArc : bool3;
        EntityTileTextContainer entityTileTextContainer2 = (i2 & 8388608) != 0 ? dinersoneRestaurant.entityTileTextContainer : entityTileTextContainer;
        String str16 = (i2 & 16777216) != 0 ? dinersoneRestaurant.markerCommsText : str7;
        if ((i2 & 33554432) != 0) {
            str8 = str16;
            list6 = dinersoneRestaurant.restaurantRibbonV2;
        } else {
            list6 = list5;
            str8 = str16;
        }
        return dinersoneRestaurant.copy(str13, str10, imageBadge2, rating2, str11, list7, list8, f3, list9, locationInfo2, str12, restaurantRibbon2, localOfferInfoV4, bool4, str14, bool5, str15, serviceability2, list10, accessibilityData2, ticketInfo2, restaurantDisplayType2, bool6, entityTileTextContainer2, str8, list6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLocality() {
        return this.locality;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final RestaurantRibbon getRestaurantRibbon() {
        return this.restaurantRibbon;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LocalOfferInfoV3 getOfferInfoV3() {
        return this.offerInfoV3;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getPromoted() {
        return this.promoted;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsFavourite() {
        return this.isFavourite;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getVegClassifier() {
        return this.vegClassifier;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Serviceability getServiceability() {
        return this.serviceability;
    }

    @NotNull
    public final List<String> component19() {
        return this.restaurantTags;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TicketInfo getTicketInfo() {
        return this.ticketInfo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final RestaurantDisplayType getDisplayType() {
        return this.displayType;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getShowBottomArc() {
        return this.showBottomArc;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final EntityTileTextContainer getEntityTileTextContainer() {
        return this.entityTileTextContainer;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getMarkerCommsText() {
        return this.markerCommsText;
    }

    public final List<RestaurantRibbon> component26() {
        return this.restaurantRibbonV2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageBadge getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCostForTwo() {
        return this.costForTwo;
    }

    @NotNull
    public final List<String> component6() {
        return this.cuisines;
    }

    @NotNull
    public final List<Media> component7() {
        return this.mediaFiles;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final List<LocalRestaurantHighlightsV2> component9() {
        return this.restaurantHighlightsV2;
    }

    @NotNull
    public final DinersoneRestaurant copy(String id, String name, ImageBadge badge, Rating rating, String costForTwo, @NotNull List<String> cuisines, @NotNull List<Media> mediaFiles, Float aspectRatio, List<LocalRestaurantHighlightsV2> restaurantHighlightsV2, in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo, String locality, RestaurantRibbon restaurantRibbon, LocalOfferInfoV3 offerInfoV3, Boolean promoted, String adTrackingId, Boolean isFavourite, String vegClassifier, Serviceability serviceability, @NotNull List<String> restaurantTags, AccessibilityData accessibility, TicketInfo ticketInfo, RestaurantDisplayType displayType, Boolean showBottomArc, EntityTileTextContainer entityTileTextContainer, String markerCommsText, List<RestaurantRibbon> restaurantRibbonV2) {
        cuisines.getClass();
        mediaFiles.getClass();
        restaurantTags.getClass();
        return new DinersoneRestaurant(id, name, badge, rating, costForTwo, cuisines, mediaFiles, aspectRatio, restaurantHighlightsV2, locationInfo, locality, restaurantRibbon, offerInfoV3, promoted, adTrackingId, isFavourite, vegClassifier, serviceability, restaurantTags, accessibility, ticketInfo, displayType, showBottomArc, entityTileTextContainer, markerCommsText, restaurantRibbonV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinersoneRestaurant)) {
            return false;
        }
        DinersoneRestaurant dinersoneRestaurant = (DinersoneRestaurant) other;
        return Intrinsics.e(this.id, dinersoneRestaurant.id) && Intrinsics.e(this.name, dinersoneRestaurant.name) && Intrinsics.e(this.badge, dinersoneRestaurant.badge) && Intrinsics.e(this.rating, dinersoneRestaurant.rating) && Intrinsics.e(this.costForTwo, dinersoneRestaurant.costForTwo) && Intrinsics.e(this.cuisines, dinersoneRestaurant.cuisines) && Intrinsics.e(this.mediaFiles, dinersoneRestaurant.mediaFiles) && Intrinsics.e(this.aspectRatio, dinersoneRestaurant.aspectRatio) && Intrinsics.e(this.restaurantHighlightsV2, dinersoneRestaurant.restaurantHighlightsV2) && Intrinsics.e(this.locationInfo, dinersoneRestaurant.locationInfo) && Intrinsics.e(this.locality, dinersoneRestaurant.locality) && Intrinsics.e(this.restaurantRibbon, dinersoneRestaurant.restaurantRibbon) && Intrinsics.e(this.offerInfoV3, dinersoneRestaurant.offerInfoV3) && Intrinsics.e(this.promoted, dinersoneRestaurant.promoted) && Intrinsics.e(this.adTrackingId, dinersoneRestaurant.adTrackingId) && Intrinsics.e(this.isFavourite, dinersoneRestaurant.isFavourite) && Intrinsics.e(this.vegClassifier, dinersoneRestaurant.vegClassifier) && Intrinsics.e(this.serviceability, dinersoneRestaurant.serviceability) && Intrinsics.e(this.restaurantTags, dinersoneRestaurant.restaurantTags) && Intrinsics.e(this.accessibility, dinersoneRestaurant.accessibility) && Intrinsics.e(this.ticketInfo, dinersoneRestaurant.ticketInfo) && this.displayType == dinersoneRestaurant.displayType && Intrinsics.e(this.showBottomArc, dinersoneRestaurant.showBottomArc) && Intrinsics.e(this.entityTileTextContainer, dinersoneRestaurant.entityTileTextContainer) && Intrinsics.e(this.markerCommsText, dinersoneRestaurant.markerCommsText) && Intrinsics.e(this.restaurantRibbonV2, dinersoneRestaurant.restaurantRibbonV2);
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final ImageBadge getBadge() {
        return this.badge;
    }

    public final String getCostForTwo() {
        return this.costForTwo;
    }

    @NotNull
    public final List<String> getCuisines() {
        return this.cuisines;
    }

    public final RestaurantDisplayType getDisplayType() {
        return this.displayType;
    }

    public final EntityTileTextContainer getEntityTileTextContainer() {
        return this.entityTileTextContainer;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLocality() {
        return this.locality;
    }

    public final in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    public final String getMarkerCommsText() {
        return this.markerCommsText;
    }

    @NotNull
    public final List<Media> getMediaFiles() {
        return this.mediaFiles;
    }

    public final String getName() {
        return this.name;
    }

    public final LocalOfferInfoV3 getOfferInfoV3() {
        return this.offerInfoV3;
    }

    public final Boolean getPromoted() {
        return this.promoted;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final List<LocalRestaurantHighlightsV2> getRestaurantHighlightsV2() {
        return this.restaurantHighlightsV2;
    }

    public final RestaurantRibbon getRestaurantRibbon() {
        return this.restaurantRibbon;
    }

    public final List<RestaurantRibbon> getRestaurantRibbonV2() {
        return this.restaurantRibbonV2;
    }

    @NotNull
    public final List<String> getRestaurantTags() {
        return this.restaurantTags;
    }

    public final Serviceability getServiceability() {
        return this.serviceability;
    }

    public final Boolean getShowBottomArc() {
        return this.showBottomArc;
    }

    public final TicketInfo getTicketInfo() {
        return this.ticketInfo;
    }

    public final String getVegClassifier() {
        return this.vegClassifier;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageBadge imageBadge = this.badge;
        int iHashCode3 = (iHashCode2 + (imageBadge == null ? 0 : imageBadge.hashCode())) * 31;
        Rating rating = this.rating;
        int iHashCode4 = (iHashCode3 + (rating == null ? 0 : rating.hashCode())) * 31;
        String str3 = this.costForTwo;
        int iD = l.d(l.d((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.cuisines), 31, this.mediaFiles);
        Float f2 = this.aspectRatio;
        int iHashCode5 = (iD + (f2 == null ? 0 : f2.hashCode())) * 31;
        List<LocalRestaurantHighlightsV2> list = this.restaurantHighlightsV2;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo = this.locationInfo;
        int iHashCode7 = (iHashCode6 + (locationInfo == null ? 0 : locationInfo.hashCode())) * 31;
        String str4 = this.locality;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        RestaurantRibbon restaurantRibbon = this.restaurantRibbon;
        int iHashCode9 = (iHashCode8 + (restaurantRibbon == null ? 0 : restaurantRibbon.hashCode())) * 31;
        LocalOfferInfoV3 localOfferInfoV3 = this.offerInfoV3;
        int iHashCode10 = (iHashCode9 + (localOfferInfoV3 == null ? 0 : localOfferInfoV3.hashCode())) * 31;
        Boolean bool = this.promoted;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.adTrackingId;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.isFavourite;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.vegClassifier;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Serviceability serviceability = this.serviceability;
        int iD2 = l.d((iHashCode14 + (serviceability == null ? 0 : serviceability.hashCode())) * 31, 31, this.restaurantTags);
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode15 = (iD2 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31;
        TicketInfo ticketInfo = this.ticketInfo;
        int iHashCode16 = (iHashCode15 + (ticketInfo == null ? 0 : ticketInfo.hashCode())) * 31;
        RestaurantDisplayType restaurantDisplayType = this.displayType;
        int iHashCode17 = (iHashCode16 + (restaurantDisplayType == null ? 0 : restaurantDisplayType.hashCode())) * 31;
        Boolean bool3 = this.showBottomArc;
        int iHashCode18 = (iHashCode17 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        EntityTileTextContainer entityTileTextContainer = this.entityTileTextContainer;
        int iHashCode19 = (iHashCode18 + (entityTileTextContainer == null ? 0 : entityTileTextContainer.hashCode())) * 31;
        String str7 = this.markerCommsText;
        int iHashCode20 = (iHashCode19 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<RestaurantRibbon> list2 = this.restaurantRibbonV2;
        return iHashCode20 + (list2 != null ? list2.hashCode() : 0);
    }

    public final Boolean isFavourite() {
        return this.isFavourite;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        ImageBadge imageBadge = this.badge;
        Rating rating = this.rating;
        String str3 = this.costForTwo;
        List<String> list = this.cuisines;
        List<Media> list2 = this.mediaFiles;
        Float f2 = this.aspectRatio;
        List<LocalRestaurantHighlightsV2> list3 = this.restaurantHighlightsV2;
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo = this.locationInfo;
        String str4 = this.locality;
        RestaurantRibbon restaurantRibbon = this.restaurantRibbon;
        LocalOfferInfoV3 localOfferInfoV3 = this.offerInfoV3;
        Boolean bool = this.promoted;
        String str5 = this.adTrackingId;
        Boolean bool2 = this.isFavourite;
        String str6 = this.vegClassifier;
        Serviceability serviceability = this.serviceability;
        List<String> list4 = this.restaurantTags;
        AccessibilityData accessibilityData = this.accessibility;
        TicketInfo ticketInfo = this.ticketInfo;
        RestaurantDisplayType restaurantDisplayType = this.displayType;
        Boolean bool3 = this.showBottomArc;
        EntityTileTextContainer entityTileTextContainer = this.entityTileTextContainer;
        String str7 = this.markerCommsText;
        List<RestaurantRibbon> list5 = this.restaurantRibbonV2;
        StringBuilder sbW = w.w("DinersoneRestaurant(id=", str, ", name=", str2, ", badge=");
        sbW.append(imageBadge);
        sbW.append(", rating=");
        sbW.append(rating);
        sbW.append(", costForTwo=");
        a.A(sbW, str3, ", cuisines=", list, ", mediaFiles=");
        sbW.append(list2);
        sbW.append(", aspectRatio=");
        sbW.append(f2);
        sbW.append(", restaurantHighlightsV2=");
        sbW.append(list3);
        sbW.append(", locationInfo=");
        sbW.append(locationInfo);
        sbW.append(", locality=");
        sbW.append(str4);
        sbW.append(", restaurantRibbon=");
        sbW.append(restaurantRibbon);
        sbW.append(", offerInfoV3=");
        sbW.append(localOfferInfoV3);
        sbW.append(", promoted=");
        sbW.append(bool);
        sbW.append(", adTrackingId=");
        k.B(sbW, str5, ", isFavourite=", bool2, ", vegClassifier=");
        sbW.append(str6);
        sbW.append(", serviceability=");
        sbW.append(serviceability);
        sbW.append(", restaurantTags=");
        sbW.append(list4);
        sbW.append(", accessibility=");
        sbW.append(accessibilityData);
        sbW.append(", ticketInfo=");
        sbW.append(ticketInfo);
        sbW.append(", displayType=");
        sbW.append(restaurantDisplayType);
        sbW.append(", showBottomArc=");
        sbW.append(bool3);
        sbW.append(", entityTileTextContainer=");
        sbW.append(entityTileTextContainer);
        sbW.append(", markerCommsText=");
        return h.q(sbW, str7, ", restaurantRibbonV2=", list5, ")");
    }

    public DinersoneRestaurant(String str, String str2, ImageBadge imageBadge, Rating rating, String str3, @NotNull List<String> list, @NotNull List<Media> list2, Float f2, List<LocalRestaurantHighlightsV2> list3, in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo, String str4, RestaurantRibbon restaurantRibbon, LocalOfferInfoV3 localOfferInfoV3, Boolean bool, String str5, Boolean bool2, String str6, Serviceability serviceability, @NotNull List<String> list4, AccessibilityData accessibilityData, TicketInfo ticketInfo, RestaurantDisplayType restaurantDisplayType, Boolean bool3, EntityTileTextContainer entityTileTextContainer, String str7, List<RestaurantRibbon> list5) {
        list.getClass();
        list2.getClass();
        list4.getClass();
        this.id = str;
        this.name = str2;
        this.badge = imageBadge;
        this.rating = rating;
        this.costForTwo = str3;
        this.cuisines = list;
        this.mediaFiles = list2;
        this.aspectRatio = f2;
        this.restaurantHighlightsV2 = list3;
        this.locationInfo = locationInfo;
        this.locality = str4;
        this.restaurantRibbon = restaurantRibbon;
        this.offerInfoV3 = localOfferInfoV3;
        this.promoted = bool;
        this.adTrackingId = str5;
        this.isFavourite = bool2;
        this.vegClassifier = str6;
        this.serviceability = serviceability;
        this.restaurantTags = list4;
        this.accessibility = accessibilityData;
        this.ticketInfo = ticketInfo;
        this.displayType = restaurantDisplayType;
        this.showBottomArc = bool3;
        this.entityTileTextContainer = entityTileTextContainer;
        this.markerCommsText = str7;
        this.restaurantRibbonV2 = list5;
    }

    public DinersoneRestaurant() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }
}
