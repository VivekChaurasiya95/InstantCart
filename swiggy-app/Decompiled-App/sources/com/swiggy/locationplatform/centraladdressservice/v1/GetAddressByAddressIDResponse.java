package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/GetAddressByAddressIDResponse;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EnrichedAddress;", "address", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/EnrichedAddress;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EnrichedAddress;", "getAddress", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/EnrichedAddress;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetAddressByAddressIDResponse extends Message {

    @NotNull
    public static final ProtoAdapter<GetAddressByAddressIDResponse> ADAPTER = new d0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GetAddressByAddressIDResponse.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.GetAddressByAddressIDResponse", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EnrichedAddress#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final EnrichedAddress address;

    public /* synthetic */ GetAddressByAddressIDResponse(EnrichedAddress enrichedAddress, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : enrichedAddress, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetAddressByAddressIDResponse)) {
            return false;
        }
        GetAddressByAddressIDResponse getAddressByAddressIDResponse = (GetAddressByAddressIDResponse) obj;
        return Intrinsics.e(unknownFields(), getAddressByAddressIDResponse.unknownFields()) && Intrinsics.e(this.address, getAddressByAddressIDResponse.address);
    }

    public final EnrichedAddress getAddress() {
        return this.address;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        EnrichedAddress enrichedAddress = this.address;
        int iHashCode2 = iHashCode + (enrichedAddress != null ? enrichedAddress.hashCode() : 0);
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
        EnrichedAddress enrichedAddress = this.address;
        if (enrichedAddress != null) {
            arrayList.add("address=" + enrichedAddress);
        }
        return CollectionsKt.b0(arrayList, ", ", "GetAddressByAddressIDResponse{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GetAddressByAddressIDResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public GetAddressByAddressIDResponse(EnrichedAddress enrichedAddress, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.address = enrichedAddress;
    }
}
