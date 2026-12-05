package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressResponse;", "Lcom/squareup/wire/Message;", "", "Lokio/ByteString;", "unknownFields", "<init>", "(Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lokio/ByteString;)Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressResponse;", "Companion", "com/swiggy/locationplatform/centraladdressservice/v1/t", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeleteAddressResponse extends Message {
    private static final long serialVersionUID = 0;

    @NotNull
    public static final t Companion = new t();

    @NotNull
    public static final ProtoAdapter<DeleteAddressResponse> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DeleteAddressResponse.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.DeleteAddressResponse", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");

    public /* synthetic */ DeleteAddressResponse(ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ByteString.f88811d : byteString);
    }

    public static /* synthetic */ DeleteAddressResponse copy$default(DeleteAddressResponse deleteAddressResponse, ByteString byteString, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            byteString = deleteAddressResponse.unknownFields();
        }
        return deleteAddressResponse.copy(byteString);
    }

    @NotNull
    public final DeleteAddressResponse copy(@NotNull ByteString unknownFields) {
        return new DeleteAddressResponse(unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof DeleteAddressResponse) && Intrinsics.e(unknownFields(), ((DeleteAddressResponse) other).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @kotlin.d
    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m261newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    @NotNull
    public String toString() {
        return "DeleteAddressResponse{}";
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return (Message.Builder) m261newBuilder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeleteAddressResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DeleteAddressResponse(@NotNull ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
