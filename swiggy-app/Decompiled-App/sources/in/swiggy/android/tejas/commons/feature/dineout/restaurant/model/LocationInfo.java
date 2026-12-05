package in.swiggy.android.tejas.commons.feature.dineout.restaurant.model;

import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.City;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003J¥\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006<"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "", "distanceString", "", "address", "formattedAddress", "navigationUrl", "lat", "long", "landmarkName", b.CITY, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/City;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "iconUrl", "additionalInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/City;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getDistanceString", "()Ljava/lang/String;", "getAddress", "getFormattedAddress", "getNavigationUrl", "getLat", "getLong", "getLandmarkName", "getCity", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/City;", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getIconUrl", "getAdditionalInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocationInfo {
    private final AdditionalInfoData additionalInfo;
    private final String address;
    private final AnalyticsData analytics;
    private final City city;
    private final String distanceString;
    private final String formattedAddress;
    private final String iconUrl;
    private final String landmarkName;
    private final String lat;
    private final String long;
    private final String navigationUrl;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;

    public /* synthetic */ LocationInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, City city, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str8, AdditionalInfoData additionalInfoData, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : city, (i2 & 256) != 0 ? null : textInfoV2, (i2 & 512) != 0 ? null : textInfoV3, (i2 & 1024) != 0 ? null : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : additionalInfoData, (i2 & 4096) != 0 ? null : analyticsData);
    }

    public static /* synthetic */ LocationInfo copy$default(LocationInfo locationInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, City city, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str8, AdditionalInfoData additionalInfoData, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = locationInfo.distanceString;
        }
        return locationInfo.copy(str, (i2 & 2) != 0 ? locationInfo.address : str2, (i2 & 4) != 0 ? locationInfo.formattedAddress : str3, (i2 & 8) != 0 ? locationInfo.navigationUrl : str4, (i2 & 16) != 0 ? locationInfo.lat : str5, (i2 & 32) != 0 ? locationInfo.long : str6, (i2 & 64) != 0 ? locationInfo.landmarkName : str7, (i2 & 128) != 0 ? locationInfo.city : city, (i2 & 256) != 0 ? locationInfo.text : textInfoV2, (i2 & 512) != 0 ? locationInfo.subText : textInfoV3, (i2 & 1024) != 0 ? locationInfo.iconUrl : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? locationInfo.additionalInfo : additionalInfoData, (i2 & 4096) != 0 ? locationInfo.analytics : analyticsData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDistanceString() {
        return this.distanceString;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AdditionalInfoData getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNavigationUrl() {
        return this.navigationUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLong() {
        return this.long;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLandmarkName() {
        return this.landmarkName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final City getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    @NotNull
    public final LocationInfo copy(String distanceString, String address, String formattedAddress, String navigationUrl, String lat, String str, String landmarkName, City city, TextInfoV2 text, TextInfoV2 subText, String iconUrl, AdditionalInfoData additionalInfo, AnalyticsData analytics) {
        return new LocationInfo(distanceString, address, formattedAddress, navigationUrl, lat, str, landmarkName, city, text, subText, iconUrl, additionalInfo, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationInfo)) {
            return false;
        }
        LocationInfo locationInfo = (LocationInfo) other;
        return Intrinsics.e(this.distanceString, locationInfo.distanceString) && Intrinsics.e(this.address, locationInfo.address) && Intrinsics.e(this.formattedAddress, locationInfo.formattedAddress) && Intrinsics.e(this.navigationUrl, locationInfo.navigationUrl) && Intrinsics.e(this.lat, locationInfo.lat) && Intrinsics.e(this.long, locationInfo.long) && Intrinsics.e(this.landmarkName, locationInfo.landmarkName) && Intrinsics.e(this.city, locationInfo.city) && Intrinsics.e(this.text, locationInfo.text) && Intrinsics.e(this.subText, locationInfo.subText) && Intrinsics.e(this.iconUrl, locationInfo.iconUrl) && Intrinsics.e(this.additionalInfo, locationInfo.additionalInfo) && Intrinsics.e(this.analytics, locationInfo.analytics);
    }

    public final AdditionalInfoData getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final String getAddress() {
        return this.address;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final City getCity() {
        return this.city;
    }

    public final String getDistanceString() {
        return this.distanceString;
    }

    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLandmarkName() {
        return this.landmarkName;
    }

    public final String getLat() {
        return this.lat;
    }

    public final String getLong() {
        return this.long;
    }

    public final String getNavigationUrl() {
        return this.navigationUrl;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.distanceString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.address;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedAddress;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.navigationUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lat;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.long;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.landmarkName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        City city = this.city;
        int iHashCode8 = (iHashCode7 + (city == null ? 0 : city.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode9 = (iHashCode8 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.subText;
        int iHashCode10 = (iHashCode9 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str8 = this.iconUrl;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        AdditionalInfoData additionalInfoData = this.additionalInfo;
        int iHashCode12 = (iHashCode11 + (additionalInfoData == null ? 0 : additionalInfoData.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode12 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.distanceString;
        String str2 = this.address;
        String str3 = this.formattedAddress;
        String str4 = this.navigationUrl;
        String str5 = this.lat;
        String str6 = this.long;
        String str7 = this.landmarkName;
        City city = this.city;
        TextInfoV2 textInfoV2 = this.text;
        TextInfoV2 textInfoV3 = this.subText;
        String str8 = this.iconUrl;
        AdditionalInfoData additionalInfoData = this.additionalInfo;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("LocationInfo(distanceString=", str, ", address=", str2, ", formattedAddress=");
        a.z(sbW, str3, ", navigationUrl=", str4, ", lat=");
        a.z(sbW, str5, ", long=", str6, ", landmarkName=");
        sbW.append(str7);
        sbW.append(", city=");
        sbW.append(city);
        sbW.append(", text=");
        sbW.append(textInfoV2);
        sbW.append(", subText=");
        sbW.append(textInfoV3);
        sbW.append(", iconUrl=");
        sbW.append(str8);
        sbW.append(", additionalInfo=");
        sbW.append(additionalInfoData);
        sbW.append(", analytics=");
        return x0.m(sbW, analyticsData, ")");
    }

    public LocationInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, City city, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str8, AdditionalInfoData additionalInfoData, AnalyticsData analyticsData) {
        this.distanceString = str;
        this.address = str2;
        this.formattedAddress = str3;
        this.navigationUrl = str4;
        this.lat = str5;
        this.long = str6;
        this.landmarkName = str7;
        this.city = city;
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.iconUrl = str8;
        this.additionalInfo = additionalInfoData;
        this.analytics = analyticsData;
    }

    public LocationInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }
}
