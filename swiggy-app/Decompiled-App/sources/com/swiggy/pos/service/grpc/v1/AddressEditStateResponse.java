package com.swiggy.pos.service.grpc.v1;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditStateResponse;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lcom/swiggy/pos/service/grpc/v1/AddressEditStateDetails;", "info", "Lokio/ByteString;", "unknownFields", "<init>", "(JLjava/lang/String;Lcom/swiggy/pos/service/grpc/v1/AddressEditStateDetails;Lokio/ByteString;)V", "J", "getStatus_code", "()J", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditStateDetails;", "getInfo", "()Lcom/swiggy/pos/service/grpc/v1/AddressEditStateDetails;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressEditStateResponse extends Message {

    @NotNull
    public static final ProtoAdapter<AddressEditStateResponse> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddressEditStateResponse.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.AddressEditStateResponse", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/address_update_eligibility.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.AddressEditStateDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final AddressEditStateDetails info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    public /* synthetic */ AddressEditStateResponse(long j2, String str, AddressEditStateDetails addressEditStateDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : addressEditStateDetails, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddressEditStateResponse a(AddressEditStateResponse addressEditStateResponse, AddressEditStateDetails addressEditStateDetails, ByteString byteString) {
        long j2 = addressEditStateResponse.status_code;
        String str = addressEditStateResponse.status_message;
        addressEditStateResponse.getClass();
        return new AddressEditStateResponse(j2, str, addressEditStateDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressEditStateResponse)) {
            return false;
        }
        AddressEditStateResponse addressEditStateResponse = (AddressEditStateResponse) obj;
        return Intrinsics.e(unknownFields(), addressEditStateResponse.unknownFields()) && this.status_code == addressEditStateResponse.status_code && Intrinsics.e(this.status_message, addressEditStateResponse.status_message) && Intrinsics.e(this.info, addressEditStateResponse.info);
    }

    public final AddressEditStateDetails getInfo() {
        return this.info;
    }

    public final long getStatus_code() {
        return this.status_code;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.status_code), 37, this.status_message);
        AddressEditStateDetails addressEditStateDetails = this.info;
        int iHashCode = iB + (addressEditStateDetails != null ? addressEditStateDetails.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.o(this.status_code, "status_code=", arrayList);
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        AddressEditStateDetails addressEditStateDetails = this.info;
        if (addressEditStateDetails != null) {
            arrayList.add("info=" + addressEditStateDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "AddressEditStateResponse{", "}", null, 56);
    }

    public AddressEditStateResponse() {
        this(0L, null, null, null, 15, null);
    }

    public AddressEditStateResponse(long j2, @NotNull String str, AddressEditStateDetails addressEditStateDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = j2;
        this.status_message = str;
        this.info = addressEditStateDetails;
    }
}
