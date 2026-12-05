package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "serviceability_status", "Lcom/swiggy/im/v1/ServiceabilityType;", "serviceability_type", "Lcom/swiggy/im/v1/Sla;", "sla", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ServiceabilityStatus;Lcom/swiggy/im/v1/ServiceabilityType;Lcom/swiggy/im/v1/Sla;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "getServiceability_status", "()Lcom/swiggy/im/v1/ServiceabilityStatus;", "Lcom/swiggy/im/v1/ServiceabilityType;", "getServiceability_type", "()Lcom/swiggy/im/v1/ServiceabilityType;", "Lcom/swiggy/im/v1/Sla;", "getSla", "()Lcom/swiggy/im/v1/Sla;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ServiceabilityDetails extends Message {

    @NotNull
    public static final ProtoAdapter<ServiceabilityDetails> ADAPTER = new s4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ServiceabilityDetails.class), "type.googleapis.com/swiggy.im.v1.ServiceabilityDetails", Syntax.PROTO_3, null, "swiggy/im/v1/serviceability_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ServiceabilityStatus#ADAPTER", jsonName = "serviceabilityStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ServiceabilityStatus serviceability_status;

    @WireField(adapter = "com.swiggy.im.v1.ServiceabilityType#ADAPTER", jsonName = "serviceabilityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final ServiceabilityType serviceability_type;

    @WireField(adapter = "com.swiggy.im.v1.Sla#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Sla sla;

    public /* synthetic */ ServiceabilityDetails(ServiceabilityStatus serviceabilityStatus, ServiceabilityType serviceabilityType, Sla sla, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ServiceabilityStatus.SERVICEABILITY_STATUS_INVALID.INSTANCE : serviceabilityStatus, (i2 & 2) != 0 ? ServiceabilityType.SERVICEABILITY_TYPE_INVALID.INSTANCE : serviceabilityType, (i2 & 4) != 0 ? null : sla, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ServiceabilityDetails a(ServiceabilityDetails serviceabilityDetails, Sla sla, ByteString byteString) {
        ServiceabilityStatus serviceabilityStatus = serviceabilityDetails.serviceability_status;
        ServiceabilityType serviceabilityType = serviceabilityDetails.serviceability_type;
        serviceabilityDetails.getClass();
        return new ServiceabilityDetails(serviceabilityStatus, serviceabilityType, sla, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceabilityDetails)) {
            return false;
        }
        ServiceabilityDetails serviceabilityDetails = (ServiceabilityDetails) obj;
        return Intrinsics.e(unknownFields(), serviceabilityDetails.unknownFields()) && Intrinsics.e(this.serviceability_status, serviceabilityDetails.serviceability_status) && Intrinsics.e(this.serviceability_type, serviceabilityDetails.serviceability_type) && Intrinsics.e(this.sla, serviceabilityDetails.sla);
    }

    @NotNull
    public final ServiceabilityStatus getServiceability_status() {
        return this.serviceability_status;
    }

    @NotNull
    public final ServiceabilityType getServiceability_type() {
        return this.serviceability_type;
    }

    public final Sla getSla() {
        return this.sla;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.serviceability_type.hashCode() + ((this.serviceability_status.hashCode() + (unknownFields().hashCode() * 37)) * 37)) * 37;
        Sla sla = this.sla;
        int iHashCode2 = iHashCode + (sla != null ? sla.hashCode() : 0);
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
        arrayList.add("serviceability_status=" + this.serviceability_status);
        arrayList.add("serviceability_type=" + this.serviceability_type);
        Sla sla = this.sla;
        if (sla != null) {
            arrayList.add("sla=" + sla);
        }
        return CollectionsKt.b0(arrayList, ", ", "ServiceabilityDetails{", "}", null, 56);
    }

    public ServiceabilityDetails() {
        this(null, null, null, null, 15, null);
    }

    public ServiceabilityDetails(@NotNull ServiceabilityStatus serviceabilityStatus, @NotNull ServiceabilityType serviceabilityType, Sla sla, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.serviceability_status = serviceabilityStatus;
        this.serviceability_type = serviceabilityType;
        this.sla = sla;
    }
}
