package com.swiggy.presentation.dinersone.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÅ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b(\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b,\u0010+R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b-\u0010\u001fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b4\u0010\u001fR\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b5\u0010\u001fR\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b6\u0010\u001fR\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b7\u0010\u001f¨\u00068"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Lcom/squareup/wire/Message;", "", "", "distance_string", "address", "navigation_url", "lat", "long", "landmark_name", "Lcom/swiggy/presentation/dinersone/v1/City;", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "formatted_address", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "icon_url", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "additional_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "navigation_icon", EntityTileTextContainer.TITLE, "postal_code", "display_area_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/City;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getDistance_string", "()Ljava/lang/String;", "getAddress", "getNavigation_url", "getLat", "getLong", "getLandmark_name", "Lcom/swiggy/presentation/dinersone/v1/City;", "getCity", "()Lcom/swiggy/presentation/dinersone/v1/City;", "getFormatted_address", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "getIcon_url", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "getAdditional_info", "()Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getNavigation_icon", "getTitle", "getPostal_code", "getDisplay_area_name", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<LocationInfo> ADAPTER = new s1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LocationInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.LocationInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdditionalInfo#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final AdditionalInfo additional_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String address;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.City#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final City city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayAreaName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String display_area_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "distanceString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String distance_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "formattedAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String formatted_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "landmarkName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String landmark_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String long;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "navigationIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String navigation_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "navigationUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String navigation_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "postalCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String postal_code;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final TextInfo text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String title;

    public /* synthetic */ LocationInfo(String str, String str2, String str3, String str4, String str5, String str6, City city, String str7, TextInfo textInfo, TextInfo textInfo2, String str8, AdditionalInfo additionalInfo, Analytics analytics, String str9, String str10, String str11, String str12, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? null : city, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? null : textInfo, (i2 & 512) != 0 ? null : textInfo2, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : additionalInfo, (i2 & 4096) == 0 ? analytics : null, (i2 & 8192) != 0 ? "" : str9, (i2 & 16384) != 0 ? "" : str10, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str11, (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str12 : "", (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static LocationInfo a(LocationInfo locationInfo, City city, TextInfo textInfo, TextInfo textInfo2, AdditionalInfo additionalInfo, Analytics analytics, ByteString byteString) {
        String str = locationInfo.distance_string;
        String str2 = locationInfo.address;
        String str3 = locationInfo.navigation_url;
        String str4 = locationInfo.lat;
        String str5 = locationInfo.long;
        String str6 = locationInfo.landmark_name;
        String str7 = locationInfo.formatted_address;
        String str8 = locationInfo.icon_url;
        String str9 = locationInfo.navigation_icon;
        String str10 = locationInfo.title;
        String str11 = locationInfo.postal_code;
        String str12 = locationInfo.display_area_name;
        locationInfo.getClass();
        return new LocationInfo(str, str2, str3, str4, str5, str6, city, str7, textInfo, textInfo2, str8, additionalInfo, analytics, str9, str10, str11, str12, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocationInfo)) {
            return false;
        }
        LocationInfo locationInfo = (LocationInfo) obj;
        return Intrinsics.e(unknownFields(), locationInfo.unknownFields()) && Intrinsics.e(this.distance_string, locationInfo.distance_string) && Intrinsics.e(this.address, locationInfo.address) && Intrinsics.e(this.navigation_url, locationInfo.navigation_url) && Intrinsics.e(this.lat, locationInfo.lat) && Intrinsics.e(this.long, locationInfo.long) && Intrinsics.e(this.landmark_name, locationInfo.landmark_name) && Intrinsics.e(this.city, locationInfo.city) && Intrinsics.e(this.formatted_address, locationInfo.formatted_address) && Intrinsics.e(this.text, locationInfo.text) && Intrinsics.e(this.subtext, locationInfo.subtext) && Intrinsics.e(this.icon_url, locationInfo.icon_url) && Intrinsics.e(this.additional_info, locationInfo.additional_info) && Intrinsics.e(this.analytics, locationInfo.analytics) && Intrinsics.e(this.navigation_icon, locationInfo.navigation_icon) && Intrinsics.e(this.title, locationInfo.title) && Intrinsics.e(this.postal_code, locationInfo.postal_code) && Intrinsics.e(this.display_area_name, locationInfo.display_area_name);
    }

    public final AdditionalInfo getAdditional_info() {
        return this.additional_info;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final City getCity() {
        return this.city;
    }

    @NotNull
    public final String getDisplay_area_name() {
        return this.display_area_name;
    }

    @NotNull
    public final String getDistance_string() {
        return this.distance_string;
    }

    @NotNull
    public final String getFormatted_address() {
        return this.formatted_address;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    @NotNull
    public final String getLandmark_name() {
        return this.landmark_name;
    }

    @NotNull
    public final String getLat() {
        return this.lat;
    }

    @NotNull
    public final String getLong() {
        return this.long;
    }

    @NotNull
    public final String getNavigation_icon() {
        return this.navigation_icon;
    }

    @NotNull
    public final String getNavigation_url() {
        return this.navigation_url;
    }

    @NotNull
    public final String getPostal_code() {
        return this.postal_code;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
    }

    public final TextInfo getText() {
        return this.text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.distance_string), 37, this.address), 37, this.navigation_url), 37, this.lat), 37, this.long), 37, this.landmark_name);
        City city = this.city;
        int iB2 = defpackage.w.b((iB + (city != null ? city.hashCode() : 0)) * 37, 37, this.formatted_address);
        TextInfo textInfo = this.text;
        int iHashCode = (iB2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtext;
        int iB3 = defpackage.w.b((iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.icon_url);
        AdditionalInfo additionalInfo = this.additional_info;
        int iHashCode2 = (iB3 + (additionalInfo != null ? additionalInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = this.display_area_name.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.navigation_icon), 37, this.title), 37, this.postal_code);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("distance_string=", Internal.sanitize(this.distance_string), arrayList);
        com.google.android.gms.internal.ads.a.v("address=", Internal.sanitize(this.address), arrayList);
        com.google.android.gms.internal.ads.a.v("navigation_url=", Internal.sanitize(this.navigation_url), arrayList);
        com.google.android.gms.internal.ads.a.v("lat=", Internal.sanitize(this.lat), arrayList);
        com.google.android.gms.internal.ads.a.v("long=", Internal.sanitize(this.long), arrayList);
        com.google.android.gms.internal.ads.a.v("landmark_name=", Internal.sanitize(this.landmark_name), arrayList);
        City city = this.city;
        if (city != null) {
            arrayList.add("city=" + city);
        }
        com.google.android.gms.internal.ads.a.v("formatted_address=", Internal.sanitize(this.formatted_address), arrayList);
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtext;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("subtext=", textInfo2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        AdditionalInfo additionalInfo = this.additional_info;
        if (additionalInfo != null) {
            arrayList.add("additional_info=" + additionalInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("navigation_icon=", Internal.sanitize(this.navigation_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("postal_code=", Internal.sanitize(this.postal_code), arrayList);
        com.google.android.gms.internal.ads.a.v("display_area_name=", Internal.sanitize(this.display_area_name), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LocationInfo{", "}", null, 56);
    }

    public LocationInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public LocationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, City city, @NotNull String str7, TextInfo textInfo, TextInfo textInfo2, @NotNull String str8, AdditionalInfo additionalInfo, Analytics analytics, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.distance_string = str;
        this.address = str2;
        this.navigation_url = str3;
        this.lat = str4;
        this.long = str5;
        this.landmark_name = str6;
        this.city = city;
        this.formatted_address = str7;
        this.text = textInfo;
        this.subtext = textInfo2;
        this.icon_url = str8;
        this.additional_info = additionalInfo;
        this.analytics = analytics;
        this.navigation_icon = str9;
        this.title = str10;
        this.postal_code = str11;
        this.display_area_name = str12;
    }
}
