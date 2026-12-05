package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetLocationInfo;", "Lcom/squareup/wire/Message;", "", "", "distance_string", "address", "navigation_url", "lat", "long", "landmark_name", "Lcom/swiggy/presentation/food/v2/StackedWidgetCity;", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "formatted_address", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StackedWidgetCity;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getDistance_string", "()Ljava/lang/String;", "getAddress", "getNavigation_url", "getLat", "getLong", "getLandmark_name", "Lcom/swiggy/presentation/food/v2/StackedWidgetCity;", "getCity", "()Lcom/swiggy/presentation/food/v2/StackedWidgetCity;", "getFormatted_address", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetLocationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetLocationInfo> ADAPTER = new bc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetLocationInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetLocationInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String address;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetCity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final StackedWidgetCity city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "distanceString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String distance_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "formattedAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String formatted_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "landmarkName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String landmark_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String long;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "navigationUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String navigation_url;

    public /* synthetic */ StackedWidgetLocationInfo(String str, String str2, String str3, String str4, String str5, String str6, StackedWidgetCity stackedWidgetCity, String str7, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? null : stackedWidgetCity, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidgetLocationInfo a(StackedWidgetLocationInfo stackedWidgetLocationInfo, StackedWidgetCity stackedWidgetCity, ByteString byteString) {
        String str = stackedWidgetLocationInfo.distance_string;
        String str2 = stackedWidgetLocationInfo.address;
        String str3 = stackedWidgetLocationInfo.navigation_url;
        String str4 = stackedWidgetLocationInfo.lat;
        String str5 = stackedWidgetLocationInfo.long;
        String str6 = stackedWidgetLocationInfo.landmark_name;
        String str7 = stackedWidgetLocationInfo.formatted_address;
        stackedWidgetLocationInfo.getClass();
        return new StackedWidgetLocationInfo(str, str2, str3, str4, str5, str6, stackedWidgetCity, str7, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetLocationInfo)) {
            return false;
        }
        StackedWidgetLocationInfo stackedWidgetLocationInfo = (StackedWidgetLocationInfo) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetLocationInfo.unknownFields()) && Intrinsics.e(this.distance_string, stackedWidgetLocationInfo.distance_string) && Intrinsics.e(this.address, stackedWidgetLocationInfo.address) && Intrinsics.e(this.navigation_url, stackedWidgetLocationInfo.navigation_url) && Intrinsics.e(this.lat, stackedWidgetLocationInfo.lat) && Intrinsics.e(this.long, stackedWidgetLocationInfo.long) && Intrinsics.e(this.landmark_name, stackedWidgetLocationInfo.landmark_name) && Intrinsics.e(this.city, stackedWidgetLocationInfo.city) && Intrinsics.e(this.formatted_address, stackedWidgetLocationInfo.formatted_address);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    public final StackedWidgetCity getCity() {
        return this.city;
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
    public final String getNavigation_url() {
        return this.navigation_url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.distance_string), 37, this.address), 37, this.navigation_url), 37, this.lat), 37, this.long), 37, this.landmark_name);
        StackedWidgetCity stackedWidgetCity = this.city;
        int iHashCode = this.formatted_address.hashCode() + ((iB + (stackedWidgetCity != null ? stackedWidgetCity.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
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
        StackedWidgetCity stackedWidgetCity = this.city;
        if (stackedWidgetCity != null) {
            arrayList.add("city=" + stackedWidgetCity);
        }
        com.google.android.gms.internal.ads.a.v("formatted_address=", Internal.sanitize(this.formatted_address), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetLocationInfo{", "}", null, 56);
    }

    public StackedWidgetLocationInfo() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public StackedWidgetLocationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, StackedWidgetCity stackedWidgetCity, @NotNull String str7, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.distance_string = str;
        this.address = str2;
        this.navigation_url = str3;
        this.lat = str4;
        this.long = str5;
        this.landmark_name = str6;
        this.city = stackedWidgetCity;
        this.formatted_address = str7;
    }
}
