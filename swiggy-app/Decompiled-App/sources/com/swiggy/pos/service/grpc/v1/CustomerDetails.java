package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.centraladdressservice.v1.Address;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/CustomerDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/pos/service/grpc/v1/Annotation;", "annotation_", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "delivery_address", "", "delivery_address_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/pos/service/grpc/v1/Annotation;Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/pos/service/grpc/v1/Annotation;", "getAnnotation_", "()Lcom/swiggy/pos/service/grpc/v1/Annotation;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "getDelivery_address", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "Ljava/lang/String;", "getDelivery_address_id", "()Ljava/lang/String;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomerDetails extends Message {

    @NotNull
    public static final ProtoAdapter<CustomerDetails> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomerDetails.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.CustomerDetails", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Annotation#ADAPTER", declaredName = "annotation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Annotation annotation_;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Address#ADAPTER", jsonName = "deliveryAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Address delivery_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryAddressId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String delivery_address_id;

    public /* synthetic */ CustomerDetails(Annotation annotation, Address address, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : annotation, (i2 & 2) != 0 ? null : address, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CustomerDetails a(CustomerDetails customerDetails, Annotation annotation, Address address, ByteString byteString) {
        String str = customerDetails.delivery_address_id;
        customerDetails.getClass();
        return new CustomerDetails(annotation, address, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CustomerDetails)) {
            return false;
        }
        CustomerDetails customerDetails = (CustomerDetails) obj;
        return Intrinsics.e(unknownFields(), customerDetails.unknownFields()) && Intrinsics.e(this.annotation_, customerDetails.annotation_) && Intrinsics.e(this.delivery_address, customerDetails.delivery_address) && Intrinsics.e(this.delivery_address_id, customerDetails.delivery_address_id);
    }

    public final Annotation getAnnotation_() {
        return this.annotation_;
    }

    public final Address getDelivery_address() {
        return this.delivery_address;
    }

    @NotNull
    public final String getDelivery_address_id() {
        return this.delivery_address_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Annotation annotation = this.annotation_;
        int iHashCode2 = (iHashCode + (annotation != null ? annotation.hashCode() : 0)) * 37;
        Address address = this.delivery_address;
        int iHashCode3 = this.delivery_address_id.hashCode() + ((iHashCode2 + (address != null ? address.hashCode() : 0)) * 37);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Annotation annotation = this.annotation_;
        if (annotation != null) {
            arrayList.add("annotation_=" + annotation);
        }
        Address address = this.delivery_address;
        if (address != null) {
            arrayList.add("delivery_address=" + address);
        }
        com.google.android.gms.internal.ads.a.v("delivery_address_id=", Internal.sanitize(this.delivery_address_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CustomerDetails{", "}", null, 56);
    }

    public CustomerDetails() {
        this(null, null, null, null, 15, null);
    }

    public CustomerDetails(Annotation annotation, Address address, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.annotation_ = annotation;
        this.delivery_address = address;
        this.delivery_address_id = str;
    }
}
