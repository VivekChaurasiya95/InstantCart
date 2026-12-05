package com.swiggy.sand.frequency.frequencyservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/UpdateCounterRequest;", "Lcom/squareup/wire/Message;", "", "", "swuid", "", "Lcom/swiggy/sand/frequency/frequencyservice/v1/EntityCounterInfo;", "entity_counters", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getSwuid", "()Ljava/lang/String;", "Ljava/util/List;", "getEntity_counters", "()Ljava/util/List;", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpdateCounterRequest extends Message {

    @NotNull
    public static final ProtoAdapter<UpdateCounterRequest> ADAPTER = new d(FieldEncoding.LENGTH_DELIMITED, q.a(UpdateCounterRequest.class), "type.googleapis.com/swiggy.sand.frequency.frequencyservice.v1.UpdateCounterRequest", Syntax.PROTO_3, null, "swiggy/sand/frequency/frequencyservice/v1/frequency_service_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sand.frequency.frequencyservice.v1.EntityCounterInfo#ADAPTER", jsonName = "entityCounters", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<EntityCounterInfo> entity_counters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String swuid;

    public UpdateCounterRequest(String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpdateCounterRequest a(UpdateCounterRequest updateCounterRequest, List list, ByteString byteString) {
        String str = updateCounterRequest.swuid;
        updateCounterRequest.getClass();
        return new UpdateCounterRequest(str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateCounterRequest)) {
            return false;
        }
        UpdateCounterRequest updateCounterRequest = (UpdateCounterRequest) obj;
        return Intrinsics.e(unknownFields(), updateCounterRequest.unknownFields()) && Intrinsics.e(this.swuid, updateCounterRequest.swuid) && Intrinsics.e(this.entity_counters, updateCounterRequest.entity_counters);
    }

    @NotNull
    public final List<EntityCounterInfo> getEntity_counters() {
        return this.entity_counters;
    }

    @NotNull
    public final String getSwuid() {
        return this.swuid;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.entity_counters.hashCode() + w.b(unknownFields().hashCode() * 37, 37, this.swuid);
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
        com.google.android.gms.internal.ads.a.v("swuid=", Internal.sanitize(this.swuid), arrayList);
        if (!this.entity_counters.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("entity_counters=", arrayList, this.entity_counters);
        }
        return CollectionsKt.b0(arrayList, ", ", "UpdateCounterRequest{", "}", null, 56);
    }

    public UpdateCounterRequest() {
        this(null, null, null, 7, null);
    }

    public UpdateCounterRequest(@NotNull String str, @NotNull List<EntityCounterInfo> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.swuid = str;
        this.entity_counters = Internal.immutableCopyOf("entity_counters", list);
    }
}
