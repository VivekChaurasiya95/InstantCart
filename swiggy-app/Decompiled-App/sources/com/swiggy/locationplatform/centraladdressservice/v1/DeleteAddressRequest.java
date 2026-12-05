package com.swiggy.locationplatform.centraladdressservice.v1;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressRequest;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "request_ctx", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "entity_ctx", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "getRequest_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "getEntity_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeleteAddressRequest extends Message {

    @NotNull
    public static final ProtoAdapter<DeleteAddressRequest> ADAPTER = new r(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DeleteAddressRequest.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.DeleteAddressRequest", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EntityCtx#ADAPTER", jsonName = "entityCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final EntityCtx entity_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.RequestCtx#ADAPTER", jsonName = "requestCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RequestCtx request_ctx;

    public /* synthetic */ DeleteAddressRequest(String str, RequestCtx requestCtx, EntityCtx entityCtx, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : requestCtx, (i2 & 4) != 0 ? null : entityCtx, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DeleteAddressRequest a(DeleteAddressRequest deleteAddressRequest, RequestCtx requestCtx, EntityCtx entityCtx, ByteString byteString) {
        String str = deleteAddressRequest.id;
        deleteAddressRequest.getClass();
        return new DeleteAddressRequest(str, requestCtx, entityCtx, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeleteAddressRequest)) {
            return false;
        }
        DeleteAddressRequest deleteAddressRequest = (DeleteAddressRequest) obj;
        return Intrinsics.e(unknownFields(), deleteAddressRequest.unknownFields()) && Intrinsics.e(this.id, deleteAddressRequest.id) && Intrinsics.e(this.request_ctx, deleteAddressRequest.request_ctx) && Intrinsics.e(this.entity_ctx, deleteAddressRequest.entity_ctx);
    }

    public final EntityCtx getEntity_ctx() {
        return this.entity_ctx;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final RequestCtx getRequest_ctx() {
        return this.request_ctx;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        RequestCtx requestCtx = this.request_ctx;
        int iHashCode = (iB + (requestCtx != null ? requestCtx.hashCode() : 0)) * 37;
        EntityCtx entityCtx = this.entity_ctx;
        int iHashCode2 = iHashCode + (entityCtx != null ? entityCtx.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        RequestCtx requestCtx = this.request_ctx;
        if (requestCtx != null) {
            arrayList.add("request_ctx=" + requestCtx);
        }
        EntityCtx entityCtx = this.entity_ctx;
        if (entityCtx != null) {
            arrayList.add("entity_ctx=" + entityCtx);
        }
        return CollectionsKt.b0(arrayList, ", ", "DeleteAddressRequest{", "}", null, 56);
    }

    public DeleteAddressRequest() {
        this(null, null, null, null, 15, null);
    }

    public DeleteAddressRequest(@NotNull String str, RequestCtx requestCtx, EntityCtx entityCtx, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.request_ctx = requestCtx;
        this.entity_ctx = entityCtx;
    }
}
