package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import j$.time.Instant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalHours;", "Lcom/squareup/wire/Message;", "", "", "day_of_week", "j$/time/Instant", "Lcom/squareup/wire/Instant;", "opening_time", "closing_time", "Lokio/ByteString;", "unknownFields", "<init>", "(ILj$/time/Instant;Lj$/time/Instant;Lokio/ByteString;)V", "I", "getDay_of_week", "()I", "Lj$/time/Instant;", "getOpening_time", "()Lj$/time/Instant;", "getClosing_time", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OperationalHours extends Message {

    @NotNull
    public static final ProtoAdapter<OperationalHours> ADAPTER = new q0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OperationalHours.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.OperationalHours", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "closingTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Instant closing_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "dayOfWeek", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int day_of_week;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "openingTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Instant opening_time;

    public /* synthetic */ OperationalHours(int i2, Instant instant, Instant instant2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : instant, (i3 & 4) != 0 ? null : instant2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static OperationalHours a(OperationalHours operationalHours, Instant instant, Instant instant2, ByteString byteString) {
        int i2 = operationalHours.day_of_week;
        operationalHours.getClass();
        return new OperationalHours(i2, instant, instant2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OperationalHours)) {
            return false;
        }
        OperationalHours operationalHours = (OperationalHours) obj;
        return Intrinsics.e(unknownFields(), operationalHours.unknownFields()) && this.day_of_week == operationalHours.day_of_week && Intrinsics.e(this.opening_time, operationalHours.opening_time) && Intrinsics.e(this.closing_time, operationalHours.closing_time);
    }

    public final Instant getClosing_time() {
        return this.closing_time;
    }

    public final int getDay_of_week() {
        return this.day_of_week;
    }

    public final Instant getOpening_time() {
        return this.opening_time;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.day_of_week, unknownFields().hashCode() * 37, 37);
        Instant instant = this.opening_time;
        int iHashCode = (iB + (instant != null ? instant.hashCode() : 0)) * 37;
        Instant instant2 = this.closing_time;
        int iHashCode2 = iHashCode + (instant2 != null ? instant2.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.day_of_week, "day_of_week=", arrayList);
        Instant instant = this.opening_time;
        if (instant != null) {
            arrayList.add("opening_time=" + instant);
        }
        Instant instant2 = this.closing_time;
        if (instant2 != null) {
            arrayList.add("closing_time=" + instant2);
        }
        return CollectionsKt.b0(arrayList, ", ", "OperationalHours{", "}", null, 56);
    }

    public OperationalHours() {
        this(0, null, null, null, 15, null);
    }

    public OperationalHours(int i2, Instant instant, Instant instant2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.day_of_week = i2;
        this.opening_time = instant;
        this.closing_time = instant2;
    }
}
