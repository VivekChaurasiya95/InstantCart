package com.swiggy.sf.foundation.gateway.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/Payment;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetails;", "refund_crouton_details", "Lcom/swiggy/sf/foundation/gateway/v1/RefundStatusChangedDetails;", "refund_status_changed_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetails;Lcom/swiggy/sf/foundation/gateway/v1/RefundStatusChangedDetails;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetails;", "getRefund_crouton_details", "()Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetails;", "Lcom/swiggy/sf/foundation/gateway/v1/RefundStatusChangedDetails;", "getRefund_status_changed_details", "()Lcom/swiggy/sf/foundation/gateway/v1/RefundStatusChangedDetails;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Payment extends Message {

    @NotNull
    public static final ProtoAdapter<Payment> ADAPTER = new j0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Payment.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.Payment", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RefundCroutonDetails#ADAPTER", jsonName = "refundCroutonDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RefundCroutonDetails refund_crouton_details;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RefundStatusChangedDetails#ADAPTER", jsonName = "refundStatusChangedDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RefundStatusChangedDetails refund_status_changed_details;

    public /* synthetic */ Payment(RefundCroutonDetails refundCroutonDetails, RefundStatusChangedDetails refundStatusChangedDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : refundCroutonDetails, (i2 & 2) != 0 ? null : refundStatusChangedDetails, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Payment)) {
            return false;
        }
        Payment payment = (Payment) obj;
        return Intrinsics.e(unknownFields(), payment.unknownFields()) && Intrinsics.e(this.refund_crouton_details, payment.refund_crouton_details) && Intrinsics.e(this.refund_status_changed_details, payment.refund_status_changed_details);
    }

    public final RefundCroutonDetails getRefund_crouton_details() {
        return this.refund_crouton_details;
    }

    public final RefundStatusChangedDetails getRefund_status_changed_details() {
        return this.refund_status_changed_details;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RefundCroutonDetails refundCroutonDetails = this.refund_crouton_details;
        int iHashCode2 = (iHashCode + (refundCroutonDetails != null ? refundCroutonDetails.hashCode() : 0)) * 37;
        RefundStatusChangedDetails refundStatusChangedDetails = this.refund_status_changed_details;
        int iHashCode3 = iHashCode2 + (refundStatusChangedDetails != null ? refundStatusChangedDetails.hashCode() : 0);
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
        RefundCroutonDetails refundCroutonDetails = this.refund_crouton_details;
        if (refundCroutonDetails != null) {
            arrayList.add("refund_crouton_details=" + refundCroutonDetails);
        }
        RefundStatusChangedDetails refundStatusChangedDetails = this.refund_status_changed_details;
        if (refundStatusChangedDetails != null) {
            arrayList.add("refund_status_changed_details=" + refundStatusChangedDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "Payment{", "}", null, 56);
    }

    public Payment() {
        this(null, null, null, 7, null);
    }

    public Payment(RefundCroutonDetails refundCroutonDetails, RefundStatusChangedDetails refundStatusChangedDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.refund_crouton_details = refundCroutonDetails;
        this.refund_status_changed_details = refundStatusChangedDetails;
    }
}
