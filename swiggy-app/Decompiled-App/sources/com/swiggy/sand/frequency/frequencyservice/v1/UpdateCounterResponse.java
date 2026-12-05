package com.swiggy.sand.frequency.frequencyservice.v1;

import androidx.camera.camera2.internal.l;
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
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/UpdateCounterResponse;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "status_code", "", "Lcom/swiggy/sand/frequency/frequencyservice/v1/EntityCap;", "capped_entities", "", "message", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "getStatus_code", "()Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Ljava/util/List;", "getCapped_entities", "()Ljava/util/List;", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpdateCounterResponse extends Message {

    @NotNull
    public static final ProtoAdapter<UpdateCounterResponse> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, q.a(UpdateCounterResponse.class), "type.googleapis.com/swiggy.sand.frequency.frequencyservice.v1.UpdateCounterResponse", Syntax.PROTO_3, null, "swiggy/sand/frequency/frequencyservice/v1/frequency_service_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sand.frequency.frequencyservice.v1.EntityCap#ADAPTER", jsonName = "cappedEntities", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<EntityCap> capped_entities;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String message;

    @WireField(adapter = "com.swiggy.sand.frequency.frequencyservice.v1.StatusCode#ADAPTER", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final StatusCode status_code;

    public UpdateCounterResponse(StatusCode statusCode, List list, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? StatusCode.STATUS_CODE_INVALID.INSTANCE : statusCode, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpdateCounterResponse a(UpdateCounterResponse updateCounterResponse, List list, ByteString byteString) {
        StatusCode statusCode = updateCounterResponse.status_code;
        String str = updateCounterResponse.message;
        updateCounterResponse.getClass();
        return new UpdateCounterResponse(statusCode, list, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateCounterResponse)) {
            return false;
        }
        UpdateCounterResponse updateCounterResponse = (UpdateCounterResponse) obj;
        return Intrinsics.e(unknownFields(), updateCounterResponse.unknownFields()) && Intrinsics.e(this.status_code, updateCounterResponse.status_code) && Intrinsics.e(this.capped_entities, updateCounterResponse.capped_entities) && Intrinsics.e(this.message, updateCounterResponse.message);
    }

    @NotNull
    public final List<EntityCap> getCapped_entities() {
        return this.capped_entities;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final StatusCode getStatus_code() {
        return this.status_code;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.message.hashCode() + l.d((this.status_code.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.capped_entities);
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
        arrayList.add("status_code=" + this.status_code);
        if (!this.capped_entities.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("capped_entities=", arrayList, this.capped_entities);
        }
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "UpdateCounterResponse{", "}", null, 56);
    }

    public UpdateCounterResponse() {
        this(null, null, null, null, 15, null);
    }

    public UpdateCounterResponse(@NotNull StatusCode statusCode, @NotNull List<EntityCap> list, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = statusCode;
        this.message = str;
        this.capped_entities = Internal.immutableCopyOf("capped_entities", list);
    }
}
