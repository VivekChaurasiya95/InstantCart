package com.swiggy.locationplatform.centraladdressservice.v1;

import com.payu.threeDS2.constants.LoggingConstants;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressResponse;", "Lcom/squareup/wire/Message;", "", "", "id", "", LoggingConstants.VERSION_KEY, "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "address", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILcom/swiggy/locationplatform/centraladdressservice/v1/Address;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getVersion", "()I", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "getAddress", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpdateAddressResponse extends Message {

    @NotNull
    public static final ProtoAdapter<UpdateAddressResponse> ADAPTER = new c1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UpdateAddressResponse.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.UpdateAddressResponse", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Address#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Address address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int version;

    public /* synthetic */ UpdateAddressResponse(String str, int i2, Address address, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : address, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpdateAddressResponse a(UpdateAddressResponse updateAddressResponse, Address address, ByteString byteString) {
        String str = updateAddressResponse.id;
        int i2 = updateAddressResponse.version;
        updateAddressResponse.getClass();
        return new UpdateAddressResponse(str, i2, address, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateAddressResponse)) {
            return false;
        }
        UpdateAddressResponse updateAddressResponse = (UpdateAddressResponse) obj;
        return Intrinsics.e(unknownFields(), updateAddressResponse.unknownFields()) && Intrinsics.e(this.id, updateAddressResponse.id) && this.version == updateAddressResponse.version && Intrinsics.e(this.address, updateAddressResponse.address);
    }

    public final Address getAddress() {
        return this.address;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getVersion() {
        return this.version;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.version, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37);
        Address address = this.address;
        int iHashCode = iB + (address != null ? address.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.q(this.version, "version=", arrayList);
        Address address = this.address;
        if (address != null) {
            arrayList.add("address=" + address);
        }
        return CollectionsKt.b0(arrayList, ", ", "UpdateAddressResponse{", "}", null, 56);
    }

    public UpdateAddressResponse() {
        this(null, 0, null, null, 15, null);
    }

    public UpdateAddressResponse(@NotNull String str, int i2, Address address, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.version = i2;
        this.address = address;
    }
}
