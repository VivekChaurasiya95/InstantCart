package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.protobuf.FieldMask;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "request_ctx", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "entity_ctx", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "address", "", "id", "", "include_address", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "update_mode", "Lcom/google/protobuf/FieldMask;", "update_mask", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;Ljava/lang/String;ZLcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;Lcom/google/protobuf/FieldMask;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "getRequest_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "getEntity_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "getAddress", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Z", "getInclude_address", "()Z", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "getUpdate_mode", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "Lcom/google/protobuf/FieldMask;", "getUpdate_mask", "()Lcom/google/protobuf/FieldMask;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpdateAddressRequest extends Message {

    @NotNull
    public static final ProtoAdapter<UpdateAddressRequest> ADAPTER = new b1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UpdateAddressRequest.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.UpdateAddressRequest", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Address#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Address address;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EntityCtx#ADAPTER", jsonName = "entityCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final EntityCtx entity_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "includeAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean include_address;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.RequestCtx#ADAPTER", jsonName = "requestCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RequestCtx request_ctx;

    @WireField(adapter = "com.google.protobuf.FieldMask#ADAPTER", jsonName = "updateMask", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final FieldMask update_mask;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.UpdateMode#ADAPTER", jsonName = "updateMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final UpdateMode update_mode;

    public /* synthetic */ UpdateAddressRequest(RequestCtx requestCtx, EntityCtx entityCtx, Address address, String str, boolean z, UpdateMode updateMode, FieldMask fieldMask, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : requestCtx, (i2 & 2) != 0 ? null : entityCtx, (i2 & 4) != 0 ? null : address, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? UpdateMode.UPDATE_MODE_INVALID.INSTANCE : updateMode, (i2 & 64) != 0 ? null : fieldMask, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpdateAddressRequest a(UpdateAddressRequest updateAddressRequest, RequestCtx requestCtx, EntityCtx entityCtx, Address address, String str, FieldMask fieldMask, ByteString byteString, int i2) {
        if ((i2 & 8) != 0) {
            str = updateAddressRequest.id;
        }
        String str2 = str;
        boolean z = updateAddressRequest.include_address;
        UpdateMode updateMode = updateAddressRequest.update_mode;
        FieldMask fieldMask2 = (i2 & 64) != 0 ? updateAddressRequest.update_mask : fieldMask;
        ByteString byteStringUnknownFields = (i2 & 128) != 0 ? updateAddressRequest.unknownFields() : byteString;
        updateAddressRequest.getClass();
        return new UpdateAddressRequest(requestCtx, entityCtx, address, str2, z, updateMode, fieldMask2, byteStringUnknownFields);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateAddressRequest)) {
            return false;
        }
        UpdateAddressRequest updateAddressRequest = (UpdateAddressRequest) obj;
        return Intrinsics.e(unknownFields(), updateAddressRequest.unknownFields()) && Intrinsics.e(this.request_ctx, updateAddressRequest.request_ctx) && Intrinsics.e(this.entity_ctx, updateAddressRequest.entity_ctx) && Intrinsics.e(this.address, updateAddressRequest.address) && Intrinsics.e(this.id, updateAddressRequest.id) && this.include_address == updateAddressRequest.include_address && Intrinsics.e(this.update_mode, updateAddressRequest.update_mode) && Intrinsics.e(this.update_mask, updateAddressRequest.update_mask);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final EntityCtx getEntity_ctx() {
        return this.entity_ctx;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getInclude_address() {
        return this.include_address;
    }

    public final RequestCtx getRequest_ctx() {
        return this.request_ctx;
    }

    public final FieldMask getUpdate_mask() {
        return this.update_mask;
    }

    @NotNull
    public final UpdateMode getUpdate_mode() {
        return this.update_mode;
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
        int iHashCode4 = (this.update_mode.hashCode() + defpackage.w.c(defpackage.w.b((iHashCode3 + (address != null ? address.hashCode() : 0)) * 37, 37, this.id), 37, this.include_address)) * 37;
        FieldMask fieldMask = this.update_mask;
        int iHashCode5 = iHashCode4 + (fieldMask != null ? fieldMask.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.y("include_address=", arrayList, this.include_address);
        arrayList.add("update_mode=" + this.update_mode);
        FieldMask fieldMask = this.update_mask;
        if (fieldMask != null) {
            arrayList.add("update_mask=" + fieldMask);
        }
        return CollectionsKt.b0(arrayList, ", ", "UpdateAddressRequest{", "}", null, 56);
    }

    public UpdateAddressRequest() {
        this(null, null, null, null, false, null, null, null, 255, null);
    }

    public UpdateAddressRequest(RequestCtx requestCtx, EntityCtx entityCtx, Address address, @NotNull String str, boolean z, @NotNull UpdateMode updateMode, FieldMask fieldMask, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.request_ctx = requestCtx;
        this.entity_ctx = entityCtx;
        this.address = address;
        this.id = str;
        this.include_address = z;
        this.update_mode = updateMode;
        this.update_mask = fieldMask;
    }
}
