package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetOfferInfoV3;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "offer_logo", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;", "vendor_offer", "payment_offer", "coupon_offer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "getOffer_logo", "()Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;", "getVendor_offer", "()Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;", "getPayment_offer", "getCoupon_offer", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferInfoV3 extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetOfferInfoV3> ADAPTER = new gc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetOfferInfoV3.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetOfferInfoV3", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOfferPresentationV2#ADAPTER", jsonName = "couponOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StackedWidgetOfferPresentationV2 coupon_offer;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetLogoCtx#ADAPTER", jsonName = "offerLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StackedWidgetLogoCtx offer_logo;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOfferPresentationV2#ADAPTER", jsonName = "paymentOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StackedWidgetOfferPresentationV2 payment_offer;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOfferPresentationV2#ADAPTER", jsonName = "vendorOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StackedWidgetOfferPresentationV2 vendor_offer;

    public /* synthetic */ StackedWidgetOfferInfoV3(StackedWidgetLogoCtx stackedWidgetLogoCtx, StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2, StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV3, StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stackedWidgetLogoCtx, (i2 & 2) != 0 ? null : stackedWidgetOfferPresentationV2, (i2 & 4) != 0 ? null : stackedWidgetOfferPresentationV3, (i2 & 8) != 0 ? null : stackedWidgetOfferPresentationV4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetOfferInfoV3)) {
            return false;
        }
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3 = (StackedWidgetOfferInfoV3) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetOfferInfoV3.unknownFields()) && Intrinsics.e(this.offer_logo, stackedWidgetOfferInfoV3.offer_logo) && Intrinsics.e(this.vendor_offer, stackedWidgetOfferInfoV3.vendor_offer) && Intrinsics.e(this.payment_offer, stackedWidgetOfferInfoV3.payment_offer) && Intrinsics.e(this.coupon_offer, stackedWidgetOfferInfoV3.coupon_offer);
    }

    public final StackedWidgetOfferPresentationV2 getCoupon_offer() {
        return this.coupon_offer;
    }

    public final StackedWidgetLogoCtx getOffer_logo() {
        return this.offer_logo;
    }

    public final StackedWidgetOfferPresentationV2 getPayment_offer() {
        return this.payment_offer;
    }

    public final StackedWidgetOfferPresentationV2 getVendor_offer() {
        return this.vendor_offer;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StackedWidgetLogoCtx stackedWidgetLogoCtx = this.offer_logo;
        int iHashCode2 = (iHashCode + (stackedWidgetLogoCtx != null ? stackedWidgetLogoCtx.hashCode() : 0)) * 37;
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = this.vendor_offer;
        int iHashCode3 = (iHashCode2 + (stackedWidgetOfferPresentationV2 != null ? stackedWidgetOfferPresentationV2.hashCode() : 0)) * 37;
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV3 = this.payment_offer;
        int iHashCode4 = (iHashCode3 + (stackedWidgetOfferPresentationV3 != null ? stackedWidgetOfferPresentationV3.hashCode() : 0)) * 37;
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV4 = this.coupon_offer;
        int iHashCode5 = iHashCode4 + (stackedWidgetOfferPresentationV4 != null ? stackedWidgetOfferPresentationV4.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        StackedWidgetLogoCtx stackedWidgetLogoCtx = this.offer_logo;
        if (stackedWidgetLogoCtx != null) {
            arrayList.add("offer_logo=" + stackedWidgetLogoCtx);
        }
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = this.vendor_offer;
        if (stackedWidgetOfferPresentationV2 != null) {
            arrayList.add("vendor_offer=" + stackedWidgetOfferPresentationV2);
        }
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV3 = this.payment_offer;
        if (stackedWidgetOfferPresentationV3 != null) {
            arrayList.add("payment_offer=" + stackedWidgetOfferPresentationV3);
        }
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV4 = this.coupon_offer;
        if (stackedWidgetOfferPresentationV4 != null) {
            arrayList.add("coupon_offer=" + stackedWidgetOfferPresentationV4);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetOfferInfoV3{", "}", null, 56);
    }

    public StackedWidgetOfferInfoV3() {
        this(null, null, null, null, null, 31, null);
    }

    public StackedWidgetOfferInfoV3(StackedWidgetLogoCtx stackedWidgetLogoCtx, StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2, StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV3, StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_logo = stackedWidgetLogoCtx;
        this.vendor_offer = stackedWidgetOfferPresentationV2;
        this.payment_offer = stackedWidgetOfferPresentationV3;
        this.coupon_offer = stackedWidgetOfferPresentationV4;
    }
}
