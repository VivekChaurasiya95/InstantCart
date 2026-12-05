package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "offer_logo", "Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;", "vendor_offer", "payment_offer", "coupon_offer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getOffer_logo", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;", "getVendor_offer", "()Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;", "getPayment_offer", "getCoupon_offer", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfoV3 extends Message {

    @NotNull
    public static final ProtoAdapter<OfferInfoV3> ADAPTER = new a2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferInfoV3.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.OfferInfoV3", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferPresentationV2#ADAPTER", jsonName = "couponOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final OfferPresentationV2 coupon_offer;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "offerLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx offer_logo;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferPresentationV2#ADAPTER", jsonName = "paymentOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final OfferPresentationV2 payment_offer;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferPresentationV2#ADAPTER", jsonName = "vendorOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final OfferPresentationV2 vendor_offer;

    public /* synthetic */ OfferInfoV3(LogoCtx logoCtx, OfferPresentationV2 offerPresentationV2, OfferPresentationV2 offerPresentationV3, OfferPresentationV2 offerPresentationV4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : logoCtx, (i2 & 2) != 0 ? null : offerPresentationV2, (i2 & 4) != 0 ? null : offerPresentationV3, (i2 & 8) != 0 ? null : offerPresentationV4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferInfoV3)) {
            return false;
        }
        OfferInfoV3 offerInfoV3 = (OfferInfoV3) obj;
        return Intrinsics.e(unknownFields(), offerInfoV3.unknownFields()) && Intrinsics.e(this.offer_logo, offerInfoV3.offer_logo) && Intrinsics.e(this.vendor_offer, offerInfoV3.vendor_offer) && Intrinsics.e(this.payment_offer, offerInfoV3.payment_offer) && Intrinsics.e(this.coupon_offer, offerInfoV3.coupon_offer);
    }

    public final OfferPresentationV2 getCoupon_offer() {
        return this.coupon_offer;
    }

    public final LogoCtx getOffer_logo() {
        return this.offer_logo;
    }

    public final OfferPresentationV2 getPayment_offer() {
        return this.payment_offer;
    }

    public final OfferPresentationV2 getVendor_offer() {
        return this.vendor_offer;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.offer_logo;
        int iHashCode2 = (iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37;
        OfferPresentationV2 offerPresentationV2 = this.vendor_offer;
        int iHashCode3 = (iHashCode2 + (offerPresentationV2 != null ? offerPresentationV2.hashCode() : 0)) * 37;
        OfferPresentationV2 offerPresentationV3 = this.payment_offer;
        int iHashCode4 = (iHashCode3 + (offerPresentationV3 != null ? offerPresentationV3.hashCode() : 0)) * 37;
        OfferPresentationV2 offerPresentationV4 = this.coupon_offer;
        int iHashCode5 = iHashCode4 + (offerPresentationV4 != null ? offerPresentationV4.hashCode() : 0);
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
        LogoCtx logoCtx = this.offer_logo;
        if (logoCtx != null) {
            arrayList.add("offer_logo=" + logoCtx);
        }
        OfferPresentationV2 offerPresentationV2 = this.vendor_offer;
        if (offerPresentationV2 != null) {
            arrayList.add("vendor_offer=" + offerPresentationV2);
        }
        OfferPresentationV2 offerPresentationV3 = this.payment_offer;
        if (offerPresentationV3 != null) {
            arrayList.add("payment_offer=" + offerPresentationV3);
        }
        OfferPresentationV2 offerPresentationV4 = this.coupon_offer;
        if (offerPresentationV4 != null) {
            arrayList.add("coupon_offer=" + offerPresentationV4);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferInfoV3{", "}", null, 56);
    }

    public OfferInfoV3() {
        this(null, null, null, null, null, 31, null);
    }

    public OfferInfoV3(LogoCtx logoCtx, OfferPresentationV2 offerPresentationV2, OfferPresentationV2 offerPresentationV3, OfferPresentationV2 offerPresentationV4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_logo = logoCtx;
        this.vendor_offer = offerPresentationV2;
        this.payment_offer = offerPresentationV3;
        this.coupon_offer = offerPresentationV4;
    }
}
