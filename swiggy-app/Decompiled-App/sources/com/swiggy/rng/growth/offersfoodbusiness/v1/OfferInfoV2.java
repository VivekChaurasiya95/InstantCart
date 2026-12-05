package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferInfoV2;", "Lcom/squareup/wire/Message;", "", "", "offer_id", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "benefit_type", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "discount_type", "coupon_code", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOffer_id", "()Ljava/lang/String;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "getBenefit_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "getDiscount_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "getCoupon_code", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfoV2 extends Message {

    @NotNull
    public static final ProtoAdapter<OfferInfoV2> ADAPTER = new m(FieldEncoding.LENGTH_DELIMITED, q.a(OfferInfoV2.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.OfferInfoV2", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.BenefitType#ADAPTER", jsonName = "benefitType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final BenefitType benefit_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.DiscountType#ADAPTER", jsonName = "discountType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final DiscountType discount_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String offer_id;

    public /* synthetic */ OfferInfoV2(String str, BenefitType benefitType, DiscountType discountType, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? BenefitType.BENEFIT_TYPE_INVALID.INSTANCE : benefitType, (i2 & 4) != 0 ? DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE : discountType, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferInfoV2 a(OfferInfoV2 offerInfoV2, ByteString byteString) {
        String str = offerInfoV2.offer_id;
        BenefitType benefitType = offerInfoV2.benefit_type;
        DiscountType discountType = offerInfoV2.discount_type;
        String str2 = offerInfoV2.coupon_code;
        offerInfoV2.getClass();
        return new OfferInfoV2(str, benefitType, discountType, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferInfoV2)) {
            return false;
        }
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        return Intrinsics.e(unknownFields(), offerInfoV2.unknownFields()) && Intrinsics.e(this.offer_id, offerInfoV2.offer_id) && Intrinsics.e(this.benefit_type, offerInfoV2.benefit_type) && Intrinsics.e(this.discount_type, offerInfoV2.discount_type) && Intrinsics.e(this.coupon_code, offerInfoV2.coupon_code);
    }

    @NotNull
    public final BenefitType getBenefit_type() {
        return this.benefit_type;
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    @NotNull
    public final DiscountType getDiscount_type() {
        return this.discount_type;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.coupon_code.hashCode() + ((this.discount_type.hashCode() + ((this.benefit_type.hashCode() + w.b(unknownFields().hashCode() * 37, 37, this.offer_id)) * 37)) * 37);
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
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        arrayList.add("benefit_type=" + this.benefit_type);
        arrayList.add("discount_type=" + this.discount_type);
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferInfoV2{", "}", null, 56);
    }

    public OfferInfoV2() {
        this(null, null, null, null, null, 31, null);
    }

    public OfferInfoV2(@NotNull String str, @NotNull BenefitType benefitType, @NotNull DiscountType discountType, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_id = str;
        this.benefit_type = benefitType;
        this.discount_type = discountType;
        this.coupon_code = str2;
    }
}
