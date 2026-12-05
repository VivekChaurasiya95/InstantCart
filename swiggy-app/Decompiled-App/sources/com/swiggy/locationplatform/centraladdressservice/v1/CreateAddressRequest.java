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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "request_ctx", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "entity_ctx", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "address", "", "include_address", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;ZLokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "getRequest_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "getEntity_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "getAddress", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "Z", "getInclude_address", "()Z", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreateAddressRequest extends Message {

    @NotNull
    public static final ProtoAdapter<CreateAddressRequest> ADAPTER = new m(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CreateAddressRequest.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.CreateAddressRequest", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Address#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Address address;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EntityCtx#ADAPTER", jsonName = "entityCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final EntityCtx entity_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "includeAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean include_address;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.RequestCtx#ADAPTER", jsonName = "requestCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RequestCtx request_ctx;

    public /* synthetic */ CreateAddressRequest(RequestCtx requestCtx, EntityCtx entityCtx, Address address, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : requestCtx, (i2 & 2) != 0 ? null : entityCtx, (i2 & 4) != 0 ? null : address, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CreateAddressRequest a(CreateAddressRequest createAddressRequest, RequestCtx requestCtx, EntityCtx entityCtx, Address address, ByteString byteString, int i2) {
        boolean z = createAddressRequest.include_address;
        ByteString byteStringUnknownFields = (i2 & 16) != 0 ? createAddressRequest.unknownFields() : byteString;
        createAddressRequest.getClass();
        return new CreateAddressRequest(requestCtx, entityCtx, address, z, byteStringUnknownFields);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateAddressRequest)) {
            return false;
        }
        CreateAddressRequest createAddressRequest = (CreateAddressRequest) obj;
        return Intrinsics.e(unknownFields(), createAddressRequest.unknownFields()) && Intrinsics.e(this.request_ctx, createAddressRequest.request_ctx) && Intrinsics.e(this.entity_ctx, createAddressRequest.entity_ctx) && Intrinsics.e(this.address, createAddressRequest.address) && this.include_address == createAddressRequest.include_address;
    }

    public final Address getAddress() {
        return this.address;
    }

    public final EntityCtx getEntity_ctx() {
        return this.entity_ctx;
    }

    public final boolean getInclude_address() {
        return this.include_address;
    }

    public final RequestCtx getRequest_ctx() {
        return this.request_ctx;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RequestCtx requestCtx = this.request_ctx;
        int iHashCode2 = (iHashCode + (requestCtx != null ? requestCtx.hashCode() : 0)) * 37;
        EntityCtx entityCtx = this.entity_ctx;
        int iHashCode3 = (iHashCode2 + (entityCtx != null ? entityCtx.hashCode() : 0)) * 37;
        Address address = this.address;
        int iHashCode4 = Boolean.hashCode(this.include_address) + ((iHashCode3 + (address != null ? address.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        RequestCtx requestCtx = this.request_ctx;
        if (requestCtx != null) {
            arrayList.add("request_ctx=" + requestCtx);
        }
        EntityCtx entityCtx = this.entity_ctx;
        if (entityCtx != null) {
            arrayList.add("entity_ctx=" + entityCtx);
        }
        Address address = this.address;
        if (address != null) {
            arrayList.add("address=" + address);
        }
        com.appsflyer.internal.k.y("include_address=", arrayList, this.include_address);
        return CollectionsKt.b0(arrayList, ", ", "CreateAddressRequest{", "}", null, 56);
    }

    public CreateAddressRequest() {
        this(null, null, null, false, null, 31, null);
    }

    public CreateAddressRequest(RequestCtx requestCtx, EntityCtx entityCtx, Address address, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.request_ctx = requestCtx;
        this.entity_ctx = entityCtx;
        this.address = address;
        this.include_address = z;
    }
}
