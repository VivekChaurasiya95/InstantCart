package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001a\u0010\"\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u001a\u0010$\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000bR\u001a\u0010'\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\t\u001a\u0004\b,\u0010\u000bR\u001a\u0010-\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b.\u0010\u000bR\u001a\u0010/\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000bR\u001a\u00101\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\t\u001a\u0004\b2\u0010\u000bR\u001a\u00103\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b4\u0010\u000bR\u001a\u00105\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b6\u0010*R\u001c\u00107\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\u0004\u001a\u0004\b8\u0010\u0006R\u001c\u00109\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010\u0004\u001a\u0004\b:\u0010\u0006R\u001c\u0010;\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006R\u001a\u0010=\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010(\u001a\u0004\b>\u0010*R\u001a\u0010?\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010\t\u001a\u0004\b@\u0010\u000bR\u001a\u0010A\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010\t\u001a\u0004\bB\u0010\u000bR\u001c\u0010C\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\u0004\u001a\u0004\bD\u0010\u0006R\u001c\u0010E\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010\u0004\u001a\u0004\bF\u0010\u0006R\u001c\u0010G\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010\u0004\u001a\u0004\bH\u0010\u0006R\u001c\u0010I\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010\u0004\u001a\u0004\bJ\u0010\u0006R\u001a\u0010K\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010(\u001a\u0004\bK\u0010*R\u001c\u0010L\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\u0004\u001a\u0004\bM\u0010\u0006R\u001c\u0010N\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010\u0004\u001a\u0004\bO\u0010\u0006R\u001c\u0010P\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u0010\u0004\u001a\u0004\bQ\u0010\u0006R\u001c\u0010R\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010\u0004\u001a\u0004\bR\u0010\u0006R\u001c\u0010S\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010\u0004\u001a\u0004\bS\u0010\u0006R\u001c\u0010T\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010\u0004\u001a\u0004\bU\u0010\u0006R\u001c\u0010V\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u0010\u0004\u001a\u0004\bW\u0010\u0006R\u001c\u0010X\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010\u0004\u001a\u0004\bY\u0010\u0006R\"\u0010\\\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010Z8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/c0;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", LoggingConstants.VERSION_KEY, "I", "getVersion", "()I", "name", "getName", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "getMobile", "address", "getAddress", "landmark", "getLandmark", EntityTileTextContainer.AREA, "getArea", "flatNo", "getFlatNo", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "getCity", "lat", "getLat", "lng", "getLng", "annotation", "getAnnotation", "instructions", "getInstructions", "addressCategory", "getAddressCategory", "userIntentAddressCategory", "getUserIntentAddressCategory", "", "assured", "Z", "getAssured", "()Z", "rainMode", "getRainMode", "deliveryValid", "getDeliveryValid", "estimatedSla", "getEstimatedSla", "estimatedSlaMin", "getEstimatedSlaMin", "estimatedSlaMax", "getEstimatedSlaMax", "recalculationRequired", "getRecalculationRequired", "slaMessage", "getSlaMessage", "selectedSlaOption", "getSelectedSlaOption", "deliveryDelayMessage", "getDeliveryDelayMessage", "selected", "getSelected", "default", "getDefault", "sortScore", "getSortScore", AnalyticsAttribute.USER_ID_ATTRIBUTE, "getUserId", "alternateMobile", "getAlternateMobile", "addressLine2", "getAddressLine2", "voiceDirectionsS3Uri", "getVoiceDirectionsS3Uri", "isVerified", "createdOn", "getCreatedOn", "updatedOn", "getUpdatedOn", "updatedBy", "getUpdatedBy", "isDeleted", "isEdited", "reverseGeoCodeFailed", "getReverseGeoCodeFailed", "imageUrl", "getImageUrl", "deliveryChargeInfo", "getDeliveryChargeInfo", "", "Lin/swiggy/android/tejas/oldapi/models/cart/i0;", "slaOptions", "Ljava/util/List;", "getSlaOptions", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c0 {

    @SerializedName("id")
    private final String id = null;

    @SerializedName(LoggingConstants.VERSION_KEY)
    private final int version = 0;

    @SerializedName("name")
    private final String name = null;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    private final String mobile = null;

    @SerializedName("address")
    private final String address = null;

    @SerializedName("landmark")
    private final String landmark = null;

    @SerializedName(EntityTileTextContainer.AREA)
    private final String area = null;

    @SerializedName("flat_no")
    private final String flatNo = null;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private final String city = null;

    @SerializedName("lat")
    private final String lat = null;

    @SerializedName("lng")
    private final String lng = null;

    @SerializedName("annotation")
    private final String annotation = null;

    @SerializedName("instructions")
    private final String instructions = null;

    @SerializedName("addressCategory")
    private final int addressCategory = 0;

    @SerializedName("userIntentAddressCategory")
    private final int userIntentAddressCategory = 0;

    @SerializedName("assured")
    private final boolean assured = false;

    @SerializedName("rainMode")
    private final int rainMode = 0;

    @SerializedName("delivery_valid")
    private final int deliveryValid = 0;

    @SerializedName("estimated_sla")
    private final int estimatedSla = 0;

    @SerializedName("estimated_sla_min")
    private final int estimatedSlaMin = 0;

    @SerializedName("estimated_sla_max")
    private final int estimatedSlaMax = 0;

    @SerializedName("recalculation_required")
    private final boolean recalculationRequired = false;

    @SerializedName("sla_message")
    private final String slaMessage = null;

    @SerializedName("selected_sla_option")
    private final String selectedSlaOption = null;

    @SerializedName("delivery_delay_message")
    private final String deliveryDelayMessage = null;

    @SerializedName("selected")
    private final boolean selected = false;

    @SerializedName("default")
    private final int default = 0;

    @SerializedName("sort_score")
    private final int sortScore = 0;

    @SerializedName("user_id")
    private final String userId = null;

    @SerializedName("alternate_mobile")
    private final String alternateMobile = null;

    @SerializedName("address_line2")
    private final String addressLine2 = null;

    @SerializedName("voice_directions_s3_uri")
    private final String voiceDirectionsS3Uri = null;

    @SerializedName("is_verified")
    private final boolean isVerified = false;

    @SerializedName("created_on")
    private final String createdOn = null;

    @SerializedName("updated_on")
    private final String updatedOn = null;

    @SerializedName("updated_by")
    private final String updatedBy = null;

    @SerializedName("is_deleted")
    private final String isDeleted = null;

    @SerializedName("is_edited")
    private final String isEdited = null;

    @SerializedName("reverse_geo_code_failed")
    private final String reverseGeoCodeFailed = null;

    @SerializedName("image_url")
    private final String imageUrl = null;

    @SerializedName("delivery_charge_info")
    private final String deliveryChargeInfo = null;

    @SerializedName("sla_options")
    private final List<i0> slaOptions = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.id, c0Var.id) && this.version == c0Var.version && Intrinsics.e(this.name, c0Var.name) && Intrinsics.e(this.mobile, c0Var.mobile) && Intrinsics.e(this.address, c0Var.address) && Intrinsics.e(this.landmark, c0Var.landmark) && Intrinsics.e(this.area, c0Var.area) && Intrinsics.e(this.flatNo, c0Var.flatNo) && Intrinsics.e(this.city, c0Var.city) && Intrinsics.e(this.lat, c0Var.lat) && Intrinsics.e(this.lng, c0Var.lng) && Intrinsics.e(this.annotation, c0Var.annotation) && Intrinsics.e(this.instructions, c0Var.instructions) && this.addressCategory == c0Var.addressCategory && this.userIntentAddressCategory == c0Var.userIntentAddressCategory && this.assured == c0Var.assured && this.rainMode == c0Var.rainMode && this.deliveryValid == c0Var.deliveryValid && this.estimatedSla == c0Var.estimatedSla && this.estimatedSlaMin == c0Var.estimatedSlaMin && this.estimatedSlaMax == c0Var.estimatedSlaMax && this.recalculationRequired == c0Var.recalculationRequired && Intrinsics.e(this.slaMessage, c0Var.slaMessage) && Intrinsics.e(this.selectedSlaOption, c0Var.selectedSlaOption) && Intrinsics.e(this.deliveryDelayMessage, c0Var.deliveryDelayMessage) && this.selected == c0Var.selected && this.default == c0Var.default && this.sortScore == c0Var.sortScore && Intrinsics.e(this.userId, c0Var.userId) && Intrinsics.e(this.alternateMobile, c0Var.alternateMobile) && Intrinsics.e(this.addressLine2, c0Var.addressLine2) && Intrinsics.e(this.voiceDirectionsS3Uri, c0Var.voiceDirectionsS3Uri) && this.isVerified == c0Var.isVerified && Intrinsics.e(this.createdOn, c0Var.createdOn) && Intrinsics.e(this.updatedOn, c0Var.updatedOn) && Intrinsics.e(this.updatedBy, c0Var.updatedBy) && Intrinsics.e(this.isDeleted, c0Var.isDeleted) && Intrinsics.e(this.isEdited, c0Var.isEdited) && Intrinsics.e(this.reverseGeoCodeFailed, c0Var.reverseGeoCodeFailed) && Intrinsics.e(this.imageUrl, c0Var.imageUrl) && Intrinsics.e(this.deliveryChargeInfo, c0Var.deliveryChargeInfo) && Intrinsics.e(this.slaOptions, c0Var.slaOptions);
    }

    public final int hashCode() {
        String str = this.id;
        int iB = androidx.camera.camera2.internal.l.b(this.version, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.name;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobile;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.address;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.landmark;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.area;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.flatNo;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.city;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.lat;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.lng;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.annotation;
        int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.instructions;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.estimatedSlaMax, androidx.camera.camera2.internal.l.b(this.estimatedSlaMin, androidx.camera.camera2.internal.l.b(this.estimatedSla, androidx.camera.camera2.internal.l.b(this.deliveryValid, androidx.camera.camera2.internal.l.b(this.rainMode, defpackage.w.c(androidx.camera.camera2.internal.l.b(this.userIntentAddressCategory, androidx.camera.camera2.internal.l.b(this.addressCategory, (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31, 31), 31), 31, this.assured), 31), 31), 31), 31), 31), 31, this.recalculationRequired);
        String str13 = this.slaMessage;
        int iHashCode11 = (iC + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.selectedSlaOption;
        int iHashCode12 = (iHashCode11 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.deliveryDelayMessage;
        int iB2 = androidx.camera.camera2.internal.l.b(this.sortScore, androidx.camera.camera2.internal.l.b(this.default, defpackage.w.c((iHashCode12 + (str15 == null ? 0 : str15.hashCode())) * 31, 31, this.selected), 31), 31);
        String str16 = this.userId;
        int iHashCode13 = (iB2 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.alternateMobile;
        int iHashCode14 = (iHashCode13 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.addressLine2;
        int iHashCode15 = (iHashCode14 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.voiceDirectionsS3Uri;
        int iC2 = defpackage.w.c((iHashCode15 + (str19 == null ? 0 : str19.hashCode())) * 31, 31, this.isVerified);
        String str20 = this.createdOn;
        int iHashCode16 = (iC2 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.updatedOn;
        int iHashCode17 = (iHashCode16 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.updatedBy;
        int iHashCode18 = (iHashCode17 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.isDeleted;
        int iHashCode19 = (iHashCode18 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.isEdited;
        int iHashCode20 = (iHashCode19 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.reverseGeoCodeFailed;
        int iHashCode21 = (iHashCode20 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.imageUrl;
        int iHashCode22 = (iHashCode21 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.deliveryChargeInfo;
        int iHashCode23 = (iHashCode22 + (str27 == null ? 0 : str27.hashCode())) * 31;
        List<i0> list = this.slaOptions;
        return iHashCode23 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        int i2 = this.version;
        String str2 = this.name;
        String str3 = this.mobile;
        String str4 = this.address;
        String str5 = this.landmark;
        String str6 = this.area;
        String str7 = this.flatNo;
        String str8 = this.city;
        String str9 = this.lat;
        String str10 = this.lng;
        String str11 = this.annotation;
        String str12 = this.instructions;
        int i3 = this.addressCategory;
        int i4 = this.userIntentAddressCategory;
        boolean z = this.assured;
        int i5 = this.rainMode;
        int i6 = this.deliveryValid;
        int i7 = this.estimatedSla;
        int i8 = this.estimatedSlaMin;
        int i9 = this.estimatedSlaMax;
        boolean z2 = this.recalculationRequired;
        String str13 = this.slaMessage;
        String str14 = this.selectedSlaOption;
        String str15 = this.deliveryDelayMessage;
        boolean z3 = this.selected;
        int i10 = this.default;
        int i11 = this.sortScore;
        String str16 = this.userId;
        String str17 = this.alternateMobile;
        String str18 = this.addressLine2;
        String str19 = this.voiceDirectionsS3Uri;
        boolean z4 = this.isVerified;
        String str20 = this.createdOn;
        String str21 = this.updatedOn;
        String str22 = this.updatedBy;
        String str23 = this.isDeleted;
        String str24 = this.isEdited;
        String str25 = this.reverseGeoCodeFailed;
        String str26 = this.imageUrl;
        String str27 = this.deliveryChargeInfo;
        List<i0> list = this.slaOptions;
        StringBuilder sbR = androidx.activity.a.r(i2, "MroChildAddress(id=", str, ", version=", ", name=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", mobile=", str3, ", address=");
        androidx.compose.ui.unit.a.z(sbR, str4, ", landmark=", str5, ", area=");
        androidx.compose.ui.unit.a.z(sbR, str6, ", flatNo=", str7, ", city=");
        androidx.compose.ui.unit.a.z(sbR, str8, ", lat=", str9, ", lng=");
        androidx.compose.ui.unit.a.z(sbR, str10, ", annotation=", str11, ", instructions=");
        androidx.compose.ui.unit.a.y(sbR, str12, ", addressCategory=", i3, ", userIntentAddressCategory=");
        com.swiggy.gandalf.widgets.v2.h.B(sbR, i4, ", assured=", z, ", rainMode=");
        androidx.camera.camera2.internal.l.B(i5, i6, ", deliveryValid=", ", estimatedSla=", sbR);
        androidx.camera.camera2.internal.l.B(i7, i8, ", estimatedSlaMin=", ", estimatedSlaMax=", sbR);
        com.swiggy.gandalf.widgets.v2.h.B(sbR, i9, ", recalculationRequired=", z2, ", slaMessage=");
        androidx.compose.ui.unit.a.z(sbR, str13, ", selectedSlaOption=", str14, ", deliveryDelayMessage=");
        androidx.compose.ui.unit.a.A(sbR, str15, ", selected=", z3, ", default=");
        androidx.camera.camera2.internal.l.B(i10, i11, ", sortScore=", ", userId=", sbR);
        androidx.compose.ui.unit.a.z(sbR, str16, ", alternateMobile=", str17, ", addressLine2=");
        androidx.compose.ui.unit.a.z(sbR, str18, ", voiceDirectionsS3Uri=", str19, ", isVerified=");
        androidx.compose.ui.unit.a.B(sbR, z4, ", createdOn=", str20, ", updatedOn=");
        androidx.compose.ui.unit.a.z(sbR, str21, ", updatedBy=", str22, ", isDeleted=");
        androidx.compose.ui.unit.a.z(sbR, str23, ", isEdited=", str24, ", reverseGeoCodeFailed=");
        androidx.compose.ui.unit.a.z(sbR, str25, ", imageUrl=", str26, ", deliveryChargeInfo=");
        return com.swiggy.gandalf.widgets.v2.h.q(sbR, str27, ", slaOptions=", list, ")");
    }
}
