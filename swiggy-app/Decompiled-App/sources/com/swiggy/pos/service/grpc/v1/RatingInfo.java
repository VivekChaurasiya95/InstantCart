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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/RatingInfo;", "Lcom/squareup/wire/Message;", "", "", "card_message", "delivery_time", in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "rate_delivery", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCard_message", "()Ljava/lang/String;", "getDelivery_time", "getOrder_status", "getRate_delivery", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RatingInfo> ADAPTER = new e0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingInfo.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.RatingInfo", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cardMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String card_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String delivery_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String order_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rateDelivery", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String rate_delivery;

    public /* synthetic */ RatingInfo(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingInfo a(RatingInfo ratingInfo, ByteString byteString) {
        String str = ratingInfo.card_message;
        String str2 = ratingInfo.delivery_time;
        String str3 = ratingInfo.order_status;
        String str4 = ratingInfo.rate_delivery;
        ratingInfo.getClass();
        return new RatingInfo(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingInfo)) {
            return false;
        }
        RatingInfo ratingInfo = (RatingInfo) obj;
        return Intrinsics.e(unknownFields(), ratingInfo.unknownFields()) && Intrinsics.e(this.card_message, ratingInfo.card_message) && Intrinsics.e(this.delivery_time, ratingInfo.delivery_time) && Intrinsics.e(this.order_status, ratingInfo.order_status) && Intrinsics.e(this.rate_delivery, ratingInfo.rate_delivery);
    }

    @NotNull
    public final String getCard_message() {
        return this.card_message;
    }

    @NotNull
    public final String getDelivery_time() {
        return this.delivery_time;
    }

    @NotNull
    public final String getOrder_status() {
        return this.order_status;
    }

    @NotNull
    public final String getRate_delivery() {
        return this.rate_delivery;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.rate_delivery.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.card_message), 37, this.delivery_time), 37, this.order_status);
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
        com.google.android.gms.internal.ads.a.v("card_message=", Internal.sanitize(this.card_message), arrayList);
        com.google.android.gms.internal.ads.a.v("delivery_time=", Internal.sanitize(this.delivery_time), arrayList);
        com.google.android.gms.internal.ads.a.v("order_status=", Internal.sanitize(this.order_status), arrayList);
        com.google.android.gms.internal.ads.a.v("rate_delivery=", Internal.sanitize(this.rate_delivery), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RatingInfo{", "}", null, 56);
    }

    public RatingInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public RatingInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.card_message = str;
        this.delivery_time = str2;
        this.order_status = str3;
        this.rate_delivery = str4;
    }
}
