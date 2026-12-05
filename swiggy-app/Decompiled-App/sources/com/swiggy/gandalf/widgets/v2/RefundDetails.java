package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefundDetails;", "Lcom/squareup/wire/Message;", "", "", "link", "refund_id", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "refund_status", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/RefundStatus;Lokio/ByteString;)V", "Ljava/lang/String;", "getLink", "()Ljava/lang/String;", "getRefund_id", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "getRefund_status", "()Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RefundDetails extends Message {

    @NotNull
    public static final ProtoAdapter<RefundDetails> ADAPTER = new sj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RefundDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RefundDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/product_order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "refundId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String refund_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefundStatus#ADAPTER", jsonName = "refundStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final RefundStatus refund_status;

    public /* synthetic */ RefundDetails(String str, String str2, RefundStatus refundStatus, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? RefundStatus.REFUND_STATUS_INVALID.INSTANCE : refundStatus, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static RefundDetails a(RefundDetails refundDetails, ByteString byteString) {
        String str = refundDetails.link;
        String str2 = refundDetails.refund_id;
        RefundStatus refundStatus = refundDetails.refund_status;
        refundDetails.getClass();
        return new RefundDetails(str, str2, refundStatus, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RefundDetails)) {
            return false;
        }
        RefundDetails refundDetails = (RefundDetails) obj;
        return Intrinsics.e(unknownFields(), refundDetails.unknownFields()) && Intrinsics.e(this.link, refundDetails.link) && Intrinsics.e(this.refund_id, refundDetails.refund_id) && Intrinsics.e(this.refund_status, refundDetails.refund_status);
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getRefund_id() {
        return this.refund_id;
    }

    @NotNull
    public final RefundStatus getRefund_status() {
        return this.refund_status;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.refund_status.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.link), 37, this.refund_id);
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
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        com.google.android.gms.internal.ads.a.v("refund_id=", Internal.sanitize(this.refund_id), arrayList);
        arrayList.add("refund_status=" + this.refund_status);
        return CollectionsKt.b0(arrayList, ", ", "RefundDetails{", "}", null, 56);
    }

    public RefundDetails() {
        this(null, null, null, null, 15, null);
    }

    public RefundDetails(@NotNull String str, @NotNull String str2, @NotNull RefundStatus refundStatus, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.link = str;
        this.refund_id = str2;
        this.refund_status = refundStatus;
    }
}
