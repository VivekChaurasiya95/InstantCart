package in.swiggy.android.tejas.feature.address.model;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 ®\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002¯\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR$\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR$\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR$\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rR$\u0010#\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\t\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010\rR\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\rR$\u0010/\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR\"\u00103\u001a\u0002028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u0002028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b(\u00105\"\u0004\b9\u00107R$\u0010:\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\t\u001a\u0004\b;\u0010\u000b\"\u0004\b<\u0010\rR\"\u0010=\u001a\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010(\u001a\u0004\b=\u0010)\"\u0004\b>\u0010+R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER$\u0010I\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER$\u0010L\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\t\u001a\u0004\bM\u0010\u000b\"\u0004\bN\u0010\rR$\u0010O\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\t\u001a\u0004\bV\u0010\u000b\"\u0004\bW\u0010\rR\"\u0010X\u001a\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010(\u001a\u0004\bY\u0010)\"\u0004\bZ\u0010+R$\u0010[\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010\t\u001a\u0004\b\\\u0010\u000b\"\u0004\b]\u0010\rR$\u0010^\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010A\u001a\u0004\b_\u0010C\"\u0004\b`\u0010ER\"\u0010a\u001a\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010(\u001a\u0004\ba\u0010)\"\u0004\bb\u0010+R$\u0010d\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR$\u0010l\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010\t\u001a\u0004\bm\u0010\u000b\"\u0004\bn\u0010\rR$\u0010o\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010\t\u001a\u0004\bp\u0010\u000b\"\u0004\bq\u0010\rR*\u0010s\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010y\u001a\u0002028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010-\u001a\u0004\bz\u00105\"\u0004\b{\u00107R$\u0010|\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010A\u001a\u0004\b}\u0010C\"\u0004\b~\u0010ER+\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0081\u0001\u001a\u0006\b\u0087\u0001\u0010\u0083\u0001\"\u0006\b\u0088\u0001\u0010\u0085\u0001R&\u0010\u0089\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010(\u001a\u0005\b\u008a\u0001\u0010)\"\u0005\b\u008b\u0001\u0010+R-\u0010\u008c\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u001c\n\u0005\b\u008c\u0001\u0010-\u0012\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u00105\"\u0005\b\u008e\u0001\u00107R-\u0010\u0090\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u001c\n\u0005\b\u0090\u0001\u0010-\u0012\u0005\b\u0093\u0001\u0010\u0006\u001a\u0005\b\u0091\u0001\u00105\"\u0005\b\u0092\u0001\u00107R-\u0010\u0094\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u001c\n\u0005\b\u0094\u0001\u0010-\u0012\u0005\b\u0097\u0001\u0010\u0006\u001a\u0005\b\u0095\u0001\u00105\"\u0005\b\u0096\u0001\u00107R(\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010\t\u001a\u0005\b\u0099\u0001\u0010\u000b\"\u0005\b\u009a\u0001\u0010\rR(\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010\t\u001a\u0005\b\u009c\u0001\u0010\u000b\"\u0005\b\u009d\u0001\u0010\rR.\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010r8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010t\u001a\u0005\b\u009f\u0001\u0010v\"\u0005\b \u0001\u0010xR(\u0010¡\u0001\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010\t\u001a\u0005\b¢\u0001\u0010\u000b\"\u0005\b£\u0001\u0010\rR,\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R(\u0010«\u0001\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010\t\u001a\u0005\b¬\u0001\u0010\u000b\"\u0005\b\u00ad\u0001\u0010\r¨\u0006°\u0001"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/Address;", "", "", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "<init>", "()V", "", "name", "Ljava/lang/String;", "a0", "()Ljava/lang/String;", "Z0", "(Ljava/lang/String;)V", "landmark", "getLandmark", "S0", "addressLine2", "j", "t0", "directionsToReach", "G", "K0", "flatNo", "N", "N0", "id", "getId", "Q0", EntityTileTextContainer.AREA, "B", "z0", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "C", "A0", "addressString", "m", "v0", "", "isDefault", "Z", "()Z", "I0", "(Z)V", "contactNumber", "D", "B0", "alternateNumber", "n", "w0", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "T", "()D", "T0", "(D)V", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "U0", "postalCode", "c0", "b1", "isDeliveryValid", "J0", "", "estimatedSla", "Ljava/lang/Integer;", "L", "()Ljava/lang/Integer;", "M0", "(Ljava/lang/Integer;)V", "minEstimatedSla", "getMinEstimatedSla", "Y0", "maxEstimatedSla", "getMaxEstimatedSla", "V0", "slaMessageString", "d0", "setSlaMessageString", "reverseGeoCodeFailed", "Ljava/lang/Boolean;", "getReverseGeoCodeFailed", "()Ljava/lang/Boolean;", "e1", "(Ljava/lang/Boolean;)V", "annotationString", "o", "x0", "recalculationRequired", "getRecalculationRequired", "c1", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "setRestaurantId", "sortScore", "e0", "f1", "isListingSelected", "setListingSelected", "Lin/swiggy/android/tejas/feature/address/model/e;", "addressNudge", "Lin/swiggy/android/tejas/feature/address/model/e;", "l", "()Lin/swiggy/android/tejas/feature/address/model/e;", "setAddressNudge", "(Lin/swiggy/android/tejas/feature/address/model/e;)V", "annotationTag", "I", "subLocality", "f0", "h1", "voiceDirectionsUri", "m0", "p1", "", "imageS3Uris", "Ljava/util/List;", "R", "()Ljava/util/List;", "R0", "(Ljava/util/List;)V", "weightedOrderShareScore", "getWeightedOrderShareScore", "s1", "addressAccuracy", "h", "p0", "", "createdAt", "Ljava/lang/Long;", "F", "()Ljava/lang/Long;", "G0", "(Ljava/lang/Long;)V", "updatedAt", "j0", "m1", "isDormant", "n0", "L0", "haversineDistance", "getHaversineDistance", "setHaversineDistance", "getHaversineDistance$annotations", "proximityScore", "getProximityScore", "setProximityScore", "getProximityScore$annotations", "finalSortScore", "getFinalSortScore", "setFinalSortScore", "getFinalSortScore$annotations", "addressCategory", "i", "q0", "userIntentAddressCategory", "l0", "o1", "type", "getType", "l1", "floor", "O", "O0", "Lin/swiggy/android/tejas/feature/address/model/TowerInfo;", "towerInfo", "Lin/swiggy/android/tejas/feature/address/model/TowerInfo;", "i0", "()Lin/swiggy/android/tejas/feature/address/model/TowerInfo;", "k1", "(Lin/swiggy/android/tejas/feature/address/model/TowerInfo;)V", "poiName", "getPoiName", "a1", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Address implements Comparable<Object>, Parcelable, Serializable {

    @SerializedName(alternate = {"addressAccuracy"}, value = "address_accuracy")
    private Integer addressAccuracy;

    @SerializedName("addressCategory")
    private String addressCategory;

    @SerializedName(alternate = {"addressLine2"}, value = "address_line_2")
    private String addressLine2;

    @SerializedName(alternate = {"addressNudge"}, value = "address_nudge")
    private e addressNudge;

    @SerializedName("annotation")
    private String annotationString;

    @SerializedName(alternate = {"createdAt"}, value = "created_at")
    private Long createdAt;

    @SerializedName("instructions")
    private String directionsToReach;

    @SerializedName(alternate = {"estimatedSla"}, value = "estimated_sla")
    private Integer estimatedSla;
    private double finalSortScore;

    @SerializedName(alternate = {"flatNo"}, value = "flat_no")
    private String flatNo;

    @SerializedName("floor")
    private String floor;
    private double haversineDistance;

    @SerializedName(alternate = {"imageS3Uris"}, value = "image_s3_uris")
    private List<String> imageS3Uris;

    @SerializedName("default")
    private boolean isDefault;

    @SerializedName(alternate = {"deliveryValid"}, value = "delivery_valid")
    private boolean isDeliveryValid;
    private boolean isDormant;

    @SerializedName("selected")
    private boolean isListingSelected;

    @SerializedName("landmark")
    private String landmark;

    @SerializedName("lat")
    private double latitude;

    @SerializedName("lng")
    private double longitude;

    @SerializedName(alternate = {"estimatedSlaMax"}, value = "estimated_sla_max")
    private Integer maxEstimatedSla;

    @SerializedName(alternate = {"estimatedSlaMin"}, value = "estimated_sla_min")
    private Integer minEstimatedSla;

    @SerializedName("name")
    private String name;

    @SerializedName("poi_name")
    private String poiName;
    private double proximityScore;

    @SerializedName(alternate = {"recalculationRequired"}, value = "recalculation_required")
    private boolean recalculationRequired;

    @SerializedName(alternate = {DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID}, value = CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    private String restaurantId;

    @SerializedName(alternate = {"slaMessage"}, value = "sla_message")
    private String slaMessageString;

    @SerializedName(alternate = {"sortScore"}, value = "sort_score")
    private Integer sortScore;

    @SerializedName(alternate = {"subLocality"}, value = "sub_locality")
    private String subLocality;

    @SerializedName("tower_info")
    private TowerInfo towerInfo;

    @SerializedName("type")
    private List<String> type;

    @SerializedName(alternate = {"updatedAt"}, value = "updated_at")
    private Long updatedAt;

    @SerializedName("userIntentAddressCategory")
    private String userIntentAddressCategory;

    @SerializedName(alternate = {"voiceDirectionsS3Uri"}, value = "voice_directions_s3_uri")
    private String voiceDirectionsUri;

    @SerializedName(alternate = {"weightedOrderShareScore"}, value = "weighted_order_share_score")
    private double weightedOrderShareScore;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<Address> CREATOR = new b();

    @SerializedName("id")
    private String id = "";

    @SerializedName(EntityTileTextContainer.AREA)
    private String area = "";

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private String city = "";

    @SerializedName("address")
    private String addressString = "";

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    private String contactNumber = "";

    @SerializedName(alternate = {"alternateNumber"}, value = "alternate_number")
    private String alternateNumber = "";

    @SerializedName(alternate = {"postalCode"}, value = "postal_code")
    private String postalCode = "";

    @SerializedName(alternate = {"reverseGeoCodeFailed"}, value = "reverse_geo_code_failed")
    private Boolean reverseGeoCodeFailed = Boolean.FALSE;
    private int annotationTag = 3;

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return new Address();
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Address[i2];
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020  */
    /* JADX WARN: Code duplicated, block: B:18:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    public final int A() {
        String str;
        String str2 = this.userIntentAddressCategory;
        String str3 = null;
        if (str2 == null) {
            str = this.addressCategory;
            if (str != null && str.length() != 0) {
                str3 = str;
            }
            if (str3 == null) {
                str2 = this.annotationString;
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = str3;
            }
        } else {
            if (str2.length() == 0) {
                str2 = null;
            }
            if (str2 == null) {
                str = this.addressCategory;
                if (str != null) {
                    str3 = str;
                }
                if (str3 == null) {
                    str2 = this.annotationString;
                    if (str2 == null) {
                        str2 = "";
                    }
                } else {
                    str2 = str3;
                }
            }
        }
        if ("Home".equalsIgnoreCase(str2) || "Friends and Family".equalsIgnoreCase(str2)) {
            return 1;
        }
        return "Work".equalsIgnoreCase(str2) ? 2 : 3;
    }

    public final void A0(String str) {
        this.city = str;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    public final void B0(String str) {
        this.contactNumber = str;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getContactNumber() {
        return this.contactNumber;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getDirectionsToReach() {
        return this.directionsToReach;
    }

    public final void G0(Long l2) {
        this.createdAt = l2;
    }

    public final void I0(boolean z) {
        this.isDefault = z;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    public final String J() {
        String strM;
        String strO;
        String strO2;
        String str;
        String strO3 = com.bumptech.glide.d.e0(this.flatNo) ? androidx.camera.camera2.internal.l.o(this.flatNo, ", ") : "";
        if (com.bumptech.glide.d.e0(this.floor)) {
            c.INSTANCE.getClass();
            strM = w.m(c.a(), this.floor, ", ");
        } else {
            strM = "";
        }
        TowerInfo towerInfo = this.towerInfo;
        if (com.bumptech.glide.d.e0(towerInfo != null ? towerInfo.getName() : null)) {
            TowerInfo towerInfo2 = this.towerInfo;
            strO = androidx.camera.camera2.internal.l.o(towerInfo2 != null ? towerInfo2.getName() : null, ", ");
        } else {
            strO = "";
        }
        if (!com.bumptech.glide.d.e0(this.addressLine2)) {
            if (com.bumptech.glide.d.e0(this.landmark)) {
                str = this.landmark;
            } else {
                strO2 = "";
            }
            return com.bumptech.glide.d.C(strO3 + strM + strO + strO2 + (com.bumptech.glide.d.e0(this.area) ? androidx.camera.camera2.internal.l.o(this.area, ", ") : "") + this.addressString);
        }
        str = this.addressLine2;
        strO2 = androidx.camera.camera2.internal.l.o(str, ", ");
        if (com.bumptech.glide.d.e0(this.area)) {
        }
        return com.bumptech.glide.d.C(strO3 + strM + strO + strO2 + (com.bumptech.glide.d.e0(this.area) ? androidx.camera.camera2.internal.l.o(this.area, ", ") : "") + this.addressString);
    }

    public final void J0(boolean z) {
        this.isDeliveryValid = z;
    }

    public final String K() {
        String strValueOf;
        if (com.bumptech.glide.d.e0(this.flatNo)) {
            strValueOf = String.valueOf(this.flatNo);
        } else if (com.bumptech.glide.d.e0(this.addressLine2)) {
            strValueOf = String.valueOf(this.addressLine2);
        } else {
            strValueOf = com.bumptech.glide.d.e0(this.landmark) ? String.valueOf(this.landmark) : "";
        }
        return com.bumptech.glide.d.C(strValueOf);
    }

    public final void K0(String str) {
        this.directionsToReach = str;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Integer getEstimatedSla() {
        return this.estimatedSla;
    }

    public final void L0(boolean z) {
        this.isDormant = z;
    }

    public final void M0(Integer num) {
        this.estimatedSla = num;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final String getFlatNo() {
        return this.flatNo;
    }

    public final void N0(String str) {
        this.flatNo = str;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final String getFloor() {
        return this.floor;
    }

    public final void O0(String str) {
        this.floor = str;
    }

    public final void Q0(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final List getImageS3Uris() {
        return this.imageS3Uris;
    }

    public final void R0(List list) {
        this.imageS3Uris = list;
    }

    public final void S0(String str) {
        this.landmark = str;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    public final void T0(double d2) {
        this.latitude = d2;
    }

    public final void U0(double d2) {
        this.longitude = d2;
    }

    public final void V0(Integer num) {
        this.maxEstimatedSla = num;
    }

    public final Location Y() {
        Location location = new Location("");
        location.setLatitude(this.latitude);
        location.setLongitude(this.longitude);
        return location;
    }

    public final void Y0(Integer num) {
        this.minEstimatedSla = num;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final void Z0(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final void a1(String str) {
        this.poiName = str;
    }

    public final i b() {
        String str;
        i iVar = new i(0);
        iVar.x(this.addressString);
        iVar.B(this.city);
        iVar.A(this.area);
        iVar.D(this.flatNo);
        iVar.L(this.contactNumber);
        iVar.K(this.name);
        iVar.G(this.landmark);
        iVar.H(this.latitude);
        iVar.J(this.longitude);
        iVar.N(Intrinsics.e(this.reverseGeoCodeFailed, Boolean.TRUE));
        iVar.z(this.annotationString);
        iVar.w(this.addressLine2);
        iVar.C(this.directionsToReach);
        iVar.Q(this.voiceDirectionsUri);
        iVar.F(this.imageS3Uris);
        iVar.M(this.postalCode);
        iVar.y(this.alternateNumber);
        iVar.P(this.type);
        iVar.E(this.floor);
        iVar.O(this.towerInfo);
        int i2 = this.annotationTag;
        if (i2 == 1) {
            str = "Home";
        } else if (i2 != 2) {
            str = "Other";
            if (i2 != 3 && i2 == 4) {
                str = "Friends and Family";
            }
        } else {
            str = "Work";
        }
        iVar.v(str);
        return iVar;
    }

    public final void b1(String str) {
        this.postalCode = str;
    }

    public final i c() {
        String str;
        i iVar = new i(0);
        iVar.x(this.addressString);
        iVar.B(this.city);
        iVar.A(this.area);
        iVar.D(this.flatNo);
        iVar.L(this.contactNumber);
        iVar.K(this.name);
        iVar.G(this.landmark);
        iVar.H(this.latitude);
        iVar.J(this.longitude);
        iVar.N(Intrinsics.e(this.reverseGeoCodeFailed, Boolean.TRUE));
        iVar.z(this.annotationString);
        iVar.w(this.addressLine2);
        iVar.C(this.directionsToReach);
        iVar.Q(this.voiceDirectionsUri);
        iVar.F(this.imageS3Uris);
        iVar.M(this.postalCode);
        iVar.y(this.alternateNumber);
        iVar.P(this.type);
        iVar.E(this.floor);
        iVar.O(this.towerInfo);
        int i2 = this.annotationTag;
        if (i2 != 1) {
            str = i2 != 2 ? "Other" : "Work";
        } else {
            str = "Home";
        }
        iVar.v(str);
        return iVar;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    public final void c1(boolean z) {
        this.recalculationRequired = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        obj.getClass();
        int i2 = this.annotationTag - ((Address) obj).annotationTag;
        if (i2 > 0) {
            return 1;
        }
        return i2 < 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final String getSlaMessageString() {
        return this.slaMessageString;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final k e() {
        String str;
        k kVar = new k(0);
        kVar.T(this.id);
        kVar.x(this.addressString);
        kVar.A(this.area);
        kVar.D(this.flatNo);
        kVar.L(this.contactNumber);
        kVar.K(this.name);
        kVar.G(this.landmark);
        kVar.H(this.latitude);
        kVar.J(this.longitude);
        Boolean bool = this.reverseGeoCodeFailed;
        kVar.N(bool != null ? bool.booleanValue() : false);
        kVar.B(this.city);
        kVar.z(this.annotationString);
        kVar.w(this.addressLine2);
        kVar.C(this.directionsToReach);
        kVar.Q(this.voiceDirectionsUri);
        kVar.F(this.imageS3Uris);
        kVar.M(this.postalCode);
        kVar.y(this.alternateNumber);
        kVar.P(this.type);
        kVar.E(this.floor);
        kVar.O(this.towerInfo);
        int i2 = this.annotationTag;
        if (i2 == 1) {
            str = "Home";
        } else if (i2 != 2) {
            str = "Other";
            if (i2 != 3 && i2 == 4) {
                str = "Friends and Family";
            }
        } else {
            str = "Work";
        }
        kVar.v(str);
        return kVar;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final Integer getSortScore() {
        return this.sortScore;
    }

    public final void e1(Boolean bool) {
        this.reverseGeoCodeFailed = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Address.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        Address address = (Address) obj;
        return Intrinsics.e(this.name, address.name) && Intrinsics.e(this.landmark, address.landmark) && Intrinsics.e(this.flatNo, address.flatNo) && Intrinsics.e(this.id, address.id) && Intrinsics.e(this.area, address.area) && Intrinsics.e(this.city, address.city) && Intrinsics.e(this.floor, address.floor) && Intrinsics.e(this.towerInfo, address.towerInfo) && Intrinsics.e(this.addressString, address.addressString) && this.isDefault == address.isDefault && Intrinsics.e(this.contactNumber, address.contactNumber) && this.latitude == address.latitude && this.longitude == address.longitude && this.isDeliveryValid == address.isDeliveryValid && Intrinsics.e(this.estimatedSla, address.estimatedSla) && Intrinsics.e(this.minEstimatedSla, address.minEstimatedSla) && Intrinsics.e(this.maxEstimatedSla, address.maxEstimatedSla) && Intrinsics.e(this.slaMessageString, address.slaMessageString) && Intrinsics.e(this.reverseGeoCodeFailed, address.reverseGeoCodeFailed) && Intrinsics.e(this.annotationString, address.annotationString) && this.recalculationRequired == address.recalculationRequired && this.annotationTag == address.annotationTag && Intrinsics.e(this.subLocality, address.subLocality) && Intrinsics.e(this.voiceDirectionsUri, address.voiceDirectionsUri) && this.weightedOrderShareScore == address.weightedOrderShareScore && Intrinsics.e(this.postalCode, address.postalCode) && Intrinsics.e(this.addressCategory, address.addressCategory) && Intrinsics.e(this.userIntentAddressCategory, address.userIntentAddressCategory) && Intrinsics.e(this.type, address.type);
    }

    public final k f() {
        String str;
        k kVar = new k(0);
        kVar.T(this.id);
        kVar.x(this.addressString);
        kVar.A(this.area);
        kVar.D(this.flatNo);
        kVar.L(this.contactNumber);
        kVar.K(this.name);
        kVar.G(this.landmark);
        kVar.H(this.latitude);
        kVar.J(this.longitude);
        Boolean bool = this.reverseGeoCodeFailed;
        kVar.N(bool != null ? bool.booleanValue() : false);
        kVar.B(this.city);
        kVar.z(this.annotationString);
        kVar.w(this.addressLine2);
        kVar.C(this.directionsToReach);
        kVar.Q(this.voiceDirectionsUri);
        kVar.F(this.imageS3Uris);
        kVar.M(this.postalCode);
        kVar.y(this.alternateNumber);
        kVar.P(this.type);
        kVar.E(this.floor);
        kVar.O(this.towerInfo);
        int i2 = this.annotationTag;
        if (i2 != 1) {
            str = i2 != 2 ? "Other" : "Work";
        } else {
            str = "Home";
        }
        kVar.v(str);
        return kVar;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final String getSubLocality() {
        return this.subLocality;
    }

    public final void f1(Integer num) {
        this.sortScore = num;
    }

    public final k g() {
        k kVar = new k(0);
        kVar.T(this.id);
        kVar.C(this.directionsToReach);
        kVar.Q(this.voiceDirectionsUri);
        kVar.F(this.imageS3Uris);
        return kVar;
    }

    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getAddressAccuracy() {
        return this.addressAccuracy;
    }

    public final void h1(String str) {
        this.subLocality = str;
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = ((-863894366) + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.landmark;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.flatNo;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.id;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.area;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.city;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.floor;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        TowerInfo towerInfo = this.towerInfo;
        int iHashCode8 = (iHashCode7 + (towerInfo != null ? towerInfo.hashCode() : 0)) * 31;
        String str8 = this.addressString;
        int iC = w.c((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31, 31, this.isDefault);
        String str9 = this.contactNumber;
        int iC2 = w.c(a1.b(this.longitude, a1.b(this.latitude, (iC + (str9 != null ? str9.hashCode() : 0)) * 31, 31), 31), 31, this.isDeliveryValid);
        Integer num = this.estimatedSla;
        int iIntValue = (iC2 + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.minEstimatedSla;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.maxEstimatedSla;
        int iIntValue3 = (iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31;
        String str10 = this.slaMessageString;
        int iHashCode9 = (iIntValue3 + (str10 != null ? str10.hashCode() : 0)) * 31;
        Boolean bool = this.reverseGeoCodeFailed;
        int iHashCode10 = (iHashCode9 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str11 = this.annotationString;
        int iC3 = (w.c((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31, 31, this.recalculationRequired) + this.annotationTag) * 31;
        String str12 = this.subLocality;
        int iHashCode11 = (iC3 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.postalCode;
        int iHashCode12 = (iHashCode11 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.addressCategory;
        int iHashCode13 = (iHashCode12 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.userIntentAddressCategory;
        int iHashCode14 = (iHashCode13 + (str15 != null ? str15.hashCode() : 0)) * 31;
        List<String> list = this.type;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getAddressCategory() {
        return this.addressCategory;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final TowerInfo getTowerInfo() {
        return this.towerInfo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final void k1(TowerInfo towerInfo) {
        this.towerInfo = towerInfo;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final e getAddressNudge() {
        return this.addressNudge;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final String getUserIntentAddressCategory() {
        return this.userIntentAddressCategory;
    }

    public final void l1(List list) {
        this.type = list;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getAddressString() {
        return this.addressString;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final String getVoiceDirectionsUri() {
        return this.voiceDirectionsUri;
    }

    public final void m1(Long l2) {
        this.updatedAt = l2;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getAlternateNumber() {
        return this.alternateNumber;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final boolean getIsDormant() {
        return this.isDormant;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getAnnotationString() {
        return this.annotationString;
    }

    public final void o1(String str) {
        this.userIntentAddressCategory = str;
    }

    public final int p() {
        String str = this.annotationString;
        if (str == null) {
            str = "";
        }
        String str2 = this.addressCategory;
        if (str2 != null) {
            if (str2.length() == 0) {
                str2 = null;
            }
            if (str2 != null) {
                str = str2;
            }
        }
        if ("Home".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("Work".equalsIgnoreCase(str)) {
            return 2;
        }
        return "Friends and Family".equalsIgnoreCase(str) ? 4 : 3;
    }

    public final void p0(Integer num) {
        this.addressAccuracy = num;
    }

    public final void p1(String str) {
        this.voiceDirectionsUri = str;
    }

    public final void q0(String str) {
        this.addressCategory = str;
    }

    public final void s1(double d2) {
        this.weightedOrderShareScore = d2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    public final String t() {
        String str = this.annotationString;
        if (str == null) {
            str = "";
        }
        String str2 = this.addressCategory;
        if (str2 == null) {
            str2 = str;
        } else {
            if (str2.length() == 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = str;
            }
        }
        String str3 = this.addressCategory;
        if (str3 == null || str3.length() == 0) {
            if ("Home".equalsIgnoreCase(str)) {
                return "Home";
            }
            if ("Work".equalsIgnoreCase(str)) {
                return "Work";
            }
            if ("Friends and Family".equalsIgnoreCase(str)) {
                return "Friends and Family";
            }
            return str.length() > 0 ? str : "Other";
        }
        if ("Home".equalsIgnoreCase(str2)) {
            return "Home";
        }
        if ("Work".equalsIgnoreCase(str2)) {
            return "Work";
        }
        if ("Friends and Family".equalsIgnoreCase(str2)) {
            return "Friends and Family";
        }
        return (!"Other".equalsIgnoreCase(str2) || str.length() <= 0) ? "Other" : str;
    }

    public final void t0(String str) {
        this.addressLine2 = str;
    }

    public final String t1() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public final in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b u1() {
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar = new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b();
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g gVar = new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g(0);
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e eVar = new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e(null, null);
        gVar.c(this.latitude);
        gVar.d(this.longitude);
        eVar.b(gVar);
        bVar.u(this.subLocality);
        bVar.q(J());
        bVar.s(this.area);
        bVar.r(eVar);
        bVar.p(this.city);
        bVar.o(this.area);
        return bVar;
    }

    public final void v0(String str) {
        this.addressString = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    public final Address v1() {
        Address address = (Address) m.t().a(t1(), Address.class);
        String strValueOf = this.addressCategory;
        String strValueOf2 = null;
        if (strValueOf != null) {
            if (!TextUtils.isDigitsOnly(strValueOf)) {
                switch (strValueOf) {
                    case "Friends and Family":
                        strValueOf = String.valueOf(AddressCategory.ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE.f26916a);
                        break;
                    case "Home":
                        strValueOf = String.valueOf(AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE.f26916a);
                        break;
                    case "Work":
                        strValueOf = String.valueOf(AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE.f26916a);
                        break;
                    case "Other":
                        strValueOf = String.valueOf(AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE.f26916a);
                        break;
                    default:
                        strValueOf = String.valueOf(AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE.f26916a);
                        break;
                }
            }
        } else {
            strValueOf = null;
        }
        address.addressCategory = strValueOf;
        String str = this.userIntentAddressCategory;
        if (str != null) {
            if (TextUtils.isDigitsOnly(str)) {
                strValueOf2 = str;
            } else if (str.equals("Home")) {
                strValueOf2 = String.valueOf(AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE.f26916a);
            } else {
                strValueOf2 = str.equals("Work") ? String.valueOf(AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE.f26916a) : String.valueOf(AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE.f26916a);
            }
        }
        address.userIntentAddressCategory = strValueOf2;
        return address;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    public final String w() {
        String str = this.annotationString;
        if (str == null) {
            str = "";
        }
        String str2 = this.addressCategory;
        if (str2 == null) {
            str2 = str;
        } else {
            if (str2.length() == 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = str;
            }
        }
        String str3 = this.addressCategory;
        if (str3 == null || str3.length() == 0) {
            if ("Home".equalsIgnoreCase(str)) {
                return "Home";
            }
            if ("Work".equalsIgnoreCase(str)) {
                return "Work";
            }
            if (!"Friends and Family".equalsIgnoreCase(str)) {
                return str.length() > 0 ? str : "Other";
            }
            String str4 = this.name;
            return str4 == null ? "Friends and Family" : str4;
        }
        if ("Home".equalsIgnoreCase(str2)) {
            return "Home";
        }
        if ("Work".equalsIgnoreCase(str2)) {
            return "Work";
        }
        if (!"Friends and Family".equalsIgnoreCase(str2)) {
            return (!"Other".equalsIgnoreCase(str2) || str.length() <= 0) ? "Other" : str;
        }
        String str5 = this.name;
        return str5 == null ? "Friends and Family" : str5;
    }

    public final void w0(String str) {
        this.alternateNumber = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(1);
    }

    public final String x() {
        String str = this.userIntentAddressCategory;
        if (str == null || str.length() == 0) {
            return w();
        }
        String str2 = this.annotationString;
        if (str2 == null) {
            str2 = "";
        }
        return str2.length() == 0 ? w() : str2;
    }

    public final void x0(String str) {
        this.annotationString = str;
    }

    public final String y() {
        String str = this.annotationString;
        if (str == null) {
            str = "";
        }
        String str2 = this.addressCategory;
        if (str2 != null) {
            if (str2.length() == 0) {
                str2 = null;
            }
            if (str2 != null) {
                str = str2;
            }
        }
        if ("Home".equalsIgnoreCase(str)) {
            return "Home";
        }
        if ("Work".equalsIgnoreCase(str)) {
            return "Work";
        }
        return "Friends and Family".equalsIgnoreCase(str) ? "Friends and Family" : "Other";
    }

    public final void y0(int i2) {
        this.annotationTag = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0017  */
    /* JADX WARN: Code duplicated, block: B:21:0x0026  */
    public final String z() {
        String str;
        String str2 = this.annotationString;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.userIntentAddressCategory;
        String str4 = null;
        if (str3 == null) {
            str = this.addressCategory;
            if (str != null && str.length() != 0) {
                str4 = str;
            }
            if (str4 != null) {
                str2 = str4;
            }
        } else {
            if (str3.length() == 0) {
                str3 = null;
            }
            if (str3 == null) {
                str = this.addressCategory;
                if (str != null) {
                    str4 = str;
                }
                if (str4 != null) {
                    str2 = str4;
                }
            } else {
                str2 = str3;
            }
        }
        if ("Home".equalsIgnoreCase(str2) || "Friends and Family".equalsIgnoreCase(str2)) {
            return "Home";
        }
        return "Work".equalsIgnoreCase(str2) ? "Work" : "Other";
    }

    public final void z0(String str) {
        this.area = str;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.address.model.Address$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static void a(Address address, GeocodedAddress geocodedAddress) {
            address.getClass();
            address.T0(geocodedAddress.getLatitude());
            address.U0(geocodedAddress.getLongitude());
            address.A0(geocodedAddress.getCity());
            address.h1(geocodedAddress.getSubLocality());
            address.b1(geocodedAddress.getPostalCode());
            address.z0(geocodedAddress.b());
            address.v0(com.bumptech.glide.d.e0(geocodedAddress.getRoofTopArea()) ? geocodedAddress.getRoofTopArea() : geocodedAddress.e());
        }

        private Companion() {
        }
    }
}
