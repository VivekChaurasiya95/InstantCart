package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\b\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Station;", "Lcom/squareup/wire/Message;", "", "", "station_id", "station_name", "arrival_timestamp", "", "is_selected", "favourite_badge", "Lcom/swiggy/gandalf/widgets/v2/Serviceability;", "serviceability", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Serviceability;Lokio/ByteString;)V", "Ljava/lang/String;", "getStation_id", "()Ljava/lang/String;", "getStation_name", "getArrival_timestamp", "Z", "()Z", "getFavourite_badge", "Lcom/swiggy/gandalf/widgets/v2/Serviceability;", "getServiceability", "()Lcom/swiggy/gandalf/widgets/v2/Serviceability;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Station extends Message {

    @NotNull
    public static final ProtoAdapter<Station> ADAPTER = new gm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Station.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Station", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/irctc_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "arrivalTimestamp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String arrival_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "favouriteBadge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String favourite_badge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_selected;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Serviceability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Serviceability serviceability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "stationId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String station_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "stationName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String station_name;

    public /* synthetic */ Station(String str, String str2, String str3, boolean z, String str4, Serviceability serviceability, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : serviceability, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Station a(Station station, Serviceability serviceability, ByteString byteString) {
        String str = station.station_id;
        String str2 = station.station_name;
        String str3 = station.arrival_timestamp;
        boolean z = station.is_selected;
        String str4 = station.favourite_badge;
        station.getClass();
        return new Station(str, str2, str3, z, str4, serviceability, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Station)) {
            return false;
        }
        Station station = (Station) obj;
        return Intrinsics.e(unknownFields(), station.unknownFields()) && Intrinsics.e(this.station_id, station.station_id) && Intrinsics.e(this.station_name, station.station_name) && Intrinsics.e(this.arrival_timestamp, station.arrival_timestamp) && this.is_selected == station.is_selected && Intrinsics.e(this.favourite_badge, station.favourite_badge) && Intrinsics.e(this.serviceability, station.serviceability);
    }

    @NotNull
    public final String getArrival_timestamp() {
        return this.arrival_timestamp;
    }

    @NotNull
    public final String getFavourite_badge() {
        return this.favourite_badge;
    }

    public final Serviceability getServiceability() {
        return this.serviceability;
    }

    @NotNull
    public final String getStation_id() {
        return this.station_id;
    }

    @NotNull
    public final String getStation_name() {
        return this.station_name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.station_id), 37, this.station_name), 37, this.arrival_timestamp), 37, this.is_selected), 37, this.favourite_badge);
        Serviceability serviceability = this.serviceability;
        int iHashCode = iB + (serviceability != null ? serviceability.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final boolean getIs_selected() {
        return this.is_selected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("station_id=", Internal.sanitize(this.station_id), arrayList);
        com.google.android.gms.internal.ads.a.v("station_name=", Internal.sanitize(this.station_name), arrayList);
        com.google.android.gms.internal.ads.a.v("arrival_timestamp=", Internal.sanitize(this.arrival_timestamp), arrayList);
        com.appsflyer.internal.k.y("is_selected=", arrayList, this.is_selected);
        com.google.android.gms.internal.ads.a.v("favourite_badge=", Internal.sanitize(this.favourite_badge), arrayList);
        Serviceability serviceability = this.serviceability;
        if (serviceability != null) {
            arrayList.add("serviceability=" + serviceability);
        }
        return CollectionsKt.b0(arrayList, ", ", "Station{", "}", null, 56);
    }

    public Station() {
        this(null, null, null, false, null, null, null, 127, null);
    }

    public Station(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, Serviceability serviceability, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.station_id = str;
        this.station_name = str2;
        this.arrival_timestamp = str3;
        this.is_selected = z;
        this.favourite_badge = str4;
        this.serviceability = serviceability;
    }
}
