package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b=\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010 \u001a\u00020\n¢\u0006\u0004\b!\u0010\"J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010J\u001a\u00020\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010N\u001a\u00020\u0015HÆ\u0003J\t\u0010O\u001a\u00020\u0015HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010R\u001a\u00020\u001bHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\t\u0010U\u001a\u00020\nHÆ\u0003JÞ\u0001\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010WJ\u0013\u0010X\u001a\u00020\n2\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Z\u001a\u00020\u0015HÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010 \u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006\\"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "", "entityName", "", "locationInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "vegClassifier", "cuisines", "", "hasMultipleOutlets", "", "costForTwo", "timingsInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;", "actionButtonData", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", "rating", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "transformedStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;", "entityType", "", "mastHeadEntityType", "secondaryText", "favouriteData", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;", "shareData", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShareData;", "titleV2", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "callOut", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;", "hasCallOutData", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;IILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShareData;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;Z)V", "getEntityName", "()Ljava/lang/String;", "getLocationInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "getVegClassifier", "getCuisines", "()Ljava/util/List;", "getHasMultipleOutlets", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCostForTwo", "getTimingsInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;", "getActionButtonData", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", "getRating", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "getTransformedStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;", "getEntityType", "()I", "getMastHeadEntityType", "getSecondaryText", "getFavouriteData", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;", "getShareData", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShareData;", "getTitleV2", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getCallOut", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;", "getHasCallOutData", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;IILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShareData;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;Z)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EntityShortInfoData {
    private final ActionButtonData actionButtonData;
    private final CallOutData callOut;
    private final String costForTwo;
    private final List<String> cuisines;

    @NotNull
    private final String entityName;
    private final int entityType;
    private final FavouriteData favouriteData;
    private final boolean hasCallOutData;
    private final Boolean hasMultipleOutlets;
    private final LocationInfo locationInfo;
    private final int mastHeadEntityType;
    private final Rating rating;

    @NotNull
    private final String secondaryText;

    @NotNull
    private final ShareData shareData;

    @NotNull
    private final TimingsInfoData timingsInfo;
    private final TextInfoV2 titleV2;
    private final EntityShortInfoStyle transformedStyle;
    private final String vegClassifier;

    public EntityShortInfoData(@NotNull String str, LocationInfo locationInfo, String str2, List<String> list, Boolean bool, String str3, @NotNull TimingsInfoData timingsInfoData, ActionButtonData actionButtonData, Rating rating, EntityShortInfoStyle entityShortInfoStyle, int i2, int i3, @NotNull String str4, FavouriteData favouriteData, @NotNull ShareData shareData, TextInfoV2 textInfoV2, CallOutData callOutData, boolean z) {
        str.getClass();
        timingsInfoData.getClass();
        str4.getClass();
        shareData.getClass();
        this.entityName = str;
        this.locationInfo = locationInfo;
        this.vegClassifier = str2;
        this.cuisines = list;
        this.hasMultipleOutlets = bool;
        this.costForTwo = str3;
        this.timingsInfo = timingsInfoData;
        this.actionButtonData = actionButtonData;
        this.rating = rating;
        this.transformedStyle = entityShortInfoStyle;
        this.entityType = i2;
        this.mastHeadEntityType = i3;
        this.secondaryText = str4;
        this.favouriteData = favouriteData;
        this.shareData = shareData;
        this.titleV2 = textInfoV2;
        this.callOut = callOutData;
        this.hasCallOutData = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntityShortInfoData copy$default(EntityShortInfoData entityShortInfoData, String str, LocationInfo locationInfo, String str2, List list, Boolean bool, String str3, TimingsInfoData timingsInfoData, ActionButtonData actionButtonData, Rating rating, EntityShortInfoStyle entityShortInfoStyle, int i2, int i3, String str4, FavouriteData favouriteData, ShareData shareData, TextInfoV2 textInfoV2, CallOutData callOutData, boolean z, int i4, Object obj) {
        boolean z2;
        CallOutData callOutData2;
        String str5 = (i4 & 1) != 0 ? entityShortInfoData.entityName : str;
        LocationInfo locationInfo2 = (i4 & 2) != 0 ? entityShortInfoData.locationInfo : locationInfo;
        String str6 = (i4 & 4) != 0 ? entityShortInfoData.vegClassifier : str2;
        List list2 = (i4 & 8) != 0 ? entityShortInfoData.cuisines : list;
        Boolean bool2 = (i4 & 16) != 0 ? entityShortInfoData.hasMultipleOutlets : bool;
        String str7 = (i4 & 32) != 0 ? entityShortInfoData.costForTwo : str3;
        TimingsInfoData timingsInfoData2 = (i4 & 64) != 0 ? entityShortInfoData.timingsInfo : timingsInfoData;
        ActionButtonData actionButtonData2 = (i4 & 128) != 0 ? entityShortInfoData.actionButtonData : actionButtonData;
        Rating rating2 = (i4 & 256) != 0 ? entityShortInfoData.rating : rating;
        EntityShortInfoStyle entityShortInfoStyle2 = (i4 & 512) != 0 ? entityShortInfoData.transformedStyle : entityShortInfoStyle;
        int i5 = (i4 & 1024) != 0 ? entityShortInfoData.entityType : i2;
        int i6 = (i4 & Barcode.FORMAT_PDF417) != 0 ? entityShortInfoData.mastHeadEntityType : i3;
        String str8 = (i4 & 4096) != 0 ? entityShortInfoData.secondaryText : str4;
        FavouriteData favouriteData2 = (i4 & 8192) != 0 ? entityShortInfoData.favouriteData : favouriteData;
        String str9 = str5;
        ShareData shareData2 = (i4 & 16384) != 0 ? entityShortInfoData.shareData : shareData;
        TextInfoV2 textInfoV3 = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? entityShortInfoData.titleV2 : textInfoV2;
        CallOutData callOutData3 = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? entityShortInfoData.callOut : callOutData;
        if ((i4 & 131072) != 0) {
            callOutData2 = callOutData3;
            z2 = entityShortInfoData.hasCallOutData;
        } else {
            z2 = z;
            callOutData2 = callOutData3;
        }
        return entityShortInfoData.copy(str9, locationInfo2, str6, list2, bool2, str7, timingsInfoData2, actionButtonData2, rating2, entityShortInfoStyle2, i5, i6, str8, favouriteData2, shareData2, textInfoV3, callOutData2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityName() {
        return this.entityName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EntityShortInfoStyle getTransformedStyle() {
        return this.transformedStyle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getMastHeadEntityType() {
        return this.mastHeadEntityType;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final FavouriteData getFavouriteData() {
        return this.favouriteData;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ShareData getShareData() {
        return this.shareData;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextInfoV2 getTitleV2() {
        return this.titleV2;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CallOutData getCallOut() {
        return this.callOut;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getHasCallOutData() {
        return this.hasCallOutData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVegClassifier() {
        return this.vegClassifier;
    }

    public final List<String> component4() {
        return this.cuisines;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHasMultipleOutlets() {
        return this.hasMultipleOutlets;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCostForTwo() {
        return this.costForTwo;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TimingsInfoData getTimingsInfo() {
        return this.timingsInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ActionButtonData getActionButtonData() {
        return this.actionButtonData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    public final EntityShortInfoData copy(@NotNull String entityName, LocationInfo locationInfo, String vegClassifier, List<String> cuisines, Boolean hasMultipleOutlets, String costForTwo, @NotNull TimingsInfoData timingsInfo, ActionButtonData actionButtonData, Rating rating, EntityShortInfoStyle transformedStyle, int entityType, int mastHeadEntityType, @NotNull String secondaryText, FavouriteData favouriteData, @NotNull ShareData shareData, TextInfoV2 titleV2, CallOutData callOut, boolean hasCallOutData) {
        entityName.getClass();
        timingsInfo.getClass();
        secondaryText.getClass();
        shareData.getClass();
        return new EntityShortInfoData(entityName, locationInfo, vegClassifier, cuisines, hasMultipleOutlets, costForTwo, timingsInfo, actionButtonData, rating, transformedStyle, entityType, mastHeadEntityType, secondaryText, favouriteData, shareData, titleV2, callOut, hasCallOutData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityShortInfoData)) {
            return false;
        }
        EntityShortInfoData entityShortInfoData = (EntityShortInfoData) other;
        return Intrinsics.e(this.entityName, entityShortInfoData.entityName) && Intrinsics.e(this.locationInfo, entityShortInfoData.locationInfo) && Intrinsics.e(this.vegClassifier, entityShortInfoData.vegClassifier) && Intrinsics.e(this.cuisines, entityShortInfoData.cuisines) && Intrinsics.e(this.hasMultipleOutlets, entityShortInfoData.hasMultipleOutlets) && Intrinsics.e(this.costForTwo, entityShortInfoData.costForTwo) && Intrinsics.e(this.timingsInfo, entityShortInfoData.timingsInfo) && Intrinsics.e(this.actionButtonData, entityShortInfoData.actionButtonData) && Intrinsics.e(this.rating, entityShortInfoData.rating) && Intrinsics.e(this.transformedStyle, entityShortInfoData.transformedStyle) && this.entityType == entityShortInfoData.entityType && this.mastHeadEntityType == entityShortInfoData.mastHeadEntityType && Intrinsics.e(this.secondaryText, entityShortInfoData.secondaryText) && Intrinsics.e(this.favouriteData, entityShortInfoData.favouriteData) && Intrinsics.e(this.shareData, entityShortInfoData.shareData) && Intrinsics.e(this.titleV2, entityShortInfoData.titleV2) && Intrinsics.e(this.callOut, entityShortInfoData.callOut) && this.hasCallOutData == entityShortInfoData.hasCallOutData;
    }

    public final ActionButtonData getActionButtonData() {
        return this.actionButtonData;
    }

    public final CallOutData getCallOut() {
        return this.callOut;
    }

    public final String getCostForTwo() {
        return this.costForTwo;
    }

    public final List<String> getCuisines() {
        return this.cuisines;
    }

    @NotNull
    public final String getEntityName() {
        return this.entityName;
    }

    public final int getEntityType() {
        return this.entityType;
    }

    public final FavouriteData getFavouriteData() {
        return this.favouriteData;
    }

    public final boolean getHasCallOutData() {
        return this.hasCallOutData;
    }

    public final Boolean getHasMultipleOutlets() {
        return this.hasMultipleOutlets;
    }

    public final LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    public final int getMastHeadEntityType() {
        return this.mastHeadEntityType;
    }

    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    @NotNull
    public final ShareData getShareData() {
        return this.shareData;
    }

    @NotNull
    public final TimingsInfoData getTimingsInfo() {
        return this.timingsInfo;
    }

    public final TextInfoV2 getTitleV2() {
        return this.titleV2;
    }

    public final EntityShortInfoStyle getTransformedStyle() {
        return this.transformedStyle;
    }

    public final String getVegClassifier() {
        return this.vegClassifier;
    }

    public int hashCode() {
        int iHashCode = this.entityName.hashCode() * 31;
        LocationInfo locationInfo = this.locationInfo;
        int iHashCode2 = (iHashCode + (locationInfo == null ? 0 : locationInfo.hashCode())) * 31;
        String str = this.vegClassifier;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.cuisines;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.hasMultipleOutlets;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.costForTwo;
        int iHashCode6 = (this.timingsInfo.hashCode() + ((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        ActionButtonData actionButtonData = this.actionButtonData;
        int iHashCode7 = (iHashCode6 + (actionButtonData == null ? 0 : actionButtonData.hashCode())) * 31;
        Rating rating = this.rating;
        int iHashCode8 = (iHashCode7 + (rating == null ? 0 : rating.hashCode())) * 31;
        EntityShortInfoStyle entityShortInfoStyle = this.transformedStyle;
        int iB = w.b(l.b(this.mastHeadEntityType, l.b(this.entityType, (iHashCode8 + (entityShortInfoStyle == null ? 0 : entityShortInfoStyle.hashCode())) * 31, 31), 31), 31, this.secondaryText);
        FavouriteData favouriteData = this.favouriteData;
        int iHashCode9 = (this.shareData.hashCode() + ((iB + (favouriteData == null ? 0 : favouriteData.hashCode())) * 31)) * 31;
        TextInfoV2 textInfoV2 = this.titleV2;
        int iHashCode10 = (iHashCode9 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        CallOutData callOutData = this.callOut;
        return Boolean.hashCode(this.hasCallOutData) + ((iHashCode10 + (callOutData != null ? callOutData.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.entityName;
        LocationInfo locationInfo = this.locationInfo;
        String str2 = this.vegClassifier;
        List<String> list = this.cuisines;
        Boolean bool = this.hasMultipleOutlets;
        String str3 = this.costForTwo;
        TimingsInfoData timingsInfoData = this.timingsInfo;
        ActionButtonData actionButtonData = this.actionButtonData;
        Rating rating = this.rating;
        EntityShortInfoStyle entityShortInfoStyle = this.transformedStyle;
        int i2 = this.entityType;
        int i3 = this.mastHeadEntityType;
        String str4 = this.secondaryText;
        FavouriteData favouriteData = this.favouriteData;
        ShareData shareData = this.shareData;
        TextInfoV2 textInfoV2 = this.titleV2;
        CallOutData callOutData = this.callOut;
        boolean z = this.hasCallOutData;
        StringBuilder sb = new StringBuilder("EntityShortInfoData(entityName=");
        sb.append(str);
        sb.append(", locationInfo=");
        sb.append(locationInfo);
        sb.append(", vegClassifier=");
        a.A(sb, str2, ", cuisines=", list, ", hasMultipleOutlets=");
        k.A(sb, bool, ", costForTwo=", str3, ", timingsInfo=");
        sb.append(timingsInfoData);
        sb.append(", actionButtonData=");
        sb.append(actionButtonData);
        sb.append(", rating=");
        sb.append(rating);
        sb.append(", transformedStyle=");
        sb.append(entityShortInfoStyle);
        sb.append(", entityType=");
        l.B(i2, i3, ", mastHeadEntityType=", ", secondaryText=", sb);
        sb.append(str4);
        sb.append(", favouriteData=");
        sb.append(favouriteData);
        sb.append(", shareData=");
        sb.append(shareData);
        sb.append(", titleV2=");
        sb.append(textInfoV2);
        sb.append(", callOut=");
        sb.append(callOutData);
        sb.append(", hasCallOutData=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ EntityShortInfoData(String str, LocationInfo locationInfo, String str2, List list, Boolean bool, String str3, TimingsInfoData timingsInfoData, ActionButtonData actionButtonData, Rating rating, EntityShortInfoStyle entityShortInfoStyle, int i2, int i3, String str4, FavouriteData favouriteData, ShareData shareData, TextInfoV2 textInfoV2, CallOutData callOutData, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, locationInfo, str2, list, (i4 & 16) != 0 ? Boolean.FALSE : bool, str3, timingsInfoData, actionButtonData, rating, entityShortInfoStyle, i2, i3, str4, favouriteData, shareData, textInfoV2, callOutData, z);
    }
}
