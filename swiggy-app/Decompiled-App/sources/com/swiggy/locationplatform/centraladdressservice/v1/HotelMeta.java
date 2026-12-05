package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/HotelMeta;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalHours;", "operational_hours", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "operational_status", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "getOperational_status", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "Ljava/util/List;", "getOperational_hours", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HotelMeta extends Message {

    @NotNull
    public static final ProtoAdapter<HotelMeta> ADAPTER = new g0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HotelMeta.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.HotelMeta", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.OperationalHours#ADAPTER", jsonName = "operationalHours", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<OperationalHours> operational_hours;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.OperationalStatus#ADAPTER", jsonName = "operationalStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final OperationalStatus operational_status;

    public HotelMeta(List list, OperationalStatus operationalStatus, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? OperationalStatus.OPERATIONAL_STATUS_INVALID.INSTANCE : operationalStatus, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static HotelMeta a(HotelMeta hotelMeta, List list, ByteString byteString) {
        OperationalStatus operationalStatus = hotelMeta.operational_status;
        hotelMeta.getClass();
        return new HotelMeta(list, operationalStatus, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotelMeta)) {
            return false;
        }
        HotelMeta hotelMeta = (HotelMeta) obj;
        return Intrinsics.e(unknownFields(), hotelMeta.unknownFields()) && Intrinsics.e(this.operational_hours, hotelMeta.operational_hours) && Intrinsics.e(this.operational_status, hotelMeta.operational_status);
    }

    @NotNull
    public final List<OperationalHours> getOperational_hours() {
        return this.operational_hours;
    }

    @NotNull
    public final OperationalStatus getOperational_status() {
        return this.operational_status;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.operational_status.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.operational_hours);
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
        if (!this.operational_hours.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("operational_hours=", arrayList, this.operational_hours);
        }
        arrayList.add("operational_status=" + this.operational_status);
        return CollectionsKt.b0(arrayList, ", ", "HotelMeta{", "}", null, 56);
    }

    public HotelMeta(@NotNull List<OperationalHours> list, @NotNull OperationalStatus operationalStatus, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.operational_status = operationalStatus;
        this.operational_hours = Internal.immutableCopyOf("operational_hours", list);
    }

    public HotelMeta() {
        this(null, null, null, 7, null);
    }
}
